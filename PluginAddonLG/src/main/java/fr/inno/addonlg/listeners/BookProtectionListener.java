package fr.inno.addonlg.listeners;

import org.bukkit.Material;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.inventory.ItemStack;

public class BookProtectionListener implements Listener {

    @EventHandler
    public void onDrop(PlayerDropItemEvent event) {

        ItemStack item = event.getItemDrop().getItemStack();

        if (item == null) return;

        // 📖 bloque le livre des règles (corrigé)
        if (item.getType() == Material.WRITTEN_BOOK) {

            event.setCancelled(true);
            event.getPlayer().sendMessage("§cTu ne peux pas jeter le livre des règles !");
        }
    }
}