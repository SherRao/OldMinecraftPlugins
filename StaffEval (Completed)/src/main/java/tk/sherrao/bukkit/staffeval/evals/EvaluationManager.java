package tk.sherrao.bukkit.staffeval.evals;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

import tk.sherrao.bukkit.staffeval.StaffEval;
import tk.sherrao.bukkit.utils.plugin.SherPluginFeature;

public class EvaluationManager extends SherPluginFeature {

	private final class Lock {}
	private final Object lock = new Lock();
	
	protected File evalsFile;
	protected YamlConfiguration evals;
	
	public EvaluationManager( StaffEval pl ) {
		super(pl);
		
		this.evalsFile = pl.createFile( "evaluations.yml" );
		this.evals = YamlConfiguration.loadConfiguration( evalsFile );
	
	}
	
	public void addHelpful( Player player ) {
		synchronized( lock ) {
			try {
				if( evals.contains( "evaluations." + player.getUniqueId() + "-" + player.getName() + "-" + player.getName() ) )
					evals.set( "evaluations." + player.getUniqueId() + "-" + player.getName() + "-" + player.getName() + ".helpfulness", 
							evals.getInt( "evaluations." + player.getUniqueId() + "-" + player.getName() + ".helpfulness" ) + 1 );
		
				else 
					evals.set( "evaluations." + player.getUniqueId() + "-" + player.getName() + ".helpfulness", 1 );

			evals.save( evalsFile );
			
			} catch( IOException e ) { log.severe( "Failed to save data for: " + player.getName(), e ); }
		}
	}
	
	public void addNonHelpful( Player player ) {
		synchronized( lock ) {
			try {
				if ( evals.contains( "evaluations." + player.getUniqueId() + "-" + player.getName() ) )
					evals.set( "evaluations." + player.getUniqueId() + "-" + player.getName() + ".non_helpfulness",
							evals.getInt( "evaluations." + player.getUniqueId() + "-" + player.getName() + ".non_helpfulness" ) + 1 );

				else
					evals.set( "evaluations." + player.getUniqueId() + "-" + player.getName() + ".non_helpfulness", 1 );

				evals.save( evalsFile );

			} catch ( IOException e ) { log.severe( "Failed to save data for: " + player.getName(), e ); }
		}
	}
	
	public int getHelpfulness( Player player ) {
		synchronized( lock ) {
			if( evals.contains( "evaluations." + player.getUniqueId() + "-" + player.getName() ) )
				return evals.getInt( "evaluations." + player.getUniqueId() + "-" + player.getName() + ".helpfulness" );
		
			else 
				return 0;
			
		}
	}

	public int getNonHelpfulness( Player player ) {
		synchronized( lock ) {
			if( evals.contains( "evaluations." + player.getUniqueId() + "-" + player.getName()  ) )
				return evals.getInt( "evaluations." + player.getUniqueId() + "-" + player.getName() + ".non_helpfulness" );
		
			else 
				return 0;

		}
	}
	
	public void reset() 
			throws IOException {
		synchronized( lock ) {
			evalsFile.delete();
			evalsFile.createNewFile();
			evals = YamlConfiguration.loadConfiguration( evalsFile );
		
		}
	}
	
	public void getAll() {
		List<Object> list = new ArrayList<>( evals.getValues( true ).keySet() );
		System.out.println( list.get(0).getClass().getSuperclass().getSimpleName() );
	
	}
	
}