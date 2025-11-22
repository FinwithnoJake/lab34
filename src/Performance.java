import AllExeptions.AngryException;
import AllExeptions.ClapException;
import AllHumans.*;

public class Performance{
    Viewers.ViewersBegin viewersBegin = new Viewers.ViewersBegin();
    Mymla mymla = new Mymla();
    LapsiMy lapsiMy = new LapsiMy();
    Viewers.ViewersMiddle viewersMiddle = new Viewers.ViewersMiddle();
    Snusmumrik snusmumrik = new Snusmumrik();
    Lapset lapset = new Lapset();
    Viewers.ViewersEnd viewersEnd = new Viewers.ViewersEnd();
    public void OpinionHappy() {
        try {
            ViewersEx.opinion();
            ViewersEx.thinkaboutClap();
            System.out.println("Everyone is happy, wonderful!");
        } catch (ClapException | AngryException e) {
            System.out.println("Jesus, " + e.getMessage() + " People are so rude");
        }
    }

}



//creating all people
//add play
//right por'adok
//EXEPTIONS!!!!!!!
//po suti svojej - main, no hoteloc' nemnogo povij'obivatc'a