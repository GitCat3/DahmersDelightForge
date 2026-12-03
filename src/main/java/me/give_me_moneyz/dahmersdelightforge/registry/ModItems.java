package me.give_me_moneyz.dahmersdelightforge.registry;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import static me.give_me_moneyz.dahmersdelightforge.DahmersDelightForge.MODID;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, MODID);

    public static final RegistryObject<Item> RAW_HUMAN_MEAT_ITEM = ITEMS.register("raw_human_meat", ()-> new Item(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(2).saturationMod(0.5F).meat()
                    .effect(new MobEffectInstance(MobEffects.POISON, 20*30), 0.25F)
                    .effect(new MobEffectInstance(MobEffects.HUNGER, 20*30), 0.25F)
                    .build()
    )));
    public static final RegistryObject<Item> COOKED_HUMAN_MEAT_ITEM = ITEMS.register("cooked_human_meat", ()-> new Item(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(5).saturationMod(0.75F).meat().build()
    )));
    public static final RegistryObject<Item> MINCED_HUMAN_ITEM = ITEMS.register("minced_human", ()-> new Item(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(1).saturationMod(0.5F).meat()
                    .effect(new MobEffectInstance(MobEffects.POISON, 20*30), 0.25F)
                    .effect(new MobEffectInstance(MobEffects.HUNGER, 20*30), 0.25F)
                    .build()
    )));
    public static final RegistryObject<Item> HUMAN_PATTY_ITEM = ITEMS.register("human_patty", ()-> new Item(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(2).saturationMod(0.75F).meat().build()
    )));
    public static final RegistryObject<Item> HUMAN_BURGER_ITEM = ITEMS.register("human_burger", ()-> new Item(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(15).saturationMod(0.9F).meat().build()
    )));
    public static final RegistryObject<Item> PASTA_WITH_HUMAN_MEATBALLS_ITEM = ITEMS.register("pasta_with_human_meatballs",
            ()-> new Item(new Item.Properties().food(
                    new FoodProperties.Builder().nutrition(20).saturationMod(1.0F).meat().build()
            )));
}
