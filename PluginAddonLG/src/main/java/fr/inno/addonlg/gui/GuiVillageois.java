package fr.inno.addonlg.gui;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.Arrays;

public class GuiVillageois {

    public static void open(Player player) {

        Inventory inv = Bukkit.createInventory(null, 45, "§aVillageois");

        ItemStack glass = new ItemStack(Material.GRAY_STAINED_GLASS_PANE);
        ItemMeta g = glass.getItemMeta();
        g.setDisplayName(" ");
        glass.setItemMeta(g);

        for (int i = 0; i < 45; i++) {
            if (i < 9 || i >= 36) inv.setItem(i, glass);
        }

        inv.setItem(9, createRole("§aVoyante", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fVoyante",
                "",
                "§7Description :",
                "§fUne villageoise dotée d'un don de voyance pour percer les secrets des autres joueurs.",
                "",
                "§7Pouvoir :",
                "§fUne fois par épisode, voit le camp d'un joueur. Si elle espionne un Villageois, perd 3♥ permanents et ne peut pas utiliser son pouvoir l'épisode suivant.",
                "",
                "§7Commandes :",
                "§f/ww voir <pseudo>",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(10, createRole("§aMontreur d'Ours", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fMontreur d'Ours",
                "",
                "§7Description :",
                "§fUn villageois accompagné d'un ours qui grogne quand un loup est proche.",
                "",
                "§7Pouvoir :",
                "§fAu début de chaque épisode, pousse un grognement pour chaque LG dans un rayon de 50 blocs.",
                "",
                "§7Commandes :",
                "§fAucune.",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(11, createRole("§aRenard", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fRenard",
                "",
                "§7Description :",
                "§fUn villageois rusé capable de flairer la présence d'un loup.",
                "",
                "§7Pouvoir :",
                "§f3x/partie et uniquement la nuit, flaire un joueur à moins de 15 blocs pour savoir s'il est LG. Si oui, le LG en est informé 2 minutes après.",
                "",
                "§7Commandes :",
                "§f/ww flairer",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(12, createRole("§aDétective", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fDétective",
                "",
                "§7Description :",
                "§fUn villageois enquêteur qui analyse les joueurs pour découvrir les loups.",
                "",
                "§7Pouvoir :",
                "§fUne fois par épisode, enquête sur deux joueurs pour savoir s'ils appartiennent au même camp.",
                "",
                "§7Commandes :",
                "§f/ww inspecter",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(13, createRole("§aCitoyen", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fCitoyen",
                "",
                "§7Description :",
                "§fUn villageois influent qui manipule les votes.",
                "",
                "§7Pouvoir :",
                "§fVoit les votes de tous (3x/partie). Détourne le vote vers un joueur de son choix (1x/partie). Reçoit des infos sur la composition cachée.",
                "",
                "§7Commandes :",
                "§fAucune.",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(14, createRole("§aPrêtresse", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fPrêtresse",
                "",
                "§7Description :",
                "§fUne villageoise sacrée capable de voir le rôle des joueurs en échange de coeurs.",
                "",
                "§7Pouvoir :",
                "§fVoit le rôle d'un joueur à 10 blocs contre 2♥ permanents. Regagne 1♥ quand un LG observé meurt.",
                "",
                "§7Commandes :",
                "§f/ww voir <pseudo>",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(15, createRole("§aChaman", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fChaman",
                "",
                "§7Description :",
                "§fUn villageois spirituel qui peut communiquer avec les joueurs morts.",
                "",
                "§7Pouvoir :",
                "§fReçoit un message cliquable à chaque mort. En cliquant dans les 30s, obtient le pseudo ou le rôle du mort contre 1♥ permanent.",
                "",
                "§7Commandes :",
                "§fAucune.",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(16, createRole("§aOracle", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fOracle",
                "",
                "§7Description :",
                "§fUn voyant puissant capable d'identifier l'aura d'un joueur.",
                "",
                "§7Pouvoir :",
                "§fUne fois par épisode, connaît l'aura d'un joueur (lumineuse, neutre ou obscure).",
                "",
                "§7Commandes :",
                "§f/ww oracle",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(17, createRole("§aJumeaux", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fJumeaux",
                "",
                "§7Description :",
                "§fDeux joueurs qui se connaissent et partagent un lien fort.",
                "",
                "§7Pouvoir :",
                "§fObtiennent le pseudo de leur Jumeau à 5min. Si éloignés de +100 blocs au milieu de l'épisode, reçoivent des infos sur les joueurs proches de l'autre.",
                "",
                "§7Commandes :",
                "§fAucune.",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(18, createRole("§aAnalyste", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fAnalyste",
                "",
                "§7Description :",
                "§fUn villageois analytique qui étudie les effets.",
                "",
                "§7Pouvoir :",
                "§fObserve un joueur pour savoir s'il a certains effets (5x/partie). Peut analyser précisément ses effets (1x/partie).",
                "",
                "§7Commandes :",
                "§f/ww observer, /ww analyser",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(19, createRole("§aDruide", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fDruide",
                "",
                "§7Description :",
                "§fUn villageois en harmonie avec la nature qui perçoit les auras des joueurs.",
                "",
                "§7Pouvoir :",
                "§fConnaît le nombre d'auras obscures dans 50 blocs en mangeant une pomme d'or accroupi la nuit (1x/épisode).",
                "",
                "§7Commandes :",
                "§fAucune.",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(20, createRole("§aMarchande de Fruits", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fMarchande de Fruits",
                "",
                "§7Description :",
                "§fUne villageoise qui compte les pommes.",
                "",
                "§7Pouvoir :",
                "§fCompte les pommes d'or des joueurs à moins de 50 blocs (20min cooldown). 1 chance sur 4 de régénérer 3♥ avec les pommes d'or.",
                "",
                "§7Commandes :",
                "§f/ww compter",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(21, createRole("§aVieux Sage", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fVieux Sage",
                "",
                "§7Description :",
                "§fUn villageois sage qui connaît les auras.",
                "",
                "§7Pouvoir :",
                "§fAccumule des points selon le temps passé à moins de 15 blocs de chaque joueur. Reçoit un bilan de chaque type d'aura à la fin de chaque épisode (à partir du 3).",
                "",
                "§7Commandes :",
                "§fAucune.",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(22, createRole("§aOccultiste", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fOccultiste",
                "",
                "§7Description :",
                "§fUne villageoise pratiquant l'occultisme, capable de lire les dernières volontés.",
                "",
                "§7Pouvoir :",
                "§fToutes les 4 morts, reçoit les Dernières Volontés des 4 derniers morts dans le désordre et anonymement.",
                "",
                "§7Commandes :",
                "§fAucune.",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(23, createRole("§aFossoyeur", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fFossoyeur",
                "",
                "§7Description :",
                "§fUn villageois qui examine les cadavres pour obtenir des informations.",
                "",
                "§7Pouvoir :",
                "§fConnaît la direction du cadavre à chaque mort. Peut enquêter sur un cadavre pour obtenir des infos sur les joueurs proches au moment de la mort.",
                "",
                "§7Commandes :",
                "§fAucune.",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(24, createRole("§aConteuse", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fConteuse",
                "",
                "§7Description :",
                "§fUne villageoise capable de voir les actions des autres joueurs.",
                "",
                "§7Pouvoir :",
                "§fÀ partir de l'épisode 5, reçoit à chaque fin d'épisode une liste de joueurs ayant agi pendant l'épisode.",
                "",
                "§7Commandes :",
                "§fAucune.",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(25, createRole("§aEspion", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fEspion",
                "",
                "§7Description :",
                "§fUn villageois infiltrateur qui espionne les actions des autres joueurs.",
                "",
                "§7Pouvoir :",
                "§fÀ partir de l'épisode 3, espionne un joueur au début de chaque épisode et reçoit le nombre d'actions effectuées par ce joueur.",
                "",
                "§7Commandes :",
                "§f/ww spy",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(26, createRole("§aInterprète", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fInterprète",
                "",
                "§7Description :",
                "§fUn villageois capable de reproduire le pouvoir d'un autre rôle.",
                "",
                "§7Pouvoir :",
                "§fDispose d'une liste de 3 rôles du Village. À la fin de chaque épisode, peut en activer un pour l'épisode suivant. Chaque rôle ne peut être interprété qu'une fois.",
                "",
                "§7Commandes :",
                "§fAucune.",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(27, createRole("§aAubergiste", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fAubergiste",
                "",
                "§7Description :",
                "§fUn villageois accueillant qui peut héberger et protéger un joueur la nuit.",
                "",
                "§7Pouvoir :",
                "§f3 chambres. Le jour, clic-droit sur un joueur pour l'héberger. Le jour suivant, sait le nombre de joueurs croisés et le nom d'un d'eux.",
                "",
                "§7Commandes :",
                "§fAucune.",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(28, createRole("§aAstronome", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fAstronome",
                "",
                "§7Description :",
                "§fUn villageois qui observe les étoiles pour obtenir des informations.",
                "",
                "§7Pouvoir :",
                "§fUne fois par nuit, crée une trajectoire infinie vers un joueur aléatoire non-Village pendant 2 minutes.",
                "",
                "§7Commandes :",
                "§f/ww telescope",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(29, createRole("§aBouc Émissaire", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fBouc Émissaire",
                "",
                "§7Description :",
                "§fUn villageois qui peut détourner les soupçons sur lui pour sauver un allié du vote.",
                "",
                "§7Pouvoir :",
                "§fEn cas d'égalité, peut trancher le vote 30s avant la révélation. Sinon reçoit 1 pomme d'or et le nom d'un rôle que n'est PAS le joueur désigné.",
                "",
                "§7Commandes :",
                "§fAucune.",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(30, createRole("§aCroupier", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fCroupier",
                "",
                "§7Description :",
                "§fUn villageois joueur qui parie sur les rôles des autres joueurs.",
                "",
                "§7Pouvoir :",
                "§fChaque jour, choisit un joueur qui obtient le pseudo d'un joueur aléatoire et 3 rôles dont celui du joueur aléatoire.",
                "",
                "§7Commandes :",
                "§fAucune.",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(31, createRole("§aBibliothécaire", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fBibliothécaire",
                "",
                "§7Description :",
                "§fUn villageois qui gère un livre de connaissances.",
                "",
                "§7Pouvoir :",
                "§f3x/partie, demande à un joueur d'écrire dans son livre. Quand il meurt, son livre est publié.",
                "",
                "§7Commandes :",
                "§f/ww livre",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(32, createRole("§aVillageois", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fVillageois",
                "",
                "§7Description :",
                "§fUn habitant ordinaire du village.",
                "",
                "§7Pouvoir :",
                "§fDispose d'un kit choisi aléatoirement parmi : Mineur, Forgeron, Pyroman, Libraire, Golem, Archer, Armurier et Prêtre.",
                "",
                "§7Commandes :",
                "§fAucune.",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(33, createRole("§aPetite Fille", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fPetite Fille",
                "",
                "§7Description :",
                "§fUne fillette espiègle qui peut espionner le chat secret des Loups-Garous.",
                "",
                "§7Pouvoir :",
                "§fInvisibilité en retirant son armure la nuit. Peut voir le chat des LG chaque nuit. Produit et voit les particules du Perfide et du Feu Follet.",
                "",
                "§7Commandes :",
                "§fAucune.",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(34, createRole("§aSorcière", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fSorcière",
                "",
                "§7Description :",
                "§fUne villageoise mystérieuse possédant de multiples potions.",
                "",
                "§7Pouvoir :",
                "§f1x/partie : ressuscite un joueur mort en cliquant sur le message dans les 7 secondes suivant sa mort.",
                "",
                "§7Commandes :",
                "§fAucune.",
                "§7━━━━━━━━━━━━━━━━"
        )));

        inv.setItem(35, createRole("§aSalvateur", Arrays.asList(
                "§7━━━━━━━━━━━━━━━━",
                "§7Rôle : §fSalvateur",
                "",
                "§7Description :",
                "§fUn villageois protecteur qui donne de la résistance chaque nuit.",
                "",
                "§7Pouvoir :",
                "§f1x/cycle : donne NoFall & Résistance I pendant 1 cycle à un joueur de son choix (pas 2 fois d'affilée au même).",
                "",
                "§7Commandes :",
                "§f/ww proteger",
                "§7━━━━━━━━━━━━━━━━"
        )));

        // Bouton retour et page suivante
        inv.setItem(40, createReturn());
        inv.setItem(42, createNextPage()); // GuiVillageois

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

    private static ItemStack createNextPage() {
        ItemStack item = new ItemStack(Material.PAPER);
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName("§ePage 2 ➜");
        meta.setLore(Arrays.asList("§7Clique pour voir plus de rôles"));
        item.setItemMeta(meta);
        return item;
    }
}