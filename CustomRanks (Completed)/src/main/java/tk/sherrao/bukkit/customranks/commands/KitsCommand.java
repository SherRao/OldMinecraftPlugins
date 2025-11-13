package tk.sherrao.bukkit.customranks.commands;

import org.bukkit.entity.Player;

import java.util.StringJoiner;

import tk.sherrao.bukkit.customranks.CustomRanks;
import tk.sherrao.bukkit.customranks.DataWatcher;
import tk.sherrao.bukkit.customranks.kits.Kit;
import tk.sherrao.bukkit.customranks.kits.KitManager;
import tk.sherrao.bukkit.customranks.ranks.RankType;
import tk.sherrao.bukkit.utils.command.CommandBundle;
import tk.sherrao.bukkit.utils.command.SherCommand;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class KitsCommand extends SherCommand {
    
    protected DataWatcher data;
    protected KitManager kitManager;
    
    public KitsCommand( SherPlugin pl ) {
        super( "kits", pl );
        
        this.data = ((CustomRanks) pl).getDataWatcher();
        this.kitManager = ((CustomRanks) pl).getKitManager();
        
    }
    
    @SuppressWarnings( "deprecation" )
    @Override
    public void onExecute( CommandBundle bundle ) {
        if( bundle.isSenderPlayer() ) {
            Player player = bundle.player();
            if( data.containsRankfor( player ) ) {
                RankType rank = data.getRankFor( player );
                StringJoiner sj = new StringJoiner( ", " );
                for( Kit kit : kitManager.allKitsFor( rank ) )
                    sj.add( kit.getName() );

                if( rank.getStrength() != 0 )
                    bundle.sendMessage( config.getString( "messages.kit.available-kit-list" ).replace( "[kits]", sj.toString() ) );
                    
                else
                    bundle.sendMessage( config.getString( "messages.kit.no-kits-availble-for-rank" ) );
                    
            } else
                bundle.sendMessage( config.getString( "messages.rank.no-rank" ) );
            
        } else
            bundle.sendMessage( config.getString( "messages.command.sender-is-console" ) );
        
    }
    
}