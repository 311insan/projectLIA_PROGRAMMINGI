import java.util.ArrayList;

/**
 * Write a description of class Game here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Game
{
    // instance variables - replace the example below with your own
    private static ArrayList<Game> games = new ArrayList<>();
    private String name;
    private String genre;
    private Platform platform;
    private AgeRating ageRating;
    private ArrayList<Review> reviews;
    private String publisher;
    private String developer;
    private boolean isMultiplayer;
    private int rating10;

    /**
     * Constructor for objects of class Game
     */
    public Game(String name)
    {
        reviews = new ArrayList<>();
        setName(name);
        games.add(this);
    }
    
    //Setter & Getter methods for fields:
    
    public void setName(String name){
        this.name = name;
    }
    
    public String getName(){
        return name;
    }
    
    public void setGenre(String genre){
        this.genre = genre;
    }
    
    public String getGenre(){
        return genre;
    }
    
    public void setPlatform(String platform){
        switch(platform.toLowerCase()){
            case "pc": this.platform = Platform.PC;
            break;
            case "console": this.platform = Platform.CONSOLE;
            break;
            case "mobile": this.platform = Platform.MOBILE;
            break;
            case "vr": this.platform = Platform.VR;
            break;
            default: System.out.println("""
            Invalid platform. The only valid platforms are:
            - PC
            - Console
            - Mobile
            - VR""");
        }
    }
    
    public Platform getPlatform(){
        return platform;
    }
    
    public void setAgeRating(String ageRating){
        switch(ageRating.toLowerCase()){
            case "ec": this.ageRating = AgeRating.EC;
            break;
            case "e": this.ageRating = AgeRating.E;
            break;
            case "e10+": this.ageRating = AgeRating.E10;
            break;
            case "t": this.ageRating = AgeRating.T;
            break;
            case "m": this.ageRating = AgeRating.M;
            break;
            case "ao": this.ageRating = AgeRating.AO;
            break;
            default: System.out.println("""
            Invalid age rating. The only valid age ratings are:
            - EC
            - E
            - E10+
            - T
            - M
            - AO""");
        }
    }
    
    public AgeRating getAgeRating(){
        return ageRating;
    }
    
    public void setDeveloper(String developer){
        this.developer = developer;
    }
    
    public String getDeveloper(){
        return developer;
    }
    
    public void setPublisher(String publisher){
        this.publisher = publisher;
    }
    
    public String getPublisher(){
        return publisher;
    }
    
    public void setIfMultiplayer(boolean isMultiplayer){
        this.isMultiplayer = isMultiplayer;
    }
    
    public boolean isMultiplayer(){
        return isMultiplayer;
    }
    
    //reviews:
    public Review addReview(Person reviewer, int rating10){
        Review review = new Review(reviewer, rating10);
        reviews.add(review);
        return review;
    }
    
    public void listAllReviews(){
        int i = 0;
        for (Review review : reviews){
            System.out.println(i + ":" + review.getDateWritten() + " - " + review.getReviewer() + " — " + review.getRating10() + "/10");
        }
    }
    
    public void calculateOverallRating10(){
        int total = 0;
        for(Review review : reviews){
            total += review.getRating10();
        }
        rating10 = total /reviews.size();
    }
    
    public int getRating10(){
        return rating10;
    }
    
    public ArrayList<Review> getReviews(){
        return reviews;
    }
    
    public static ArrayList<Game> getGames(){
        return games;
    }
}