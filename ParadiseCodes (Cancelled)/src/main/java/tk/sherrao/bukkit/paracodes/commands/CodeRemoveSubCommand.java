package tk.sherrao.bukkit.paracodes.commands;

import java.util.List;

import tk.sherrao.bukkit.paracodes.ParadiseCodes;
import tk.sherrao.bukkit.utils.command.CommandBundle;
import tk.sherrao.bukkit.utils.command.SherSubCommand;

public class CodeRemoveSubCommand extends SherSubCommand  {

	public CodeRemoveSubCommand( ParadiseCodes pl ) {
		super( "remove", pl );
		
	}
	
	@Override
	public void onExecute( CommandBundle bundle ) {}
	
	@Override
	public List<String> onTab( CommandBundle bundle ) {
		return CommandBundle.EMPTY_LIST;
		
	}
	
}