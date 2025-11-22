package AllHumans;

import AllMoves.ActorMoves;

abstract class Actor implements ActorMoves{
    @Override
    public void todosmth(){}
    @Override
    public void gotoScene(){
        System.out.println(getActorType() +  " went on scene.");
    }
    @Override
    public void beonScene(){System.out.println(getActorType() + " was on scene.");}
    @Override
    public void gooutScene(){
        System.out.println(getActorType() + " went away from scene.");
    };
    @Override
    public int hashCode(){
        return 0;
    }

    @Override
    public String getActorType() {
        return getActorType();
    }

}
