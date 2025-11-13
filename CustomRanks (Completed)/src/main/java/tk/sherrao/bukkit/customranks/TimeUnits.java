package tk.sherrao.bukkit.customranks;

public enum TimeUnits {

	DAY( 10 ) { 
		
		public int ms() { 
			return 10; 
			
		} 
		
	};
	
	private TimeUnits( int millis ) {}
	
	public abstract int ms();
	
}
