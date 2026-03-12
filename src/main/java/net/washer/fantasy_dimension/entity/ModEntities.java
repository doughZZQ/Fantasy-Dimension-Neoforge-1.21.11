package net.washer.fantasy_dimension.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.washer.fantasy_dimension.FantasyDimension;
import net.washer.fantasy_dimension.entity.custom_entity.JungleTribeManEntity;
import net.washer.fantasy_dimension.entity.custom_entity.PumpkinManEntity;

import java.util.function.Supplier;

/**
 * @author 洗衣机Washer
 * @version 1.0.0
 */
public class ModEntities {

    public static final DeferredRegister.Entities ENTITY_TYPES =
            DeferredRegister.createEntities(FantasyDimension.MOD_ID);

    public static final Supplier<EntityType<PumpkinManEntity>> PUMPKIN_MAN = ENTITY_TYPES.registerEntityType(
            "pumpkin_man", PumpkinManEntity::new, MobCategory.MISC,
            builder -> builder.sized(1.0f, 2.0f).eyeHeight(1.7f).updateInterval(5));

    public static final Supplier<EntityType<JungleTribeManEntity>> JUNGLE_TRIBE_MAN = ENTITY_TYPES.registerEntityType(
            "jungle_tribe_man", JungleTribeManEntity::new, MobCategory.MISC,
            builder -> builder.sized(1.0f, 1.5f).eyeHeight(1.25f).updateInterval(5));


    public static void register(IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
    }
}
