package tk.sherrao.bukkit.mhv.events;

import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.entity.PlayerDeathEvent;

import tk.sherrao.bukkit.mhv.MineHavocKits;
import tk.sherrao.bukkit.mhv.UserDataManager;
import tk.sherrao.bukkit.utils.plugin.SherEventListener;

public class PlayerPvPListener extends SherEventListener {

	protected UserDataManager udm;
	protected int moneyPerKill;

	protected String killedMsg;
	protected Sound killedSound;
	
	public PlayerPvPListener( MineHavocKits pl ) {
		super(pl);
		
		this.udm = pl.getUDM();
		this.moneyPerKill = config.getInt( "coins.money-per-kill" );
		
		this.killedMsg = config.getString( "coins.killed-player-msg" );
		this.killedSound = config.getSound( "coins.killed-player-sound" );

	}
	
	@EventHandler( priority = EventPriority.HIGH )
	public void onPlayerPvP( PlayerDeathEvent event ) {
		if( !( event.getEntity().getKiller() instanceof Player ) ) 
			return;
			
		Player victim = (Player) event.getEntity();
		Player killer = victim.getKiller();
		udm.addToBalance( killer, moneyPerKill );
		killer.playSound( killer.getLocation(), killedSound, 1F, 1F );
		killer.sendMessage( killedMsg
				.replace( "[earned]", String.valueOf( moneyPerKill ) )
				.replace( "[balance]", String.valueOf( udm.getBalanceOf( killer ) ) )
				.replace( "[killed]", victim.getDisplayName() ) );
		
	}
	
}