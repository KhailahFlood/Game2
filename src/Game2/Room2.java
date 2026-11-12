
package Game2;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;

public class Room2 implements Serializable {

    private static final long serialVersionUID = 1L;

    public static ArrayList<Room2> allRooms = new ArrayList<>();

    private String name;
    private Room2[] rooms;
    private HashMap<String, Item2> items;

    public Room2(String n) {
        name = n;
        rooms = new Room2[6];
        items = new HashMap<>();
        allRooms.add(this);
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return Game2.rooms.get(name);
    }

    public void setName(String newName) {
        name = newName;
    }

    public void setDescription(String newDescription) {
        Game2.rooms.put(name, newDescription);
    }

    @Override
    public String toString() {
        String description = Game2.rooms.get(name);

        if (description == null || description.isEmpty()) {
            return "This room is " + name
                + ".\n\nNo description found!";
        }

        return "This room is " + name + ".\n\n" + description;
    }

    public void addExit(Room2 r, int i) {
        rooms[i] = r;
    }

    public Room2 getExit(int i) {
        return rooms[i];
    }

    public Item2 getItem2(String itemName) {
        if (items.containsKey(itemName)) {
            return items.get(itemName);
        }

        return null;
    }

    public void addItem(Item2 item) {
        items.put(item.getName(), item);
    }

    public void removeItem(String itemName) {
        if (items.containsKey(itemName)) {
            items.remove(itemName);
        }
    }
}

