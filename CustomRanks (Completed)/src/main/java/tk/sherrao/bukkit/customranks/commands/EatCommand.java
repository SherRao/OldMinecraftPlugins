package tk.sherrao.bukkit.customranks.commands;

import org.bukkit.entity.Player;

import java.util.concurrent.TimeUnit;

import tk.sherrao.bukkit.customranks.CustomRanks;
import tk.sherrao.bukkit.customranks.DataWatcher;
import tk.sherrao.bukkit.customranks.ranks.RankType;
import tk.sherrao.bukkit.utils.command.CommandBundle;
import tk.sherrao.bukkit.utils.command.SherCommand;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class EatCommand extends SherCommand {
    
    protected DataWatcher data;
    protected long cooldown;
    
    public EatCommand( SherPlugin pl ) {
        super( "eat", pl );
        
        this.data = ((CustomRanks) pl).getDataWatcher();
        this.cooldown = TimeUnit.HOURS.toMillis(1);

    }

   @SuppressWarnings( "deprecation" )
   @Override
   public void onExecute( CommandBundle bundle ) {
       if( bundle.isSenderPlayer() ) {
           Player player = bundle.player();
           if( data.containsRankfor( player ) ) {
               if( data.getRankFor( player ) == RankType.WARLOCK ||
                       data.getRankFor( player ) == RankType.NECRO || 
                       data.getRankFor( player ) == RankType.SORCERER || 
                       data.getRankFor( player ) == RankType.HERO ||
                       data.getRankFor( player ) == RankType.HARVESTER ) {
                           
                   if( !data.containsCooldownFor( player, "eat" ) || data.getCooldownFor( player, "eat" ) <= System.currentTimeMillis() - cooldown ) {
                       data.addCooldownFor( player, "eat", System.currentTimeMillis() );
                       player.setFoodLevel( 20 );
                       player.sendMessage( config.getString( "messages.effect.effect-received" ) );
                       player.playSound( player.getLocation(), config.getSound( "sounds.command.success.eat" ), 
                               1.0F, 1.0F );                       
                   
                   } else {
                       long timeLeft = ( (data.getCooldownFor( player, "eat" ) + cooldown) - System.currentTimeMillis() );                   
                       player.sendMessage( ((CustomRanks) pl).formatEffectCooldown( timeLeft ) );
                       player.playSound( player.getLocation(), config.getSound( "sounds.command.failure.eat" ), 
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
