package me.give_me_moneyz.dahmersdelightforge.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import static me.give_me_moneyz.dahmersdelightforge.DahmersDelightForge.MODID;

public class ModCreativeTab {
    public static final DeferredRegister<CreativeModeTab> REGISTRAR = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);

    public static final RegistryObject<CreativeModeTab> EXAMPLE_TAB = REGISTRAR.register("example", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup." + MODID + ".dahmersdelight"))
            .icon(() -> new ItemStack(ModItems.RAW_HUMAN_MEAT_ITEM.get()))
            .displayItems((params, output) -> {
                output.accept(ModItems.RAW_HUMAN_MEAT_ITEM.get());
                output.accept(ModItems.COOKED_HUMAN_MEAT_ITEM.get());
                output.accept(ModItems.MINCED_HUMAN_ITEM.get());
                output.accept(ModItems.HUMAN_PATTY_ITEM.get());
                output.accept(ModItems.HUMAN_BURGER_ITEM.get());
                output.accept(ModItems.PASTA_WITH_HUMAN_MEATBALLS_ITEM.get());
            })
            .build()
    );
}
