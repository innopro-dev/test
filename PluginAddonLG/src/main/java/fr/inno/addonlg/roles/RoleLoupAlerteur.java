package fr.inno.addonlg.roles;

import fr.ph1lou.werewolfapi.annotations.Role;
import fr.ph1lou.werewolfapi.enums.Category;
import fr.ph1lou.werewolfapi.enums.RoleAttribute;
import fr.ph1lou.werewolfapi.game.WereWolfAPI;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.role.impl.RoleImpl;
import fr.ph1lou.werewolfapi.role.impl.RoleWereWolf;
import fr.ph1lou.werewolfapi.role.utils.DescriptionBuilder;
import fr.ph1lou.werewolfapi.utils.BukkitUtils;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;
import java.util.UUID;

@Role(
        key = "addonlg.role.alerteur.display",
        category = Category.WEREWOLF,
        attribute = RoleAttribute.WEREWOLF
)
public class RoleLoupAlerteur extends RoleWereWolf {

    private UUID targetUUID = null;
    private boolean alertUsed = false;
    private int trackingTaskId = -1;
    private int trackingSeconds = 0;

    public RoleLoupAlerteur(WereWolfAPI game, IPlayerWW playerWW) {
        super(game, playerWW);
    }

    @Override
    public @NotNull String getDescription() {
        return new DescriptionBuilder(game, this)
                .setDescription(game.translate("addonlg.role.alerteur.description"))
                .build();
    }

    @Override
    public void recoverPower() {
        // Rien au départ
    }

    @Override
    public void recoverPotionEffect() {
        // Rien au départ
    }

    public void resetEpisode() {
        alertUsed = false;
        cancelTracking();
        targetUUID = null;
    }

    public boolean alerte(Player sender, String targetName) {

        if (alertUsed) {
            sender.sendMessage("§cVous avez déjà utilisé votre alerte cet épisode.");
            return false;
        }

        Player targetPlayer = Bukkit.getPlayerExact(targetName);
        if (targetPlayer == null) {
            sender.sendMessage("§cJoueur introuvable.");
            return false;
        }

        Optional<? extends IPlayerWW> targetWWOpt = game.getPlayerWW(targetPlayer.getUniqueId());
        if (targetWWOpt.isEmpty()) {
            sender.sendMessage("§cCe joueur n'est pas dans la partie.");
            return false;
        }

        targetUUID = targetPlayer.getUniqueId();
        trackingSeconds = 0;
        alertUsed = true;

        sender.sendMessage("§eVous ciblez §f" + targetName + "§e. Restez 3 minutes à proximité pour alerter un loup.");

        trackingTaskId = BukkitUtils.scheduleSyncRepeatingTask(game, () -> {

            Player self = Bukkit.getPlayer(this.getPlayerWW().getUUID());
            Player target = Bukkit.getPlayer(targetUUID);

            if (self == null || target == null) {
                cancelTracking();
                return;
            }

            if (self.getWorld().equals(target.getWorld()) &&
                    self.getLocation().distance(target.getLocation()) <= 15) {
                trackingSeconds++;
            } else {
                trackingSeconds = Math.max(0, trackingSeconds - 1);
            }

            if (trackingSeconds >= 180) {
                cancelTracking();
                sendAlert(self, targetUUID);
            }

        }, 20L, 20L);

        return true;
    }

    private void sendAlert(Player self, UUID targetUUID) {

        Optional<? extends IPlayerWW> targetWWOpt = game.getPlayerWW(targetUUID);
        if (targetWWOpt.isEmpty()) return;

        IPlayerWW targetWW = targetWWOpt.get();

        Optional<? extends IPlayerWW> randomLoupOpt = game.getAlivePlayersWW()
                .stream()
                .filter(p -> p.getRole().isWereWolf())
                .filter(p -> !p.getUUID().equals(this.getPlayerWW().getUUID()))
                .findFirst();

        if (randomLoupOpt.isEmpty()) {
            self.sendMessage("§cAucun autre loup disponible pour recevoir l'alerte.");
            return;
        }

        IPlayerWW randomLoup = randomLoupOpt.get();
        Player randomLoupPlayer = Bukkit.getPlayer(randomLoup.getUUID());
        if (randomLoupPlayer == null) return;

        String roleDisplay;
        if (targetWW.getRole().isWereWolf()) {
            roleDisplay = "§cLoup-Garou ######";
        } else {
            roleDisplay = "§f" + game.translate(targetWW.getRole().getKey());
        }

        randomLoupPlayer.sendMessage("§6[Alerteur] §f" + targetWW.getName() + " §eest : " + roleDisplay);
        self.sendMessage("§aAlerte envoyée à §f" + randomLoupPlayer.getName() + "§a !");
    }

    @EventHandler
    public void onKill(PlayerDeathEvent event) {

        Player killer = event.getEntity().getKiller();
        if (killer == null) return;
        if (!killer.getUniqueId().equals(this.getPlayerWW().getUUID())) return;

        // ✅ 2♥ Absorption si kill
        killer.setAbsorptionAmount(killer.getAbsorptionAmount() + 4);
    }

    private void cancelTracking() {
        if (trackingTaskId != -1) {
            Bukkit.getScheduler().cancelTask(trackingTaskId);
            trackingTaskId = -1;
        }
        trackingSeconds = 0;
    }
}