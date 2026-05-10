package fr.inno.addonlg.gui;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.Arrays;

public class GuiRoles {

    public static void open(Player player) {

        Inventory inv = Bukkit.createInventory(null, 45, "§6Rôles");

        // =========================
        // 🟪 BORDURES
        // =========================
        ItemStack glass = new ItemStack(Material.GRAY_STAINED_GLASS_PANE);
        ItemMeta g = glass.getItemMeta();
        g.setDisplayName(" ");
        glass.setItemMeta(g);

        for (int i = 0; i < 45; i++) {
            if (i < 9 || i >= 36 || i % 9 == 0 || i % 9 == 8) {
                inv.setItem(i, glass);
            }
        }

        // =========================
        // 👨 VILLAGEOIS
        // =========================
        inv.setItem(20, createRole(
                "§aVillageois",
                Arrays.asList(
                        "§7━━━━━━━━━━━━━━━━",
                        "§7Camp : §fVillageois",
                        "",
                        "§7Description :",
                        "§fLes habitants du village.",
                        "",
                        "§7Objectif :",
                        "§fÉliminer les loups-garous.",
                        "§7━━━━━━━━━━━━━━━━"
                )
        ));

        // =========================
        // 🐺 LOUP-GAROU
        // =========================
        inv.setItem(22, createRole(
                "§cLoup-garou",
                Arrays.asList(
                        "§7━━━━━━━━━━━━━━━━",
                        "§7Camp : §fLoups-garous",
                        "",
                        "§7Description :",
                        "§fTue les villageois la nuit.",
                        "",
                        "§7Objectif :",
                        "§fÉliminer tous les villageois.",
                        "§7━━━━━━━━━━━━━━━━"
                )
        ));

        // =========================
        // ❓ NEUTRES
        // =========================
        inv.setItem(24, createRole(
                "§7Neutres",
                Arrays.asList(
                        "§7━━━━━━━━━━━━━━━━",
                        "§7Camp : §fNeutre",
                        "",
                        "§7Description :",
                        "§fRôles indépendants.",
                        "",
                        "§7Objectif :",
                        "§fVarie selon le rôle.",
                        "§7━━━━━━━━━━━━━━━━"
                )
        ));

        // =========================
        // 🔴 RETOUR
        // =========================
        inv.setItem(40, createReturn());

        player.openInventory(inv);
    }

    // =========================
    // 🎯 ROLE ITEM
    // =========================
    private static ItemStack createRole(String name, java.util.List<String> lore) {

        ItemStack item = new ItemStack(Material.PLAYER_HEAD);
        ItemMeta meta = item.getItemMeta();

        meta.setDisplayName(name);
        meta.setLore(lore);

        item.setItemMeta(meta);
        return item;
    }

    // =========================
    // 🔴 RETOUR
    // =========================
    private static ItemStack createReturn() {

        ItemStack item = new ItemStack(Material.RED_DYE);
        ItemMeta meta = item.getItemMeta();

        meta.setDisplayName("§cRetour");
        meta.setLore(Arrays.asList("§7Retour au menu principal"));

        item.setItemMeta(meta);
        return item;
    }
}