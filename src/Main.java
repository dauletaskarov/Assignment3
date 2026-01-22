public class Main {
    public static void main(String[] args) {

        try {
            Artist artist = new Artist("Vincent van Gogh", "Netherlands");
            ArtGalleryDB.addArtist(artist);

            Artwork artwork = new Artwork(
                    "Starry Night",
                    1889,
                    1000000,
                    artist
            );

            ArtGalleryDB.addArtwork(artwork, 1);
            ArtGalleryDB.showArtworks();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
