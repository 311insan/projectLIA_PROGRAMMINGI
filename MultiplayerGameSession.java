import java.util.ArrayList;

/**
 * Write a description of class MultiplayerGameSession here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class MultiplayerGameSession extends GameSession
{
    private ArrayList<Person> players;
    
    /**
     * Constructor for objects of class MultiplayerGameSession
     */
    public MultiplayerGameSession(long startTime, Game game, Person owner)
    {
        super(startTime, game, owner);
        players = new ArrayList<>();
        players.add(owner);
    }
    
    public void addPlayer(Person player){
        players.add(player);
    }
    
    public void removePlayer(Person player){
        
    }
    
    public void printLog(){
        
    }
}