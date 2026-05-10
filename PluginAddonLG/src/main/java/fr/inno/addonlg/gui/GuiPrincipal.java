package fr.inno.addonlg.gui;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import fr.inno.addonlg.utils.HeadUtil;

public class GuiPrincipal {

    public static void open(Player player) {

        // 5 lignes = 45 slots
        Inventory inv = Bukkit.createInventory(null, 45, "§cMenu");

        // =========================
        // 🟪 BORDURES (vitres grises)
        // =========================
        ItemStack glass = new ItemStack(Material.GRAY_STAINED_GLASS_PANE);
        ItemMeta glassMeta = glass.getItemMeta();
        glassMeta.setDisplayName(" ");
        glass.setItemMeta(glassMeta);

        for (int i = 0; i < 45; i++) {

            // ligne haut / bas
            if (i < 9 || i >= 36 ||
                    i % 9 == 0 || i % 9 == 8) {
                inv.setItem(i, glass);
            }
        }

        // =========================
        // 📖 LIVRE (règles)
        // =========================
        ItemStack rules = new ItemStack(Material.WRITABLE_BOOK);
        ItemMeta rulesMeta = rules.getItemMeta();
        rulesMeta.setDisplayName("§eRègles");
        rules.setItemMeta(rulesMeta);

        // =========================
        // 👤 TÊTE (rôles)
        // =========================
        ItemStack roles = HeadUtil.getNotchHead("§6Rôles");
        ItemMeta rolesMeta = roles.getItemMeta();
        rolesMeta.setDisplayName("§6Rôles");
        roles.setItemMeta(rolesMeta);

        // =========================
        // 💎 STATS
        // =========================
        ItemStack soon = new ItemStack(Material.BARRIER);
        ItemMeta soonMeta = soon.getItemMeta();
        soonMeta.setDisplayName("§7Prochainement...");
        soon.setItemMeta(soonMeta);

        // =========================
        // 📌 PLACEMENT CENTRE
        // =========================
        inv.setItem(20, rules);
        inv.setItem(22, roles);
        inv.setItem(24, soon);

        // Ouvrir GUI
        player.openInventory(inv);
    }
}