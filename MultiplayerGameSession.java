import java.util.ArrayList;
import java.util.Iterator;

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
        Iterator<Person> it = players.iterator();
        while(it.hasNext()){
            Person aPlayer = it.next();
            if(aPlayer.equals(player)){
                it.remove();
            }
        }
    }
    
    public void printPlayers(){
        int i = 0;
        for(Person player : players){
            System.out.println(i + ": " + player);
        }
    }
    
    public void printLog(){
        System.out.println("- Multiplayer GameSession log -");
        System.out.println("Game: " + game);
        System.out.println("Started by: " + owner);
        System.out.print("Players: ");
        printPlayers();
        System.out.println("Duration: " + gameSessionDurationHMS);
    }
}