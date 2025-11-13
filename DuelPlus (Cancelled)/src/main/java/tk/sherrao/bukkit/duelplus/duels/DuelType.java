package tk.sherrao.bukkit.duelplus.duels;

public enum DuelType {

    PLAYER(),
    
    TEAM(),
    
    FACTION();
    
    private DuelType() {
        
    }
    
    public static DuelType matchType( String type ) {
        switch( type.toLowerCase().charAt(0) ) {
            case 'p':
            case '1':
                return DuelType.PLAYER;
                
            case 't':
            case '2':
                return DuelType.TEAM;
                
            case 'f':
                return DuelType.FACTION;
                
            default:
                return null;
            
        }
    }
    
}