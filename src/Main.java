import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        try (Scanner scanner = new Scanner(System.in)) {

            System.out.print("Enter artist name: ");
            String name = scanner.nextLine();

            System.out.print("Enter artist country: ");
            String country = scanner.nextLine();

            Artist artist = new Artist(name, country);
            ArtGalleryDB.addArtist(artist);

            System.out.print("Enter artwork title: ");
            String title = scanner.nextLine();

            System.out.print("Enter year: ");
            int year = scanner.nextInt();

            System.out.print("Enter price: ");
            double price = scanner.nextDouble();

            Artwork artwork = new Artwork(title, year, price, artist);
            ArtGalleryDB.addArtwork(artwork, 1);

            ArtGalleryDB.showArtworks();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
