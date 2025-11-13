package tk.sherrao.bukkit.simplerepair.commands;

import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;

import java.util.concurrent.TimeUnit;

import tk.sherrao.bukkit.simplerepair.DataWatcher;
import tk.sherrao.bukkit.simplerepair.SimpleRepair;
import tk.sherrao.bukkit.simplerepair.hooks.EconomyHook;
import tk.sherrao.bukkit.utils.command.CommandBundle;
import tk.sherrao.bukkit.utils.command.SherSubCommand;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class FixAllSubCommand extends SherSubCommand {
    
    protected EconomyHook economy;
    protected DataWatcher data;
    protected double cost;
    protected long cooldown;
    
    protected int repairedItems;
    
    public FixAllSubCommand( SherPlugin pl ) {
        super( "all", pl );
    
        this.economy = ((SimpleRepair) pl).getEconomy();
        this.data = ((SimpleRepair) pl).getDataWatcher();
        this.cost = config.getDouble( "repair.cost.all" );
        this.cooldown = config.getLong( "repair.cooldown.all" ) * 1000L;
        
        
    }
    
    @SuppressWarnings( "deprecation" )
    @Override
    public void onExecute( CommandBundle bundle ) {
        if( bundle.hasPermission( "simplerepair.fix.all" ) || bundle.player().isOp() ) {
            Player player = bundle.player();
            if( cost == -1 || economy.hasFunds( player, cost ) ) {
                if( cooldown == -1 || !data.containsCooldown_FIX_ALL( player ) || data.getCooldown_FIX_ALL( player ) <= System.currentTimeMillis() - cooldown ) {
                    repairedItems = 0;
                    PlayerInventory inv = player.getInventory();
                    for( ItemStack item : inv ) 
                        tryRepair( item );
                    
                    tryRepair( inv.getHelmet() );
                    tryRepair( inv.getChestplate() );
                    tryRepair( inv.getLeggings() );
                    tryRepair( inv.getBoots() );
                    if( repairedItems > 0 ) {
                        data.addCooldown_FIX_ALL( player );
                        if( cost != -1 )
                            economy.removeMoneyFrom( player, cost );
                        bundle.playSound( config.getSound( "sounds.command.success.repair-all" ) );
                        bundle.sendMessage( config.getString( "messages.repair.item-repaired-all" )
                                .replace( "[item-amount]", Integer.toString( repairedItems ) ));                

                    } else {
                        bundle.playSound( config.getSound( "sounds.command.failure.repair-all" ) );
                        bundle.sendMessage( config.getString( "messages.repair.no-items-repaired" ) );
                        
                    }
                } else {
                    bundle.playSound( config.getSound( "sounds.command.failure.repair-all" ) );
                    bundle.sendMessage(  parseTime( (data.getCooldown_FIX_ALL( player ) + cooldown) 
                            - System.currentTimeMillis() ));

                }
                
            } else {
                bundle.playSound( config.getSound( "sounds.command.failure.repair-all" ) );
                bundle.sendMessage( config.getString( "messages.repair.no-money" )
                        .replace( "[cost]", Double.toString( cost ))
                        .replace( "[amount-needed]", Double.toString( cost - economy.getBalanceOf( player ) )));
           
            }
            
        } else {
            bundle.sendMessage( config.getString( "messages.command.no-perms" ) );
            bundle.playSound( config.getSound( "sounds.command.failure.repair-all" ) );
     
        }
    }
    
    private void tryRepair( ItemStack item ) {
        if( item == null || item.getType().isBlock() || item.getType() == Material.AIR || item.getDurability() == 0 || item.getType().isEdible() || item.getType() == Material.POTION || item.getType() == Material.MONSTER_EGG  )
            return;
            
        item.setDurability( (short) 0 );
        repairedItems++;
        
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

        return config.getString( "messages.cooldown.fix-all" )
                .replace( "[remaining-time]", time );
        
    }
    
}