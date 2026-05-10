package fr.inno.addonlg.listeners;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryDragEvent;

public class GuiNeutresListener implements Listener {

    @EventHandler
    public void onClick(InventoryClickEvent event) {

        if (!"§7Neutres".equals(event.getView().getTitle())) return;

        event.setCancelled(true);
    }

    @EventHandler
    public void onDrag(InventoryDragEvent event) {

        if (!"§7Neutres".equals(event.getView().getTitle())) return;

        event.setCancelled(true);
    }
}