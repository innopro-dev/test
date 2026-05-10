package fr.inno.addonlg.listeners;

import fr.inno.addonlg.gui.GuiVillageois2;
import fr.inno.addonlg.gui.GuiRoles;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.inventory.ItemStack;

public class GuiVillageoisListener implements Listener {

    @EventHandler
    public void onClick(InventoryClickEvent event) {

        String title = event.getView().getTitle();

        if (!"§aVillageois".equals(title) && !"§aVillageois 2".equals(title)) return;

        event.setCancelled(true);

        ItemStack item = event.getCurrentItem();
        if (item == null || !item.hasItemMeta()) return;

        Player player = (Player) event.getWhoClicked();
        String name = item.getItemMeta().getDisplayName();

        // Page 1 → Page 2
        if ("§aVillageois".equals(title) && "§ePage 2 ➜".equals(name)) {
            GuiVillageois2.open(player);
            return;
        }

        // Page 2 → Page 1
        if ("§aVillageois 2".equals(title) && "§e➜ Page 1".equals(name)) {
            fr.inno.addonlg.gui.GuiVillageois.open(player);
            return;
        }

        // Retour menu principal
        if ("§cRetour".equals(name)) {
            GuiRoles.open(player);
        }
    }

    @EventHandler
    public void onDrag(InventoryDragEvent event) {

        String title = event.getView().getTitle();
        if (!"§aVillageois".equals(title) && !"§aVillageois 2".equals(title)) return;

        event.setCancelled(true);
    }
}