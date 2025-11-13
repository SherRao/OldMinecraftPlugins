package tk.sherrao.bukkit.facaddon;

import tk.sherrao.bukkit.facaddon.hooks.EconomyHook;
import tk.sherrao.bukkit.facaddon.listeners.PlayerExecuteFactionCommandListener;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class FactionsAddon extends SherPlugin {
    
    protected EconomyHook econHook;
    
    public FactionsAddon() {
        super();
    
    }
    
    @Override
    public void onLoad() {
        super.onLoad();
        
    }
    
    @Override
    public void onEnable() {
        super.onEnable();

        this.econHook = new EconomyHook( this );
        //super.registerEventListener( "chat", new PlayerChatListener( this ) );
        //super.registerEventListener( "pvp", new PlayerVsPlayerListener( this ) );
        super.registerEventListener( "fwho_command", new PlayerExecuteFactionCommandListener( this ) );
        super.complete();
        
    }
    
    @Override
    public void onDisable() {
        super.onDisable();
        
    }
    
    public EconomyHook getEconomy() {
        return econHook;
        
    }
    
}