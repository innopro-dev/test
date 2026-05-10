package fr.inno.addonlg.listeners;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryDragEvent;

public class GuiLoupGarouListener implements Listener {

    @EventHandler
    public void onClick(InventoryClickEvent event) {

        String title = event.getView().getTitle();

        if (title == null || !title.contains("Loup")) return;

        // 🔒 bloque tous les clics dans ce menu
        event.setCancelled(true);
    }

    @EventHandler
    public void onDrag(InventoryDragEvent event) {

        String title = event.getView().getTitle();

        if (title == null || !title.contains("Loup")) return;

        // 🔒 bloque les drag
        event.setCancelled(true);
    }
}