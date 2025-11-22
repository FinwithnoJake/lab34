package AllHumans;

public class Lapset extends Actor{

    private int count;

    @Override
    public String getActorType() {
        return Actors.LAPSET.getActorType();
    }
    @Override
    public void gotoScene(){System.out.println(getActorType() +  " went on scene.");}

    @Override
    public String toString() {
        count = 7;
        return (count + " " + getActorType() + " made play funnier.");
        }
}


