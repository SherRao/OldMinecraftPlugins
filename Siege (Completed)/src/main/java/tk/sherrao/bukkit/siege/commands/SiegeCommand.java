package tk.sherrao.bukkit.siege.commands;

import org.bukkit.Sound;

import tk.sherrao.bukkit.siege.Siege;
import tk.sherrao.bukkit.utils.command.CommandBundle;
import tk.sherrao.bukkit.utils.command.SherCommand;
import tk.sherrao.bukkit.utils.command.SherSubCommand;

public class SiegeCommand extends SherCommand {

	protected SherSubCommand baseCmd, coreCmd, bossCmd, lootCmd, scheduleCmd, helpCmd, topCmd;
	protected String noPermsMsg, usageMsg, consoleMsg;
	protected Sound noPermsSound, usageSound;
	
	public SiegeCommand( Siege pl ) {
		super( "siege", pl );
		
		this.baseCmd = new SiegeBaseSubCommand( pl );
		this.coreCmd = new SiegeCoreSubCommand( pl );
		this.bossCmd = new SiegeBossSubCommand( pl );
		this.lootCmd = new SiegeLootSubCommand( pl );
		this.scheduleCmd = new SiegeScheduleSubCommand( pl );
		this.topCmd = new SiegeTopSubCommand( pl );
		
		this.noPermsMsg = pl.getMessagesConfig().getString( "commands.no-perm" );
		this.usageMsg = pl.getMessagesConfig().getString( "commands.help" );
		this.consoleMsg = pl.getMessagesConfig().getString( "commands.console-executed" );
	
		this.noPermsSound = pl.getSoundsConfig().getSound( "commands.no-perm" );
		this.usageSound = pl.getSoundsConfig().getSound( "commands.help" );

	}

	@Override
	protected void onExecute( CommandBundle bundle ) {
		if( bundle.isPlayer() ) {
			if( bundle.hasArgs() ) {
				if( bundle.argsMoreThan(1) ) {
					switch( bundle.argAt(0).toLowerCase() ) {
						case "base":
							bundle.message( "case" );
							if( bundle.hasOpPermission( "siege.op.base" ) )
								baseCmd.onExecute( bundle );
							
							else
								bundle.messageSound( noPermsMsg, noPermsSound );
							
							break;
						
						case "core":
							if( bundle.hasOpPermission( "siege.op.core" ) )
								coreCmd.onExecute( bundle );
							
							else
								bundle.messageSound( noPermsMsg, noPermsSound );
							
							break;
						
						case "boss":
							if( bundle.hasOpPermission( "siege.op.boss" ) )
								bossCmd.onExecute( bundle );
							
							else
								bundle.messageSound( noPermsMsg, noPermsSound );
							
							break;
						
						case "loot":
							if( bundle.hasOpPermission( "siege.op.loot" ) )
								lootCmd.onExecute( bundle );
							
							else
								bundle.messageSound( noPermsMsg, noPermsSound );
							
							break;
							
						case "help":
							if( bundle.hasOpPermission( "siege.op.help" ) )
								helpCmd.onExecute( bundle );
							
							else
								bundle.messageSound( noPermsMsg, noPermsSound );
							break;
							
						case "top":
						case "leaderboard":
						case "leader":
							if( bundle.hasOpPermission( "siege.op.top" ) )
								topCmd.onExecute( bundle ) ;
							
							else
								bundle.messageSound( noPermsMsg, noPermsSound );
							
							break;
							
						case "schedule":
							if( bundle.hasOpPermission( "siege.op.schedule" ) )
								scheduleCmd.onExecute( bundle );
							
							else
								bundle.messageSound( noPermsMsg, noPermsSound );
							break;
							
							
					}
					
				} else 
					bundle.messageSound( usageMsg.replace( "[alias]", bundle.alias ), usageSound );
				
			} else 
				bundle.messageSound( usageMsg.replace( "[alias]", bundle.alias ), usageSound );
			 
		} else
			bundle.message( consoleMsg );
		
	}

}