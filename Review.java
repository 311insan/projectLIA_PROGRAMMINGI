import java.util.HashMap;

/**
 * Write a description of class Reviews here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Review
{
    private String reviewer;
    private int rating;
    private String textReview;
    private HashMap usersReviews;

    /**
     * Constructor for objects of class Reviews
     */
    public Review(String reviewer, int rating10)
    {
        this.reviewer = reviewer;
        rating = rating10;
        usersReviews = new HashMap<String, String>();
    }
    
    public void addTextReview(String review){
        usersReviews.put(reviewer, review);
        textReview = review;
    }
    
    public int getRating10(){
        return rating;
    }
    
    public HashMap getUsersReviews(){
        return usersReviews;
    }
    
    public String getTextReview(){
        return textReview;
    }
    
    public String getReviewerName(){
        return reviewer;
    }
    
    
}