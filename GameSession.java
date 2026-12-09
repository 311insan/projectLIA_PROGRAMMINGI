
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
    protected int gameSessionDuration;
    protected String gameSessionDurationHMS;
    protected Game game;
    protected Person owner;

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
        gameSessionDuration = (int) (endTime - startTime)/1000;
        
        int hours = gameSessionDuration /3600;
        int minutes = (gameSessionDuration %3600) / 60;
        int seconds = gameSessionDuration % 60;
        
        String gameSessionDurationHMS = hours + "h " + minutes + "m " + seconds + "s";
    }
    
    public void printLog(){
        System.out.println("- GameSession log -");
        System.out.println("Game: " + game);
        System.out.println("Player: " + owner);
        System.out.println("Duration: " + gameSessionDurationHMS);
    }
}