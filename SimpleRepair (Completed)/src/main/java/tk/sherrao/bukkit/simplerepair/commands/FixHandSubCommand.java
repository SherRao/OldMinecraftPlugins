package tk.sherrao.bukkit.simplerepair.commands;

import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.concurrent.TimeUnit;

import tk.sherrao.bukkit.simplerepair.DataWatcher;
import tk.sherrao.bukkit.simplerepair.SimpleRepair;
import tk.sherrao.bukkit.simplerepair.hooks.EconomyHook;
import tk.sherrao.bukkit.utils.command.CommandBundle;
import tk.sherrao.bukkit.utils.command.SherSubCommand;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class FixHandSubCommand extends SherSubCommand {
    
    protected EconomyHook economy;
    protected DataWatcher data;
    protected double cost;
    protected long cooldown;
    
    public FixHandSubCommand( SherPlugin pl ) {
        super( "hand", pl );
    
        this.economy = ((SimpleRepair) pl).getEconomy();
        this.data = ((SimpleRepair) pl).getDataWatcher();
        this.cost = config.getDouble( "repair.cost.hand" );
        this.cooldown = config.getLong( "repair.cooldown.hand" ) * 1000L;
        
    }
    
    @SuppressWarnings( "deprecation" )
    @Override
    public void onExecute( CommandBundle bundle ) {
        if( bundle.hasPermission( "simplerepair.fix.hand" ) || bundle.player().isOp() ) {
            Player player = bundle.player();            
            if( cost == -1 || economy.hasFunds( player, cost )) {
                if( cooldown == -1 || !data.containsCooldown_FIX_HAND( player ) ||  data.getCooldown_FIX_HAND( player ) <= System.currentTimeMillis() - cooldown ) {
                    ItemStack item = player.getInventory().getItemInHand();
                    Material material = item.getType();
                    if( material.isBlock() || material == Material.AIR || material.getMaxDurability() == 0 || material.isEdible() || material == Material.POTION || material == Material.MONSTER_EGG )  {
                        bundle.sendMessage( config.getString( "messages.repair.item-not-repairable" ) );
                        bundle.playSound( config.getSound( "sounds.command.failure.repair-hand" ) );
                        return;
                        
                    }
                    
                    if( item.getDurability() == 0 ) {
                        bundle.sendMessage( config.getString( "messages.repair.item-already-max-dura" ) ); 
                        bundle.playSound( config.getSound( "sounds.command.failure.repair-hand" ) );
                        return;
                        
                    }
                     
                    data.addCooldown_FIX_HAND( player );
                    item.setDurability( (short) 0 );
                    if( cost != -1 )
                        economy.removeMoneyFrom( player, cost );
                    bundle.playSound( config.getSound( "sounds.command.success.repair-hand" ) );
                    bundle.sendMessage( config.getString( "messages.repair.item-repaired-hand" )
                            .replace( "[item-name]", item.getItemMeta().hasDisplayName() ? item.getItemMeta().getDisplayName() : item.getType().toString().toLowerCase().replace( "_", " " ) ));
                    
                    
                } else {
                    bundle.playSound( config.getSound( "sounds.command.failure.repair-hand" ) );
                    bundle.sendMessage( parseTime( (data.getCooldown_FIX_HAND( player ) + cooldown) 
                            - System.currentTimeMillis() ));
                    
                }
                
            } else {
                bundle.playSound( config.getSound( "sounds.command.failure.repair-hand" ) );
                bundle.sendMessage( config.getString( "messages.repair.no-money" )
                        .replace( "[cost]", Double.toString( cost ))
                        .replace( "[amount-needed]", Double.toString( cost - economy.getBalanceOf( player ) )));
           
            }
            
        } else {
            bundle.sendMessage( config.getString( "messages.command.no-perms" ) );
            bundle.playSound( config.getSound( "sounds.command.failure.repair-hand" ) );
     
        }
    }
    
    private String parseTime( long remainingTime ) {
        long days = TimeUnit.MILLISECONDS.toDays( remainingTime );
        remainingTime -= TimeUnit.DAYS.toMillis( days );
        
        long hours = TimeUnit.MILLISECONDS.toHours( remainingTime );
        remainingTime -= TimeUnit.HOURS.toMillis( hours );
        
        long minutes = TimeUnit.MILLISECONDS.toMinutes( remainingTime );
        remainingTime -= TimeUnit.MINUTES.toMillis( minutes );
        
        long seconds = TimeUnit.MILLISECONDS.toSeconds( remainingTime );
        String time = config.getString( "messages.cooldown.time-format" )
                .replace( "[d]", Long.toString( days )  )
                .replace( "[h]", Long.toString( hours )  )
                .replace( "[m]", Long.toString( minutes )  )
                .replace( "[s]", Long.toString( seconds )  );

        return config.getString( "messages.cooldown.fix-hand" )
                .replace( "[remaining-time]", time );
        
    }

}