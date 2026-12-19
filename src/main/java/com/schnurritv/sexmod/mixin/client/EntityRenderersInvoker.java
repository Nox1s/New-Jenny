package com.schnurritv.sexmod.mixin.client;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

/**
 * Exposes vanilla's private {@code EntityRenderers.register} hook.
 * Fabric API 30.0.4 (MC 26.3) no longer ships {@code EntityRendererRegistry}.
 */
@Mixin(EntityRenderers.class)
public interface EntityRenderersInvoker {
    @Invoker("register")
    static <T extends Entity> void sexmod$register(EntityType<? extends T> type, EntityRendererProvider<T> provider) {
        throw new AssertionError();
    }
}
