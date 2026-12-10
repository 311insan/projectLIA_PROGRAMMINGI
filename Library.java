import java.util.ArrayList;
import java.time.LocalDate;

/**
 * Write a description of class Library here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Library
{
    private ArrayList<Game> libraryGames;
    private ArrayList<GameSession> gameSessions;
    private int nGames;
    private Person owner;
    private long endTime;
    private int gameSessionDuration;
    private long currentTime;
    
    /**
     * Constructor for objects of class Library
     */
    public Library(Person owner)
    {
        libraryGames = new ArrayList<>();
        nGames = 0;
        setOwner(owner);
        gameSessions = new ArrayList<>();
    }
    
    //GameSessions:
    
    public GameSession startGameSession(Game game){
        GameSession gameSession = new GameSession(System.currentTimeMillis(), game, owner, LocalDate.now());
        gameSessions.add(gameSession);
        return gameSession;
    }
    
    public MultiplayerGameSession startMultiplayerGameSession(Game game, ArrayList<Person> players){
        MultiplayerGameSession multiplayerGameSession = new MultiplayerGameSession(System.currentTimeMillis(), game, owner, LocalDate.now());
        gameSessions.add(multiplayerGameSession);
        multiplayerGameSession.setPlayers(players);
        return multiplayerGameSession;
    }
    
    public void listAllGameSessions(){
        if(gameSessions != null){
            int i = 0;
            for(GameSession gameSession : gameSessions){
                System.out.println(i + ": " + gameSession);
            }
        } else{
            System.out.println("There have been no game sessions yet.");
        }
    }
    
    //List Games:
    
    public void listAllGames(){
        if(nGames != 0){
            int index = 0;
            for(Game game : libraryGames){
                System.out.println(index + ": " + game.getName());
                index++;
            }
        } else{
            System.out.println("The library is empty.");
        }
    }
    
    public void listGamesOfGenre(String genre){
        int index = 0;
        for(Game game : libraryGames){
            if(game.getGenre().equals(genre)){
                System.out.println(index + ": " + game.getName());
                index++;
            }
        }
    }
    
    public void listGamesOfPlatform(String platform){
        int index = 0;
        for(Game game : libraryGames){
            if(game.getPlatform().equals(platform)){
                System.out.println(index + ": " + game.getName());
                index++;
            }
        }
    }
    
    public void listGamesOfAgeRating(String ageRating){
        int index = 0;
        for(Game game : libraryGames){
            if(game.getAgeRating().equals(ageRating)){
                System.out.println(index + ": " + game.getName());
                index++;
            }
        }
    }
    
    public void listTopRatedGames(){
        int index = 0;
        for (Game game : libraryGames){
            if(game.getRating10() <= 5){
                System.out.println(index + ": " + game.getName() + game.getRating10());
                index++;
            }
        }
    }
    
    //Print Library Details:
    
    public void printDetails(){
        System.out.println("Owner: " + owner);
        System.out.println("Number of games in Library: " + nGames);
        System.out.println("");
        listAllGames();
    }
    
    //Getter & Setter methods for fields:
    
    public void setOwner(Person owner){
        this.owner = owner;
    }
    
    public Person getOwner(){
        return owner;
    }
    
    public int getNGames(){
        return nGames;
    }
    
    public ArrayList<Game> getLibraryGames(){
        return libraryGames;
    }
    
    public ArrayList<GameSession> getGameSessions(){
        return gameSessions;
    }
    
    //Add game:
    public void addGame(Game game){
        libraryGames.add(game);
        nGames = libraryGames.size();
    }
}