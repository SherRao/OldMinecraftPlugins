package tk.sherrao.bukkit.siege.loot;

import java.util.ArrayList;
import java.util.List;

public class LootData {

	protected List<LootItem> loot;
	
	public LootData() {
		this.loot = new ArrayList<>();
		
	}
	
	public void add( LootItem item ) {
		loot.add( item );
		
	}

	public List<LootItem> getLoot() {
		return loot;
		
	}

	
	public static final List<String> serialise( LootData deserialised ) {
		List<String> serialised = new ArrayList<>();
		for( LootItem item : deserialised.getLoot() )
			serialised.add( LootItem.serialize( item ) );
		
		return serialised;
		
	}
	
	public static final LootData deserialise( List<String> serialised ) {
		LootData deserialised = new LootData();
		for( String str : serialised ) 
			deserialised.add( LootItem.deserialize( str ) );
			
		return deserialised;
		
	}
	
}