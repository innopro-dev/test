package fr.inno.addonlg.listeners;

import fr.inno.addonlg.Main;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerChangedWorldEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class PlayerJoinListener implements Listener {

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        giveCompass(event.getPlayer());
    }

    @EventHandler
    public void onWorldChange(PlayerChangedWorldEvent event) {
        // ✅ Si le joueur arrive dans "world", on lui donne la boussole
        if (event.getPlayer().getWorld().getName().equals("world")) {
            giveCompass(event.getPlayer());
        }
    }

    private void giveCompass(Player player) {

        ItemStack compass = new ItemStack(Material.COMPASS);
        ItemMeta meta = compass.getItemMeta();
        meta.setDisplayName("§cMenu");
        meta.addEnchant(Enchantment.UNBREAKING, 1, true);
        meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        compass.setItemMeta(meta);

        Bukkit.getScheduler().runTaskLater(
                Main.getInstance(),
                () -> {
                    // ✅ Si le joueur est dans le monde LG, on ne donne pas la boussole
                    if (player.getWorld().getName().equals("werewolf_map")) return;
                    player.getInventory().setItem(4, compass);
                },
                10L
        );
    }
}