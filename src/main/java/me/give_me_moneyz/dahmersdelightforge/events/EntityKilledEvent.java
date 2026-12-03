package me.give_me_moneyz.dahmersdelightforge.events;

import me.give_me_moneyz.dahmersdelightforge.DahmersDelightForge;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import static me.give_me_moneyz.dahmersdelightforge.DahmersDelightForge.MODID;
import static me.give_me_moneyz.dahmersdelightforge.registry.ModItems.RAW_HUMAN_MEAT_ITEM;

@Mod.EventBusSubscriber(modid = MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class EntityKilledEvent {
    @SubscribeEvent
    public static void addMeatToKill(LivingDeathEvent event) {
        if (event.getSource().getEntity() instanceof Player player) {
            ItemStack mainHand = player.getItemInHand(InteractionHand.MAIN_HAND);
            if (mainHand.is(DahmersDelightForge.HUMAN_MEAT_KNIVES_ITAG)) {
                if (event.getEntity().getType().is(DahmersDelightForge.HUMAN_ENTITIES_ETAG)) {
                    Vec3 pos = event.getEntity().getPosition(1.0f); // get the position of the killed entity
                    ItemEntity e = new ItemEntity(event.getEntity().level(), pos.x, pos.y, pos.z,
                            new ItemStack(RAW_HUMAN_MEAT_ITEM.get(), 1)); // create the meat drop entity
                    event.getEntity().level().addFreshEntity(e); // spawn in the entity - i forgot to do this and was so confused lol
                }
            }
        }
    }
}
