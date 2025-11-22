import AllMoves.PlayCharacterMoves;

public class Play implements PlayCharacterMoves{
    public static void main(String[] args) {
        PlayCharacterMoves begin = () -> {
                System.out.println("The story began with him");
        };
        PlayCharacterMoves wave = () -> {
            System.out.println("He was swept away by a wave");
        };
        PlayCharacterMoves adventures = () -> {
            System.out.println("Then he had terrible adventures");
        };
        PlayCharacterMoves gohome = () -> {
            System.out.println("In the end he (or maybe she, we still don't know) returned home");
        };
        PlayCharacterMoves end = () -> {
            System.out.println("Everyone was overjoyed");
        };

        begin.playPlay();
        wave.playPlay();
        adventures.playPlay();
        gohome.playPlay();
        end.playPlay();

    }

    @Override
    public void playPlay() {

    }
}