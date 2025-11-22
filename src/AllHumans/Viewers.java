package AllHumans;

import AllMoves.ViewersMoves;

public abstract class Viewers extends Human implements ViewersMoves{

    public static class ViewersBegin{
        public String getHumanType() {
            return Humans.VIEWERS.getHumanType();
        }
        public void see(){
            System.out.print(getHumanType() + " saw how ");
        }
    }

    public static class ViewersMiddle {
        public String getHumanType() {
            return Humans.VIEWERS.getHumanType();
        }
        public void todosmth() {
            System.out.println(getHumanType() + " understood that everyone speak as normal.");
            System.out.println(getHumanType() + " didn't mind and started understanding the play.");
        }
    }

    public static class ViewersEnd {
        public String getHumanType() {
            return Humans.VIEWERS.getHumanType();
        }
        public void gotoscene() {
            System.out.println(getHumanType() + " went to scene.");
        }
        public void eat() {
            System.out.print(getHumanType() + " started eating their admission");
        }

    }
}