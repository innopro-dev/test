package fr.inno.addonlg.gui;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.SkullMeta;

public class GuiColorPlayers {

    public static void open(Player player) {

        Inventory inv = Bukkit.createInventory(null, 54, "§4Choix du joueur");

        int slot = 0;

        for (Player target : Bukkit.getOnlinePlayers()) {

            if (slot >= 54) break; // évite overflow

            ItemStack head = new ItemStack(Material.PLAYER_HEAD);
            SkullMeta meta = (SkullMeta) head.getItemMeta();

            if (meta != null) {
                meta.setOwningPlayer(target);
                meta.setDisplayName("§f" + target.getName());
                head.setItemMeta(meta);
            }

            inv.setItem(slot, head);
            slot++;
        }

        player.openInventory(inv);
    }
}