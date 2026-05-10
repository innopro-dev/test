package fr.inno.addonlg.gui;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class GuiColorChoice {

    public static void open(Player player, String targetName) {

        Inventory inv = Bukkit.createInventory(null, 27, "§4Choix couleur : " + targetName);

        inv.setItem(0, create(Material.BLACK_DYE, "§0Noir"));
        inv.setItem(1, create(Material.RED_DYE, "§cRouge"));
        inv.setItem(2, create(Material.GREEN_DYE, "§aVert"));
        inv.setItem(3, create(Material.BROWN_DYE, "§6Marron"));
        inv.setItem(4, create(Material.BLUE_DYE, "§9Bleu"));
        inv.setItem(5, create(Material.PURPLE_DYE, "§5Violet"));
        inv.setItem(6, create(Material.CYAN_DYE, "§3Cyan"));
        inv.setItem(7, create(Material.LIGHT_GRAY_DYE, "§7Gris clair"));
        inv.setItem(8, create(Material.GRAY_DYE, "§8Gris"));

        inv.setItem(9, create(Material.PINK_DYE, "§dRose"));
        inv.setItem(10, create(Material.LIME_DYE, "§aVert clair"));
        inv.setItem(11, create(Material.YELLOW_DYE, "§eJaune"));
        inv.setItem(12, create(Material.LIGHT_BLUE_DYE, "§bBleu clair"));
        inv.setItem(13, create(Material.MAGENTA_DYE, "§dMagenta"));
        inv.setItem(14, create(Material.ORANGE_DYE, "§6Orange"));
        inv.setItem(15, create(Material.WHITE_DYE, "§fBlanc"));

        player.openInventory(inv);
    }

    private static ItemStack create(Material mat, String name) {
        ItemStack item = new ItemStack(mat);
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(name);
        item.setItemMeta(meta);
        return item;
    }
}