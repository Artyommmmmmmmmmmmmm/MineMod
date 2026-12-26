package com.example.seregamod.entity;
import com.example.seregamod.SeregaMod;
import com.example.seregamod.entity.attackAnimEntities.EarthSpike;
import com.example.seregamod.entity.custom.*;
import com.example.seregamod.entity.projectiles.SpikeProjectile;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModEntities {

    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(BuiltInRegistries.ENTITY_TYPE, SeregaMod.MODID);
    public static final Supplier<EntityType<GrapleEntity>> GRAPLE_ENTITY =
            ENTITY_TYPES.register(
                    "graple_entity",
                    () -> EntityType.Builder
                            .of(
                                    GrapleEntity::new,
                                    MobCategory.MISC
                            )
                            .sized(
                                    0.2F,
                                    0.2F
                            )
                            .build(
                                    "seregamod:graple_entity"
                            )
            );
    public static final Supplier<EntityType<RopeGrapleEntity>> ROPE_GRAPLE_ENTITY =
            ENTITY_TYPES.register(
                    "rope_graple_entity",
                    () -> EntityType.Builder
                            .of(
                                    RopeGrapleEntity::new,
                                    MobCategory.MISC
                            )
                            .sized(
                                    0.2F,
                                    0.2F
                            )
                            .build(
                                    "seregamod:rope_graple_entity"
                            )
            );
    public static final Supplier<EntityType<RopeNodeEntity>> ROPE_NODE_ENTITY =
            ENTITY_TYPES.register(
                    "rope_node_entity",
                    () -> EntityType.Builder
                            .of(
                                    RopeNodeEntity::new,
                                    MobCategory.MISC
                            )
                            .sized(
                                    0.2F,
                                    0.2F
                            )
                            .build(
                                    "seregamod:rope_node_entity"
                            )
            );
    public static final Supplier<EntityType<DraggerEntity>> DRAGGER_ENTITY =
            ENTITY_TYPES.register(
                    "dragger_entity",
                    () -> EntityType.Builder
                            .of(
                                    DraggerEntity::new,
                                    MobCategory.MONSTER
                            )
                            .sized(
                                    2.5F,
                                    2F
                            )
                            .clientTrackingRange(20)
                            .build(
                                    "seregamod:dragger_entity"
                            )
            );
    public static final Supplier<EntityType<SlasherEntity>> SLASHER_ENTITY =
            ENTITY_TYPES.register(
                    "slasher_entity",
                    () -> EntityType.Builder
                            .of(
                                    SlasherEntity::new,
                                    MobCategory.MONSTER
                            )
                            .sized(
                                    0.5F,
                                    1.0F
                            )
                            .clientTrackingRange(20)
                            .build(
                                    "seregamod:slasher_entity"
                            )
            );
    public static final Supplier<EntityType<ZerglingEntity>> ZERGLING_ENTITY =
            ENTITY_TYPES.register(
                    "zergling_entity",
                    () -> EntityType.Builder
                            .of(
                                    ZerglingEntity::new,
                                    MobCategory.MONSTER
                            )
                            .sized(
                                    0.7F,
                                    1.0F
                            )
                            .clientTrackingRange(20)
                            .build(
                                    "seregamod:zergling_entity"
                            )
            );
    public static final Supplier<EntityType<ForwarderEntity>> FORWARDER_ENTITY =
            ENTITY_TYPES.register(
                    "forwarder_entity",
                    () -> EntityType.Builder
                            .of(
                                    ForwarderEntity::new,
                                    MobCategory.MONSTER
                            )
                            .sized(
                                    0.7F,
                                    1.0F
                            )
                            .clientTrackingRange(20)
                            .build(
                                    "seregamod:forwarder_entity"
                            )
            );
    public static final Supplier<EntityType<StomperEntity>> STOMPER_ENTITY =
            ENTITY_TYPES.register(
                    "stomper_entity",
                    () -> EntityType.Builder
                            .of(
                                    StomperEntity::new,
                                    MobCategory.MONSTER
                            )
                            .sized(
                                    3F,
                                    2.5F
                            )
                            .clientTrackingRange(20)
                            .build(
                                    "seregamod:stomper_entity"
                            )
            );
    public static final Supplier<EntityType<SpikeProjectile>> SPIKE_PROJECTILE =
            ENTITY_TYPES.register(
                    "spike_projectile",
                    () -> EntityType.Builder
                            .of(
                                    SpikeProjectile::new,
                                    MobCategory.MISC
                            )
                            .sized(
                                    0.2F,
                                    0.2F
                            )
                            .build(
                                    "seregamod:spike_projectile"
                            )
            );
    public static final Supplier<EntityType<HydraliskEntity>> HYDRALISK_ENTITY =
            ENTITY_TYPES.register(
                    "hydralisk_entity",
                    () -> EntityType.Builder
                            .of(
                                    HydraliskEntity::new,
                                    MobCategory.MISC
                            )
                            .sized(
                                    1.3F,
                                    2.1F
                            )
                            .build(
                                    "seregamod:hydralisk_entity"
                            )
            );
    public static final Supplier<EntityType<EarthSpike>> EARTH_SPIKE =
            ENTITY_TYPES.register(
                    "earth_spike",
                    () -> EntityType.Builder
                            .of(
                                    EarthSpike::new,
                                    MobCategory.MISC
                            )
                            .sized(
                                    0.1F,
                                    0.1F
                            )
                            .build(
                                    "seregamod:earth_spike"
                            )
            );
    public static final Supplier<EntityType<LurkerEntity>> LURKER_ENTITY =
            ENTITY_TYPES.register(
                    "lurker_entity",
                    () -> EntityType.Builder
                            .of(
                                    LurkerEntity::new,
                                    MobCategory.MISC
                            )
                            .sized(
                                    1.5F,
                                    1.8F
                            )
                            .build(
                                    "seregamod:lurker_entity"
                            )
            );
    public static final Supplier<EntityType<ExampleEntity>> EXAMPLE_ENTITY =
            ENTITY_TYPES.register(
                    "example_entity",
                    () -> EntityType.Builder
                            .of(
                                    ExampleEntity::new,
                                    MobCategory.MISC
                            )
                            .sized(
                                    0.8F,
                                    1F
                            )
                            .build(
                                    "seregamod:example_entity"
                            )
            );
    public static void register(IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
    }
}
