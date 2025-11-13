package tk.sherrao.bukkit.customtags.listener;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.player.AsyncPlayerChatEvent;

import tk.sherrao.bukkit.customtags.CustomTags;
import tk.sherrao.bukkit.customtags.DataWatcher;
import tk.sherrao.bukkit.customtags.hooks.ChatHook;
import tk.sherrao.bukkit.utils.plugin.SherEventListener;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class PlayerChatListener extends SherEventListener {
    
    protected DataWatcher data;
    protected ChatHook hook;
    
    protected String format;
    
    public PlayerChatListener( SherPlugin pl ) {
        super( pl );
        
        this.data = ((CustomTags) pl).getDataWatcher();
        this.hook = ((CustomTags) pl).getChatHook();
        this.format = config.getString( "chat-format" );
        
    }

    @EventHandler( priority = EventPriority.HIGHEST )
    public void onPlayerChat( AsyncPlayerChatEvent event ) {
        Bukkit.broadcastMessage( formatMessage( event.getPlayer(), event.getMessage() ) );
        event.setCancelled( true );
        
    }
    
    private String formatMessage( Player player, String message ) {
        String prefix = hook.getPrefixFor( player ) == null ? hook.getPrefixFor( player ) : "";
        String suffix = hook.getSuffixFor( player ) == null ? hook.getSuffixFor( player ) : "";
        String tag =  data.containsTagFor( player ) ? data.getTagFor( player ) : "";
        tag = data.getTagEnabledFor( player ) ? tag : "";
        
        return format.replace( "[prefix]", prefix )
                .replace( "[suffix]", suffix )
                .replace( "[tag]", tag )
                .replace( "[message]", message )
                .replace( "[display-name]", player.getDisplayName() )
                .replace( "[user-name]", player.getName() );
        
    }
    
}