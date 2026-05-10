package fr.inno.addonlg.listeners;

import fr.inno.addonlg.gui.GuiColorChoice;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;

public class GuiColorPlayersListener implements Listener {

    @EventHandler
    public void onClick(InventoryClickEvent event) {

        String title = event.getView().getTitle();

        if (title == null || !title.equals("§4Choix du joueur")) return;

        event.setCancelled(true);

        ItemStack item = event.getCurrentItem();
        if (item == null || !item.hasItemMeta()) return;

        String targetName = item.getItemMeta().getDisplayName().replace("§f", "");

        Player player = (Player) event.getWhoClicked();

        // ❌ SUPPRIMÉ :
        // player.sendMessage("§eJoueur sélectionné : " + targetName);

        GuiColorChoice.open(player, targetName);
    }
}