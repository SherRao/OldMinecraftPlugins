package tk.sherrao.bukkit.customranks.hooks;

import org.bukkit.entity.Player;
import org.bukkit.plugin.RegisteredServiceProvider;

import net.milkbowl.vault.chat.Chat;
import tk.sherrao.bukkit.customranks.CustomRanks;
import tk.sherrao.bukkit.customranks.DataWatcher;
import tk.sherrao.bukkit.utils.config.SherConfiguration;
import tk.sherrao.bukkit.utils.logging.ColoredLogger;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class ChatHook {

    protected SherPlugin pl;
    protected ColoredLogger log;
    protected SherConfiguration config;
    
    protected DataWatcher data;
    protected Chat chat;
    
    private ChatHook() {
        
        
    }
    
    public ChatHook( SherPlugin pl ) {
        this.pl = pl;
        this.log = pl.getColoredLogger();
        this.config = pl.getCustomConfig();
        this.data = ( (CustomRanks) pl ).getDataWatcher();
        RegisteredServiceProvider< Chat > provider = pl.getServer().getServicesManager()
                .getRegistration( Chat.class );
        if( provider.getProvider() != null ) {
            this.chat = provider.getProvider();
            log.info( "Hooked onto Vault for Chat..." );
            
        } else {
            log.severe( "Vault could not be detected for hooking onto Chat, disabling..." );
            pl.getPluginLoader().disablePlugin( pl );
        
        }
                
    }
    
    public void setPrefix( Player player, String prefix ) {
        chat.setPlayerPrefix( player, prefix.concat( "&f " ) );   
    
    } 
    
    public void setSuffix( Player player, String suffix ) {
        chat.setPlayerSuffix( player, " ".concat(suffix) );
        
    }
    
    public String getPrefixFor( Player player ) {
        return chat.getPlayerPrefix( player );
        
    }

    public String getSuffixFor( Player player ) {
        return chat.getPlayerSuffix( player );
        
    }
    
    @Deprecated
    public static ChatHook getChat() {
        return new ChatHook();
        
    }
    
}