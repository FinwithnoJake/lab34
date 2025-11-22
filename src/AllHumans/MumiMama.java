package AllHumans;

public class MumiMama extends Human{

    @Override
    public String getHumanType() {
        return Humans.MUMI_MAMA.getHumanType();
    }

    @Override
    public void todosmth() {
        System.out.println(getHumanType() + " got rid of skirts.");
        System.out.println(getHumanType() + " was walking back and front.");
        System.out.println(getHumanType() + " was delivering cups of coffee.");
    }

}
