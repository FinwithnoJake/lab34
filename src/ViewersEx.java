import AllExeptions.AngryException;
import AllExeptions.ClapException;
import AllHumans.Human;
import AllHumans.Humans;

import java.util.Random;

public class ViewersEx extends Human {
    @Override
    public String getHumanType() {
        return Humans.VIEWERS.getHumanType();
    }

    @Override
    public void todosmth() {
        System.out.println(getHumanType() + " saw how");
    }
    private static boolean isHappy = false;

    public static void opinion() throws AngryException {
        Random random = new Random();
        if (random.nextBoolean()) {
            throw new AngryException("Viewers didn't like My and Mymla.");
        } else {
            isHappy = true;
            System.out.println("Viewers decided that My and Mymla are not bad.");
        }
    }

    public static boolean isHappy() {
        return isHappy;
    }

    public static void thinkaboutClap() {
        if (!isHappy()) {
            throw new ClapException("Someone still didn't clap.");
        }
        System.out.println("Everyone clapped.");
    }


    static class BecomingHappy {
        public void Thinking() {
            try {
                opinion();
                System.out.println("Everyone thinking about scene");
            } catch (AngryException e) {
                System.out.println("Unfortunately " + e.getMessage());
            }
        }
    }
}