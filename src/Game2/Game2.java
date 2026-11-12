
package Game2;

import java.util.HashMap;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;

public class Game2 {

    static ArrayList<Item2> items = new ArrayList<Item2>();

    public static HashMap<String, String> rooms = new HashMap<>();

    private static Room2 currentroom;

    public static void RoomDescriptions() {
        rooms.clear();

        try (Scanner fileScan = new Scanner(new File("room_descriptions2"))) {
            String roomName = "";
            StringBuilder description = new StringBuilder();

            while (fileScan.hasNextLine()) {
                String line = fileScan.nextLine();

                if (line.trim().equals("#")) {
                    if (!roomName.isEmpty()) {
                        rooms.put(
                            roomName.trim(),
                            description.toString().trim()
                        );
                    }

                    roomName = "";
                    description.setLength(0);

                } else if (roomName.isEmpty()) {
                    if (!line.trim().isEmpty()) {
                        roomName = line.trim();
                    }
                } else {
                    description.append(line).append("\n");
                }
            }

            
            if (!roomName.isEmpty()) {
                rooms.put(
                    roomName.trim(),
                    description.toString().trim()
                );
            }

            print("Loaded rooms: " + rooms.keySet());

        } catch (FileNotFoundException ex) {
            print("Could not find room_descriptions.txt");
        }
    }

    public static void takeItem(String nameItem) {
        Item2 item = currentroom.getItem2(nameItem);
        
    

        if (item == null) {
            print("There is no item by that name.");
        } else if (item.isHeavy()) {
            print("The " + item.getName() + " is too heavy.");
        } else {
            currentroom.removeItem(nameItem);
            items.add(item);
            print("You can take the " + item.getName() + " with you.");
        }    
     
    }
    public static void addInventoryItem(Item2 item) {
        items.add(item);
    }
    public static Item2 findItem(String name) {
        Item2 item = currentroom.getItem2(name);

        if (item != null) {
            return item;
        }

        for (Item2 i : items) {
            if (i.getName().equalsIgnoreCase(name)) {
                return i;
            }
        }

        return null;
    }

    public static void print(Object obj) {
        System.out.println(obj);
    }

    private static void move(String direction) {
        int index;

        switch (direction) {
            case "east":
                index = 0;
                break;
            case "west":
                index = 1;
                break;
            case "north":
                index = 2;
                break;
            case "south":
                index = 3;
                break;
            case "up":
                index = 4;
                break;
            case "down":
                index = 5;
                break;
            default:
                print("Wrong direction.");
                return;
        }
    
        Room2 newRoom = currentroom.getExit(index);

        if (newRoom == null) {
            print("You can't go there.");
        } else {
            currentroom = newRoom;
            print(currentroom);
        }
    }

    public static void main(String[] args) {
        RoomDescriptions();

        currentroom = World2.buildWorld();

        print("♡ Welcome to My Magical Adventure! ♡");
        print(currentroom);

        runGame();
    }

    public static void runGame() {
        Scanner input = new Scanner(System.in);
        String commandLine = "";

        while (!commandLine.equals("exit")) {
            System.out.print("> ");
            commandLine = input.nextLine().trim().toLowerCase();

            if (commandLine.isEmpty()) {
                continue;
            }

            String[] commands = commandLine.split("\\s+");
            String command = commands[0];

            switch (command) {
                case "north":
                case "east":
                case "south":
                case "west":
                case "up":
                case "down":
                    move(command);
                    break;

                case "go":
                    if (commands.length > 1) {
                        move(commands[1]);
                    } else {
                        print("Go where?");
                    }
                    break;

                case "take":
                    if (commands.length > 1) {
                        String itemName = commandLine.substring(
                            commandLine.indexOf(' ') + 1
                        ).trim();

                        takeItem(itemName);
                    } else {
                        print("Take what?");
                    }
                    break;

                case "look":
                    print(currentroom);
                    break;

                case "i":
                    print("♡ Your Inventory ♡");

                    if (items.isEmpty()) {
                        print("Your inventory is empty.");
                    } else {
                        for (Item2 item : items) {
                            print(item.getName());
                        }
                    }
                    break;
                case "use":
                    if (commands.length > 1) {
                        String itemName = commandLine.substring(
                            commandLine.indexOf(' ') + 1
                        ).trim();

                        Item2 item = findItem(itemName);

                        if (item == null) {
                            print("You don't have or see that item.");
                        } else {
                            item.use();
                        }
                    } else {
                        print("Use what?");
                    }
                    break;
                case "open":
                 case "close":
               case "read":

    if (commands.length > 1) {
        String itemName = commandLine.substring(
            commandLine.indexOf(' ') + 1
        ).trim();

        Item2 item = findItem(itemName);

        if (item == null) {
            print("You don't see that item.");
        } else if (command.equals("open")) {
            item.open(null);
        } else if (command.equals("close")) {
            item.close(null);
        } else {
            item.read(null);
        }

    } else {
        print(command + " what?");
    }
    break;

                case "help":
                    print("♡ Available commands ♡");
                    print("look, north, south, east, west, up, down");
                    print("go north, take item, use item, open item, close item, read item, i, exit");
                    break;

                case "exit":
                    print("Goodbye, magical adventurer! ♡");
                    break;
                    
                default:
                    print("I don't know what you mean there.");
            }
         }

        input.close();
    }
}
