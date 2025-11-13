package tk.sherrao.bukkit.paracodes.commands;

import java.util.List;

import org.bukkit.Sound;

import tk.sherrao.bukkit.paracodes.ParadiseCodes;
import tk.sherrao.bukkit.paracodes.code.Code;
import tk.sherrao.bukkit.paracodes.code.CodeManager;
import tk.sherrao.bukkit.utils.command.CommandBundle;
import tk.sherrao.bukkit.utils.command.SherSubCommand;

public class CodeRedeemSubCommand extends SherSubCommand {

	protected CodeManager cm;
	
	protected String codeRedemtionSuccessMsg, codeRedemtionFailureMsg, wrongCommandUsageMsg;
	protected Sound codeRedemtionSuccessSound, codeRedemtionFailureSound, wrongCommandUsageSound;
	
	public CodeRedeemSubCommand( ParadiseCodes pl ) {
		super( "redeem", pl );
		
	}
	
	@Override
	public void onExecute( CommandBundle bundle ) {
		if( bundle.argsMoreThan(1) ) {
			String redemtionCode = bundle.argAt(2);
			if( cm.containsCode( redemtionCode ) ) {
				@SuppressWarnings( "unused" )
				Code code = cm.updateCode( redemtionCode );

			} else
				bundle.messageSound( codeRedemtionFailureMsg.replace( "[code]", redemtionCode ), codeRedemtionFailureSound );
			
		} else
			bundle.messageSound( wrongCommandUsageMsg.replace( "[command]", bundle.alias ), wrongCommandUsageSound );
			
	}
	
	@Override
	public List<String> onTab( CommandBundle bundle ) {
		return CommandBundle.EMPTY_LIST;
		
	}
	
}