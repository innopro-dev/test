package fr.inno.addonlg.roles;

import fr.ph1lou.werewolfapi.annotations.Role;
import fr.ph1lou.werewolfapi.enums.Category;
import fr.ph1lou.werewolfapi.enums.Day;
import fr.ph1lou.werewolfapi.enums.RoleAttribute;
import fr.ph1lou.werewolfapi.enums.StatePlayer;
import fr.ph1lou.werewolfapi.enums.UniversalPotionEffectType;
import fr.ph1lou.werewolfapi.events.game.life_cycle.FirstDeathEvent;
import fr.ph1lou.werewolfapi.game.WereWolfAPI;
import fr.ph1lou.werewolfapi.player.impl.PotionModifier;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.role.impl.RoleImpl;
import fr.ph1lou.werewolfapi.role.utils.DescriptionBuilder;
import fr.ph1lou.werewolfapi.utils.BukkitUtils;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.EntityDamageEvent;
import org.jetbrains.annotations.NotNull;

@Role(
        key = "addonlg.role.chat.display",
        category = Category.VILLAGER,
        attribute = RoleAttribute.VILLAGER
)
public class RoleChat extends RoleImpl {

    private boolean usedLife = false;
    private boolean noFallActive = false;

    public RoleChat(WereWolfAPI game, IPlayerWW playerWW) {
        super(game, playerWW);
    }

    @Override
    public @NotNull String getDescription() {
        return new DescriptionBuilder(game, this)
                .setDescription(
                        "§6Vous êtes le §eChat\n\n" +
                                "§fCamp : §aVillageois\n\n" +
                                "§bPouvoirs :\n" +
                                "§f- Vous avez §e2 vies§f\n" +
                                "§f- La première fois que vous devez mourir, vous survivez\n" +
                                "§f- Vous avez la §7vision nocturne§f la nuit\n" +
                                "§f- Vous ne subissez §caucun dégât de chute§f le jour"
                )
                .build();
    }

    @Override
    public void recoverPower() {}

    @Override
    public void recoverPotionEffect() {}

    @Override
    public void second() {

        if (!this.getPlayerWW().isState(StatePlayer.ALIVE)) return;
        if (!this.isAbilityEnabled()) return;

        if (game.isDay(Day.DAY)) {

            noFallActive = true;

            this.getPlayerWW().addPotionModifier(
                    PotionModifier.remove(UniversalPotionEffectType.NIGHT_VISION, this.getKey(), 0)
            );

        } else {

            noFallActive = false;

            this.getPlayerWW().addPotionModifier(
                    PotionModifier.add(UniversalPotionEffectType.NIGHT_VISION, this.getKey())
            );
        }
    }

    @EventHandler
    public void onFallDamage(EntityDamageEvent event) {

        if (!noFallActive) return;
        if (event.getCause() != EntityDamageEvent.DamageCause.FALL) return;

        Player player = getPlayer();
        if (player == null) return;
        if (!event.getEntity().equals(player)) return;

        event.setCancelled(true);
    }

    @EventHandler
    public void onFirstDeath(FirstDeathEvent event) {

        if (!event.getPlayerWW().equals(this.getPlayerWW())) return;
        if (usedLife) return;

        event.setCancelled(true);
        usedLife = true;

        // ✅ Utilise le système de résurrection du plugin LG
        BukkitUtils.scheduleSyncDelayedTask(game, () -> {

            game.resurrection(this.getPlayerWW());

            Player player = getPlayer();
            if (player != null) {
                player.setHealth(14.0); // 7 coeurs
                this.getPlayerWW().sendMessage(
                        new TextComponent("§eTon instinct de chat t'a sauvé ! Il te reste une seule vie.")
                );
            }

        }, 5L);
    }

    private Player getPlayer() {
        return Bukkit.getPlayer(this.getPlayerWW().getUUID());
    }
}