//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        String[] songs = {"Headtaps, rylo rod, proud of me, going strong, road to riches"};

        String songAtIndex0 = getSong(songs, 0);
        System.out.println("Song at index 0 :"+ songAtIndex0);

        String songAtIndex5 = getSong(songs, 5);
        System.out.println("Song at index 5 :" + songAtIndex5);

        int playcount = 0;
        playcount = incrementPlayCount(playcount);
        playcount = incrementPlayCount(playcount);

        System.out.println("Play count for Song 1 :" + playcount);

    }

    public static String getSong(String[] songs, int index) {
        if (index >= 0 && index < songs.length) {
            return songs[index];
        } else {
            return "Invaild index";
        }
    }

    public static int incrementPlayCount(int playcount) {
        return ++playcount;
    }
}
