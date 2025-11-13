package tk.sherrao.bukkit.paracodes.commands;

import java.util.Arrays;
import java.util.List;

import org.bukkit.Sound;

import tk.sherrao.bukkit.paracodes.ParadiseCodes;
import tk.sherrao.bukkit.utils.command.CommandBundle;
import tk.sherrao.bukkit.utils.command.SherCommand;
import tk.sherrao.bukkit.utils.command.SherSubCommand;

public class CodeCommand extends SherCommand {

	protected SherSubCommand createCmd, removeCmd, redeemCmd;
	protected List<String> tab;
	
	protected String notAPlayerMsg;
	protected String wrongCommandUsageMsg, noPermsMsg;
	protected Sound wrongCommandUsageSound, noPermsSound;
	
	public CodeCommand( ParadiseCodes pl ) {
		super( "code", pl );
		
		this.createCmd = new CodeCreateSubCommand(pl);
		this.removeCmd = new CodeRemoveSubCommand(pl);
		this.redeemCmd = new CodeRedeemSubCommand(pl);
		this.tab = Arrays.asList( "create", "remove", "redeem" );
		
	}
	
	@Override
	public void onExecute( CommandBundle bundle ) {
		if( bundle.isPlayer() ) {
			if( bundle.hasArgs() ) {
				switch( bundle.argAt(0).toLowerCase() ) {
					case "create":
						if( bundle.hasPermission( "code.create" ) ) 
							createCmd.onExecute( bundle );
							
						else
							bundle.messageSound( noPermsMsg, noPermsSound );
						
						break;
						
					case "remove":
						if( bundle.hasPermission( "code.remove" ) ) 
							removeCmd.onExecute( bundle );
							
						else
							bundle.messageSound( noPermsMsg, noPermsSound );
						
						break;
						
					case "redeem":
						if( bundle.hasPermission( "code.redeem" ) ) 
							createCmd.onExecute( bundle );
							
						else
							bundle.messageSound( noPermsMsg, noPermsSound );
						
						break;
						
					default:
						bundle.messageSound( wrongCommandUsageMsg.replace( "[command]", bundle.alias ), wrongCommandUsageSound );
						break;
					
				}
				
			} else
				bundle.messageSound( wrongCommandUsageMsg.replace( "[command]", bundle.alias ), wrongCommandUsageSound );
			
			
		} else 
			bundle.message( notAPlayerMsg );
		
	}
	
	public List<String> onTab( CommandBundle bundle ) {
		if( !bundle.hasArgs() ) 
			return tab;
		
		else 
			return CommandBundle.EMPTY_LIST;
		
	}
	
}