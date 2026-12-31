package johncornflakes.torcheslightmobsonfire;

import org.bukkit.Material;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.entity.Zombie;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.plugin.java.JavaPlugin;

public class TorchesLightMobsOnFire extends JavaPlugin implements Listener {

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(this, this);
    }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onDamage(EntityDamageEvent event) {
        Entity victim = event.getEntity();
        if (!(victim instanceof LivingEntity) || victim instanceof ArmorStand) {
            return;
        }
        Entity attacker = event.getDamageSource().getDirectEntity();
        if (attacker instanceof Zombie || attacker instanceof Player) {
            Material item = ((LivingEntity) attacker).getEquipment().getItemInMainHand().getType();
            if (item == Material.TORCH || item == Material.SOUL_TORCH || item == Material.COPPER_TORCH) {
                victim.setFireTicks(120);
            }
        }
    }
}
