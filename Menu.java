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
    private ArrayList<Person> persons;
    private HashMap<Person, Library> libraries;
    private ArrayList<Game> games;
    private InputReader reader;
    private String input;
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
        games = new ArrayList<>();
        persons = Person.getPersons();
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
    
    public Person newPerson(String name){
        if(personOfName(name) == null){   
            Person person = new Person(name);
            newLibrary(person);
            persons.add(person);
            return person;
        }
        return null;
    }
    
    public Game newGame(String name){
        if(gameOfName(name) == null){
            Game game = new Game(name);
            userLibrary.addGame(game);
            return game;
        } else{
            userLibrary.addGame(gameOfName(name));
            return gameOfName(name);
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
        int i = 0;
        for(Person person : persons){
            System.out.println(i + ": " + person.getName());
            i++;
        }
    }
    
    public Game gameOfName(String name){
        for(Game game : userLibrary.getLibraryGames()){
            if(game.getName().equals(name)){
                return game;
            }
        }
        return null;
    }
    
    public void setCurrentUser(String userName){
        currentUser = (personOfName(userName) != null)? personOfName(userName) : null;
        if(currentUser != null){ 
            setUserLibrary(currentUser); 
        } else{
            System.out.println("Person of name " + userName + " does not exist");
        }
    }
    
    public Person getCurrentUser(){
        return currentUser;
    }
    
    public void setSelectedGame(String gameName){
        selectedGame = (gameOfName(gameName) != null)? gameOfName(gameName) : newGame(gameName);
    }
    
    public Game getSelectedGame(){
        return selectedGame;
    }
    
    public void setUserLibrary(Person user){
        userLibrary = libraries.get(user);
    }
    
    public Library getUserLibrary(){
        return userLibrary;
    }
    
    public void welcome(){
        System.out.println("-LIA Project: Game Library-");
        System.out.println("Enter 'exit' if you wish to close the program");
    }
    
    public void printDetails(){
        System.out.println((currentUser != null)? "Current User: " + currentUser.getName() : "N/A");
        System.out.println((selectedGame != null)? "Selected Game: " + selectedGame.getName() : "N/A");
        System.out.println("");
    }
    
    public void navigateLibraries(){
        
    }
}