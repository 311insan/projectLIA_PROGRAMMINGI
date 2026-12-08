import java.util.ArrayList;

/**
 * Write a description of class Person here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Person
{
    private String name;
    private static ArrayList<Person> persons;

    /**
     * Constructor for objects of class Person
     */
    public Person(String name)
    {
        this.name = name;
        Library library = new Library(this);
        persons = new ArrayList<>();
        persons.add(this);
    }
    
    public String getName(){
        return name;
    }
    
    public void setName(String name){
        this.name = name;
    }
    
    public static ArrayList<Person> getPersons(){
        return persons;
    }
}