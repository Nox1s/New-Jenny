# Jenny-Mod Fabric port (Minecraft 26.3+)

Чистый Fabric-проект для Minecraft **26.3+** (проверено на 26.3 и 26.4.1).
Minecraft 26.x поставляется без обфускации, поэтому используется no-remap
плагин `net.fabricmc.fabric-loom` и не требуются mappings/intermediary.

## Текущее состояние

- `SexMod` (main entrypoint) и `SexModClient` (client entrypoint) зарегистрированы в `fabric.mod.json`.
- Ресурсы старого мода (модели, текстуры, звуки, анимации, геометрия, структуры, локализации) перенесены в `src/main/resources/assets/sexmod`.
- Логика старых Forge-классов 1.12.2 в этот проект не копировалась: API несовместим.

### Первый слой контента (портировано)

- Блок `sexmod:fire` — `NonSpreadingFireBlock` (не распространяется и не прогорает).
- Предметы: `npc_editor_wand`, `tribe_egg`, `kobold_egg_item`, `dragon_staff`, `allies_lamp`, `luna_rod`, `item_map_secret`.
- Вкладка креатива `sexmod:main` (`ModCreativeTabs`).
- Базовая NPC-сущность `BaseNpcEntity` (синхронизируемые model code / action / owner, сохранение в NBT, базовая AI) и первая сущность `sexmod:jenny` (`JennyEntity`) с атрибутами.
- Сетевой слой Fabric payloads вместо канала `sexmodchannel`: `NpcSyncPayload` (S2C) и `NpcActionPayload` (C2S).
- Ресурсы переведены на формат 26.3:
  - `assets/sexmod/items/*.json` — item definitions;
  - модели предметов обновлены (пока 2D-спрайты вместо GeckoLib-рендереров);
  - `data/sexmod/recipe/*.json` — рецепты в актуальном формате;
  - `.lang` сконвертированы в `.json` (`assets/sexmod/lang/*.json`);
  - `blockstates/fire.json` взят из ванильного 26.3.
- Smoke-тест `runServer` для 26.3 проходит: мод инициализируется, сервер доходит до `Done`.

### Второй слой — сущности и GeckoLib-рендеры (портировано частично)

- Зарегистрированы все старые типы сущностей из `r.java`:
  - NPC: `jenny`, `ellie`, `slime`, `bia`, `bee`, `luna`, `allie`, `kobold`, `goblin`;
  - `kobold_egg`, `custom_model`, 9 вариантов `player_*`, `friendly_slime`, `luna_hook`.
- Для каждой сущности зарегистрированы атрибуты (`MAX_HEALTH`, скорость, дальность следования),
  размеры и высота глаз из старых классов; `BeeEntity`, `LunaEntity`, `KoboldEntity` имеют
  собственные наборы атрибутов.
- `KoboldEggEntity` портирован из `c7`: синхронизируемые `egg_color`/`eggAge`, `tribeID` в NBT,
  взросление 12000 тиков, вылупление `sexmod:kobold`, исчезновение при уроне.
- `KoboldEggItem` размещает `KoboldEggEntity` с копированием `tribeID`/`egg_color` из custom data.
- Спавн в биомах из `r.java`: слайм в болотах (вес 10, 1 шт.), пчела в лесах (вес 5, 1 шт.).
  Удалённые в 1.12→26 варианты холмов сопоставлены ближайшим современным биомам.
- Языковые ключи сущностей добавлены в `en_us` и `ru_ru`.
- GeckoLib 5 интегрирован как `implementation`-зависимость (5.5.7 для 26.3, 5.6 для 26.4/26.4.1).
- `BaseNpcEntity` реализует `GeoEntity`, использует кэш GeckoLib через `GeckoLibUtil` и регистрирует
  контроллер idle/walk/wave/sit через GeckoLib 5 API.
- Для `jenny`, `ellie`, `slime`, `bia`, `bee`, `allie`, `kobold` и `goblin` зарегистрированы
  GeckoLib `GeoEntityRenderer` с выбором nude/dressed/armored модели по `ModelCode`.
  Оставшиеся типы временно используют `NoopRenderer` до переноса индивидуальных моделей.
- Клиентская регистрация использует собственный Mixin-инвокер `EntityRenderersInvoker` для
  приватного `EntityRenderers.register`, поскольку Fabric API 30.0.4 больше не экспортирует
  старый `EntityRendererRegistry` в виде, подходящем этому окружению.

Ещё не портировано: Luna/player/egg/custom-анимации, полное поведение жезла/яиц/лампы/удочки Луны,
карта, звуки NPC, диалоги и GUI.

## Сборка

Ядро: Gradle 9.9.4 (в `.gradle-wrapper`) + JDK 25.

```bash
./gradlew build --no-daemon
```

Готовый мод: `build/libs/sexmod-fabric-2.0.0-fabric.jar`.

Сборка под конкретную ветку (например, 26.4.1):

```bash
./gradlew build --no-daemon \
  -Pminecraft_version=26.4.1 \
  -Pfabric_api_version=0.170.0+26.4.1 \
  -Pgeckolib_version=5.6
```

Версии Fabric API по веткам:
- 26.3 — `0.170.0+26.3`
- 26.4 — `0.169.4+26.4`
- 26.4.1 — `0.170.0+26.4.1`

## Замечания по сети

В этом окружении DNS для `maven.fabricmc.net` нестабилен, а TLS-соединения иногда обрываются.
В `gradle.properties` прописаны IPv4-предпочтение, локальный hosts-файл `/tmp/fabric-hosts`,
таймауты и повторы Gradle. Скрипт `gradlew` сам создаёт `/tmp/fabric-hosts` при отсутствии:

```text
127.0.0.1 localhost
188.114.96.0 maven.fabricmc.net
```

Если в вашей сети DNS и TLS работают стабильно, эти обходные настройки можно убрать.

При обрыве загрузки повторите `./gradlew build` — успешные артефакты кэшируются.
