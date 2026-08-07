package dev.amble.core;

import dev.amble.Battlecraft;
import dev.amble.core.entities.*;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public class BattlecraftEntityTypes {

    public static EntityType<AstromechEntity> ASTROMECH_ENTITY_TYPE = register("astromech_entity",
            EntityType.Builder.of(AstromechEntity::new, MobCategory.MISC));

    public static EntityType<LaserProjectileEntity> LASER_PROJECTILE_ENTITY_TYPE = register("laser_entity",
            EntityType.Builder.<LaserProjectileEntity>of(LaserProjectileEntity::new, MobCategory.MISC).fireImmune().sized(0.25f, 0.25f));

    private static <T extends Entity> EntityType<T> register(String name, EntityType.Builder<T> builder) {
        ResourceKey<EntityType<?>> key = ResourceKey.create(BuiltInRegistries.ENTITY_TYPE.key(), Battlecraft.id(name));
        return Registry.register(BuiltInRegistries.ENTITY_TYPE, key, builder.build(name));
    }

    public static void init() {}
}
