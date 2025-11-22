package AllHumans;

import AllMoves.HumanMoves;

public enum Humans implements HumanMoves {
    VIEWERS("Viewers"),
    MUMI_MAMA("Mumi-mama"),
    ORCHESTRA("Orchesta"),
    HUMANS("Humans");

    private final String humanType;
    Humans(String humanType){
        this.humanType = humanType;
    }

    @Override
    public void todosmth() {

    }
    @Override
    public String getHumanType(){
        return humanType;
    }

}
