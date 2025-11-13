package tk.sherrao.bukkit.lvlpref;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.UUID;

import com.huskehhh.mysql.mysql.MySQL;

import tk.sherrao.bukkit.utils.plugin.SherPluginFeature;

public class SQLData extends SherPluginFeature {

	private static final class Lock {}
	private final Object lock = new Lock();
	
	protected MySQL sql;
	protected Connection sqlConnection;
	protected PreparedStatement loadPrefixStatement, getPrefixStatement, addPrefixStatement, setPrefixStatement;
	protected PreparedStatement loadNicknameStatement, getNicknameStatement, addNicknameStatement, setNicknameStatement;

	public SQLData( LevelPrefixes pl ) {
		super(pl);
		
	}
	
	public void load() {
		synchronized( lock ) {
			try {
				sql = new MySQL( config.getString( "sql.hostname" ), config.getString( "sql.port" ), config.getString( "sql.database" ),
						config.getString( "sql.username" ), config.getString( "sql.password" ) );
				sqlConnection = sql.openConnection();
				loadPrefixStatement = sqlConnection.prepareStatement( "CREATE TABLE IF NOT EXISTS Prefixes(UUID varchar(36), Prefix longtext)" );
				getPrefixStatement = sqlConnection.prepareStatement( "SELECT Prefix FROM Prefixes WHERE UUID=?" );
				addPrefixStatement = sqlConnection.prepareStatement( "INSERT INTO Prefixes(UUID, Prefix) VALUES(?, ?)" ); 
				setPrefixStatement = sqlConnection.prepareStatement( "UPDATE Prefixes SET Prefix=? WHERE UUID=?" );
				
				loadNicknameStatement = sqlConnection.prepareStatement( "CREATE TABLE IF NOT EXISTS Nicknames(UUID varchar(36), Nickname longtext)" );
				getNicknameStatement = sqlConnection.prepareStatement( "SELECT Nickname FROM Nicknames WHERE UUID=?" );
				addNicknameStatement = sqlConnection.prepareStatement( "INSERT INTO Nicknames(UUID, Nickname) VALUES(?, ?)" ); 
				setNicknameStatement = sqlConnection.prepareStatement( "UPDATE Nicknames SET Nickname=? WHERE UUID=?" );
				
				loadPrefixStatement.execute();
				loadNicknameStatement.execute();
				loadPrefixStatement.close();
				loadNicknameStatement.close();
				
			} catch ( ClassNotFoundException | SQLException e ) { 			
				log.severe( "An SQL connection could not be established with the provided details provided! Disabling...", e ); 

			}
		}
	}
	
	
	public void close() {
		synchronized( lock ) {
			try {
				getPrefixStatement.close();
				addPrefixStatement.close();
				setPrefixStatement.close();
				getNicknameStatement.close();
				addNicknameStatement.close();
				setNicknameStatement.close();
				sqlConnection.close();
				sql.closeConnection();
				
			} catch( SQLException e ) { 
				log.severe( "SQL connections couldn't be closed successfully!", e ); 
				
			}
		}
	}
	
	
	public void setPrefix( UUID id, String prefix ) {
		synchronized( lock ) {
			try {
				getPrefixStatement.setString( 1, id.toString() );
				if( getPrefixStatement.executeQuery().next() ) {
					setPrefixStatement.setString( 1, prefix );
					setPrefixStatement.setString( 2, id.toString() );
					setPrefixStatement.executeUpdate();
					
				} else {
					addPrefixStatement.setString( 1, id.toString() );
					addPrefixStatement.setString( 2, prefix );
					addPrefixStatement.executeUpdate();
					
				}
				
			} catch ( SQLException e ) {
				log.severe( "Error occured whie tryng to save data for nicknames to the SQL Database!", e );
				
			}
		}
	}
	
	
	public void setNickname( UUID id, String nickname ) {
		synchronized( lock ) {
			try {
				getNicknameStatement.setString( 1, id.toString() );
				if( getNicknameStatement.executeQuery().next() ) {
					setNicknameStatement.setString( 1, nickname );
					setNicknameStatement.setString( 2, id.toString() );
					setNicknameStatement.executeUpdate();
					
				} else {
					addNicknameStatement.setString( 1, id.toString() );
					addNicknameStatement.setString( 2, nickname );
					addNicknameStatement.executeUpdate();
					
				}
				
			} catch ( SQLException e ) {
				log.severe( "Error occured whie tryng to save data for nicknames to the SQL Database!", e );
			
			}
		}
	}
	
	
	public String getPrefix( UUID id ) {
		synchronized( lock ) {
			try {
				getPrefixStatement.setString( 1, id.toString() );
				ResultSet result = getPrefixStatement.executeQuery();
				result.next();
				getPrefixStatement.clearParameters();
				return result.getString( "Prefix" );
				
			} catch ( SQLException e ) {
				return null;
				
			}
		}
	}
	
	
	public String getNickname( UUID id ) {
		synchronized( lock ) {
			try {
				getNicknameStatement.setString( 1, id.toString() );
				ResultSet result = getNicknameStatement.executeQuery();
				result.next();
				getNicknameStatement.clearParameters();
				return result.getString( "Nickname" );
				
			} catch( SQLException e ) {
				return null;
				
			}
		}
	}
	
	
}