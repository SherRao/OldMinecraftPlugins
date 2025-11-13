package tk.sherrao.bukkit.simplerepair.hooks;

import org.bukkit.entity.Item;
import org.bukkit.entity.Player;
import org.bukkit.plugin.RegisteredServiceProvider;

import net.milkbowl.vault.economy.Economy;
import tk.sherrao.bukkit.utils.logging.ColoredLogger;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class EconomyHook {
    
    protected SherPlugin pl;
    protected ColoredLogger log;
    protected Economy econ;
    
    private EconomyHook() {
        
    }
    
    public EconomyHook( SherPlugin pl ) {
        this.pl = pl;
        this.log = pl.getColoredLogger();
        RegisteredServiceProvider<Economy> provider = pl.getServer().
                getServicesManager().getRegistration( net.milkbowl.vault.economy.Economy.class );
        if ( provider != null) {
            this.econ = provider.getProvider();
            log.info( "Hooked onto Vault for Economy..." );
            
        } else {
            log.severe( "Vault could not be detected for hooking onto Economy, disabling..." );
            pl.getPluginLoader().disablePlugin( pl );
            
            Item item;
            
        }     
        
    }

    public void giveMoneyTo( Player player, double amount ) {
        econ.depositPlayer( player, amount );
        
    }
    
    public void giveMoneyTo( Player player, long amount ) {
        econ.depositPlayer( player, amount );
        
    }
    
    public void giveMoneyTo( Player player, int amount ) {
        econ.depositPlayer( player, amount );
        
    }
    
    public void removeMoneyFrom( Player player, double amount ) {
        econ.withdrawPlayer( player, amount );
        
    }
    
    public void removeMoneyFrom( Player player, long amount ) {
        econ.withdrawPlayer( player, amount );
        
    }
    
    public void removeMoneyFrom( Player player, int amount ) {
        econ.withdrawPlayer( player, amount );
    
    }
    
    public double getBalanceOf( Player player ) {
        return econ.getBalance( player );
        
    }
    
    public boolean hasFunds( Player player, double amount ) {
        return econ.has( player, amount );
        
    }
    
    public boolean hasFunds( Player player, long amount ) {
        return econ.has( player, amount );
        
    }
    
    public boolean hasFunds( Player player, int amount ) {
        return econ.has( player, amount );
        
    }
    
    @Deprecated
    public static EconomyHook getEconomy() {
        return new EconomyHook();
        
    }

}