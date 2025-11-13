package tk.sherrao.bukkit.customtags.hooks;

import org.bukkit.entity.Player;
import org.bukkit.plugin.RegisteredServiceProvider;

import net.md_5.bungee.api.ChatColor;
import net.milkbowl.vault.chat.Chat;
import tk.sherrao.bukkit.utils.config.SherConfiguration;
import tk.sherrao.bukkit.utils.logging.ColoredLogger;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class ChatHook {

    protected SherPlugin pl;
    protected ColoredLogger log;
    protected SherConfiguration config;
    
    protected Chat chat;
    
    public ChatHook( SherPlugin pl ) {
        this.pl = pl;
        this.log = pl.getColoredLogger();
        this.config = pl.getCustomConfig();

        RegisteredServiceProvider<Chat> provider = pl.getServer().getServicesManager()
                .getRegistration( Chat.class );
        if( provider.getProvider() != null ) {
            this.chat = provider.getProvider();
            log.info( "Hooked onto Vault for Chat..." );
            
        } else { log.severe( "Vault could not be detected for hooking onto Chat!" ); }
             
        
    }
    
    public void setPrefix( Player player, String prefix ) {
        chat.setPlayerPrefix( player, prefix + ChatColor.RESET );   

    } 
    
    public void setSuffix( Player player, String suffix ) {
        chat.setPlayerSuffix( player, " " + suffix );
        
    }
    
    public String getPrefixFor( Player player ) {
        return chat.getPlayerPrefix( player );
        
    }

    public String getSuffixFor( Player player ) {
        return chat.getPlayerSuffix( player );
        
    }
    
}