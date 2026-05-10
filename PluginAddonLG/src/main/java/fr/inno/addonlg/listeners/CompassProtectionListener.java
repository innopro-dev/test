package fr.inno.addonlg.listeners;

import org.bukkit.Material;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.inventory.ItemStack;

public class CompassProtectionListener implements Listener {

    // ❌ Empêche le déplacement dans l'inventaire
    @EventHandler
    public void onInventoryClick(InventoryClickEvent event) {

        ItemStack item = event.getCurrentItem();

        if (item == null) return;

        if (item.getType() == Material.COMPASS && item.hasItemMeta()
                && item.getItemMeta().getDisplayName().equals("§cMenu")) {

            event.setCancelled(true);
        }
    }

    // ❌ Empêche de drop la boussole
    @EventHandler
    public void onDrop(PlayerDropItemEvent event) {

        ItemStack item = event.getItemDrop().getItemStack();

        if (item.getType() == Material.COMPASS
                && item.hasItemMeta()
                && item.getItemMeta().getDisplayName().equals("§cMenu")) {

            event.setCancelled(true);
        }
    }
}