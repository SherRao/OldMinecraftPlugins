package tk.sherrao.bukkit.customranks.commands;

import org.bukkit.Sound;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.List;

import tk.sherrao.bukkit.customranks.CustomRanks;
import tk.sherrao.bukkit.customranks.DataWatcher;
import tk.sherrao.bukkit.customranks.kits.Kit;
import tk.sherrao.bukkit.customranks.kits.KitManager;
import tk.sherrao.bukkit.customranks.ranks.RankType;
import tk.sherrao.bukkit.utils.command.CommandBundle;
import tk.sherrao.bukkit.utils.command.SherCommand;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class KitCommand extends SherCommand {
    
    protected DataWatcher data;
    protected KitManager kitManager;
    
    public KitCommand( SherPlugin pl ) {
        super( "kit", pl );
    
        this.data = ((CustomRanks) pl).getDataWatcher();
        this.kitManager = ((CustomRanks) pl).getKitManager();
        
    }

    @SuppressWarnings( "deprecation" )
    @Override
    protected void onExecute( CommandBundle bundle ) {
        if( bundle.isSenderPlayer() ) {
            if( bundle.hasArgs() ) {
                Player player = bundle.player();
                Kit kit = kitManager.fromString( bundle.argAt( 0 ) );
                if( kit != null ) {
                    if( data.containsRankfor( player ) ) {
                        if( data.getRankFor( player ) == kit.getRequiredRank() ) {
                            if( !data.containsCooldownFor( player, kit ) || data.getCooldownFor( player, kit ) <= System.currentTimeMillis() - kit.getCooldown() ) {
                                kit.giveItemsTo( player );
                                data.addCooldownFor( player, kit, System.currentTimeMillis() );
                                bundle.sendMessage( config.getString( "messages.kit.kit-received" ) 
                                        .replace( "[kit]", kit.getName() ));
                                bundle.player().playSound( bundle.player().getLocation(), Sound.valueOf( 
                                        config.getString( "sounds.command.success.kit" )), 1.0F, 1.0F );
                                
                            } else if( data.getCooldownFor( player, kit ) == -1 ) {
                                bundle.sendMessage( config.getString( "messages.kit.can-only-be-used-once" ) );                                
                                bundle.player().playSound( bundle.player().getLocation(), Sound.valueOf( 
                                        config.getString( "sounds.command.failure.kit" ) ), 1.0F, 1.0F );
                            
                            } else {
                                long timeLeft = ( (data.getCooldownFor( player, kit ) + kit.getCooldown()) - System.currentTimeMillis() );
                                bundle.sendMessage( ((CustomRanks) pl).formatKitCooldown( timeLeft ) );
                                bundle.player().playSound( bundle.player().getLocation(), Sound.valueOf( 
                                        config.getString( "sounds.command.failure.kit" ) ), 1.0F, 1.0F ); 
                                
                            } 
                        
                        } else
                            bundle.sendMessage( config.getString( "messages.kit.dont-have-required-rank" ) );
                        
                    } else
                        bundle.sendMessage( config.getString( "messages.rank.no-rank" ) );
                    
                } else
                    bundle.sendMessage( config.getString( "messages.kit.invalid-kit" ) );
                
            } else
                bundle.sendMessage( config.getString( "messages.kit.no-kit-selected" ) );
            
        } else
            bundle.sendMessage( config.getString( "messages.command.sender-is-console" ) );
        
    }
    
    @SuppressWarnings( "deprecation" )
    @Override
    protected List<String> onTab( CommandBundle bundle ) {
        if( bundle.hasArgs() && bundle.isArgsLessThan( 2 ) ) {
            Player player = bundle.player();
            RankType rank = data.getRankFor( player );
            if( rank != null ) { 
                List<String> l = new ArrayList<String>();
                for( Kit kit : kitManager.allKitsFor( rank ) )
                    l.add( kit.getName() );
                
            }
        
        }
        
        return EMPTY_LIST;
        
        
    }
    
}    