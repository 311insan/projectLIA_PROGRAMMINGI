
/**
 * Write a description of class GameSession here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class GameSession
{
    private long startTime;
    private long endTime;
    private int gameSessionDuration;
    private Game game;
    private Person owner;

    /**
     * Constructor for objects of class GameSession
     */
    public GameSession(long startTime, Game game, Person owner)
    {
        this.startTime = startTime;
        this.game = game;
        this.owner = owner;
    }
    
    public void endGameSession(){
        endTime = System.currentTimeMillis();
        gameSessionDuration = (int) (endTime - startTime);
        System.out.println(gameSessionDuration);
    }
    
    public void printLog(){
        System.out.println("-GameSession log-\n");
    }
}