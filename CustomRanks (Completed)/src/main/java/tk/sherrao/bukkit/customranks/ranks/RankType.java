package tk.sherrao.bukkit.customranks.ranks;

import static java.util.Arrays.asList;

import java.util.List;

public enum RankType {
    
    WIZARD( "Wizard", "Wizard", 0 ),     TANK( "Tank", "Tank", 0 ),           GRAZER( "Grazer", "Grazer", 0 ),
    MAGE( "Mage", "Wizard", 1 ),         CHAMPION( "Champion", "Tank", 1 ),   FARMER( "Farmer", "Grazer", 1 ),
    SHAMAN( "Shaman", "Wizard", 2 ),     SOLDIER( "Soldier", "Tank", 2 ),     PLANTER( "Planter", "Grazer", 2 ),
    WARLOCK( "Warlock", "Wizard", 3 ),   HERO( "Hero", "Tank", 3 ),           HARVESTER( "Harvester",  "Grazer", 3 ),
    NECRO( "Necromancer", "Wizard", 4 ), TROOPER( "Trooper", "Tank", 4 ),     CULTIVATOR( "Cultivator", "Grazer", 4 ),
    SORCERER( "Sorcerer", "Wizard", 5),  GLADIATOR( "Gladiator", "Tank", 5 ), AGRICULTURALIST( "Agriculturalist", "Grazer", 5 );
    
    protected String name, rankTree;
    protected int strength;
    protected long cost;
    
    RankType( String name, String rankTree, int strength ) {
        this.name= name;
        this.rankTree = rankTree;
        this.strength = strength;
        switch ( strength ) {
            case 1:
                cost = 20000L;
                break;
                
            case 2:
                cost = 115000L;
                break;
                
            case 3:
                cost = 250000L;
                break;
                
            case 4:
                cost = 650000L;
                break; 
            
            case 5:
                cost = 12000000L;
                break;
                
            default:
                break;
        }
        
    }
    
    public String getName() {
        return name;
        
    }
    
    public String getRankTree() {
        return rankTree;
        
    }
    
    public int getStrength() {
        return strength;
        
    }  
    
    public long getCost() {
        return cost;

    }
    
    public RankType getNext() {
        for( RankType type : getRanksWithType( rankTree ) ) {
            if( type.getStrength() == strength + 1 )
                return type;
            
        } 
        
        return null;
           
    }
    
    public List<RankType> getRanksWithType( String type ) {
        switch( type.toLowerCase() ) {
            case "wizard":
                return asList( WIZARD, MAGE, SHAMAN, WARLOCK, NECRO, SORCERER );
                
            case "tank":
                return asList( TANK, CHAMPION, SOLDIER, HERO, TROOPER, GLADIATOR );
                
            case "grazer":
                return asList( GRAZER, FARMER, PLANTER, HARVESTER, CULTIVATOR, AGRICULTURALIST );

            default:
                return null;
                
        }
    }
    
    public List<RankType> getRanksWithStrength( int strength ) {
        switch( strength ) {
            case 0:
                return asList( WIZARD, TANK, GRAZER );
            
            case 1:
                return asList( MAGE, CHAMPION, FARMER );
                
            case 2:
                return asList( SHAMAN, SOLDIER, PLANTER );
                
            case 3:
                return asList( WARLOCK, HERO, HARVESTER );
        
            case 4:
                return asList( NECRO, TROOPER, CULTIVATOR );
                
            case 5:
                return asList( SORCERER, GLADIATOR, AGRICULTURALIST );
               
            default:
                return null;
                
        }
        
    }
    
    public static RankType matchRank( String rankName ) { 
        switch( rankName.toLowerCase() ) {
            case "wizard":
                return WIZARD;
                
            case "mage":
                return MAGE;
                
            case "shaman":
                return SHAMAN;
                
            case "warlock":
                return WARLOCK;
                
            case "necromancer":
                return NECRO;
                
            case "sorcerer":
                return SORCERER;
                
                
            case "tank":
                return TANK;
                
            case "champion":
                return CHAMPION;
                
            case "soldier":
                return SOLDIER;
                
            case "hero":
                return HERO;
                
            case "trooper":
                return TROOPER;
                
            case "gladiator":
                return GLADIATOR;
                
                
            case "grazer":
                return GRAZER;
                
            case "farmer":
                return FARMER;
                
            case "planter":
                return PLANTER;
                
            case "harvester":
                return HARVESTER;
                
            case "cultivator":
                return CULTIVATOR;
                
            case "agriculturalist":
                return AGRICULTURALIST;

            default:
                return null;
                
        }
        
    }
    
}