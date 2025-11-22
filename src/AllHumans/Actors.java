package AllHumans;

import AllMoves.ActorMoves;

public enum Actors implements ActorMoves {
    MYMLA("Mymla"),
    MY("Lapsi My"),
    SNUSMUMRIK("Snusmumrik"),
    LAPSET("Lapset");

    private final String actorType;
    Actors(String actorType){
        this.actorType = actorType;
    }

    @Override
    public void gotoScene() {

    }

    @Override
    public void beonScene() {

    }

    @Override
    public void gooutScene() {

    }

    public String getActorType(){
        return actorType;
    }

    @Override
    public void todosmth() {

    }
}