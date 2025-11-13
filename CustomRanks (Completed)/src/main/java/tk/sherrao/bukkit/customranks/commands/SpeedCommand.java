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

public class SpeedCommand extends SherCommand {
    
    protected DataWatcher data;
    protected long cooldown;
    
    public SpeedCommand( SherPlugin pl ) {
        super( "speed", pl );
    
        this.data = ((CustomRanks) pl).getDataWatcher();
        this.cooldown = TimeUnit.HOURS.toMillis(2) + TimeUnit.MINUTES.toMillis(20);
        
    }

    @SuppressWarnings( "deprecation" )
    @Override
    protected void onExecute( CommandBundle bundle ) {
        if( bundle.isSenderPlayer() ) {
            Player player = bundle.player();
            if( data.containsRankfor( player ) ) {
                if( data.getRankFor( player ) == RankType.SORCERER ||
                        data.getRankFor( player ) == RankType.SOLDIER || 
                        data.getRankFor( player ) == RankType.PLANTER ) {
                    
                    if( !data.containsCooldownFor( player, "speed" ) || data.getCooldownFor( player, "speed" ) <= System.currentTimeMillis() - cooldown ) {
                        data.addCooldownFor( player, "speed", System.currentTimeMillis() );
                        player.addPotionEffect( new PotionEffect( PotionEffectType.SPEED, 24000, 0, false ) );
                        player.sendMessage( config.getString( "messages.effect.effect-received" ) );
                        player.playSound( player.getLocation(), config.getSound( "sounds.command.success.speed" ), 
                                1.0F, 1.0F );                       
                    
                    } else {
                        long timeLeft = ( (data.getCooldownFor( player, "speed" ) + cooldown) - System.currentTimeMillis() );                   
                        player.sendMessage( ((CustomRanks) pl).formatEffectCooldown( timeLeft ) );
                        player.playSound( player.getLocation(), config.getSound( "sounds.command.failure.speed" ), 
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
