

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class MenuTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class MenuTest
{
    /**
     * Default constructor for test class MenuTest
     */
    public MenuTest()
    {
    }

    /**
     * Sets up the test fixture.
     *
     * Called before every test case method.
     */
    @BeforeEach
    public void setUp()
    {
    }

    /**
     * Tears down the test fixture.
     *
     * Called after every test case method.
     */
    @AfterEach
    public void tearDown()
    {
    }

    @Test
    public void listAllPersons()
    {
        Menu menu1 = new Menu();
        menu1.newPerson("Human1");
        menu1.newPerson("Human2");
        menu1.newPerson("Human3");
        menu1.newPerson("Human4");
        menu1.listAllPersons();
    }

    @Test
    public void personOfName()
    {
        Person human = new Person("Human");
        Menu menu1 = new Menu();
        menu1.newLibrary(human);
        assertEquals(human, menu1.personOfName("Human"));
    }

    @Test
    public void setUserExisting()
    {
        Menu menu1 = new Menu();
        Person person1 = new Person("Human");
        menu1.setCurrentUser("Human");
        assertEquals(person1, menu1.getCurrentUser());
    }

    @Test
    public void setUserNew()
    {
        Menu menu1 = new Menu();
        menu1.setCurrentUser("Human");
        assertEquals(menu1.personOfName("Human"), menu1.getCurrentUser());
    }
}






