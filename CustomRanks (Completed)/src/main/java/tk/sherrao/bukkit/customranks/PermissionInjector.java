package tk.sherrao.bukkit.customranks;

import static org.bukkit.permissions.PermissionDefault.FALSE;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.bukkit.permissions.Permission;
import org.bukkit.permissions.PermissionDefault;

import tk.sherrao.bukkit.utils.plugin.SherPlugin;
import tk.sherrao.utils.collections.CollectionUtils;

public class PermissionInjector {
        
    protected SherPlugin pl;
    protected List<Permission> permissions;
    
    public PermissionInjector( SherPlugin pl ) { 
        this.pl = pl;
        this.permissions = new ArrayList<Permission>();
        
    }
    
    private Permission buildPerm( String name, String desc, String... children ) {
        int size = children.length;
        if( size == 0 )
            return new Permission( name, desc, PermissionDefault.OP );
        
        String[] strs = new String[ size ];
        for( int i = 0; i < size; i++ )
            strs[i] = name.replace( "*", children[i] );
        
        Boolean[] bools = new Boolean[ size ];
        for( int i = 0; i < size; i++ )
            bools[i] = true;
        
        return new Permission( name, desc, FALSE, CollectionUtils.newMap( strs, bools ) );
        
    }
    
    public void load() {
        Collections.addAll( permissions, 
                buildPerm( "ranks.*", "Access to all commands", "ranks.reset", "ranks.info" ),
                buildPerm( "ranks.reset", "Access to /reset" ),
                buildPerm( "ranks.info", "Access to /info" ),
                
                buildPerm( "ranks.effect.*", "Access to all rank commands", "block", "strength", "jump" ),
                buildPerm( "ranks.kit.*", "Access to all rank-type commands", "tank","wizard", "grazer" ),
                
                buildPerm( "ranks.effect.block", "Access to /block" ),
                buildPerm( "ranks.effect.strength", "Access to /strength" ),
                buildPerm( "ranks.effect.jump", "Access to /jump" ),

                buildPerm( "ranks.kit.tank", "Access to all tank-kit commands", 
                        "champion", "soldier", "hero", "trooper", "gladiator" ),
             
                buildPerm( "ranks.kit.wizard", "Access to all wizard-kit commands", 
                        "mage", "necro", "shaman", "sorcerer", "warlock" ),
                
                buildPerm( "ranks.kit.grazer", "Access to all grazer-kit commands", 
                        "farmer", "planter", "harvester", "cultivator", "agriculturalist" ),
        
                buildPerm( "ranks.kit.tank.champion", "Access to all Champion kits" ),
                buildPerm( "ranks.kit.tank.soldier", "Access to all Soldier kits" ),
                buildPerm( "ranks.kit.tank.hero", "Access to all Hero kits" ),
                buildPerm( "ranks.kit.tank.trooper", "Access to all Trooper kits" ),
                buildPerm( "ranks.kit.tank.gladiator", "Access to all Gladiator kits" ),
                
                buildPerm( "ranks.kit.wizard.mage", "Access to all Mage kits" ),
                buildPerm( "ranks.kit.wizard.necro", "Access to all Necromancer kits" ),
                buildPerm( "ranks.kit.wizard.shaman", "Access to all Shaman kits" ),
                buildPerm( "ranks.kit.wizard.sorcerer", "Access to all Sorcerer kits" ),
                buildPerm( "ranks.kit.wizard.warlock", "Access to all Warlock kits" ),
                
                buildPerm( "ranks.kit.grazer.farmer", "Access to all Farmer kits" ),
                buildPerm( "ranks.kit.grazer.planter", "Access to all Planter kits" ),
                buildPerm( "ranks.kit.grazer.harvester", "Access to all Harvester kits" ),
                buildPerm( "ranks.kit.grazer.cultivator", "Access to all Cultivator kits" ),
                buildPerm( "ranks.kit.grazer.agriculturalist", "Access to all Agriculturalist kits" )

        );

    }
    
    public void inject() {
        pl.getColoredLogger().warning( "Some permissions are deprecated and unused" );
        pl.getColoredLogger().warning( "They'll be removed if they aren't needed" );
        for( Permission perm : permissions ) {
            pl.getServer().getPluginManager().addPermission( perm );
            pl.getColoredLogger().info( "Injected permission: " + perm.getName() );
         
        }
        
    }
    
    
}
