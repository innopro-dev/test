package fr.inno.addonlg.listeners;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;

public class GuiProtectionListener implements Listener {

    @EventHandler
    public void onInventoryClick(InventoryClickEvent event) {

        if (event.getView() == null) return;

        String title = String.valueOf(event.getView().getTitle());

        if (!"§cMenu".equals(title)) return;

        // ❌ bloque toute interaction dans le GUI
        event.setCancelled(true);
    }
}