package fr.inno.addonlg.gui;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.Arrays;

public class GuiNeutres {

    public static void open(Player player) {

        Inventory inv = Bukkit.createInventory(null, 45, "§7Neutres");

        ItemStack glass = new ItemStack(Material.GRAY_STAINED_GLASS_PANE);
        ItemMeta g = glass.getItemMeta();
        g.setDisplayName(" ");
        glass.setItemMeta(g);

        for (int i = 0; i < 45; i++) {
            if (i < 9 || i >= 36) inv.setItem(i, glass);
        }

        inv.setItem(9, createRole("§7Ange", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fAnge",
                "",
                "§7Description :",
                "§fUn joueur maudit qui doit se faire voter par le village pour gagner.",
                "",
                "§7Pouvoir :",
                "§fChoisit entre Ange Déchu (12♥, cible à tuer) et Ange Gardien (15♥, protège une cible). Résistance la nuit pour le Déchu.",
                "",
                "§7Commande :",
                "§fAucune.",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(10, createRole("§7Ange Déchu", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fAnge Déchu",
                "",
                "§7Description :",
                "§fVous devez tuer votre cible. Commence avec 12♥ et passe à 15♥ en tuant la cible ou en faisant une assist.",
                "",
                "§7Pouvoir :",
                "§fRésistance la nuit.",
                "",
                "§7Commande :",
                "§fAucune.",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(11, createRole("§7Ange Gardien", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fAnge Gardien",
                "",
                "§7Description :",
                "§fVous devez protéger votre cible et gagner avec elle. Connaît son pseudo et son rôle. Si elle meurt, repasse à 12♥ et doit gagner seul.",
                "",
                "§7Pouvoir :",
                "§f15♥ tant que la cible est en vie. Flèche pointant vers la cible.",
                "",
                "§7Commande :",
                "§f3x/partie : donne Régénération I pendant 1 minute à la cible.",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(12, createRole("§7Assassin", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fAssassin",
                "",
                "§7Description :",
                "§fUn tueur à gages qui doit être le dernier survivant. Limite de stuff plus élevée.",
                "",
                "§7Pouvoir :",
                "§fForce le jour.",
                "",
                "§7Commande :",
                "§fAucune.",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(13, createRole("§7Barbare", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fBarbare",
                "",
                "§7Description :",
                "§fUn guerrier brutal qui combat tout le monde. Peut masquer le rôle d'un mort à moins de 20 blocs.",
                "",
                "§7Pouvoir :",
                "§fLes dégâts infligés sont doublés lorsqu'il frappe un joueur pour la première fois.",
                "",
                "§7Commande :",
                "§fAucune.",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(14, createRole("§7Charmeuse", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fCharmeuse",
                "",
                "§7Description :",
                "§fUne séductrice qui charme les joueurs pour gagner avec eux. Si le charmé meurt avant la fin du compte à rebours, perd 3♥ permanents.",
                "",
                "§7Pouvoir :",
                "§fSpeed +10% et 10♥ d'absorption quand le couple meurt.",
                "",
                "§7Commande :",
                "§f/ww charmer.",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(15, createRole("§7Escroc", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fEscroc",
                "",
                "§7Description :",
                "§fVole progressivement le rôle des joueurs autour de lui (20 blocs) au rythme de 1% toutes les 9 secondes. Rejoint le camp du premier joueur escroqué à 100%.",
                "",
                "§7Pouvoir :",
                "§fAucun.",
                "",
                "§7Commande :",
                "§fAucune.",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(16, createRole("§7Feu Follet", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fFeu Follet",
                "",
                "§7Description :",
                "§fUn esprit malicieux qui provoque le chaos. Au début de la nuit, reçoit le rôle d'un joueur à moins de 50 blocs.",
                "",
                "§7Pouvoir :",
                "§fInvisibilité sans armure, téléportation avec plume (1x/10min), peut voir les particules du Perfide et de la Petite Fille.",
                "",
                "§7Commande :",
                "§f/ww folie (Speed I + met en feu les joueurs frappés pendant 45s).",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(17, createRole("§7Imitateur", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fImitateur",
                "",
                "§7Description :",
                "§fVole le rôle du premier joueur qu'il tue. Obtient les pouvoirs, commandes et effets de ce joueur mais doit gagner seul.",
                "",
                "§7Pouvoir :",
                "§fForce jusqu'à son premier meurtre.",
                "",
                "§7Commande :",
                "§fAucune.",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(18, createRole("§7Joueur de Flûte", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fJoueur de Flûte",
                "",
                "§7Description :",
                "§fAprès avoir crafté sa première flûte, charme les joueurs à 20 blocs (1%/6sec). Peut donner des flûtes à des joueurs qui charmeront à leur insu.",
                "",
                "§7Pouvoir :",
                "§fRésistance I à côté d'un charmé. Force I si tous les joueurs sont charmés.",
                "",
                "§7Commande :",
                "§fAucune.",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(19, createRole("§7Loup Garou Amnésique", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fLoup Garou Amnésique",
                "",
                "§7Description :",
                "§fUn loup qui ne connaît pas encore ses camarades loups. N'appartient pas au camp des Loups tant qu'il n'a pas tué un Villageois.",
                "",
                "§7Pouvoir :",
                "§fForce et Vision Nocturne de nuit.",
                "",
                "§7Commande :",
                "§fAucune.",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(20, createRole("§7Loup Garou Blanc", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fLoup Garou Blanc",
                "",
                "§7Description :",
                "§fUn loup solitaire infiltré dans la meute des Loups-Garous, cherchant à les éliminer tous.",
                "",
                "§7Pouvoir :",
                "§f15♥ permanent, Force et Vision Nocturne de nuit.",
                "",
                "§7Commande :",
                "§fAucune.",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(21, createRole("§7Mastermind", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fMastermind",
                "",
                "§7Description :",
                "§fVous devez deviner le rôle des joueurs. Si vous devinez correctement, vous gagnez un coeur permanent, autrement vous en perdez un.",
                "",
                "§7Pouvoir :",
                "§fGagne ou perd des coeurs.",
                "",
                "§7Commande :",
                "§fAucune.",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(22, createRole("§7Nécromancien", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fNécromancien",
                "",
                "§7Description :",
                "§fMarque les joueurs proches (20 blocs) pendant 5 minutes. Quand un marqué meurt, il ressuscite en mort-vivant et le Nécromancien lui vole des ♥ (7 max) selon la distance.",
                "",
                "§7Pouvoir :",
                "§fVole des coeurs via un compteur de 600 points (1♥ volé à 600 points).",
                "",
                "§7Commande :",
                "§fAucune.",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(23, createRole("§7Rival", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fRival",
                "",
                "§7Description :",
                "§fConnaît le rôle des 2 membres du couple. Obtient une liste de 5 joueurs contenant les 2 amoureux à 10min. S'il tue un membre du couple, le remplace et doit gagner en couple.",
                "",
                "§7Pouvoir :",
                "§fSi le couple meurt, perd 5♥ récupérés à raison de 1♥/minute.",
                "",
                "§7Commande :",
                "§fAucune.",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(24, createRole("§7Romulus et Remus", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fRomulus et Remus",
                "",
                "§7Description :",
                "§fDeux frères qui se connaissent et connaissent le rôle de leur mère adoptive (un loup). Peuvent gagner en trio. Si la mère meurt, Romulus devient villageois et Remus devient loup.",
                "",
                "§7Pouvoir :",
                "§fRésistance quand éloignés de plus de 60 blocs. Force permanent s'ils tuent leur frère.",
                "",
                "§7Commande :",
                "§fAucune.",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(25, createRole("§7Succube", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fSuccube",
                "",
                "§7Description :",
                "§fUn démon séducteur qui s'empare des pouvoirs des joueurs qu'il charme. Peut charmer une personne à la fois en restant proche d'elle 5 minutes. Si la succube meurt, le charmé meurt à sa place.",
                "",
                "§7Pouvoir :",
                "§fAucun.",
                "",
                "§7Commande :",
                "§f/ww charmer.",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(26, createRole("§7Tueur en Série", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fTueur en Série",
                "",
                "§7Description :",
                "§fUn tueur impitoyable qui doit être le dernier survivant. Gagne 1♥ et 1 pomme d'or après chaque kill.",
                "",
                "§7Pouvoir :",
                "§fForce avant son premier kill.",
                "",
                "§7Commande :",
                "§fAucune.",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(27, createRole("§7Voleur", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fVoleur",
                "",
                "§7Description :",
                "§fVole le rôle du premier joueur qu'il tue et rejoint son camp. S'il tue un joueur en couple, le remplace dans le couple.",
                "",
                "§7Pouvoir :",
                "§fRésistance jusqu'à son premier kill.",
                "",
                "§7Commande :",
                "§fAucune.",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(28, createRole("§7Voyou", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fVoyou",
                "",
                "§7Description :",
                "§fUn criminel solitaire qui accumule force et discrétion à chaque meurtre. 10% de chance que son identité soit révélée par kill (augmente de 10% près des cadavres).",
                "",
                "§7Pouvoir :",
                "§fRésistance après son 1er kill. +1♥ permanent s'il tue un joueur qui avait déjà kill. Peut masquer le nametag d'un joueur 1 cycle.",
                "",
                "§7Commande :",
                "§f/ww masquer.",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(40, createReturn());
        inv.setItem(42, createPage());

        player.openInventory(inv);
    }

    private static ItemStack createRole(String name, java.util.List<String> lore) {

        ItemStack item = new ItemStack(Material.PAPER);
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