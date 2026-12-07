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
    private String name;
    private String genre;
    private String platform;
    private ArrayList<Review> reviews;
    private String ageRating;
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
    }
    
    public String toString(){
        return name;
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
        this.platform = platform;
    }
    
    public String getPlatform(){
        return platform;
    }
    
    public void setAgeRating(String ageRating){
        this.ageRating = ageRating;
    }
    
    public String getAgeRating(){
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
    public void addReview(Person reviewer, int rating10){
        Review review = new Review(reviewer, rating10);
        reviews.add(review);
    }
    
    public void listAllReviews(){
        int i = 0;
        for (Review review : reviews){
            System.out.println(i + ":" + review.getReviewer() + " — " + review.getRating10());
        }
    }
    
    public void calculateOverallRating10(){
        
    }
    
    public int getRating10(){
        return rating10;
    }
}