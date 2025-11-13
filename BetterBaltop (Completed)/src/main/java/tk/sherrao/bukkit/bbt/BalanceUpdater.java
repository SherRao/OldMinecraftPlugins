package tk.sherrao.bukkit.bbt;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.UUID;
import java.util.stream.Collectors;

import com.earth2me.essentials.Essentials;
import com.earth2me.essentials.User;

import tk.sherrao.bukkit.utils.plugin.SherPluginFeature;
import tk.sherrao.utils.TimeUtils;

public class BalanceUpdater extends SherPluginFeature {
	
	private final class Lock {}
	private final Object lock = new Lock();
	
	protected Essentials ess;
	protected Map<User, Integer> balances;
	protected int timeout;
	protected long lastUpdate;
	protected int totalMoney;
	
	public BalanceUpdater( BetterBaltop pl ) {
		super(pl);
		
		this.ess = pl.getEss();
		this.balances = Collections.synchronizedMap( new HashMap<>() );
		this.timeout = config.getInt( "baltop-command.update-delay" ) * 1000;
	
	}

	public void tryUpdate() {
		synchronized( lock ) {
			if( !TimeUtils.isTimedOut( lastUpdate, timeout ) )
				return;
			
			lastUpdate = System.currentTimeMillis();
			totalMoney = 0;
			for( UUID id : ess.getUserMap().getAllUniqueUsers() ) {
				if( id == null )
					continue;
				
				User user = ess.getUserMap().getUser(id);
				BigDecimal money = user.getMoney();
				totalMoney += money.intValue();
				balances.put( user, money.intValue() );
			
			}
			
			balances = balances.entrySet().stream()
		              .sorted( Entry.comparingByValue( Collections.reverseOrder() ) )
		              .collect( Collectors.toMap( Map.Entry::getKey, Map.Entry::getValue, (e1, e2) -> e1, LinkedHashMap::new ) );
			
		}
	}
	
	public Map<User, Integer> getBalances() {
		return balances;
	
	}
	
	public Integer getTotalMoney() {
		synchronized( lock ) { return totalMoney; }
		
	}

}