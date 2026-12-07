
/**
 * Write a description of class Person here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Person
{
    private String name;

    /**
     * Constructor for objects of class Person
     */
    public Person(String name)
    {
        this.name = name;
    }
    
    public String getName(){
        return name;
    }
    
    public void setName(String name){
        this.name = name;
    }
    
    public Person getPerson(String name){
        return (this.name.equals(name))? this : null;
    }
    
    public String toString(){
        return name;
    }
}