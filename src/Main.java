import AllHumans.*;
import AllMoves.*;
import Table.*;

public class Main {
    public static void main(String[] args) {

        Performance performance = new Performance();
        MumiMama mumiMama = new MumiMama();
        Orchestra orchestra = new Orchestra();
        Lapset lapset = new Lapset();

        performance.viewersBegin.getHumanType();
        performance.mymla.getActorType();
        performance.lapsiMy.getActorType();
        performance.viewersMiddle.getHumanType();
        performance.snusmumrik.getActorType();
        performance.lapset.getActorType();
        performance.viewersEnd.getHumanType();

        performance.mymla.beonScene();
        performance.lapsiMy.beonScene();
        performance.viewersBegin.see();
        performance.mymla.todosmth();
        performance.lapsiMy.todosmth();
        performance.mymla.gooutScene();
        performance.lapsiMy.gooutScene();

        new ViewersEx.BecomingHappy().Thinking();
        performance.OpinionHappy();

        performance.viewersMiddle.todosmth();

        PlayCharacterMoves begin = () -> System.out.println("The story began with him.");
        PlayCharacterMoves wave = () -> System.out.println("He was swept away by a wave.");
        PlayCharacterMoves adventures = () -> System.out.println("Then he had terrible adventures.");
        PlayCharacterMoves gohome = () -> System.out.println("In the end he (or maybe she, we still don't know) returned home.");
        PlayCharacterMoves end = () -> System.out.println("Everyone was overjoyed.");

        begin.playPlay();
        wave.playPlay();
        adventures.playPlay();
        gohome.playPlay();
        end.playPlay();

        performance.snusmumrik.todosmth();
        performance.lapset.gotoScene();
        System.out.println(lapset);
        //performance.lapset.todosmth();
        performance.viewersEnd.gotoscene();
        performance.viewersEnd.eat();
        Admission.lay();

        mumiMama.todosmth();
        Food.lay();
        orchestra.todosmth();
    }
}
