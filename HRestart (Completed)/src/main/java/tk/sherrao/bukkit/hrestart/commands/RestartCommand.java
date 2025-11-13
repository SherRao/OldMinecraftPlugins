package tk.sherrao.bukkit.hrestart.commands;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import tk.sherrao.bukkit.hrestart.HRestart;
import tk.sherrao.bukkit.utils.command.CommandBundle;
import tk.sherrao.bukkit.utils.command.SherCommand;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;
import tk.sherrao.bukkit.utils.plugin.SherTask;
import tk.sherrao.utils.strings.StringTime;

@SuppressWarnings( "deprecation" )
public class RestartCommand extends SherCommand {
    
    protected SherTask autoTicker, restartTicker, maintainTicker;

    protected CommandSender lastExecutor;
    protected boolean alreadyExecuted;
    
    protected List<String> helpMenu;
    protected StringTime restartTime;
    protected long timeInited;
    protected String mode;
    
    public RestartCommand( SherPlugin pl ) {
        super( "hrestart", pl );
    
        this.autoTicker = ((HRestart) pl).getAutoTickerTask();
        this.restartTicker = ((HRestart) pl).getRestartTask();
        this.maintainTicker = ((HRestart) pl).getMaintainanceTask();

        this.helpMenu = config.getStringList( "help-menu" );
        this.restartTime = new StringTime().setFormat( "[h] hour(s), [m] minute(s), and [s] second(s)" );
        
    }
    
    @Override
    public void onExecute( CommandBundle bundle ) {
        if( bundle.hasArgs() ) {
            if( bundle.argAt(0).contains( "m" ) ) {
                if( bundle.hasPermission( "hrestart.maintainance-mode" ) ) {
                    String timeRemaining;
                    if( !alreadyExecuted ) {
                        timeRemaining = restartTime.setMillis( TimeUnit.SECONDS.toMillis( 
                                config.getInt( "timings.maintainance-restart-after" )) ).toString();
                        
                        autoTicker.cancel();
                        pl.registerAsyncRepeatingTask( maintainTicker, 1L, 1L );
                        bundle.playSound( config.getSound( "sounds.command.success.restart-maintainance" ) );
                        bundle.sendMessage( config.getString( "messages.command.success.restart-maintainance" )
                                .replace( "[restart-time]", timeRemaining ) );
                    
                        this.lastExecutor = bundle.sender();
                        this.alreadyExecuted = true;
                        this.mode = "maintainance";
                        this.timeInited = System.currentTimeMillis();
                        
                    } else {
                        timeRemaining = restartTime.setMillis( (timeInited + TimeUnit.SECONDS.toMillis( 
                                config.getInt( "timings.maintainance-restart-after" ))) - System.currentTimeMillis() ).toString();
                        bundle.playSound( config.getSound( "sounds.command.failure.restart-maintainance" ) );
                        bundle.sendMessage( config.getString( "messages.command.failure.restart-maintainance" )
                                .replace( "[restart-time]", timeRemaining )
                                .replace( "[executor]", lastExecutor.getName() ) 
                                .replace( "[mode]", mode ) );
                    }
                    
                } else {
                    bundle.sendMessage( config.getString( "messages.command.no-perms" ) );
                    bundle.playSound( config.getSound( "sounds.command.failure.restart-maintainance" ) );
                }
                
                
            } else if( bundle.argAt(0).contains( "r" ) ) {
                if( bundle.hasPermission( "hrestart.regular-mode" ) ) {
                    String timeRemaining;
                    if( !alreadyExecuted ) {
                        timeRemaining = restartTime.setMillis( TimeUnit.SECONDS.toMillis( 
                                config.getInt( "timings.manual-restart-after" )) ).toString();
                        
                        autoTicker.cancel();
                        pl.registerAsyncRepeatingTask( restartTicker, 1L, 1L );
                        bundle.playSound( config.getSound( "sounds.command.success.restart-regular" ) );
                        bundle.sendMessage( config.getString( "messages.command.success.restart-regular" )
                                .replace( "[restart-time]", timeRemaining ) );
                    
                        this.lastExecutor = bundle.sender();
                        this.alreadyExecuted = true;
                        this.mode = "regular";
                        this.timeInited = System.currentTimeMillis();

                    } else {
                        timeRemaining = restartTime.setMillis( (timeInited + TimeUnit.SECONDS.toMillis( 
                                config.getInt( "timings.manual-restart-after" ))) - System.currentTimeMillis() ).toString();
                        bundle.playSound( config.getSound( "sounds.command.failure.restart-regular" ) );
                        bundle.sendMessage( config.getString( "messages.command.failure.restart-regular" )
                                .replace( "[restart-time]", timeRemaining )
                                .replace( "[executor]", lastExecutor.getName() )
                                .replace( "[mode]", mode ) );
                    }
                    
                } else {
                    bundle.sendMessage( config.getString( "messages.command.no-perms" ) );
                    bundle.playSound( config.getSound( "sounds.command.failure.restart-regular" ) );
                }
                
            } else if( bundle.argAt(0).contains( "h" ) ) {
                if( bundle.hasPermission( "hrestart.help" ) ) {
                    outHelp( bundle.sender(), bundle.alias() );
                    bundle.playSound( config.getSound( "sounds.command.success.help" ) );
                
                } else {
                    bundle.sendMessage( config.getString( "messages.command.no-perms" ) );
                    bundle.playSound( config.getSound( "sounds.command.failure.help" ) );
                }
                
            } else
                bundle.sendMessage( config.getString( "messages.command.wrong-command-usage" ) );
            
        } else 
            bundle.sendMessage( config.getString( "messages.command.wrong-command-usage" ) );
        
    }
    
    @Override
    public List<String> onTab( CommandBundle bundle ) {
        if( !bundle.hasArgs() )
            return super.asList( "regular", "maintainance" );
        
        else
            return super.EMPTY_LIST;
        
    }
    
    private void outHelp( CommandSender sender, String alias ) {
        String[] list = new String[ helpMenu.size() ];
        for( int i = 0; i < list.length; i++ )
            list[i] = helpMenu.get(i).replace( "[alias]", alias );
        
        sender.sendMessage( list );
        if( sender instanceof Player )
            ((Player) sender).playSound( ((Player) sender).getLocation(), 
                    config.getSound( "sounds.command.success.help" ), 1F, 1F );
        
    }
    
}