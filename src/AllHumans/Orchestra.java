package AllHumans;

public class Orchestra extends Human{

    @Override
    public String getHumanType() {
        return Humans.ORCHESTRA.getHumanType();
    }

    @Override
    public void todosmth() {
        System.out.println(getHumanType() + " began playing Hemul's march.");
    }
}
