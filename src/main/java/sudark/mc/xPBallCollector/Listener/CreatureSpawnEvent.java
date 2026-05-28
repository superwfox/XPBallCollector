package sudark.mc.xPBallCollector.Listener;

import org.bukkit.Bukkit;
import org.bukkit.entity.ExperienceOrb;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

import java.util.Optional;

import static sudark.mc.xPBallCollector.XPBallCollector.getPlugin;

public class CreatureSpawnEvent implements Listener {

    private static final int MAX_TRIES = 5;

    @EventHandler
    public void onXpBallSpawn(org.bukkit.event.entity.CreatureSpawnEvent e) {
        if (e.getEntity() instanceof ExperienceOrb ball) {
            laterCheck(ball, MAX_TRIES);
        }
    }

    private void laterCheck(ExperienceOrb ball, int triesLeft) {
        if (ball.isDead() || !ball.isValid() || triesLeft <= 0) {
            return;
        }

        Optional<Player> pl = ball.getLocation().getNearbyPlayers(8).stream().findFirst();

        if (pl.isPresent()) {
            pl.get().giveExp(ball.getExperience());
            ball.remove();
            return;
        }

        Bukkit.getScheduler().runTaskLater(getPlugin(),
                () -> laterCheck(ball, triesLeft - 1),
                100L);
    }
}
