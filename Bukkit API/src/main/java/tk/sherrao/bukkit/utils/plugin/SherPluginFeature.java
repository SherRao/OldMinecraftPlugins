package tk.sherrao.bukkit.utils.plugin;

import tk.sherrao.bukkit.utils.config.SherConfiguration;
import tk.sherrao.bukkit.utils.logging.ColoredLogger;

public class SherPluginFeature {
    
    protected SherPlugin pl;
    protected ColoredLogger log;
    protected SherConfiguration config;
    
    public SherPluginFeature( SherPlugin pl ) {
        this.pl = pl;
        this.log = pl.getColoredLogger();
        this.config = pl.getCustomConfig();
    
    }
    
}
