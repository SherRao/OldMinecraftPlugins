package tk.sherrao.bukkit.paracodes.code;

import org.bukkit.inventory.PlayerInventory;

public class Code {
	
	protected String name, code;
	protected PlayerInventory inv;
	protected int expiry, useLimit, used;
	protected long created;
	protected boolean valid;
	
	public Code( String name, String code, PlayerInventory inventory, int expiry, int useLimit ) {
		this.name = name;
		this.code = code;
		this.inv = inventory;
		this.expiry = expiry;
		this.useLimit = useLimit;
		this.created = System.currentTimeMillis();
		this.valid = true;
		
	}
	
	public void incUsedAmount() {
		used++;
		
	}
	
	public void setInvalid() {
		valid = false;
		
	}
	
	public String getName() {
		return name;
		
	}
	
	public String getCode() {
		return code;
		
	}
	
	public PlayerInventory getInventory() {
		return inv;
		
	}
	
	public int getExpiry() {
		return expiry;
		
	}
	
	public int getUseLimit() {
		return useLimit;
		
	}
	
	public int getUsedAmount() {
		return used;
		
	}
	
	public long getCreateTime() {
		return created;
		
	}
	
	public boolean isValid() {
		return valid;
		
	}
	
}