package tk.sherrao.bukkit.customranks.commands;

import org.bukkit.Sound;
import org.bukkit.entity.Player;

import tk.sherrao.bukkit.customranks.CustomRanks;
import tk.sherrao.bukkit.customranks.DataWatcher;
import tk.sherrao.bukkit.customranks.hooks.EconomyHook;
import tk.sherrao.bukkit.customranks.ranks.RankType;
import tk.sherrao.bukkit.customranks.ranks.RankUpdater;
import tk.sherrao.bukkit.utils.command.CommandBundle;
import tk.sherrao.bukkit.utils.command.SherCommand;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class RankupCommand extends SherCommand {
    
    protected DataWatcher data;
    protected RankUpdater rankUpdater;
    protected EconomyHook econ;
    
    public RankupCommand( SherPlugin pl ) {
        super( "rankup", pl );
        
        this.data = ((CustomRanks) pl).getDataWatcher(); 
        this.rankUpdater = ((CustomRanks) pl).getRankUpdater();
        this.econ = ((CustomRanks) pl).getEconomy();
        
    }

    @SuppressWarnings( "deprecation" )
    @Override
    protected void onExecute( CommandBundle bundle ) {
        if( bundle.isSenderPlayer() ) {
            Player player = bundle.player();
            if( data.containsRankfor( player ) ) {
                RankType before = data.getRankFor( player );
                RankType after = before.getNext(); 
                if( after != null ) {
                    if( econ.hasFunds( player, after.getCost() ) ) {
                        econ.removeMoneyFrom( player, after.getCost() );
                        rankUpdater.updateRankFor( player, after );
                        player.playSound( player.getLocation(), 
                                Sound.valueOf( config.getString( "sounds.command.success.rankup" ) ), 1.0F, 1.0F );

                        
                    } else
                        bundle.sendMessage( config.getString( "messages.rank.not-enough-money" ) );
                
                } else
                    bundle.sendMessage( config.getString( "messages.rank.you-have-max-rank" ) );
                    
            } else
                bundle.sendMessage( config.getString( "messages.rank.no-rank" ) );
                
        } else
            bundle.sendMessage( config.getString( "messages.command.sender-is-console" ) );
  
    }

}