package fr.inno.addonlg.listeners;

import fr.inno.addonlg.gui.GuiPrincipal;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;

public class CompassClickListener implements Listener {

    @EventHandler
    public void onClick(PlayerInteractEvent event) {

        Player player = event.getPlayer();
        ItemStack item = event.getItem();

        if (item == null) return;

        // Vérifie la boussole du menu
        if (item.getType() == Material.COMPASS
                && item.hasItemMeta()
                && item.getItemMeta().getDisplayName().equals("§cMenu")) {

            event.setCancelled(true); // évite bug clic droit vanilla

            GuiPrincipal.open(player); // 🔥 OUVERTURE DU GUI
        }
    }
}