package net.washer.fantasy_dimension.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.washer.fantasy_dimension.FantasyDimension;

import java.util.function.Supplier;

/**
 * @author 洗衣机Washer
 * @version 1.0.0
 */
public class ModCreativeTab {

    // 对应的注册器
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, FantasyDimension.MOD_ID);
    // 这个string是鼠标移动到tab上的显示的内容。
    public static final String EXAMPLE_MOD_TAB_STRING = "itemGroup.fantasy_dimension.custom_item_group";
    // 添加一个tab，title标题，icon显示图标，displayItem是指tab中添加的内容，这里传入一个lammabd表达式，通过poutput添加物品，这里添加了我们的ruby
    public static final Supplier<CreativeModeTab> EXAMPLE_TAB  = CREATIVE_MODE_TABS.register("fantasy_dimension_tab",() -> CreativeModeTab.builder()
            .withTabsBefore(CreativeModeTabs.COMBAT)
            .title(Component.translatable(EXAMPLE_MOD_TAB_STRING))
            .icon(()-> ModItems.PUMPKIN_MAN_SPAWN_EGG.get().asItem().getDefaultInstance())
            .displayItems((pParameters, pOutput) -> {

                pOutput.accept(ModItems.PUMPKIN_MAN_SPAWN_EGG.get());
                pOutput.accept(ModItems.JUNGLE_TRIBE_MAN_SPAWN_EGG.get());

            })
            .build());

    public static void register(IEventBus eventBus){
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
