package tk.sherrao.bukkit.blacklist.data;

import java.util.UUID;

public class BlacklistEntry {

	protected final UUID id;
	protected final String ip;
	protected final long bannedOn;
	
	public BlacklistEntry( final UUID id, final String ip, final long bannedOn ) {
		this.id = id;
		this.ip = ip;
		this.bannedOn = bannedOn;
		
	}
	
	public UUID getId() {
		return id;
		
	}
	
	public String getIp() {
		return ip;
		
	}
	
	public Long getBlacklistDate() {
		return bannedOn;
		
	}
	
}