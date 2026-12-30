
public class MaggiEdition {

	public static void main (String...args) {
    java.util.Scanner input = new java.util.Scanner (System.in);
    System.out.print("Enter a number between 1 and 12: ");
    String number = input.nextLine();
    MaggiEditionLyrics lyricss = new MaggiEditionLyrics();
    lyricss.maggiEditionLyrics(number);
	}
}
