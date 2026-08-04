package dev.amble.core;

import dev.amble.Battlecraft;
import dev.amble.core.entities.C3POAstromechEntity;
import dev.amble.core.entities.R2D2AstromechEntity;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public class BattlecraftEntityTypes {

    public static EntityType<R2D2AstromechEntity> R2D2_ASTROMECH_ENTITY_TYPE = register("r2d2_astromech_entity",
            EntityType.Builder.of(R2D2AstromechEntity::new, MobCategory.MISC));

    public static EntityType<C3POAstromechEntity> C3PO_ASTROMECH_ENTITY_TYPE = register("c3po_astromech_entity",
            EntityType.Builder.of(C3POAstromechEntity::new, MobCategory.MISC));

    private static <T extends Entity> EntityType<T> register(String name, EntityType.Builder<T> builder) {
        ResourceKey<EntityType<?>> key = ResourceKey.create(BuiltInRegistries.ENTITY_TYPE.key(), Battlecraft.id(name));
        return Registry.register(BuiltInRegistries.ENTITY_TYPE, key, builder.build(name));
    }

    public static void init() {}
}
