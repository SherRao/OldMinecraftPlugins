package tk.sherrao.bukkit.customranks.kits;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import tk.sherrao.bukkit.customranks.kits.grazer.agriculturalist.AgriculturalistKit;
import tk.sherrao.bukkit.customranks.kits.grazer.agriculturalist.Crop2Kit;
import tk.sherrao.bukkit.customranks.kits.grazer.cultivator.Cultivator2Kit;
import tk.sherrao.bukkit.customranks.kits.grazer.cultivator.CultivatorKit;
import tk.sherrao.bukkit.customranks.kits.grazer.farmer.CropsKit;
import tk.sherrao.bukkit.customranks.kits.grazer.farmer.FarmerKit;
import tk.sherrao.bukkit.customranks.kits.grazer.harvester.BuildKit;
import tk.sherrao.bukkit.customranks.kits.grazer.harvester.ExpKit;
import tk.sherrao.bukkit.customranks.kits.grazer.harvester.Harvester2Kit;
import tk.sherrao.bukkit.customranks.kits.grazer.harvester.HarvesterKit;
import tk.sherrao.bukkit.customranks.kits.grazer.planter.Planter2Kit;
import tk.sherrao.bukkit.customranks.kits.grazer.planter.PlanterKit;
import tk.sherrao.bukkit.customranks.kits.tank.champion.CactusKit;
import tk.sherrao.bukkit.customranks.kits.tank.champion.ChampionKit;
import tk.sherrao.bukkit.customranks.kits.tank.champion.PotionsKit;
import tk.sherrao.bukkit.customranks.kits.tank.gladiator.CactiKit;
import tk.sherrao.bukkit.customranks.kits.tank.gladiator.Gladiator2Kit;
import tk.sherrao.bukkit.customranks.kits.tank.gladiator.GladiatorKit;
import tk.sherrao.bukkit.customranks.kits.tank.hero.Cactus3Kit;
import tk.sherrao.bukkit.customranks.kits.tank.hero.HeroKit;
import tk.sherrao.bukkit.customranks.kits.tank.hero.PotsKit;
import tk.sherrao.bukkit.customranks.kits.tank.soldier.Cactus2Kit;
import tk.sherrao.bukkit.customranks.kits.tank.soldier.GappleKit;
import tk.sherrao.bukkit.customranks.kits.tank.soldier.Soldier2Kit;
import tk.sherrao.bukkit.customranks.kits.tank.soldier.SoldierKit;
import tk.sherrao.bukkit.customranks.kits.tank.trooper.Cactus4Kit;
import tk.sherrao.bukkit.customranks.kits.tank.trooper.Trooper2Kit;
import tk.sherrao.bukkit.customranks.kits.tank.trooper.TrooperKit;
import tk.sherrao.bukkit.customranks.kits.wizard.mage.Mage2Kit;
import tk.sherrao.bukkit.customranks.kits.wizard.mage.MageKit;
import tk.sherrao.bukkit.customranks.kits.wizard.necro.BlazeKit;
import tk.sherrao.bukkit.customranks.kits.wizard.necro.BrodKit;
import tk.sherrao.bukkit.customranks.kits.wizard.necro.GoldKit;
import tk.sherrao.bukkit.customranks.kits.wizard.necro.MineKit;
import tk.sherrao.bukkit.customranks.kits.wizard.necro.NecromancerKit;
import tk.sherrao.bukkit.customranks.kits.wizard.shaman.Shaman2Kit;
import tk.sherrao.bukkit.customranks.kits.wizard.shaman.Shaman3Kit;
import tk.sherrao.bukkit.customranks.kits.wizard.shaman.ShamanKit;
import tk.sherrao.bukkit.customranks.kits.wizard.sorcerer.BlazeRodsKit;
import tk.sherrao.bukkit.customranks.kits.wizard.sorcerer.SorcererKit;
import tk.sherrao.bukkit.customranks.kits.wizard.warlock.Warlock2Kit;
import tk.sherrao.bukkit.customranks.kits.wizard.warlock.Warlock3Kit;
import tk.sherrao.bukkit.customranks.kits.wizard.warlock.WarlockKit;
import tk.sherrao.bukkit.customranks.ranks.RankType;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class KitManager {
    
    protected Map< String, Kit > kits;
    
    public KitManager( SherPlugin pl ) {
        kits = new HashMap< String, Kit >();
        
        /** Start of Wizard Kits */
        kits.put( "mage", new MageKit() );
        kits.put( "mage2", new Mage2Kit() );
        
        kits.put( "blaze", new BlazeKit( pl ) );
        kits.put( "brod", new BrodKit() );
        kits.put( "gold", new GoldKit() );
        kits.put( "mine", new MineKit() );
        kits.put( "necromancer", new NecromancerKit() );
        
        kits.put( "shaman", new ShamanKit() );
        kits.put( "shaman2", new Shaman2Kit() );
        kits.put( "shaman3", new Shaman3Kit( pl ) );
        
        kits.put( "blazerods", new BlazeRodsKit() );
        kits.put( "wizardfinal", new tk.sherrao.bukkit.customranks.kits.wizard.sorcerer.FinalKit( pl ) ); 
        kits.put( "sorcerer", new SorcererKit() );
        
        kits.put( "wizardgrind", new tk.sherrao.bukkit.customranks.kits.wizard.warlock.GrindKit() );
        kits.put( "warlock", new WarlockKit() );
        kits.put( "warlock2", new Warlock2Kit() );
        kits.put( "warlock3", new Warlock3Kit() );
        /** End of Wizard Kits */
        
        /** Start of Tank Kits */
        kits.put( "cactus", new CactusKit() );
        kits.put( "champion", new ChampionKit() );
        kits.put( "potions", new PotionsKit() );
        
        kits.put( "cacti", new CactiKit() );
        kits.put( "tankfinal", new tk.sherrao.bukkit.customranks.kits.tank.gladiator.FinalKit( pl ) );
        kits.put( "gladiator", new GladiatorKit() );
        kits.put( "gladiator2", new Gladiator2Kit() );
        
        kits.put( "cactus3", new Cactus3Kit() );
        kits.put( "tankgrind", new tk.sherrao.bukkit.customranks.kits.tank.hero.GrindKit() );
        kits.put( "hero", new HeroKit() );
        kits.put( "tankkill", new tk.sherrao.bukkit.customranks.kits.tank.hero.KillKit() );
        kits.put( "pots", new PotsKit() );
     
        kits.put( "cactus2", new Cactus2Kit() );
        kits.put( "gapple", new GappleKit() );
        kits.put( "soldier2", new Soldier2Kit() );
        kits.put( "soldier", new SoldierKit() );
        
        kits.put( "cactus4", new Cactus4Kit() );
        kits.put( "trooper", new TrooperKit() );
        kits.put( "trooper2", new Trooper2Kit() );
        /** End of Tank Kits */
        
        /** Start of Grazer Kits */
        kits.put( "agriculturalist", new AgriculturalistKit() );
        kits.put( "crop2", new Crop2Kit() );
        kits.put( "grazerfinal", new  tk.sherrao.bukkit.customranks.kits.grazer.agriculturalist.FinalKit( pl ) );
        
        kits.put( "cultivator", new CultivatorKit() );
        kits.put( "cultivator2", new Cultivator2Kit() );

        kits.put( "crops", new CropsKit() );
        kits.put( "farmer", new FarmerKit() );
        
        kits.put( "build", new BuildKit() );
        kits.put( "exp", new ExpKit() );
        kits.put( "grazergrind", new tk.sherrao.bukkit.customranks.kits.grazer.harvester.GrindKit() );
        kits.put( "harvester", new HarvesterKit() );
        kits.put( "harvester2", new Harvester2Kit() );
        kits.put( "grazerkill", new tk.sherrao.bukkit.customranks.kits.grazer.harvester.KillKit() );
        
        kits.put( "planter", new PlanterKit() );
        kits.put( "planter2", new Planter2Kit() );
        /** End of Grazer Kits, FUCK YEAH */
    
    }
    
    public Kit fromString( String str ) {
        return kits.get( str.toLowerCase() );
        
    }
    
    public List<Kit> allKitsFor( RankType rank ) {
        List<Kit> k = new ArrayList<Kit>();
        for( Kit kit : kits.values() ) 
            if( kit.getRequiredRank() == rank )
                k.add( kit );
        
        return k;
        
    }
    
}
