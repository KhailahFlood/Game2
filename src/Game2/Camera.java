
package Game2;

public class Camera extends Item2 {

    public static boolean cameraOn = false;

    public Camera() {
        super("camera", false);
    }

    @Override
    public void use() {

        if (!Game2.powerOn) {
            Game2.print("The camera has no power!");
            Game2.print("Turn on the electricity first.");
            return;
        }

        if (!cameraOn) {
            cameraOn = true;

            Game2.print("You turn on your camera!");
            Game2.print("The camera light turns green.");
            Game2.print("Your camera is ready for streaming YAYYYY YOU WONNNN!");
        } else {
            Game2.print("Your camera is already on!");
        }
    }
}
