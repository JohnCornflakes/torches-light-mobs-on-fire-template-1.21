package johncornflakes.torcheslightmobsonfire;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.fml.common.Mod;

@Mod("torches_light_mobs_on_fire")
public class TorchesLightMobsOnFire {

    public TorchesLightMobsOnFire() {
        MinecraftForge.EVENT_BUS.addListener((LivingHurtEvent event) -> {
            Entity attacker = event.getSource().getDirectEntity();
            if (attacker instanceof Zombie || attacker instanceof Player) {
                Item item = ((LivingEntity) attacker).getMainHandItem().getItem();
                if (item == Items.TORCH || item == Items.SOUL_TORCH) {
                    event.getEntity().setRemainingFireTicks(120);
                }
            }
        });
    }
}
