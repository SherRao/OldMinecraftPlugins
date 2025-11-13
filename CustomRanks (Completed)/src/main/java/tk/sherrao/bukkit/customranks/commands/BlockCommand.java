package tk.sherrao.bukkit.customranks.commands;

import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.concurrent.TimeUnit;

import tk.sherrao.bukkit.customranks.CustomRanks;
import tk.sherrao.bukkit.customranks.DataWatcher;
import tk.sherrao.bukkit.customranks.ranks.RankType;
import tk.sherrao.bukkit.utils.command.CommandBundle;
import tk.sherrao.bukkit.utils.command.SherCommand;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class BlockCommand extends SherCommand  {
    
    protected DataWatcher data;
    protected long cooldown;
    
    public BlockCommand( SherPlugin pl ) {
        super( "block", pl );
        
        this.data = ((CustomRanks) pl).getDataWatcher();
        this.cooldown = TimeUnit.HOURS.toMillis(2) + TimeUnit.MINUTES.toMillis(10);
        
    }

    @SuppressWarnings( "deprecation" )
    @Override
    protected void onExecute( CommandBundle bundle ) { 
        if( bundle.isSenderPlayer() ) {
            Player player = bundle.player();
            if( data.containsRankfor( player ) ) {
                if( data.getRankFor( player ) == RankType.TROOPER ||
                        data.getRankFor( player ) == RankType.CULTIVATOR || 
                        data.getRankFor( player ) == RankType.SORCERER ) {
                            
                    if( !data.containsCooldownFor( player, "block" ) || data.getCooldownFor( player, "block" ) <= System.currentTimeMillis() - cooldown ) {
                        data.addCooldownFor( player, "block", System.currentTimeMillis() );
                        player.addPotionEffect( new PotionEffect( PotionEffectType.DAMAGE_RESISTANCE, 12000, 0, false ) );
                        player.sendMessage( config.getString( "messages.effect.effect-received" ) );
                        player.playSound( player.getLocation(), config.getSound( "sounds.command.success.block" ), 
                                1.0F, 1.0F );                       
                    
                    } else {
                        long timeLeft = ( (data.getCooldownFor( player, "block" ) + cooldown) - System.currentTimeMillis() );                   
                        player.sendMessage( ((CustomRanks) pl).formatEffectCooldown( timeLeft ) );
                        player.playSound( player.getLocation(), config.getSound( "sounds.command.failure.block" ), 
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