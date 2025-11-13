package tk.sherrao.bukkit.customtags;

import org.bukkit.ChatColor;
import org.bukkit.permissions.Permission;
import org.bukkit.permissions.PermissionDefault;

import tk.sherrao.bukkit.customtags.commands.TagCommand;
import tk.sherrao.bukkit.customtags.hooks.ChatHook;
import tk.sherrao.bukkit.customtags.listener.PlayerChatListener;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;
import tk.sherrao.utils.collections.CollectionUtils;

@SuppressWarnings( "all" )
public class CustomTags extends SherPlugin {
    
    protected DataWatcher data;
    protected ChatHook chatHook;
    
    public CustomTags() {
    
    }
    
    @Override
    public void onLoad() {  
        super.onLoad();
        
    }
    
    @Override
    public void onEnable() {
        super.onEnable();
        
        this.data = new DataWatcher( this );
        this.chatHook = new ChatHook( this );
        buildPerm( "customtags.*", "Star notation for all permissions", 
                "customtags.set", "customtags.set.all", "customtags.on", "customtags.off", "customtags.help" );
        
        String[] colors = new String[ ChatColor.values().length ];
        for( int i = 0; i < colors.length; i++ )
            colors[i] = "customtags.set." + ChatColor.values()[i].name().toLowerCase();
            
        buildPerm( "customtags.set", "Allows '/tag set <string>'" );
        buildPerm( "customtags.set.all", "Allows all formats", colors );
        for( ChatColor c : ChatColor.values() ) {
            buildPerm( "customtags.set." + c.name().toLowerCase(), "Allows the format: " + c.name() );
            
        }

        buildPerm( "customtags.on", "Allows '/tag on'" );
        buildPerm( "customtags.off", "Allows '/tag off'" );
        buildPerm( "customtags.help", "Allows '/tag help'" );
        
        super.registerCommand( "customtag", new TagCommand( this ) );
        super.registerEventListener( new PlayerChatListener( this ) );
        super.complete();
        
    }
    
    @Override
    public void onDisable() {
        super.onDisable();
        
    }
    
    private Permission buildPerm( String name, String description, String... children ) {
        if( children == null || children.length == 0 ) {
            log.info( new StringBuilder()
                    .append( "Permission Added: " )
                    .append( name )
                    .append( " (" )
                    .append( description )
                    .append( ")" )
                    .toString() );
            return new Permission( name, description, PermissionDefault.OP );
            
        } else {
            String[] keys = children;
            Boolean[] values = new Boolean[ keys.length ];
            for( int i = 0; i < keys.length; i++ )
                values[i] = true;
        
            log.info( new StringBuilder()
                    .append( "Permission Added: " )
                    .append( name )
                    .append( " (" )
                    .append( description )
                    .append( ")" )
                    .toString() );
            return new Permission( name, description, PermissionDefault.OP, CollectionUtils.newMap( keys, values ) );
     
        }
    }
    
    public DataWatcher getDataWatcher() { return data; }
    
    public ChatHook getChatHook() { return chatHook; }
    
}