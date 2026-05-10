package fr.inno.addonlg.gui;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.Arrays;

public class GuiVillageois2 {

    public static void open(Player player) {

        Inventory inv = Bukkit.createInventory(null, 45, "§aVillageois 2");

        ItemStack glass = new ItemStack(Material.GRAY_STAINED_GLASS_PANE);
        ItemMeta g = glass.getItemMeta();
        g.setDisplayName(" ");
        glass.setItemMeta(g);

        for (int i = 0; i < 45; i++) {
            if (i < 9 || i >= 36) inv.setItem(i, glass);
        }

        inv.setItem(9, createRole("§aTrublion", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fTrublion",
                "",
                "§7Description :",
                "§fUn villageois farceur qui peut téléporter les joueurs.",
                "",
                "§7Pouvoir :",
                "§f1x/partie : téléporte un joueur aléatoirement. À sa mort, tous les joueurs sont téléportés aux quatre coins. Peut envoyer des messages dans le chat LG sans les voir.",
                "",
                "§7Commandes :",
                "§f/ww switch",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(10, createRole("§aSœurs", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fSœurs",
                "",
                "§7Description :",
                "§fDeux villageoises sœurs qui se connaissent.",
                "",
                "§7Pouvoir :",
                "§fChacune connaît l'identité de l'autre. Si l'une meurt, l'autre peut voir le pseudo ou le rôle de son tueur. Résistance I à moins de 20 blocs l'une de l'autre.",
                "",
                "§7Commandes :",
                "§fAucune.",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(11, createRole("§aAncien", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fAncien",
                "",
                "§7Description :",
                "§fUn villageois robuste qui résiste à la première attaque des loups.",
                "",
                "§7Pouvoir :",
                "§fS'il est tué par un LG, ressuscite (1ère fois). S'il meurt par un Villageois, celui-ci perd son pouvoir et la moitié de sa vie. Résistance I avant sa première mort.",
                "",
                "§7Commandes :",
                "§fAucune.",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(12, createRole("§aCorbeau", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fCorbeau",
                "",
                "§7Description :",
                "§fUn villageois qui peut désigner un joueur suspect pour lui ajouter des votes supplémentaires.",
                "",
                "§7Pouvoir :",
                "§fSon vote compte double. 1x/jour : maudit un joueur qui obtient Jump Boost I pendant un cycle. Si le désigné est un LG, reçoit 1♥ permanent.",
                "",
                "§7Commandes :",
                "§f/ww maudire",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(13, createRole("§aIdiot du Village", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fIdiot du Village",
                "",
                "§7Description :",
                "§fUn villageois naïf que le village sous-estime.",
                "",
                "§7Pouvoir :",
                "§fS'il est tué par un non-LG, ressuscite avec 8♥. Tous les joueurs sont informés qu'il est IDV.",
                "",
                "§7Commandes :",
                "§fAucune.",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(14, createRole("§aGarde", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fGarde",
                "",
                "§7Description :",
                "§fUn villageois solide chargé de protéger ses alliés.",
                "",
                "§7Pouvoir :",
                "§fChaque jour, protège un joueur (pas 2 fois le même). Si ce joueur meurt d'un LG, il ressuscite.",
                "",
                "§7Commandes :",
                "§f/ww proteger",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(15, createRole("§aChasseur", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fChasseur",
                "",
                "§7Description :",
                "§fUn villageois armé dévoué à la chasse des Loups-Garous.",
                "",
                "§7Pouvoir :",
                "§fSes dégâts contre les LG augmentent à chaque LG tué. À sa mort, peut tirer sur un joueur pour lui faire perdre 5♥.",
                "",
                "§7Commandes :",
                "§f/ww tirer",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(16, createRole("§aErmite", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fErmite",
                "",
                "§7Description :",
                "§fUn villageois solitaire plus puissant seul.",
                "",
                "§7Pouvoir :",
                "§f4+ joueurs : Weakness. 2 ou moins : Résistance la nuit, Force le jour. Seul : +10% Speed. Vision Nocturne de nuit.",
                "",
                "§7Commandes :",
                "§fAucune.",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(17, createRole("§aServiteur", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fServiteur",
                "",
                "§7Description :",
                "§fUn villageois dévoué à son maître.",
                "",
                "§7Pouvoir :",
                "§fForce 0.5 à moins de 25 blocs de son Maître. Si son Maître le tue, le Maître devient définitif et lui donne Weakness I à moins de 25 blocs.",
                "",
                "§7Commandes :",
                "§fAucune.",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(18, createRole("§aServante Dévouée", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fServante Dévouée",
                "",
                "§7Description :",
                "§fUne villageoise qui peut prendre le rôle d'un joueur important lorsqu'il meurt.",
                "",
                "§7Pouvoir :",
                "§f1x/partie : vole les pouvoirs d'un joueur du Village en cliquant dans le chat à sa mort.",
                "",
                "§7Commandes :",
                "§fAucune.",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(19, createRole("§aLapin", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fLapin",
                "",
                "§7Description :",
                "§fUn villageois rapide qui peut échapper aux attaques des loups.",
                "",
                "§7Pouvoir :",
                "§fÀ moins de 6♥, les Villageois dans 20 blocs subissent 10% de dégâts en moins. Weakness la nuit, Speed selon sa vie.",
                "",
                "§7Commandes :",
                "§fAucune.",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(20, createRole("§aBienfaiteur", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fBienfaiteur",
                "",
                "§7Description :",
                "§fUn villageois généreux qui peut donner de la vie à ses alliés.",
                "",
                "§7Pouvoir :",
                "§f3x/partie : donne 1♥ permanent à un joueur (pas lui-même). Après épuisement, obtient Régénération lent (1♥/3min).",
                "",
                "§7Commandes :",
                "§f/ww vie",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(21, createRole("§aIllusionniste", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fIllusionniste",
                "",
                "§7Description :",
                "§fUn villageois maître des illusions capable de faire passer un joueur dans la liste des loups.",
                "",
                "§7Pouvoir :",
                "§fQuand activé, à la première mort suivante, le pseudo d'un joueur aléatoire NON-LG est ajouté à la liste des Loups.",
                "",
                "§7Commandes :",
                "§fAucune.",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(22, createRole("§aMire", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fMire",
                "",
                "§7Description :",
                "§fUn médecin villageois qui possède des informations sur la vie.",
                "",
                "§7Pouvoir :",
                "§fEn mangeant une pomme d'or, connaît le joueur le plus bas en vie. Reçoit une alerte si un joueur à -60 blocs passe sous 3♥. Obtient 2♥ d'Absorption sous 3♥.",
                "",
                "§7Commandes :",
                "§fAucune.",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(23, createRole("§aBraconnier", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fBraconnier",
                "",
                "§7Description :",
                "§fUn villageois qui prend la peau des loups.",
                "",
                "§7Pouvoir :",
                "§fEn restant 10s près d'un cadavre de Loup, obtient sa fourrure (+Résistance). Paraît LG pour les rôles à infos dès la 1ère fourrure.",
                "",
                "§7Commandes :",
                "§fAucune.",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(24, createRole("§aRebouteux", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fRebouteux",
                "",
                "§7Description :",
                "§fUn guérisseur aux méthodes naturelles qui soigne ses alliés.",
                "",
                "§7Pouvoir :",
                "§fApplique une guérison à 3 joueurs : quand ils tombent sous 4♥, reçoivent 7s de Régénération II. Dispose de 3♥ de Régénération sur les pommes d'or.",
                "",
                "§7Commandes :",
                "§fAucune.",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(25, createRole("§aInquisiteur", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fInquisiteur",
                "",
                "§7Description :",
                "§fUn villageois qui peut affaiblir les loups-garous.",
                "",
                "§7Pouvoir :",
                "§fChaque jour, sélectionne un joueur. Si c'est un LG, désactive ses capacités. Sinon, perd son pouvoir pour le reste de la partie.",
                "",
                "§7Commandes :",
                "§f/ww inquisiteur",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(40, createReturn());
        inv.setItem(38, createPrevPage()); // GuiVillageois2

        player.openInventory(inv);
    }

    private static ItemStack createRole(String name, java.util.List<String> lore) {
        ItemStack item = new ItemStack(Material.BOOK);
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

    private static ItemStack createPrevPage() {
        ItemStack item = new ItemStack(Material.PAPER);
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName("§e➜ Page 1");
        meta.setLore(Arrays.asList("§7Retour page précédente"));
        item.setItemMeta(meta);
        return item;
    }
}