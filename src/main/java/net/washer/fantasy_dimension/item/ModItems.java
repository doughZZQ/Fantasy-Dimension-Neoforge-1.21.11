package net.washer.fantasy_dimension.item;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.washer.fantasy_dimension.FantasyDimension;
import net.washer.fantasy_dimension.entity.ModEntities;

/**
 * @author 洗衣机Washer
 * @version 1.0.0
 */
public class ModItems {

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(FantasyDimension.MOD_ID);

    public static final DeferredItem<Item> PUMPKIN_MAN_SPAWN_EGG = ITEMS.registerItem("pumpkin_man_spawn_egg",
            properties -> new SpawnEggItem(
                    // The properties passed into the lambda.
                    // Using `spawnEgg` to set the DataComponent.
                    // This is done in the lambda to prevent the entity type from resolving before registration.
                    properties.spawnEgg(ModEntities.PUMPKIN_MAN.get())
            ));

    public static final DeferredItem<Item> JUNGLE_TRIBE_MAN_SPAWN_EGG = ITEMS.registerItem("jungle_tribe_man_spawn_egg",
            properties -> new SpawnEggItem(
                    // The properties passed into the lambda.
                    // Using `spawnEgg` to set the DataComponent.
                    // This is done in the lambda to prevent the entity type from resolving before registration.
                    properties.spawnEgg(ModEntities.JUNGLE_TRIBE_MAN.get())
            ));

    public static void register(IEventBus eventBus){
        ITEMS.register(eventBus);
    }
}
