package AllHumans;

public class Mymla extends Actor{
    @Override
    public void beonScene(){System.out.println(getActorType() + " was on scene.");
    }
    @Override
    public String getActorType() {
        return Actors.MYMLA.getActorType();
    }

    @Override
    public void todosmth() {
        System.out.println(getActorType() + " raised lapsi My.");
    }
    @Override
    public void gooutScene(){System.out.println(getActorType() + " went away from scene.");    }
}
