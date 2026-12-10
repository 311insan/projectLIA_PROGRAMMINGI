import java.util.ArrayList;

/**
 * Write a description of class Library here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Library
{
    private ArrayList<Game> libraryGames;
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
    }
    
    //Start GameSession:
    
    public void startGameSession(Game game){
        GameSession gameSession = new GameSession(System.currentTimeMillis(), game, owner);
        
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
    
    //Add game:
    public void addGame(Game game){
        libraryGames.add(game);
        nGames = libraryGames.size();
    }
}