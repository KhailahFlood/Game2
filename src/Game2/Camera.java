package Game2;

public class Camera extends Item2 {

    public Camera() {
        super("camera", false);
    }

    @Override
    public void use() {
        Game2.print("You take a picture with the camera.");
        Game2.print("You notice someone in the background!");
    }
}