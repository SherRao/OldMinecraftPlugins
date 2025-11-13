package tk.sherrao.bukkit.customranks.hooks;

import org.bukkit.entity.Player;
import org.bukkit.plugin.RegisteredServiceProvider;

import net.milkbowl.vault.permission.Permission;
import tk.sherrao.bukkit.utils.logging.ColoredLogger;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class PermissionsHook {
    
    protected SherPlugin pl;
    protected ColoredLogger log;
    protected Permission perm;
    
    private PermissionsHook() {
        
    }
    
    public PermissionsHook( SherPlugin pl ) {
        this.pl = pl;
        this.log = pl.getColoredLogger();
        RegisteredServiceProvider< Permission > provider = pl.getServer()
                .getServicesManager().getRegistration( net.milkbowl.vault.permission.Permission.class );
        
        if( provider != null ) {
            this.perm = provider.getProvider();
            log.info( "Hooked onto Vault for Permission..." );
            
        } else {
            log.severe( "Vault could not be detected for hooking onto Permissions, disabling..." );
            pl.getPluginLoader().disablePlugin( pl );
            
        }
                
    }
        
    public void addPermission( Player player, String permission ) {
        perm.playerAdd( player, permission );
        
    }
    
    public void removePermission( Player player, String permission ) {
        perm.playerRemove( player, permission );
        
        
    }

    public boolean hasPermission( Player player, String permission ) {
        return perm.has( player, permission );
        
    }
    
    @Deprecated
    public static PermissionsHook getPermissions() {
        return new PermissionsHook();
        
    }
    
}