package AllHumans;

public class LapsiMy extends Actor{

    @Override
    public String getActorType() {
        return Actors.MY.getActorType();
    }
    @Override
    public void beonScene(){System.out.println(getActorType() + " was on scene.");}
    @Override
    public void todosmth() {

        System.out.println(getActorType() + " kissed her face.");
    }
    @Override
    public void gooutScene(){System.out.println(getActorType() + " went away from scene.");}
}
