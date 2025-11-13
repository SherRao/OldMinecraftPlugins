package tk.sherrao.bukkit.mhv.commands;

import org.bukkit.Sound;
import org.bukkit.entity.Player;

import tk.sherrao.bukkit.mhv.MineHavocKits;
import tk.sherrao.bukkit.mhv.UserDataManager;
import tk.sherrao.bukkit.utils.command.CommandBundle;
import tk.sherrao.bukkit.utils.command.SherCommand;

public class CoinsCommand extends SherCommand {

	protected UserDataManager udm;
	
	protected String notAPlayerMsg, balanceCheckMsg;
	protected Sound notAPlayerSound, balanceCheckSound;
	
	public CoinsCommand( MineHavocKits pl ) {
		super( "coins", pl );
	
		this.udm = pl.getUDM();

		this.balanceCheckMsg = config.getString( "coins.balance-check-msg" );
		this.balanceCheckSound = config.getSound( "coins.balance-check-sound" );

	}
	
	@Override
	public void onExecute( CommandBundle cmd ) {
		if( cmd.isPlayer() ) {
			int balance = udm.getBalanceOf( (Player) cmd.sender );
			cmd.messageSound( balanceCheckMsg.replace( "[balance]", String.valueOf( balance ) ), balanceCheckSound );
			
		} else
			cmd.messageSound( notAPlayerMsg, notAPlayerSound );
		
	}
	
}