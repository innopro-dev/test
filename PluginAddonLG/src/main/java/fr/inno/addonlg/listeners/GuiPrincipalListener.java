package fr.inno.addonlg.listeners;

import fr.inno.addonlg.gui.GuiRoles;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.BookMeta;

public class GuiPrincipalListener implements Listener {

    @EventHandler
    public void onInventoryClick(InventoryClickEvent event) {

        // 🎯 GUI principal uniquement
        String title = String.valueOf(event.getView().getTitle());

        if (!"§cMenu".equals(title)) return;

        event.setCancelled(true);

        ItemStack item = event.getCurrentItem();
        if (item == null || !item.hasItemMeta()) return;

        Player player = (Player) event.getWhoClicked();

        // =========================
        // 📖 LIVRE DES RÈGLES
        // =========================
        if (item.getType() == Material.WRITABLE_BOOK) {

            // ❌ anti double livre
            if (player.getInventory().contains(Material.WRITTEN_BOOK)) {
                player.sendMessage("§cTu possèdes déjà le livre des règles !");
                return;
            }

            ItemStack book = new ItemStack(Material.WRITTEN_BOOK);
            BookMeta meta = (BookMeta) book.getItemMeta();

            meta.setTitle("§cRègles du LG");
            meta.setAuthor("§6Le Seigneur du temps");

            // =========================
            // 📄 PAGE 1
            // =========================
            meta.addPage(
                    "§c-_-_-_-_-_-_-_-_-_\n\n" +
                            " \n" +
                            "     §4§lRèglement\n\n" +
                            "     §lInfos utiles\n\n" +
                            " \n" +
                            "     §l§6Loup-Garou UHC\n\n" +
                            "     §l§6Badlands\n\n" +
                            " \n" +
                            "§c-_-_-_-_-_-_-_-_-_\n\n"
            );

            // =========================
            // 📄 PAGE 2
            // =========================
            meta.addPage(
                    "  §6§lSommaire\n" +
                            " \n" +
                            " §9- Règlement\n" +
                            " §9- Infos utiles\n"
            );

            // =========================
            // 📄 PAGE 3
            // =========================
            meta.addPage(
                    "   §4§lRèglement\n\n" +
                            " §c- Constructions obscènes, maisons et towers sont interdites.\n" +
                            " §c\n" +
                            " §c- Pas de triche ou d'utilisations de mods.\n" +
                            " §c\n" +
                            " §c- Il n'est pas autorisé d'utiliser des seaux de lave.\n" +
                            " §c\n"
            );

            // =========================
            // 📄 PAGE 4
            // =========================
            meta.addPage(
                    " §c- Il vous est interdit de récupérer des stuffs dépassant la limite d'enchantement que votre rôle permet.\n" +
                            " §c\n" +
                            " §cExemple : Vous êtes ancien, vous ne pouvez pas récupérer le stuff de l'assassin (t5, p4, etc.).\n" +
                            " §c\n" +
                            " §c\n" +
                            " §c\n" +
                            " §c\n" +
                            " §c\n"
            );

            // =========================
            // 📄 PAGE 5
            // =========================
            meta.addPage(
                    " §c- Le cupidon est considéré comme étant un villageois malgré tout. Par conséquent, lui donner la liste des Loups est interdit. Il en est de même pour le charmer.\n" +
                            " §c\n" +
                            " §c- Il est interdit de dévoiler son rôle (sauf le couple entre eux).\n" +
                            " §c\n" +
                            " §c\n" +
                            " §c\n" +
                            " §c\n" +
                            " §c\n"
            );

            // =========================
            // 📄 PAGE 6
            // =========================
            meta.addPage(
                    " §c- Quitter la partie juste après avoir reçu son rôle sera sanctionné (sauf raison valable).\n" +
                            " §c\n" +
                            " §c- Il est interdit d'utiliser ses pommes ou potions une fois que vous avez été tué.\n" +
                            " §c\n" +
                            " §c- Il est interdit de troll.\n" +
                            " §c\n" +
                            " §c\n" +
                            " §c\n"
            );

            // =========================
            // 📄 PAGE 7
            // =========================
            meta.addPage(
                    " §c- Il n'est pas autorisé de se cacher dans le sol pour espionner les gens etc.\n" +
                            " §c\n" +
                            " §c(cependant, cela est autorisé exceptionnellement le temps de se cacher d'un groupe qui vous poursuit)\n" +
                            " §c\n" +
                            " §c\n" +
                            " §c\n" +
                            " §c\n" +
                            " §c\n"
            );

            // =========================
            // 📄 PAGE 8
            // =========================
            meta.addPage(
                    " §c- Les pièges, quels qu'ils soient, sont strictement interdits (sauf pour la petite fille et le loup-garou perfide).\n" +
                            " §c\n" +
                            " §c\n" +
                            " §c\n" +
                            " §c\n" +
                            " §c\n" +
                            " §c\n" +
                            " §c\n"
            );

            // =========================
            // 📄 PAGE 9
            // =========================
            meta.addPage(
                    " §c- Le relais en combat : le fait de prendre la place d'autres joueurs dans un combat immédiatement après la fin de celui-ci, ou à la mort d'un des joueurs est interdit. Vous devez attendre au moins deux minutes avant d'attaquer une personne sortant d'un combat.\n" +
                            " §c\n" +
                            " §c\n" +
                            " §c\n" +
                            " §c\n" +
                            " §c\n" +
                            " §c\n" +
                            " §c\n" +
                            " §c\n"
            );

            // =========================
            // 📄 PAGE 10
            // =========================
            meta.addPage(
                    " §c\n" +
                            "§cLes rôles solos ne sont pas concernés par le relais puisqu'ils ne font partie d'aucun groupe.\n" +
                            " §c\n" +
                            " §c- Les joueurs morts n'ont pas le droit de communiquer avec les joueurs encore en vie dans la partie.\n" +
                            " §c\n" +
                            " §c\n" +
                            " §c\n" +
                            " §c\n" +
                            " §c\n"
            );

            // =========================
            // 📄 PAGE 11
            // =========================
            meta.addPage(
                    " §c\n" +
                            " §c- Lorsque vous êtes invisible via un rôle, vous n'avez pas le droit de parler.\n" +
                            " §c\n" +
                            " §c- Utilisez un langage approrié et évitez les propos offensants ou provocateurs.\n" +
                            " §c\n" +
                            " §c\n" +
                            " §c\n" +
                            " §c\n" +
                            " §c\n"
            );

            // =========================
            // 📄 PAGE 12
            // =========================
            meta.addPage(
                    " §c\n" +
                            " §c- Soyez respectueux envers tous les membres. Aucune insulte, harcèlement ou discrimination ne sera toléré.\n" +
                            " §c\n" +
                            " §c\n" +
                            " §c\n" +
                            " §c\n" +
                            " §c\n" +
                            " §c\n" +
                            " §c\n"
            );

            // =========================
            // 📄 PAGE 13
            // =========================
            meta.addPage(
                    " §c- Il est interdit de faire du Team-Up\n" +
                            " §c[Le team-up, ce sont deux personnes qui ont des affinités (ou autre), et qui ne vont pas se tuer en début de Game alors qu'ils savent qu'ils ne sont pas dans le même camp alors qu'il n'y a aucune raison de s'allier.\n" +
                            " §c\n" +
                            " §c\n" +
                            " §c\n" +
                            " §c\n" +
                            " §c\n" +
                            " §c\n" +
                            " §c\n"
            );

            // =========================
            // 📄 PAGE 14
            // =========================
            meta.addPage(
                    "   §1§lInfos utiles\n\n" +
                            "§3- Faites /ww doc pour avoir accès au wiki.\n" +
                            " §c\n" +
                            "§3- En jeu, faites /ww ? (messages) pour poser vos questions à un host ou modo.\n" +
                            " §c\n" +
                            "§3- En jeu, lisez bien votre chat pour ne rien louper.\n" +
                            " §c\n"
            );

            // =========================
            // 📄 PAGE 15
            // =========================
            meta.addPage(
                    "§3- Faites /ww enchantement pour avoir la limite des enchantements.\n" +
                            " §c\n" +
                            " §c\n" +
                            " §c\n" +
                            " §c\n" +
                            " §c\n" +
                            " §c\n"
            );

            book.setItemMeta(meta);

            player.getInventory().addItem(book);

            player.sendMessage("§aTu as reçu le livre des règles !");
        }

        // =========================
        // 👤 MENU RÔLES
        // =========================
        if (item.getType() == Material.PLAYER_HEAD) {

            GuiRoles.open(player);
        }
    }
}