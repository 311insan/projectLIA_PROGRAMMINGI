import java.util.HashMap;
import java.time.LocalDate;

/**
 * Write a description of class Reviews here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Review
{
    private Person reviewer;
    private int rating;
    private String textReview;
    private HashMap<Person, String> usersReviews;
    private LocalDate dateWritten;

    /**
     * Constructor for objects of class Reviews
     */
    public Review(Person reviewer, int rating10)
    {
        this.reviewer = reviewer;
        rating = rating10;
        usersReviews = new HashMap<>();
        dateWritten = LocalDate.now();
    }
    
    public void addTextReview(String review){
        usersReviews.put(reviewer, review);
        textReview = review;
    }
    
    public int getRating10(){
        return rating;
    }
    
    public HashMap<Person, String> getUsersReviews(){
        return usersReviews;
    }
    
    public String getTextReview(){
        return textReview;
    }
    
    public Person getReviewer(){
        return reviewer;
    }
    
    public LocalDate getDateWritten(){
        return dateWritten;
    }
    
}