package com.schnurritv.sexmod.entity;

import com.geckolib.animatable.GeoEntity;
import com.geckolib.animatable.instance.AnimatableInstanceCache;
import com.geckolib.animatable.instance.InstancedAnimatableInstanceCache;
import com.geckolib.animatable.manager.AnimatableManager;
import com.geckolib.animation.AnimationController;
import com.geckolib.animation.RawAnimation;
import com.geckolib.animation.object.PlayState;
import com.geckolib.animation.state.AnimationTest;
import com.schnurritv.sexmod.network.ModNetworking;
import com.schnurritv.sexmod.network.NpcSyncPayload;
import com.geckolib.util.GeckoLibUtil;
import net.minecraft.core.BlockPos;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.Vec3;

import java.util.List;
import java.util.UUID;

/**
 * Fabric counterpart of the shared NPC base class ({@code bi}).
 * Holds synchronized model/action/owner/tribe state, home position and the basic wandering AI.
 */
public abstract class BaseNpcEntity extends PathfinderMob implements GeoEntity {
    private final AnimatableInstanceCache geoCache = GeckoLibUtil.createInstanceCache(this);
    public static final String ACTION_IDLE = "idle";
    public static final String ACTION_WAVE = "wave";
    public static final String ACTION_SIT = "sit";
    private static final List<String> ACTIONS = List.of(ACTION_IDLE, ACTION_WAVE, ACTION_SIT);

    private static final EntityDataAccessor<String> DATA_MODEL_CODE =
            SynchedEntityData.defineId(BaseNpcEntity.class, EntityDataSerializers.STRING);
    private static final EntityDataAccessor<String> DATA_ACTION =
            SynchedEntityData.defineId(BaseNpcEntity.class, EntityDataSerializers.STRING);
    private static final EntityDataAccessor<String> DATA_OWNER =
            SynchedEntityData.defineId(BaseNpcEntity.class, EntityDataSerializers.STRING);
    private static final EntityDataAccessor<String> DATA_TRIBE_ID =
            SynchedEntityData.defineId(BaseNpcEntity.class, EntityDataSerializers.STRING);
    /** Old {@code bi.v}: unique persistent girl UUID. */
    private static final EntityDataAccessor<String> DATA_GIRL_ID =
            SynchedEntityData.defineId(BaseNpcEntity.class, EntityDataSerializers.STRING);
    /** Old {@code bi.C}: UUID of the player the NPC is currently interacting with ({@code "null"} if none). */
    private static final EntityDataAccessor<String> DATA_PLAYER_ID =
            SynchedEntityData.defineId(BaseNpcEntity.class, EntityDataSerializers.STRING);
    /** Old {@code bi.h}: owner/tribe player name (empty when unowned). */
    private static final EntityDataAccessor<String> DATA_OWNER_NAME =
            SynchedEntityData.defineId(BaseNpcEntity.class, EntityDataSerializers.STRING);
    /** Old {@code bi.p}: movement state ({@code WALK}, {@code FAST_WALK}, {@code RUN}). */
    private static final EntityDataAccessor<String> DATA_MOVE_STATE =
            SynchedEntityData.defineId(BaseNpcEntity.class, EntityDataSerializers.STRING);
    /** Old {@code bi.f}: serialized target position {@code "x|y|z"}. */
    private static final EntityDataAccessor<String> DATA_TARGET_POS =
            SynchedEntityData.defineId(BaseNpcEntity.class, EntityDataSerializers.STRING);
    /** Old {@code bi.z}: whether the NPC should walk to the target position. */
    private static final EntityDataAccessor<Boolean> DATA_SHOULD_TARGET =
            SynchedEntityData.defineId(BaseNpcEntity.class, EntityDataSerializers.BOOLEAN);
    /** Old {@code bi.l}: generic float state (distance/aim helper). */
    private static final EntityDataAccessor<Float> DATA_STATE_FLOAT =
            SynchedEntityData.defineId(BaseNpcEntity.class, EntityDataSerializers.FLOAT);

    /** Home position saved as {@code homeX/homeY/homeZ} like old {@code bi}. */
    private double homeX;
    private double homeY;
    private double homeZ;
    private boolean hasHome;

    protected BaseNpcEntity(EntityType<? extends BaseNpcEntity> entityType, Level level) {
        super(entityType, level);
    }

    /** Old {@code bi} base attributes: 20 health, 0.5 speed, 30 follow range. */
    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar registrar) {
        registrar.add(new AnimationController<BaseNpcEntity>("main", 5, this::geoAnimationPredicate));
    }

    private PlayState geoAnimationPredicate(AnimationTest<BaseNpcEntity> test) {
        String action = getAction();
        if (ACTION_WAVE.equals(action)) {
            test.setAnimation(RawAnimation.begin().thenLoop("wave"));
        } else if (ACTION_SIT.equals(action)) {
            test.setAnimation(RawAnimation.begin().thenLoop("sit"));
        } else if (test.isMoving()) {
            test.setAnimation(RawAnimation.begin().thenLoop("walk"));
        } else {
            test.setAnimation(RawAnimation.begin().thenLoop("idle"));
        }
        return PlayState.CONTINUE;
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.geoCache;
    }

    public static AttributeSupplier.Builder createNpcAttributes() {
        return new AttributeSupplier.Builder()
                .add(Attributes.MAX_HEALTH, 20.0)
                .add(Attributes.MOVEMENT_SPEED, 0.5)
                .add(Attributes.FOLLOW_RANGE, 30.0);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 0.35));
        this.goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(7, new RandomLookAroundGoal(this));
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(DATA_MODEL_CODE, "");
        builder.define(DATA_ACTION, ACTION_IDLE);
        builder.define(DATA_OWNER, "");
        builder.define(DATA_TRIBE_ID, "");
        builder.define(DATA_GIRL_ID, UUID.randomUUID().toString());
        builder.define(DATA_PLAYER_ID, "null");
        builder.define(DATA_OWNER_NAME, "");
        builder.define(DATA_MOVE_STATE, NpcMoveState.WALK.name());
        builder.define(DATA_TARGET_POS, "0|0|0");
        builder.define(DATA_SHOULD_TARGET, false);
        builder.define(DATA_STATE_FLOAT, 0.0F);
    }

    @Override
    protected InteractionResult mobInteract(Player player, InteractionHand hand) {
        return InteractionResult.PASS;
    }

    @Override
    public boolean removeWhenFarAway(double distanceToClosestPlayer) {
        return false;
    }

    public String getModelCode() {
        return this.entityData.get(DATA_MODEL_CODE);
    }

    public void setModelCode(String modelCode) {
        this.entityData.set(DATA_MODEL_CODE, modelCode == null ? "" : modelCode);
    }

    public String getAction() {
        return this.entityData.get(DATA_ACTION);
    }

    public void setAction(String action) {
        this.entityData.set(DATA_ACTION, action == null || action.isEmpty() ? ACTION_IDLE : action);
    }

    public String getOwnerUuid() {
        return this.entityData.get(DATA_OWNER);
    }

    public void setOwnerUuid(String ownerUuid) {
        this.entityData.set(DATA_OWNER, ownerUuid == null ? "" : ownerUuid);
    }

    public String getTribeId() {
        return this.entityData.get(DATA_TRIBE_ID);
    }

    public void setTribeId(String tribeId) {
        this.entityData.set(DATA_TRIBE_ID, tribeId == null ? "" : tribeId);
    }

    public UUID getGirlId() {
        String raw = this.entityData.get(DATA_GIRL_ID);
        try {
            return UUID.fromString(raw);
        } catch (IllegalArgumentException exception) {
            UUID generated = UUID.randomUUID();
            this.entityData.set(DATA_GIRL_ID, generated.toString());
            return generated;
        }
    }

    public void setGirlId(UUID girlId) {
        this.entityData.set(DATA_GIRL_ID, (girlId == null ? UUID.randomUUID() : girlId).toString());
    }

    public UUID getPlayerId() {
        String raw = this.entityData.get(DATA_PLAYER_ID);
        if (raw == null || raw.isEmpty() || "null".equals(raw)) {
            return null;
        }
        try {
            return UUID.fromString(raw);
        } catch (IllegalArgumentException exception) {
            return null;
        }
    }

    public void setPlayerId(UUID playerId) {
        this.entityData.set(DATA_PLAYER_ID, playerId == null ? "null" : playerId.toString());
    }

    public String getOwnerName() {
        return this.entityData.get(DATA_OWNER_NAME);
    }

    public void setOwnerName(String ownerName) {
        this.entityData.set(DATA_OWNER_NAME, ownerName == null ? "" : ownerName);
    }

    public NpcMoveState getMoveState() {
        return NpcMoveState.byName(this.entityData.get(DATA_MOVE_STATE));
    }

    public void setMoveState(NpcMoveState state) {
        this.entityData.set(DATA_MOVE_STATE, (state == null ? NpcMoveState.WALK : state).name());
    }

    public Vec3 getTargetPos() {
        String[] parts = this.entityData.get(DATA_TARGET_POS).split("\\|");
        if (parts.length != 3) {
            return Vec3.ZERO;
        }
        try {
            return new Vec3(Double.parseDouble(parts[0]), Double.parseDouble(parts[1]), Double.parseDouble(parts[2]));
        } catch (NumberFormatException exception) {
            return Vec3.ZERO;
        }
    }

    public void setTargetPos(Vec3 targetPos) {
        Vec3 pos = targetPos == null ? Vec3.ZERO : targetPos;
        this.entityData.set(DATA_TARGET_POS, pos.x + "|" + pos.y + "|" + pos.z);
    }

    public boolean shouldBeAtTargetPos() {
        return this.entityData.get(DATA_SHOULD_TARGET);
    }

    public void setShouldBeAtTargetPos(boolean shouldBeAtTargetPos) {
        this.entityData.set(DATA_SHOULD_TARGET, shouldBeAtTargetPos);
    }

    public float getStateFloat() {
        return this.entityData.get(DATA_STATE_FLOAT);
    }

    public void setStateFloat(float value) {
        this.entityData.set(DATA_STATE_FLOAT, value);
    }

    public boolean hasHome() {
        return this.hasHome;
    }

    public BlockPos getHomePosition() {
        return BlockPos.containing(this.homeX, this.homeY, this.homeZ);
    }

    public void setHomePosition(double x, double y, double z) {
        this.homeX = x;
        this.homeY = y;
        this.homeZ = z;
        this.hasHome = true;
    }

    public void cycleAction() {
        int current = ACTIONS.indexOf(this.getAction());
        String next = ACTIONS.get((current + 1 + ACTIONS.size()) % ACTIONS.size());
        this.setAction(next);
        this.syncToClients();
    }

    public void syncToClients() {
        if (!(this.level() instanceof ServerLevel)) {
            return;
        }
        ModNetworking.sendToTracking(this, new NpcSyncPayload(
                this.getId(), this.getModelCode(), this.getAction(), this.getOwnerUuid(), this.getTribeId()));
    }

    public void applySyncPayload(NpcSyncPayload payload) {
        this.setModelCode(payload.modelCode());
        this.setAction(payload.action());
        this.setOwnerUuid(payload.ownerUuid());
        this.setTribeId(payload.tribeId());
    }

    /** Old {@code bi.a}: movement state of a base NPC. */
    public enum NpcMoveState {
        WALK,
        FAST_WALK,
        RUN;

        public static NpcMoveState byName(String name) {
            for (NpcMoveState state : values()) {
                if (state.name().equals(name)) {
                    return state;
                }
            }
            return WALK;
        }
    }

    @Override
    protected void addAdditionalSaveData(ValueOutput output) {
        super.addAdditionalSaveData(output);
        output.putString("ModelCode", this.getModelCode());
        output.putString("Action", this.getAction());
        output.putString("Owner", this.getOwnerUuid());
        output.putString("TribeID", this.getTribeId());
        output.putString("girlID", this.getGirlId().toString());
        if (this.hasHome) {
            output.putDouble("homeX", this.homeX);
            output.putDouble("homeY", this.homeY);
            output.putDouble("homeZ", this.homeZ);
        }
    }

    @Override
    protected void readAdditionalSaveData(ValueInput input) {
        super.readAdditionalSaveData(input);
        this.setModelCode(input.getStringOr("ModelCode", ""));
        this.setAction(input.getStringOr("Action", ACTION_IDLE));
        this.setOwnerUuid(input.getStringOr("Owner", ""));
        this.setTribeId(input.getStringOr("TribeID", ""));
        String savedGirlId = input.getStringOr("girlID", "");
        if (!savedGirlId.isEmpty()) {
            try {
                this.setGirlId(UUID.fromString(savedGirlId));
            } catch (IllegalArgumentException ignored) {
                // Keep the freshly generated UUID when the saved value is malformed.
            }
        }
        double savedHomeX = input.getDoubleOr("homeX", 0.0);
        double savedHomeY = input.getDoubleOr("homeY", 0.0);
        double savedHomeZ = input.getDoubleOr("homeZ", 0.0);
        if (savedHomeX != 0.0 || savedHomeY != 0.0 || savedHomeZ != 0.0) {
            this.setHomePosition(savedHomeX, savedHomeY, savedHomeZ);
        }
    }
}
