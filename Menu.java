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
    private String input;
    private boolean newPerson = false;
    private boolean newGame = false;
    private Person currentUser;
    private Game selectedGame;
    private Library userLibrary;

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
        welcome();
        printDetails();
        listAllPersons();
        while(!exit){
            input = reader.getInput();
            if(input.equals("exit")){
                exit = true;
            } else{
                System.out.println(navigateLibraries());
            }
        }
        if(exit){
            System.out.println("You may now close the program.");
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
    
    public void newGame(String name){
        if(gameOfName(name) == null){
            Game game = new Game(name);
            userLibrary.addGame(game);
            System.out.println("Game " + name + " was created.");
        } else{
            System.out.println("Game " + name + " already exists.");
        }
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
        System.out.println("Input one of the following:");
        System.out.println("");
        int i = 0;
        for(Person person : libraries.keySet()){
            persons.add(person);
            System.out.println(i + ": " + person.getName());
            i++;
        }
        System.out.println(i + ": new Person");
    }
    
    public Game gameOfName(String name){
        for(Game game : userLibrary.getLibraryGames()){
            if(game.getName().equals(name)){
                return game;
            }
        }
        return null;
    }
    
    public void welcome(){
        System.out.println("-LIA Project: Game Library-");
        System.out.println("Enter 'exit' if you wish to close the program");
    }
    
    public void printDetails(){
        System.out.println("Current User: " + currentUser.getName());
        System.out.println("Selected Game: " + selectedGame.getName());
        System.out.println("");
    }
    
    public String navigateLibraries(){
        printDetails();
        if(currentUser == null){
            if(personOfName(input) != null){
                currentUser = personOfName(input);
            }
            if(input.equals("new Person")){
                newPerson = true;
                return "Please enter your name.";
            }
            if(newPerson == true){
                newPerson(input);
                newPerson = false;
                currentUser = personOfName(input);
                System.out.println("A new Person with the name " + input + " has been added.");
                printDetails();
            }
            if(currentUser != null){
                userLibrary = libraries.get(currentUser);
                if(userLibrary.getNGames() == 0){
                    System.out.println("There are currently no games in " + input + "'s library.");
                    return "Input 'new Game' to add a new game to your library";
                } else {
                    userLibrary.listAllGames();
                }
                if(input.equals("new Game")){
                    newGame = true;
                    return "Please enter the name of the game.";
                }
                if(newGame == true){
                    newGame(input);
                    newGame = false;
                    selectedGame = gameOfName(input);
                    return "Selected Game " + input + ".";
                }
                if(gameOfName(input) != null){
                    selectedGame = gameOfName(input);
                    return "Selected Game " + input + ".";
                }
            }
        }
        return "invalid input";
    }
}