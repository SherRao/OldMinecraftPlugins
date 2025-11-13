package tk.sherrao.bukkit.customranks.commands;

import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import tk.sherrao.bukkit.customranks.CustomRanks;
import tk.sherrao.bukkit.customranks.DataWatcher;
import tk.sherrao.bukkit.customranks.ranks.RankType;
import tk.sherrao.bukkit.utils.command.CommandBundle;
import tk.sherrao.bukkit.utils.command.SherCommand;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class JumpCommand extends SherCommand {
    
    protected DataWatcher data;
    protected List<UUID> activePlayers;
    
    public JumpCommand( SherPlugin pl ) {
        super( "jump", pl );
    
        this.data = ((CustomRanks) pl).getDataWatcher();
        this.activePlayers = new ArrayList<UUID>();
        
    }

    @SuppressWarnings( "deprecation" )
    @Override
    protected void onExecute( CommandBundle bundle ) {
        if( bundle.isSenderPlayer() ) {
            Player player = bundle.player();
            if( data.containsRankfor( player ) ) {
                if( data.getRankFor( player ) == RankType.SHAMAN ||
                        data.getRankFor( player ) == RankType.NECRO || 
                        data.getRankFor( player ) == RankType.SORCERER ) {
                            
                    if( !activePlayers.contains( player.getUniqueId() ) ) {
                        activePlayers.add( player.getUniqueId() );
                        player.addPotionEffect( new PotionEffect( PotionEffectType.JUMP, 12000, 1, false ) );
                        player.sendMessage( config.getString( "messages.effect.jump-active" ) );
                        player.playSound( player.getLocation(), config.getSound( "sounds.command.success.jump-active" ), 
                                1.0F, 1.0F );                       
                    
                    } else {
                        player.removePotionEffect( PotionEffectType.JUMP );
                        player.sendMessage( config.getString( "messages.effect.jump-deactive" ) );
                        player.playSound( player.getLocation(), config.getSound( "sounds.command.success.jump-deactive" ), 
                                1.0F, 1.0F );
                    
                    }
                    
                } else
                    bundle.sendMessage( config.getString( "messages.effect.dont-have-required-rank" ) );
                
            } else
                bundle.sendMessage( config.getString( "messages.rank.no-rank" ) );
                
        } else
            bundle.sendMessage( config.getString( "messages.command.sender-is-console" ) );
    
    }
    
}