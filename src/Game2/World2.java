
package Game2;

public class World2 {

    public static Room2 buildWorld() {

        Room2 livingroom = new Room2("Living Room");
        Room2 bedroom = new Room2("Bedroom");
        Room2 streamRoom = new Room2("Stream Room");
        Room2 kitchen = new Room2("Kitchen");
        Room2 poolRoom = new Room2("Pool Room");
        Room2 basement = new Room2("Basement");

        // Living Room exits
        livingroom.addExit(kitchen, 0);
        livingroom.addExit(streamRoom, 1);
        livingroom.addExit(bedroom, 2);

        // Kitchen exits
        kitchen.addExit(livingroom, 1);
        kitchen.addExit(poolRoom, 3);

        // Stream Room exits
        streamRoom.addExit(livingroom, 0);

        // Bedroom exits
        bedroom.addExit(livingroom, 3);
        bedroom.addExit(basement, 4);

        // Pool Room exits
        poolRoom.addExit(kitchen, 2);

        // Basement exits
        basement.addExit(bedroom, 5);

        // Create items
        Item2 key = new Item2("key", false);
        Item2 tool = new Item2("tool", false);
        Item2 musicbox = new Item2("musicbox", false);
        Item2 flashlight = new Item2("flashlight", false);
        Item2 knife = new Item2("Knife", false);
        Item2 mysteriousorb = new Item2("MysteriousOrb", false);
        Item2 couch = new Item2("couch", true);
        Camera camera = new Camera();
        Laptop laptop = new Laptop();
        KitchenDrawer drawer = new KitchenDrawer();
        ElectricityBox electricityBox = new ElectricityBox();

        //items to rooms
        bedroom.addItem(key);

        livingroom.addItem(tool);
        livingroom.addItem(musicbox);
        livingroom.addItem(couch);

        kitchen.addItem(flashlight);
        kitchen.addItem(knife);
        kitchen.addItem(mysteriousorb);
     // Stream Room
        streamRoom.addItem(camera);
        streamRoom.addItem(laptop);

        // kitchen
        kitchen.addItem(drawer);

        //basement
        basement.addItem(electricityBox);
        return livingroom;
    }

    public static void main(String[] args) {

        Room2 room = buildWorld();

        System.out.println(room);

        room = room.getExit(0);
        System.out.println(room);

        room = room.getExit(1);
        System.out.println(room);

        room = room.getExit(2);
        System.out.println(room);

        room = room.getExit(3);
        System.out.println(room);

        room = room.getExit(4);
        System.out.println(room);
    }
}

