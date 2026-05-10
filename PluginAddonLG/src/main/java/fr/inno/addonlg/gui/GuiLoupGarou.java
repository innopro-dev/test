package fr.inno.addonlg.gui;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.Arrays;

public class GuiLoupGarou {

    public static void open(Player player) {

        Inventory inv = Bukkit.createInventory(null, 45, "§cLoup");

        ItemStack glass = new ItemStack(Material.GRAY_STAINED_GLASS_PANE);
        ItemMeta g = glass.getItemMeta();
        g.setDisplayName(" ");
        glass.setItemMeta(g);

        for (int i = 0; i < 45; i++) {
            if (i < 9 || i >= 36) inv.setItem(i, glass);
        }

        inv.setItem(9, createRole("§cGrand Méchant Loup", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fGrand Méchant Loup",
                "",
                "§7Description :",
                "§fLe plus redoutable des loups, capable de tuer le jour quand aucun loup n'est mort.",
                "",
                "§7Pouvoir :",
                "§fTant qu'aucun LG n'est mort, il possède Force aussi le jour. Force de nuit et Vision Nocturne permanent.",
                "",
                "§7Commandes :",
                "§fAucune.",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(10, createRole("§cInfect Père des Loups", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fInfect Père des Loups",
                "",
                "§7Description :",
                "§fUn loup capable de corrompre un villageois mort pour le faire rejoindre les loups.",
                "",
                "§7Pouvoir :",
                "§f1x/partie : ressuscite un joueur mort d'un LG et le fait passer dans le camp des Loups. Force de nuit et Vision Nocturne permanent.",
                "",
                "§7Commandes :",
                "§fMessage d'infection dans le chat.",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(11, createRole("§cLoup Garou", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fLoup Garou",
                "",
                "§7Description :",
                "§fLe Loup-Garou est le rôle de base du camp des loups. Il connaît ses alliés loups et chasse la nuit.",
                "",
                "§7Pouvoir :",
                "§fPeut envoyer des messages dans le chat des LG la nuit. Force de nuit et Vision Nocturne permanent.",
                "",
                "§7Commandes :",
                "§fAucune.",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(12, createRole("§cLoup Garou Alpha", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fLoup Garou Alpha",
                "",
                "§7Description :",
                "§fLe chef de la meute, connu par les autres loups.",
                "",
                "§7Pouvoir :",
                "§fLes messages qu'il envoie dans le chat des Loups-Garous ne seront pas anonymes. Force de nuit et Vision Nocturne permanent.",
                "",
                "§7Commandes :",
                "§fAucune.",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(13, createRole("§cLoup Garou Craintif", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fLoup Garou Craintif",
                "",
                "§7Description :",
                "§fUn loup peureux dont les pouvoirs évoluent selon le nombre de loups autour de lui.",
                "",
                "§7Pouvoir :",
                "§fSeul : +10% Speed. 2 LG ou moins : Résistance le jour, Force la nuit. 4 LG ou plus : Weakness. Ne peut pas voter.",
                "",
                "§7Commandes :",
                "§fAucune.",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(14, createRole("§cLoup Garou Feutré", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fLoup Garou Feutré",
                "",
                "§7Description :",
                "§fUn loup discret qui manipule les rôles à info.",
                "",
                "§7Pouvoir :",
                "§fIl reçoit un rôle d'affichage aléatoire au milieu de chaque épisode. Force de nuit et Vision Nocturne permanent.",
                "",
                "§7Commandes :",
                "§fAucune.",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(15, createRole("§cLoup Garou Grimeur", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fLoup Garou Grimeur",
                "",
                "§7Description :",
                "§fUn loup capable de camoufler le rôle de sa première victime pour tromper le village.",
                "",
                "§7Pouvoir :",
                "§fSon 1er meurtre est affiché comme loup aux yeux du village. Force de nuit et Vision Nocturne permanent.",
                "",
                "§7Commandes :",
                "§fAucune.",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(16, createRole("§cLoup Garou Hurleur", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fLoup Garou Hurleur",
                "",
                "§7Description :",
                "§fUn loup capable de hurler pour se renforcer.",
                "",
                "§7Pouvoir :",
                "§fA chaque début de nuit, si 5+ joueurs dans 80 blocs, il hurle et gagne des ♥ selon le nombre de non-Loups l'ayant entendu. Force 1 de nuit et Vision Nocturne permanent.",
                "",
                "§7Commandes :",
                "§fAucune.",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(17, createRole("§cLoup Garou Mystique", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fLoup Garou Mystique",
                "",
                "§7Description :",
                "§fUn loup doté de pouvoirs mystiques lui permettant d'espionner ses ennemis.",
                "",
                "§7Pouvoir :",
                "§fPossède une information sur le rôle d'un joueur à la mort d'un loup. Force de nuit et Vision Nocturne permanent.",
                "",
                "§7Commandes :",
                "§fAucune.",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(18, createRole("§cLoup Garou Perfide", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fLoup Garou Perfide",
                "",
                "§7Description :",
                "§fUn loup traître et manipulateur capable de feindre sa mort.",
                "",
                "§7Pouvoir :",
                "§fIl peut obtenir Invisibilité en retirant son armure la nuit. Force de nuit et Vision Nocturne permanent.",
                "",
                "§7Commandes :",
                "§fAucune.",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(19, createRole("§cLoup Garou Vengeur", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fLoup Garou Vengeur",
                "",
                "§7Description :",
                "§fUn loup qui devient plus puissant à chaque mort d'un allié.",
                "",
                "§7Pouvoir :",
                "§fCommence avec 7 coeurs et gagne 1 coeur permanent à chaque mort d'un loup croisé. Force de nuit et Vision Nocturne permanent.",
                "",
                "§7Commandes :",
                "§fAucune.",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(20, createRole("§cLoup Muselant", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fLoup Muselant",
                "",
                "§7Description :",
                "§fUn loup capable de deviner le rôle d'un villageois pour lui retirer ses pouvoirs.",
                "",
                "§7Pouvoir :",
                "§fChaque nuit, tente de deviner le rôle d'un villageois. Si réussi, ce joueur perd ses pouvoirs. Si échoué, c'est lui qui les perd.",
                "",
                "§7Commandes :",
                "§f/ww deviner.",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(21, createRole("§cLoup Sanguinaire", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fLoup Sanguinaire",
                "",
                "§7Description :",
                "§fUn loup assoiffé de sang qui traque ses ennemis.",
                "",
                "§7Pouvoir :",
                "§fPeut traquer un joueur (/ww traquer) et gagner du speed en la suivant. Reçoit les noms des joueurs affaiblis tous les 2 cycles à partir du cycle 6.",
                "",
                "§7Commandes :",
                "§f/ww traquer.",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(22, createRole("§cLoup Ténébreux", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fLoup Ténébreux",
                "",
                "§7Description :",
                "§fUn loup des ténèbres aux capacités sombres.",
                "",
                "§7Pouvoir :",
                "§f1x/partie : octroie Blindness pendant 15 secondes à tous les non-Loups dans 100 blocs. Force 1 de nuit et Vision Nocturne permanent.",
                "",
                "§7Commandes :",
                "§f/ww tenebres.",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(23, createRole("§cVilain Petit Loup", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fVilain Petit Loup",
                "",
                "§7Description :",
                "§fUn jeune loup discret qui court vite.",
                "",
                "§7Pouvoir :",
                "§fEnvoie un message anonyme par nuit dans le chat des LG. Force, Speed de nuit et Vision Nocturne permanent.",
                "",
                "§7Commandes :",
                "§fAucune.",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(40, createReturn());
        inv.setItem(42, createPage());

        player.openInventory(inv);
    }

    private static ItemStack createRole(String name, java.util.List<String> lore) {

        ItemStack item = new ItemStack(Material.BONE);
        ItemMeta meta = item.getItemMeta();

        meta.setDisplayName(name);
        meta.setLore(lore);

        item.setItemMeta(meta);
        return item;
    }

    private static ItemStack createReturn() {

        ItemStack item = new ItemStack(Material.RED_DYE);
        ItemMeta meta = item.getItemMeta();

        meta.setDisplayName("§cRetour");
        meta.setLore(Arrays.asList("§7Retour au menu principal"));

        item.setItemMeta(meta);
        return item;
    }

    private static ItemStack createPage() {

        ItemStack item = new ItemStack(Material.PAPER);
        ItemMeta meta = item.getItemMeta();

        meta.setDisplayName("§ePage 2 ➜");
        meta.setLore(Arrays.asList("§7Clique pour page 2", "§8(à venir)"));

        item.setItemMeta(meta);
        return item;
    }
}