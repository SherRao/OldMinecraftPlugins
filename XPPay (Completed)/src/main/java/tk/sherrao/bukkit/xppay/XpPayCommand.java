package tk.sherrao.bukkit.xppay;

import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.entity.Player;

import tk.sherrao.bukkit.utils.command.CommandBundle;
import tk.sherrao.bukkit.utils.command.SherCommand;

public class XpPayCommand extends SherCommand {

	protected String wrongCmdUsageMsg, noNumberSpecifiedMsg, invalidPlayerMsg, 
			invalidNumberMsg, notEnoughMoneyMsg, moneySentMsg, moneyReceivedMsg, notPlayerMsg;
	
	protected Sound wrongCmdUsageSound, noNumberSpecifiedSound, invalidPlayerSound, 
			invalidNumberSound, notEnoughMoneySound, moneySentSound, moneyReceivedSound;
	
	public XpPayCommand( XpPay pl ) {
		super( "xppay", pl );
	
		this.wrongCmdUsageMsg = config.getString( "messages.wrong-command-usage" );
		this.noNumberSpecifiedMsg = config.getString( "messages.no-number-specified" );
		this.invalidPlayerMsg = config.getString( "messages.not-a-player" );
		this.invalidNumberMsg = config.getString( "messages.not-a-number" );
		this.notEnoughMoneyMsg = config.getString( "messages.not-enough-xp" );
		this.moneySentMsg = config.getString( "messages.xp-sent" );
		this.moneyReceivedMsg = config.getString( "messages.xp-received" );
		this.notPlayerMsg = config.getString( "messages.command-from-console" );
		
		this.wrongCmdUsageSound = config.getSound( "sounds.wrong-command-usage" );
		this.noNumberSpecifiedSound = config.getSound( "sounds.no-number-specified" );
		this.invalidPlayerSound = config.getSound( "sounds.not-a-player" );
		this.invalidNumberSound = config.getSound( "sounds.not-a-number" );
		this.notEnoughMoneySound = config.getSound( "sounds.not-enough-xp" );
		this.moneySentSound = config.getSound( "sounds.xp-sent" );
		this.moneyReceivedSound = config.getSound( "sounds.xp-received" );
		
	}

	@Override
	protected void onExecute( CommandBundle bundle ) {
		if( bundle.isPlayer() ) {
			if( bundle.hasArgs() )
				tryPay( bundle );
				
			else
				bundle.messageSound( wrongCmdUsageMsg, wrongCmdUsageSound );
			
		} else 
			bundle.message( notPlayerMsg );
		
	}
	
	private void tryPay( CommandBundle bundle ) {
		if( !bundle.argsMoreThan(1) ) {
			bundle.messageSound( wrongCmdUsageMsg, wrongCmdUsageSound );
			
		} else {
			Player sender = (Player) bundle.sender;
			String playername = bundle.argAt(0);
			Player player = Bukkit.matchPlayer( playername ).get(0);
			if( player == null )
				bundle.messageSound( invalidPlayerMsg.replace( "[input]", playername ), invalidPlayerSound );
				
			else {
				try {
					int payment = Integer.valueOf( bundle.argAt(1) );
					if( sender.getTotalExperience() < payment ) {
						bundle.messageSound( notEnoughMoneyMsg, notEnoughMoneySound );
						
					} else {
						int senderXP = sender.getTotalExperience() - payment;
					    sender.setTotalExperience( senderXP );
					    sender.setLevel(0);
					    sender.setExp(0);
                        for( ;senderXP > sender.getExpToLevel(); ) {
                        	senderXP -= sender.getExpToLevel();
                        	sender.setLevel( sender.getLevel() + 1 );
                        
                        }
                        
                        float xp = (float) senderXP / (float) sender.getExpToLevel();
                        sender.setExp( xp );
						sender.sendMessage( moneySentMsg.replace( "[xp]", String.valueOf( payment ) )
								.replace( "[player]", playername ) );
						sender.playSound( sender.getLocation(), moneySentMsg, 1F, 1F );
						
						
						int playerXP = player.getTotalExperience() + payment;
					    player.setLevel(0);
					    player.setExp(0);
					    player.setTotalExperience( playerXP );
					    for( ;playerXP > player.getExpToLevel(); ) {
                        	playerXP -= player.getExpToLevel();
                        	player.setLevel( player.getLevel() + 1 );
                        
                        }
                        
                        float xp1 = (float) playerXP / (float) player.getExpToLevel();
                        player.setExp( xp1 );
						player.sendMessage( moneyReceivedMsg.replace( "[xp]", String.valueOf( payment ) )
								.replace( "[player]", sender.getName() ) );
						player.playSound( player.getLocation(), moneyReceivedSound, 1F, 1F );
						
					}
					
				} catch( NumberFormatException e ) { bundle.messageSound( invalidNumberMsg, invalidNumberSound ); }
				
			}
		}
	}

}