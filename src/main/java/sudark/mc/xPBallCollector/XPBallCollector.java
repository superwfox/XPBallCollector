package sudark.mc.xPBallCollector;

import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;
import sudark.mc.xPBallCollector.Listener.CreatureSpawnEvent;

public final class XPBallCollector extends JavaPlugin {

    public static Plugin instance;
    @Override
    public void onEnable() {
        instance = this;
        Bukkit.getPluginManager().registerEvents(new CreatureSpawnEvent(), this);
    }

    public static Plugin getPlugin(){
        return instance;
    }
}
