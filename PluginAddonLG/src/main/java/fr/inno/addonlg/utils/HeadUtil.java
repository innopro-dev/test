package fr.inno.addonlg.utils;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.SkullMeta;

public class HeadUtil {

    // 👤 tête d'un joueur (premium ou offline cache Mojang)
    public static ItemStack getPlayerHead(String name) {

        ItemStack head = new ItemStack(Material.PLAYER_HEAD);
        SkullMeta meta = (SkullMeta) head.getItemMeta();

        OfflinePlayer offlinePlayer = Bukkit.getOfflinePlayer(name);

        meta.setOwningPlayer(offlinePlayer);
        meta.setDisplayName("§6" + name);

        head.setItemMeta(meta);

        return head;
    }

    // 👑 tête spéciale Notch (premium)
    public static ItemStack getNotchHead(String displayName) {

        ItemStack head = new ItemStack(Material.PLAYER_HEAD);
        SkullMeta meta = (SkullMeta) head.getItemMeta();

        OfflinePlayer notch = Bukkit.getOfflinePlayer("Titouange");

        meta.setOwningPlayer(notch);
        meta.setDisplayName(displayName);

        head.setItemMeta(meta);

        return head;
    }
}