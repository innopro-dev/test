package fr.inno.addonlg.listeners;

import fr.inno.addonlg.Main;
import fr.ph1lou.werewolfapi.events.UpdateNameTagEvent;
import fr.ph1lou.werewolfapi.events.game.GenerationStartEvent;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.inventory.ItemStack;
import org.bukkit.scheduler.BukkitRunnable;

public class GameStartListener implements Listener {

    @EventHandler
    public void onGameStart(GenerationStartEvent event) {

        Main.setGameRunning(true);

        for (Player player : Bukkit.getOnlinePlayers()) {
            for (int i = 0; i < player.getInventory().getSize(); i++) {
                ItemStack item = player.getInventory().getItem(i);
                if (item != null
                        && item.getType() == Material.COMPASS
                        && item.hasItemMeta()
                        && item.getItemMeta().getDisplayName().equals("§cMenu")) {
                    player.getInventory().setItem(i, null);
                }
            }
        }

        new BukkitRunnable() {
            @Override
            public void run() {
                Bukkit.getOnlinePlayers().forEach(player ->
                        Bukkit.getPluginManager().callEvent(new UpdateNameTagEvent(player))
                );
            }
        }.runTaskLater(Main.getInstance(), 60 * 20L);
    }
}