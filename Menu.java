import java.util.HashMap;
import java.util.Scanner;
import java.util.ArrayList;

/**
 * Write a description of class Menu here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Menu
{
    private HashMap<Person, Library> libraries;
    private ArrayList<Person> persons;
    private ArrayList<Game> games;
    private InputReader reader;

    /**
     * Constructor for objects of class Menu
     */
    public Menu()
    {
        reader = new InputReader();
        libraries = new HashMap<>();
        persons = new ArrayList<>();
        games = new ArrayList<>();
    }
    
    public static void main(String[] args){
        Menu menu = new Menu();
        menu.start();
    }
    
    public void start(){
        boolean exit = false;
        
        while(!exit){
            String input = reader.getInput();
        }
        
    }
    
    public void newLibrary(Person owner){
        Library library = new Library(owner);
        libraries.put(owner, library);
    }
    
    public void newPerson(String name){
        Person person = new Person(name);
        newLibrary(person);
    }
    
    public Person personOfName(String name){
        for(Person person : libraries.keySet()){
            if(person.getName().equals(name)){
                return person;
            }
        }
        return null;
    }
    
    public void listAllPersons(){
        int i = 0;
        for(Person person : libraries.keySet()){
            persons.add(person);
            System.out.println(i + ": " + person.getName());
        }
    }
    
    public Game gameOfName(String name){
        return null;
    }
    
    public void welcome(){
        System.out.println("-LIA Project: Game Library-");
        System.out.println("To navigate the Menu, input the number associated with an option.");
    }
    
    public void navigateLibraries(){
        
    }
}