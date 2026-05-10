package fr.inno.addonlg.listeners;

import fr.inno.addonlg.gui.GuiLoupGarou;
import fr.inno.addonlg.gui.GuiVillageois;
import fr.inno.addonlg.gui.GuiNeutres;
import fr.inno.addonlg.gui.GuiRoles;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;

public class GuiNavigationListener implements Listener {

    @EventHandler
    public void onClick(InventoryClickEvent event) {

        String title = event.getView().getTitle();

        if (title == null) return;

        // 🧠 ON INCLUT TOUS LES MENUS
        if (!title.contains("Loup") &&
                !title.contains("Villageois") &&
                !title.contains("Neutres")) return;

        event.setCancelled(true);

        ItemStack item = event.getCurrentItem();
        if (item == null || !item.hasItemMeta()) return;

        String name = item.getItemMeta().getDisplayName();
        if (name == null) return;

        Player player = (Player) event.getWhoClicked();

        // 🔴 RETOUR
        if (name.contains("Retour")) {
            GuiRoles.open(player);
            return;
        }

        // 🐺 LOUP
        if (title.contains("Loup")) {
            if (name.contains("Page 2")) {
                player.sendMessage("§ePage 2 Loup");
                return;
            }
        }

        // 👨 Villageois
        if (title.contains("Villageois")) {
            if (name.contains("Page 2")) {
                player.sendMessage("§ePage 2 Villageois");
                return;
            }
        }

        // ❓ Neutres
        if (title.contains("Neutres")) {
            if (name.contains("Page 2")) {
                player.sendMessage("§ePage 2 Neutres");
                return;
            }
        }
    }
}