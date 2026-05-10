package fr.inno.addonlg.listeners;

import fr.inno.addonlg.gui.GuiPrincipal;
import fr.inno.addonlg.gui.GuiVillageois;
import fr.inno.addonlg.gui.GuiLoupGarou;
import fr.inno.addonlg.gui.GuiNeutres;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;

public class GuiRolesListener implements Listener {

    @EventHandler
    public void onInventoryClick(InventoryClickEvent event) {

        String title = event.getView().getTitle();

        if (!title.equals("§6Rôles")) return;

        event.setCancelled(true);

        ItemStack item = event.getCurrentItem();
        if (item == null || !item.hasItemMeta()) return;

        if (!item.getItemMeta().hasDisplayName()) return;

        Player player = (Player) event.getWhoClicked();
        String name = item.getItemMeta().getDisplayName();

        // 🧪 DEBUG
        System.out.println("CLICK ROLE ITEM = " + name);

        // 🔴 RETOUR
        if (name.equals("§cRetour")) {
            GuiPrincipal.open(player);
            return;
        }

        // 👨 VILLAGEOIS
        if (name.equals("§aVillageois")) {
            GuiVillageois.open(player);
            return;
        }

        // 🐺 LOUP-GAROU
        if (name.equals("§cLoup-garou")) {
            GuiLoupGarou.open(player);
            return;
        }

        // ❓ NEUTRES
        if (name.equals("§7Neutres")) {
            GuiNeutres.open(player);
        }
    }
}