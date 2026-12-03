import java.util.HashMap;
import java.util.Scanner;

/**
 * Write a description of class Menu here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Menu
{
    private HashMap<Person, Library> libraries;
    private InputReader reader;

    /**
     * Constructor for objects of class Menu
     */
    public Menu()
    {
        reader = new InputReader();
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
    }
    
    public Person personOfName(String name){
        for(Person person : libraries.keySet()){
            if(person.getName().equals(name)){
                return person;
            }
        }
        return null;
    }
    
    public void listAllLibraries(){
        //prints out all libraries
    }
    
    public void welcome(){
        System.out.println("-LIA Project: Game Library-");
        System.out.println("To navigate the Menu, input the number associated with an option.");
    }
    
    public void navigateLibraries(){
        
    }
}