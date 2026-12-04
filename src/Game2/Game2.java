
package Game2;

import java.io.FileOutputStream;
import java.io.FileInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import javax.swing.SwingUtilities;

public class Game2 {

    static ArrayList<Item2> items = new ArrayList<>();
    public static boolean powerOn = false;

    public static HashMap<String, String> rooms = new HashMap<>();

    static GameGui2 gui;

   
    private static Room2 currentroom;

    public static Room2 getCurrentRoom() {
        return currentroom;
    }


    public static void RoomDescriptions() {

        rooms.clear();

        try (Scanner fileScan =
                new Scanner(new File("room_descriptions2"))) {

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

            System.out.println("Loaded rooms: " + rooms.keySet());

        } catch (FileNotFoundException e) {

            System.out.println(
                "Could not find room_descriptions2."
            );

            e.printStackTrace();
        }
    }


    public static void print(Object obj) {

        if (gui != null) {

            gui.displayText(String.valueOf(obj));

        } else {

            System.out.println(obj);
        }
    }


    public static void RoomDescriptions2() {

        try (Scanner fileScan =
                new Scanner(new File("room_descriptions2"))) {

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

        } catch (FileNotFoundException e) {

            System.out.println(
                "Could not find room_descriptions2."
            );

            e.printStackTrace();
        }
    }


public static void displayRoomDescription() {
	print(currentroom.getItemList());
    if (currentroom == null) {
        return;
    }

    String roomName = currentroom.getName().trim();

    String description = rooms.get(roomName);

    print("♡ " + roomName + " ♡");

    if (description != null && !description.isEmpty()) {
        print(description);
    } else {
        print("No description found for: " + roomName);
    }

    print(currentroom.getItemList());
    NPC guardian = currentroom.getNPC("Guardian");

    if (guardian != null) {
        print("You see: " + guardian.getname());
    }
}


  
    private static void move(String direction) {

        int index = -1;

        switch (direction.toLowerCase()) {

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
                print("Wrong direction!");
                return;
        }

        Room2 newRoom = currentroom.getExit(index);

        if (newRoom == null) {

            print("You can't go there!");

        } else if (newRoom.getLocked()) {

            print("That room is locked!");

        } else {

            currentroom = newRoom;

            print("");

            print("♡ You entered "
                    + currentroom.getName() + "! ♡");

            displayRoomDescription();
        }
    }

   
    public static void takeItem(String nameItem) {

        Item2 item = currentroom.getItem(nameItem);

        if (item == null) {

            print("There is no item called "
                    + nameItem + " here.");

        } else if (item.isHeavy()) {

            print("The " + item.getName()
                    + " is too heavy!");

        } else {

            currentroom.removeItem(item.getName());

            items.add(item);

            print("♡ You picked up the "
                    + item.getName() + "! ♡");
        }
    }

    public static Item2 findItem(String name) {

        Item2 item = currentroom.getItem(name);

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

    
    private static Item2 findInventoryItem(String name) {

        for (Item2 item : items) {

            if (item.getName().equalsIgnoreCase(name)) {
                return item;
            }
        }

        return null;
    }

   
    public static void showInventory() {

        print("♡ YOUR INVENTORY ♡");

        if (items.isEmpty()) {

            print("Your inventory is empty.");

        } else {

            for (Item2 item : items) {

                print("✦ " + item.getName());
            }
        }
    }

    public static boolean hasItem(String name) {
        return findInventoryItem(name) != null;
    }

public static void useItem(String name) {

    Item2 item = currentroom.getItem(name);
    if (item == null) {
        item = findInventoryItem(name);
    }

    if (item == null) {
        print("You don't see that item!");
        return;
    }

    if (name.equalsIgnoreCase("MagicSeal")) {

        Item2 drawer = currentroom.getItem("kitchen drawer");

        if (drawer instanceof KitchenDrawer) {
            ((KitchenDrawer) drawer).unlock();
        } else {
            print("You need to be in the Kitchen to use the MagicSeal on the drawer.");
        }

    } else {

        item.use();
    }
}



    public static void runGameGUI(String input) {

        if (input == null || input.trim().isEmpty()) {
            return;
        }

        String[] commands =
                input.trim().split("\\s+", 2);

        String command = commands[0].toLowerCase();

        String argument = "";

        if (commands.length > 1) {
            argument = commands[1].trim();
        }

        switch (command) {

            
            case "north":
            case "south":
            case "east":
            case "west":
            case "up":
            case "down":

                move(command);
                break;

            case "go":

                if (!argument.isEmpty()) {

                    move(argument.toLowerCase());

                } else {

                    print("Go where?");
                }

                break;

          
            case "look":

                displayRoomDescription();
                break;

          
            case "take":

                if (!argument.isEmpty()) {

                    takeItem(argument);

                } else {

                    print("Take what?");
                }

                break;

            case "i":
            case "inventory":

                showInventory();
                break;

           
            case "use":

                if (!argument.isEmpty()) {

                    useItem(argument);

                } else {

                    print("Use what?");
                }

                break;

         
            case "open":

                if (!argument.isEmpty()) {

                    Item2 item = findItem(argument);

                    if (item != null) {

                        item.open(null);

                    } else {

                        print("You don't see that item.");
                    }

                } else {

                    print("Open what?");
                }

                break;

          
            case "close":

                if (!argument.isEmpty()) {

                    Item2 item = findItem(argument);

                    if (item != null) {

                        item.close(null);

                    } else {

                        print("You don't see that item.");
                    }

                } else {

                    print("Close what?");
                }

                break;

            case "read":

                if (!argument.isEmpty()) {

                    Item2 item = findItem(argument);

                    if (item != null) {

                        item.read(null);

                    } else {

                        print("You don't see that item.");
                    }

                } else {

                    print("Read what?");
                }

                break;
        
            case "talk":

                if (!argument.isEmpty()) {

                    String npcName = argument;

                    if (npcName.toLowerCase().startsWith("to ")) {
                        npcName = npcName.substring(3).trim();
                    }

                    NPC npc = currentroom.getNPC(npcName);

                    if (npc != null) {
                        npc.talk();
                    } else {
                        print("There is nobody by that name here.");
                    }

                } else {
                    print("Talk to whom?");
                }

                break;

          
            case "give":

                String[] parts = argument.split("\\s+");

                if (parts.length >= 2) {

                    String itemName = parts[0];
                    String npcName = parts[1];

                    NPC npc = currentroom.getNPC(npcName);
                    Item2 item = findInventoryItem(itemName);

                    if (npc != null && item != null) {
                        npc.give(item);
                    } else if (npc == null) {
                        print("That person is not here.");
                    } else {
                        print("You don't have that item.");
                    }

                } else {
                    print("Use: give [item] [NPC]");
                }

                break;
            case "win":

                NPC guardian = currentroom.getNPC("Guardian");

                if (guardian != null) {
                    guardian.winGame();
                } else {
                    print("You need to find Guardian before you can win!");
                }

                break;
        
            case "save":

                saveGame();
                break;

            
            case "load":

                loadGame();
                break;

            case "help":

                print("♡ SHAMAR'S WORLD COMMANDS ♡");
                print("look - Look around");
                print("north, south, east, west, up, down - Move");
                print("go north - Move in a direction");
                print("take [item] - Pick up an item");
                print("use [item] - Use an item");
                print("open [item] - Open an item");
                print("close [item] - Close an item");
                print("read [item] - Read an item");
                print("i - Inventory");
                print("save - Save game");
                print("load - Load game");
                print("exit - Exit game");
                print("talk [NPC] - Talk to someone");
                print("give [item] [NPC] - Give an item to someone");
                print("win - Complete the game after helping Guardian");
                break;

         
            case "exit":

                print("Goodbye, magical adventurer! ♡");
                break;

            default:

                print("I don't understand that command. Type help!");
        }
        
    }

    public static void saveGame() {

        try (ObjectOutputStream out =
                new ObjectOutputStream(
                    new FileOutputStream("saveGame2.sav"))) {

            out.writeObject(currentroom);
            out.writeObject(items);
            out.writeObject(rooms);

            print("♡ Game saved successfully! ♡");

        } catch (IOException e) {

            print("Save error: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public static void loadGame() {

        try (ObjectInputStream in =
                new ObjectInputStream(
                    new FileInputStream("saveGame2.sav"))) {

            currentroom = (Room2) in.readObject();

            items = (ArrayList<Item2>) in.readObject();

            rooms = (HashMap<String, String>)
                    in.readObject();

            print("♡ Game loaded successfully! ♡");

            displayRoomDescription();

        } catch (IOException | ClassNotFoundException e) {

            print("Load error: " + e.getMessage());
        }
    }

    public static void addInventoryItem(Item2 item) {
        items.add(item);
    }

    
    public static void main(String[] args) {

      
        RoomDescriptions();

       
        Room2.allRooms.clear();

        currentroom = World2.buildWorld();

        System.out.println("Basement locked: "
        	    + Room2.allRooms.get(5).getLocked());
        RoomDescriptions2();

       
        SwingUtilities.invokeLater(() -> {

            gui = new GameGui2();

            gui.setCommandHandler(command -> {
                runGameGUI(command);
            });

            gui.setVisible(true);

            print("♡ WELCOME TO SHAMAR'S WORLD! ♡");
            print("Your adventure starts in the Living Room!");
            print("");

            displayRoomDescription();

            print("");
            print("Type help to see your commands!");
        });
    }
}

