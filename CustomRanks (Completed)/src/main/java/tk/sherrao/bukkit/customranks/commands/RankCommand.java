package tk.sherrao.bukkit.customranks.commands;

import org.bukkit.Sound;
import org.bukkit.entity.Player;

import java.util.List;

import tk.sherrao.bukkit.customranks.CustomRanks;
import tk.sherrao.bukkit.customranks.DataWatcher;
import tk.sherrao.bukkit.customranks.ranks.RankType;
import tk.sherrao.bukkit.customranks.ranks.RankUpdater;
import tk.sherrao.bukkit.utils.command.CommandBundle;
import tk.sherrao.bukkit.utils.command.SherCommand;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class RankCommand extends SherCommand {
    
    protected DataWatcher data;
    protected RankUpdater rankUpdater;
    
    public RankCommand( SherPlugin pl ) {
        super( "rank", pl );
    
        this.data = ( (CustomRanks) pl ).getDataWatcher();
        this.rankUpdater = ( (CustomRanks) pl ).getRankUpdater();
    
    }
    
    @SuppressWarnings( "deprecation" )
    @Override
    protected void onExecute( CommandBundle bundle ) {
        if( bundle.isSenderPlayer() ) {
            Player player = bundle.player();
            if( bundle.hasArgs() ) {
                if( !data.containsRankfor( player ) ) {
                    RankType rank = null;
                    rank = RankType.matchRank( bundle.argAt( 0 ) );
                    if( rank != null ) {
                        if( rank.getStrength() == 0 ) {
                            rankUpdater.updateRankFor( player, rank );
                            player.playSound( player.getLocation(), 
                                    Sound.valueOf( config.getString( "sounds.command.success.rank" ) ), 1.0F, 1.0F );
                            
                        } else
                            bundle.sendMessage( config.getString( "messages.rank.not-a-rank" ) );
                            
                    } else
                        bundle.sendMessage( config.getString( "messages.rank.not-a-rank" ) );
    
                } else
                    bundle.sendMessage( config.getString( "messages.rank.player-already-has-rank" ) );
                
            } else
                bundle.sendMessage( config.getString( "messages.rank.no-rank-selected" ) );
            
        } else
            bundle.sendMessage( config.getString( "messages.command.sender-is-console" ) );
    
    }
    
    @SuppressWarnings( "deprecation" )
    @Override
    protected List< String > onTab( CommandBundle bundle ) {
        if( bundle.hasArgs() && bundle.isArgsLessThan( 2 ) )
            return asList( "tank", "wizard", "grazer" );

        return EMPTY_LIST;
    }
    
}