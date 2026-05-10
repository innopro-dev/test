package fr.inno.addonlg.roles;

import fr.ph1lou.werewolfapi.annotations.Role;
import fr.ph1lou.werewolfapi.enums.Category;
import fr.ph1lou.werewolfapi.enums.RoleAttribute;
import fr.ph1lou.werewolfapi.events.game.game_cycle.WinEvent;
import fr.ph1lou.werewolfapi.game.WereWolfAPI;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.role.impl.RoleImpl;
import fr.ph1lou.werewolfapi.role.utils.DescriptionBuilder;
import fr.ph1lou.werewolfapi.utils.BukkitUtils;
import org.bukkit.Bukkit;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.jetbrains.annotations.NotNull;

@Role(
        key = "addonlg.role.tompouce.display",
        category = Category.VILLAGER,
        attribute = RoleAttribute.VILLAGER
)
public class RoleTomPouce extends RoleImpl {

    private boolean isSmall = false;

    public RoleTomPouce(WereWolfAPI game, IPlayerWW playerWW) {
        super(game, playerWW);
    }

    @Override
    public @NotNull String getDescription() {
        return new DescriptionBuilder(game, this)
                .setDescription(game.translate("addonlg.role.tompouce.description"))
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

    @EventHandler
    public void onDamage(EntityDamageEvent event) {

        Player player = Bukkit.getPlayer(this.getPlayerWW().getUUID());
        if (player == null) return;
        if (!event.getEntity().equals(player)) return;
        if (isSmall) return;

        double healthAfter = player.getHealth() - event.getFinalDamage();

        if (healthAfter <= 10) {
            activateMiniMode(player);
        }
    }

    @EventHandler
    public void onDeath(PlayerDeathEvent event) {
        if (!event.getEntity().getUniqueId().equals(this.getPlayerWW().getUUID())) return;
        if (!isSmall) return;
        deactivateMiniMode(event.getEntity());
    }

    @EventHandler
    public void onWin(WinEvent event) {
        // ✅ Fin de partie : remet la taille normale
        if (!isSmall) return;
        Player player = Bukkit.getPlayer(this.getPlayerWW().getUUID());
        if (player == null) return;
        deactivateMiniMode(player);
    }

    private void activateMiniMode(Player player) {

        isSmall = true;

        AttributeInstance scaleAttr = player.getAttribute(Attribute.GENERIC_SCALE);
        if (scaleAttr != null) {
            scaleAttr.setBaseValue(0.5);
        }

        this.getPlayerWW().removePlayerMaxHealth(6);

        double newMax = this.getPlayerWW().getMaxHealth();
        if (player.getHealth() > newMax) {
            player.setHealth(newMax);
        }

        player.sendMessage("§6Tu es devenu Tom Pouce ! Tu redeviendras normal dans 3 minutes.");

        BukkitUtils.scheduleSyncDelayedTask(game, () -> {
            Player p = Bukkit.getPlayer(this.getPlayerWW().getUUID());
            if (p == null) return;
            if (!isSmall) return;

            deactivateMiniMode(p);
            p.sendMessage("§aTu es redevenu normal !");

        }, 3 * 60 * 20L);
    }

    private void deactivateMiniMode(Player player) {

        isSmall = false;

        AttributeInstance scaleAttr = player.getAttribute(Attribute.GENERIC_SCALE);
        if (scaleAttr != null) {
            scaleAttr.setBaseValue(1.0);
        }

        this.getPlayerWW().addPlayerMaxHealth(6);
    }
}