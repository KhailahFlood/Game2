
package Game2;

public class World2 {

    public static Room2 buildWorld() {

        Room2 livingroom = new Room2("Living Room");
        Room2 bedroom = new Room2("Bedroom");
        Room2 streamRoom = new Room2("Stream Room");
        Room2 kitchen = new Room2("Kitchen");
        Room2 poolRoom = new Room2("Pool Room");
        Room2 basement = new Room2("Basement");
        NPC guardian = new NPC("Guardian");
        basement.addNPC(guardian);
        livingroom.addExit(kitchen, 0);
        livingroom.addExit(streamRoom, 1);
        livingroom.addExit(bedroom, 2);

     
        kitchen.addExit(livingroom, 1);
        kitchen.addExit(poolRoom, 3);

        streamRoom.addExit(livingroom, 0);

       basement.setLocked(false);
        bedroom.addExit(livingroom, 3);
        bedroom.addExit(basement, 5);

        poolRoom.addExit(kitchen, 2);

        basement.addExit(bedroom, 4);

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
        SoundBoard soundboard = new SoundBoard();
     
        bedroom.addItem(key);

      
        livingroom.addItem(tool);
        livingroom.addItem(musicbox);
        livingroom.addItem(couch);
        livingroom.addItem(soundboard);
        
        kitchen.addItem(flashlight);
        kitchen.addItem(knife);
        kitchen.addItem(mysteriousorb);
        kitchen.addItem(drawer);

        streamRoom.addItem(camera);
        streamRoom.addItem(laptop);

        
        basement.addItem(electricityBox);
      
       
   

        return livingroom;
    }

    public static void main(String[] args) {

        Room2 room = buildWorld();

        System.out.println(room);
        
    }
}

