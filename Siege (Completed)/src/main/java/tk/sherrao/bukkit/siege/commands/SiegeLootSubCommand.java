package tk.sherrao.bukkit.siege.commands;

import tk.sherrao.bukkit.siege.Siege;
import tk.sherrao.bukkit.utils.command.CommandBundle;
import tk.sherrao.bukkit.utils.command.SherSubCommand;

public class SiegeLootSubCommand extends SherSubCommand {

	public SiegeLootSubCommand( Siege pl ) {
		super( "loot", pl );
		
	}

	@Override
	public void onExecute( CommandBundle bundle ) {}

}
