
package Game2;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;

public class Room2 implements Serializable {

    private static final long serialVersionUID = 1L;

    public static ArrayList<Room2> allRooms = new ArrayList<>();

    private String name;
    private String description;
    private Room2[] rooms;
    private HashMap<String, Item2> items;
    private ArrayList<NPC> npcs;
    private boolean locked;
    private NPC npc;
    public Room2(String n) {
        name = n;
        rooms = new Room2[6];
        items = new HashMap<>();
        npcs = new ArrayList<>();
        description = Game2.rooms.get(n);
        locked = false;

        allRooms.add(this);
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public void setName(String newName) {
        name = newName;
    }

    public void setDescription(String newDescription) {
        description = newDescription;
    }

    public boolean getLocked() {
        return locked;
    }

    public void setLocked(boolean locked) {
        this.locked = locked;
    }

    public void addExit(Room2 r, int i) {
        rooms[i] = r;
    }

    public Room2 getExit(int i) {
        return rooms[i];
    }

    public Item2 getItem(String itemName) {

        for (String key : items.keySet()) {

            if (key.equalsIgnoreCase(itemName)) {
                return items.get(key);
            }
        }

        return null;
    }

    public Item2 getItem2(String itemName) {
        return getItem(itemName);
    }

    public void addItem(Item2 item) {
        items.put(item.getName(), item);
    }

    public void removeItem(String itemName) {

        Item2 item = getItem(itemName);

        if (item != null) {
            items.remove(item.getName());
        }
    }


    public void addNPC(NPC npc) {
        npcs.add(npc);
    }


    public NPC getNPC(String npcName) {

        for (NPC npc : npcs) {

            if (npc.getname().equalsIgnoreCase(npcName)) {
                return npc;
            }
        }

        return null;
    }
    public void removeNPC(String npcName) {

        NPC npc = getNPC(npcName);

        if (npc != null) {
            npcs.remove(npc);
        }
    }
    public String getRoomContents() {

        String result = "\nItems in this room:\n";

        if (items.isEmpty()) {
            result += "There are no items here.\n";
        } else {
            for (Item2 item : items.values()) {
                result += "- " + item.getName() + "\n";
            }
        }

        result += "\nPeople in this room:\n";

        if (npcs.isEmpty()) {
            result += "Nobody is here.\n";
        } else {
            for (NPC npc : npcs) {
                result += "- " + npc.getname() + "\n";
            }
        }

        return result;
    }

    @Override
    public String toString() {

        if (description == null || description.isEmpty()) {
            return "This room is " + name
                + ".\n\nNo description found!"
                + getRoomContents();
        }

        return "This room is " + name + ".\n\n"
            + description + getRoomContents();
    }

public String getItemList() {

    if (items.isEmpty()) {
        return "There are no items in this room.";
    }

    String result = "Items in this room: ";

    for (Item2 item : items.values()) {
        result += item.getName() + ", ";
    }

    return result.substring(0, result.length() - 2);
}
public void setNPC(NPC npc) {
    this.npc = npc;
}

public NPC getNPC() {
    return npc;
}
}
