package AllHumans;

public class Snusmumrik extends Actor{
    @Override
    public String getActorType() {

        return Actors.SNUSMUMRIK.getActorType();
    }

    @Override
    public void todosmth() {

        System.out.println(getActorType() + " started getting up lapset.");
    }
}
