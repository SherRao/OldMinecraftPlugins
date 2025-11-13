package tk.sherrao.bukkit.duelplus.commands;

import java.util.Arrays;
import java.util.List;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;

import tk.sherrao.bukkit.duelplus.DuelPlus;
import tk.sherrao.bukkit.utils.command.CommandBundle;
import tk.sherrao.bukkit.utils.command.SherCommand;
import tk.sherrao.bukkit.utils.command.SherSubCommand;
import tk.sherrao.bukkit.utils.config.SherConfiguration;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class DuelCommand extends SherCommand {
    
	protected SherConfiguration lang;
	protected List<String> tab;
	
	protected SherSubCommand playerDuel, teamDuel, facDuel, helpDuel, acceptDuel, denyDuel;
    protected String msg_SenderIsConsole, msg_WrongCmdUsage, msg_NoPerms, msg_Reload_Success, msg_Reload_Failure, msg_NoPlayerSpecified;

    private String[] version;
    
    public DuelCommand( DuelPlus pl ) {
        super( "duel", pl );
    
        this.lang = pl.getLangFile();
        this.tab = Arrays.asList( "player", "1v1", "team", "2v2", "faction", "help", "reload", "version" );
        
        playerDuel = new DuelPlayerCommand(pl);
        teamDuel = new DuelTeamCommand(pl);
        facDuel = new DuelFactionCommand(pl);
        helpDuel = new DuelHelpCommand(pl);
        acceptDuel = new DuelAcceptCommand(pl);
        denyDuel = new DuelDenyCommand(pl);
        
        this.msg_SenderIsConsole = lang.getString( "general.sender-is-console" );
        this.msg_WrongCmdUsage = lang.getString( "general.wrong-command-usage" );
        this.msg_NoPerms = lang.getString( "general.no-perms" );
        this.msg_Reload_Success = lang.getString( "reload.success" );
        this.msg_Reload_Failure = lang.getString( "reload.failure" );
        this.msg_NoPlayerSpecified = lang.getString( "requests.error.no-player-specified" );
        
        this.version = new String[] {
                ChatColor.AQUA.toString() + ChatColor.UNDERLINE.toString() + "-{ DuelPlus - Developed by SherRao }-", 
                "",
                ChatColor.YELLOW.toString() + "\tRunning on CraftBukkit " + Bukkit.getBukkitVersion(),
                ChatColor.YELLOW.toString() + "\tPlugin Running SherBukkitAPI " + SherPlugin.API_VERSION };
        
    }
    
    private void reload( CommandBundle bundle ) {
    	try {
    		int loaded = ((DuelPlus) pl).getMapCache().resolveMaps();
            bundle.message( msg_Reload_Success
            		.replace( "[map]", String.valueOf( loaded ) )
            		.replace( "[executor]", bundle.sender.getName() ) );
            
            log.info( "Plugin Reloaded by " + bundle.sender.getName() + " with success!" );
            
        } catch( Exception e ) {
            bundle.message( msg_Reload_Failure );
            log.severe( "Plugin Reloaded by " + bundle.sender.getName() + " with failure!", e );
            
        }
    }
    
    private void version( CommandBundle bundle ) {
        bundle.message( version );

    }

    @Override
    protected void onExecute( CommandBundle bundle ) {
    	if( bundle.isPlayer() ) {
            if( bundle.hasArgs() ) {
                switch( bundle.argAt(0).toLowerCase().charAt(0) ) {
                    case 'p':
                    case '1':
                        if( bundle.hasPermission( "duelplus.duel.player" ) ) {
                            if( bundle.argsMoreThan(1) )
                            	playerDuel.onExecute( bundle );
                        
                            else
                            	bundle.message( msg_NoPlayerSpecified.replace( "[command]", bundle.alias ) );
                            
                        } else
                        	bundle.message( msg_NoPerms );
                        
                        break;
                        
                    case 't':
                    case '2':
                        if( bundle.hasPermission( "duelplus.duel.team" ) ) {
                            if( bundle.argsMoreThan(1) )
                            	teamDuel.onExecute( bundle );
                        
                            else
                            	bundle.message( msg_NoPlayerSpecified.replace( "[command]", bundle.alias ) );
                            
                        } else
                            bundle.message( msg_NoPerms );
                        
                        break;
                        
                    case 'f':
                        if( bundle.hasPermission( "duelplus.duel.faction" ) ) {
                        	if( bundle.argsMoreThan(1) )
                        		facDuel.onExecute( bundle );
                        
                        	else
                            	bundle.message( msg_NoPlayerSpecified.replace( "[command]", bundle.alias ) );
                        	
                        } else
                            bundle.message( msg_NoPerms );

                        break;
                        
                    case 'a':
                        if( bundle.hasPermission( "duelplus.duel.accept" ) ) {
                        	if( bundle.argsMoreThan(1) )
                        		acceptDuel.onExecute( bundle );
                        
                        	else
                            	bundle.message( msg_NoPlayerSpecified.replace( "[command]", bundle.alias ) );
                       
                        } else
                            bundle.message( msg_NoPerms );
                        
                        break;
                        
                    case 'd':
                    	if( bundle.hasPermission( "duelplus.duel.deny" ) ) {
                    		if( bundle.argsMoreThan(2) ) 
                    			denyDuel.onExecute( bundle );
                    	
                    		else
                    			bundle.message( msg_NoPlayerSpecified.replace( "[command]", bundle.alias ) );
                    	
                		} else
                    		bundle.message( msg_NoPerms );
                    	
                		break;
                		
                    case 'h':
                    case '?':
                        if( bundle.hasPermission( "duelplus.duel.help" ) )
                        	helpDuel.onExecute( bundle );
                     
                        else
                            bundle.message( msg_NoPerms );
                        break;
                        
                    case 'r':
                        if( bundle.hasPermission( "duelplus.reload" ) ) 
                            reload( bundle );
                    
                        else 
                            bundle.message( msg_NoPerms );
                        break;
                        
                    case 'v':
                        if( bundle.hasPermission( "duelplus.version" ) ) 
                            version( bundle );
                            
                        else
                            bundle.message( msg_NoPerms );
                        break;
                        
                    default:
                        bundle.message( msg_WrongCmdUsage.replace( "[command]", bundle.alias ) );
                        break;
                        
                }
                
            } else
                bundle.message( msg_WrongCmdUsage.replace( "[command]", bundle.alias ) );
            
        } else
            bundle.message( msg_SenderIsConsole );
        
    }
    
    @Override
    protected List<String> onTab( CommandBundle bundle ) {
    	if( bundle.args.length == 1 ) { 
    		switch( bundle.argAt(0).toLowerCase().toCharArray()[0] ) {
                case 'p':
                case '1':
                	return playerDuel.onTab( bundle );	
                    
                case 't':
                case '2':
                	return teamDuel.onTab( bundle );
                
                case 'f':
                    return facDuel.onTab( bundle );
                    
                case 'h':
                case '?':
                    return helpDuel.onTab( bundle );

                case 'a':
                    return acceptDuel.onTab( bundle );
                   
                default:
                    return CommandBundle.EMPTY_LIST;
                    
            }
    		
    	} else {
    		return tab;
    		
    	}
    	
    }

}