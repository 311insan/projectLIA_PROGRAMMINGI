import java.util.HashMap;
import java.util.Scanner;
import java.util.ArrayList;
import java.time.LocalDate;

/**
 * Write a description of class Menu here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Menu
{
    private ArrayList<Person> persons;
    private ArrayList<Game> games;
    private InputReader reader;
    private String input;
    private Person currentUser;
    private Game selectedGame;
    private Library userLibrary;
    private boolean validInput;

    /**
     * Constructor for objects of class Menu
     */
    public Menu()
    {
        reader = new InputReader();
        games = Game.getGames();
        persons = Person.getPersons();
    }
    
    public static void main(String[] args){
        Menu menu = new Menu();
        menu.start();
    }
    
    public void start(){
        boolean exit = false;
        welcome();
        listAllPersons();
        pickUserMenu();
        while(!exit){
            if(input.equals("exit")){
                exit = true;
            }
            if(!exit){
                navigateLibraries();
            }
        }
        if(exit){
            System.out.println("You may now close the program.");
        }
    }
    
    public Person newPerson(String name){
        if(personOfName(name) == null){   
            Person person = new Person(name);
            return person;
        }
        else{
            System.out.println("Person of name " + name + " already exists."); 
            return personOfName(name);
        }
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
        for(Person person : persons){
            if(person.getName().equals(name)){
                return person;
            }
        }
        return null;
    }
    
    public void listAllPersons(){
        int i = 0;
        if(persons != null){
            for(Person person : persons){
                System.out.println(i + ": " + person.getName());
                i++;
            }
        }
    }
    
    public void listAllGames(){
        int i = 0;
        if(games != null){
            for(Game game : games){
                System.out.println(i + ": " + game.getName());
                i++;
            }
        } else{
            System.out.println("No games currently.");
            System.out.println("");
        }
    }
    
    public Game gameOfName(String name){
        for(Game game : games){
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
        selectedGame = (gameOfName(gameName) != null)? gameOfName(gameName) : null;
        if(currentUser == null){ 
            System.out.println("Game " + gameName + " does not exist");
        }
    }
    
    public boolean isInLibrary(Game targetGame){
        for(Game game : userLibrary.getLibraryGames()){
            if(game == targetGame){
                return true;
            }
        }
        return false;
    }
    
    public Game getSelectedGame(){
        return selectedGame;
    }
    
    public void setUserLibrary(Person user){
        userLibrary = user.getLibrary();
    }
    
    public Library getUserLibrary(){
        return userLibrary;
    }
    
    public void welcome(){
        System.out.println("-LIA Project: Game Library-");
        System.out.println("To navigate the menu, please enter the number associated with an option.");
        System.out.println("If you've selected an option and wish to go back to the main menu, enter 'back'.");
        System.out.println("Enter 'exit' if you wish to close the program.");
        System.out.println("");
    }
    
    public void printDetails(){
        System.out.println((currentUser != null)? "Current User: " + currentUser.getName() : "Current User: unselected");
        System.out.println((selectedGame != null)? "Selected Game: " + selectedGame.getName() : "Selected Game: none");
        System.out.println("");
    }
    
    public void invalidOption(){
        System.out.println(input + " is not a valid option. Please input a valid option.");
    }
    
    public void navigateLibraries(){
        if(currentUser != null){
            userLibrary = currentUser.getLibrary();
            printDetails();
            System.out.println("Please select an option:");
            System.out.println("0: print library details");
            System.out.println("1: view library games");
            System.out.println("2: view all games");
            System.out.println("3: start game session (requires selected game)");
            System.out.println("4: view my game sessions");
            System.out.println("5: rate a game/add a review (requires selected game)");
            System.out.println("6: view game reviews (requires selected game)");
            int limit = 6;
            validInput = false;
            if(input.equals("exit")){
                return;
            }
            while(!validInput){
                input = reader.getInput();
                if(input.equals("exit")){
                    return;
                }
                try{
                    int option = Integer.parseInt(input);
                    if(option <= limit && option >= 0){
                        switch(option){
                            case 0: userLibrary.printDetails();
                            validInput = true;
                            break;
                            case 1: selectLibraryGameMenu();
                            break;
                            case 2: selectFromAllGamesMenu();
                            break;
                            case 3: startGameSessionMenu();
                            break;
                            case 4: gameSessionsMenu();
                            break;
                            case 5: if(selectedGame != null){
                                addReviewMenu();
                            } else{
                                System.out.println("You must select a game to reivew.");
                            }
                            case 6: if(selectedGame != null){
                                reviewsMenu();
                            } else{
                                System.out.println("You must select a game to see its reviews.");
                            }
                        }
                        System.out.println("");
                    } else{
                        invalidOption();
                    }
                } catch(NumberFormatException e) {
                    invalidOption();
                }
            }
        }
    }
    
    public void reviewsMenu(){
        validInput = false;
        ArrayList<Review> reviews = selectedGame.getReviews();
        selectedGame.listAllReviews();
        System.out.println(reviews.size() + ": add review");
        int limit = reviews.size();
        while(!validInput){
            input = reader.getInput();
            if(input.equals("exit")){
                validInput = true;
                return;
            }
            if(input.equals("back")){
                validInput = true;
                return;
            }
            try {
                int option = Integer.parseInt(input);
                if(option < limit && option >= 0){
                    Review review = reviews.get(option);
                    if(review.getTextReview() != null){
                        System.out.println(review.getDateWritten() + " - " + review.getReviewer() + " — " + review.getRating10() + "/10");
                        System.out.println(review.getTextReview());
                    } else{
                        System.out.println("This review only has a rating");
                    }
                    validInput = true;
                }else if(option == limit){
                    addReviewMenu();
                } else{
                    invalidOption();
                }
            } catch (NumberFormatException e){
                invalidOption();
            }
        }
    }
    
    public void addReviewMenu(){
        System.out.println("Please provide a rating out of 10, entering only the number");
        int limit = 10;
        validInput = false;
        while(!validInput){
            input = reader.getInput();
            if(input.equals("exit")){
                validInput = true;
                return;
            }
            if(input.equals("back")){
                validInput = true;
                return;
            }
            try {
                int option = Integer.parseInt(input);
                if(option <= limit && option >= 0){
                    Review review = selectedGame.addReview(currentUser, option);
                    while(!validInput){
                        System.out.println("Would you like to add a review?");
                        System.out.println("0: yes");
                        System.out.println("1: no");
                        limit = 1;
                        input = reader.getInput();
                        try{
                            option = Integer.parseInt(input);
                            if(option <= limit && option >= 0){
                                switch(option){
                                    case 0: System.out.println("Enter your review:");
                                    input = reader.getInput();
                                    review.addTextReview(input);
                                    System.out.println("Review created successfully");
                                    case 1: validInput = true;
                                    break;
                                }
                            } else{
                                invalidOption();
                            }
                        } catch(NumberFormatException e){
                            invalidOption();
                        }
                    }
                    validInput = true;
                }else{
                    invalidOption();
                }
            } catch (NumberFormatException e){
                invalidOption();
            }
        }
    }
    
    public void gameSessionsMenu(){
        System.out.println("Select a game session to view its log");
        userLibrary.listAllGameSessions();
        ArrayList<GameSession> gameSessions = userLibrary.getGameSessions();
        int limit = gameSessions.size();
        
        validInput = false;
        while(!validInput){
            input = reader.getInput();
            if(input.equals("exit")){
                validInput = true;
                return;
            }
            if(input.equals("back")){
                validInput = true;
                return;
            }
            try {
                int option = Integer.parseInt(input);
                if(option < limit && option >= 0){
                    gameSessions.get(option).printLog();
                    validInput = true;
                }else{
                    invalidOption();
                }
            } catch (NumberFormatException e){
                invalidOption();
            }
        }
    }
    
    public void startGameSessionMenu(){
        if(selectedGame != null && isInLibrary(selectedGame)){
            System.out.println("Would you like to start a singleplayer or multiplayer game session?");
            System.out.println("0: singleplayer game session");
            System.out.println("1: multiplayer game session");
            int limit = 1;
            validInput = false;
            while(!validInput){
                input = reader.getInput();
                if(input.equals("exit")){
                    validInput = true;
                    return;
                }
                if(input.equals("back")){
                    validInput = true;
                    return;
                }
                try{
                    int option = Integer.parseInt(input);
                    if(option <= limit && option >= 0){
                        switch(option){
                            case 0: gameSessionMenu();
                            
                            break;
                            case 1: multiplayerGameSessionMenu();
                            break;
                        }
                    } else{
                        invalidOption();
                    }
                } catch(NumberFormatException e) {
                    invalidOption();
                }
            }
        } else if(selectedGame != null && !isInLibrary(selectedGame)){
            System.out.println("Your selected game is not in your library.");
        } else {
            System.out.println("You must select a game to be able to start a game session");
        }
    }
    
    public void gameSessionMenu(){
        System.out.println("-Game Session-");
        GameSession gameSession = userLibrary.startGameSession(selectedGame);
        System.out.println("The game session is running...");
        System.out.println("0: end the gameSession");
        while(!validInput){
            input = reader.getInput();
            try{
                int option = Integer.parseInt(input);
                if(option == 0){
                    gameSession.end();
                    gameSession.printLog();
                    validInput = true;
                } else{
                    invalidOption();
                }
            } catch(NumberFormatException e){
                invalidOption();
            }
        }
    }
    
    public void multiplayerGameSessionMenu(){
        ArrayList<Person> players = new ArrayList();
        players.add(currentUser);
        System.out.println("-Multiplayer Game Session-");
        System.out.println("0: add players");
        System.out.println("1: start the game session with just one player");
        int limit = 1;
        while(!validInput){
            input = reader.getInput();
            if(input.equals("exit")){
                validInput = true;
                return;
            }
            if(input.equals("back")){
                validInput = true;
                return;
            }
            try {
                int option = Integer.parseInt(input);
                if(option <= limit && option >= 0){
                    switch(option){
                        case 0: System.out.println("Enter the number of players you wish to add");
                        try{
                            option = Integer.parseInt(input);
                            System.out.println("Enter their names:");
                            for(int i = 1; i <= option; i++){
                                while(!validInput){
                                    input = reader.getInput();
                                    if(personOfName(input) != null){
                                        players.add(personOfName(input));
                                        validInput = true;
                                        System.out.println(input + " was added successfully");
                                    } else{
                                        System.out.println("Person of name " + input + " does not exist");
                                    }
                                }
                                validInput = false;
                            }
                        } catch(NumberFormatException e){
                            System.out.println("'" + input + "' is not a number.");
                        }
                        case 1: MultiplayerGameSession multiplayerGameSession = userLibrary.startMultiplayerGameSession(selectedGame, players);
                        System.out.println("The game session is running...");
                        System.out.println("0: end the gameSession");
                        while(!validInput){
                            input = reader.getInput();
                            try{
                                option = Integer.parseInt(input);
                                if(option == 0){
                                    multiplayerGameSession.end();
                                    multiplayerGameSession.printLog();
                                    validInput = true;
                                } else{
                                    invalidOption();
                                }
                            } catch(NumberFormatException e){
                                invalidOption();
                            }
                        }
                        break;
                    }
                }else{
                    invalidOption();
                }
            } catch (NumberFormatException e){
                invalidOption();
            }
        }
    }
    
    public void selectLibraryGameMenu(){
        System.out.println("Select a game from your library or add a new one to it");
        userLibrary.listAllGames();
        ArrayList<Game> library = userLibrary.getLibraryGames();
        int limit = library.size();
        System.out.println(limit + ": add game");
        while(!validInput){
            input = reader.getInput();
            if(input.equals("exit")){
                validInput = true;
                return;
            }
            if(input.equals("back")){
                validInput = true;
                return;
            }
            try {
                int option = Integer.parseInt(input);
                if(option < limit && option >= 0){
                    selectedGame = library.get(option);
                    validInput = true;
                } else if(option == limit){
                    if(selectedGame != null && !isInLibrary(selectedGame)){
                        System.out.println("Would you like to add the game you selected to your library?");
                        System.out.println("0: yes");
                        System.out.println("1: no");
                        
                        input = reader.getInput();
                        if(input.equals("exit")){
                            return;
                        }
                        try{
                            option = Integer.parseInt(input);
                            switch(option){
                                case 0: userLibrary.addGame(selectedGame);
                                System.out.println("The game was added successfully.");
                                case 1: validInput = true;
                                break;
                            }
                        } catch(NumberFormatException e){
                            invalidOption();
                        }
                    } else{
                        System.out.println("To avoid duplicates of the same game, make sure you check the list of all games first:");
                        System.out.println("if the game you wish to add is already there, you may select it before coming back here.");
                        System.out.println("Or, if you prefer, you may enter its exact name here (case and space sensitive).");
                        System.out.println("If it is not there, you may decide how to format its name.");
                        input = reader.getInput();
                        if(input.equals("exit")){
                            return;
                        }
                        if(input.equals("back")){
                            return;
                        }
                        newGame(input);
                        System.out.println("The game was added successfully.");
                        validInput = true;
                    }
                }else{
                    invalidOption();
                }
            } catch (NumberFormatException e){
                invalidOption();
            }
        }
    }
    
    public void selectFromAllGamesMenu(){
        System.out.println("These are all the games known by this program across libraries. You may select one:");
        listAllGames();
        int limit = games.size();
        
        validInput = false;
        while(!validInput){
            input = reader.getInput();
            if(input.equals("exit")){
                validInput = true;
                return;
            }
            if(input.equals("back")){
                validInput = true;
                return;
            }
            try {
                int option = Integer.parseInt(input);
                if(option <= limit && option >= 0){
                    validInput = true;
                    selectedGame = games.get(option);
                }else{
                    invalidOption();
                }
            } catch (NumberFormatException e){
                invalidOption();
            }
        }
    }
    
    public void pickUserMenu(){
        System.out.println("Select a user:");
        listAllPersons();
        int limit = persons.size();
        System.out.println(limit + ": " + "new user");
        
        validInput = false;
        while(!validInput){
            input = reader.getInput();
            if(input.equals("exit")){
                validInput = true;
                return;
            }
            try {
                int option = Integer.parseInt(input);
                if(option < limit && option >= 0){
                    validInput = true;
                    currentUser = persons.get(option);
                    System.out.println("Hello " + currentUser + "!");
                } else if(option == limit){
                    System.out.println("Welcome! Please enter your name:");
                    while(!validInput){
                        input = reader.getInput();
                        if(personOfName(input) == null){
                            currentUser = newPerson(input);
                            System.out.println("Hello " + currentUser + "!");
                            validInput = true;
                        } else{
                            newPerson(input);
                            System.out.println("Make sure to choose a unique name.");
                        }
                    }
                }else{
                    invalidOption();
                }
            } catch (NumberFormatException e){
                invalidOption();
            }
        }
    }
    
    public void preDefault(Library owner){
        Person person1 = newPerson("Zero1");
        persons.add(person1);
        Person person2 = newPerson("GamerTag");
        persons.add(person2);
        Person person3 = newPerson("lbcasb");
        persons.add(person3);
        Person person4 = newPerson("siopachu");
        persons.add(person4);
        
        Game game1 = newGame("Minecraft");
        games.add(game1);
        Game game2 = newGame("Resident Evil");
        games.add(game2);
        Game game3 = newGame("Deltarune");
        games.add(game3);
        Game game4 = newGame("Signalis");
        games.add(game4);
    }
}