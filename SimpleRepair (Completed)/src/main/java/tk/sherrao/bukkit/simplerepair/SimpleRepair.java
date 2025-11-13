package tk.sherrao.bukkit.simplerepair;

import org.bukkit.Bukkit;
import org.bukkit.permissions.Permission;
import org.bukkit.permissions.PermissionDefault;
import org.bukkit.plugin.PluginManager;

import tk.sherrao.bukkit.simplerepair.commands.FixCommand;
import tk.sherrao.bukkit.simplerepair.hooks.EconomyHook;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;
import tk.sherrao.utils.collections.CollectionUtils;

@SuppressWarnings( "all" )
public class SimpleRepair extends SherPlugin {
    
    protected EconomyHook econHook;
    protected DataWatcher data;
    
    public SimpleRepair() {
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
        this.data = new DataWatcher( this );
        loadPerms();

        super.registerCommand( "fix", new FixCommand( this ) );
        super.complete();
        
    }
    
    @Override
    public void onDisable() {
        super.onDisable();
    
    }
    
    private void loadPerms() {
        PluginManager pm = Bukkit.getPluginManager();
        pm.addPermission( new Permission( "simplerepair.fix.*", "Star notation for all permissions", 
                PermissionDefault.FALSE, CollectionUtils.newMap( new String[] { "simplerepair.fix.all", "simplerepair.fix.hand", "simplerepair.fix.help" }, new Boolean[] { true, true, true } ) ) );

        pm.addPermission( new Permission( "simplerepair.fix.all",  "Allows '/fix all' " ) );
        pm.addPermission( new Permission( "simplerepair.fix.hand",  "Allows '/fix hand' " ) );
        pm.addPermission( new Permission( "simplerepair.fix.help",  "Allows '/fix help' " ) );

    }
    
    public EconomyHook getEconomy() { return econHook; }
    
    public DataWatcher getDataWatcher() { return data; }
    
}