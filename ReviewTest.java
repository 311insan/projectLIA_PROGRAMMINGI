

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class ReviewTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class ReviewTest
{
    @Test
    public void testGetRating10(){
        Person p1 = new Person("khaleah");
        Review review1 = new Review(p1, 4);
        assertEquals(4, review1.getRating10());
    }
    
    @Test
    public void testAddTextReview(){
        Person p2 = new Person("khaleah");
        Review review2 = new Review(p2, 4);
        String reviewComment = "This game wasn't so great.";
        review2.addTextReview(reviewComment);
        assertEquals("This game wasn't so great.", review2.getTextReview());
        assertEquals("This game wasn't so great.", review2.getUsersReviews().get(p2));
    }
}
