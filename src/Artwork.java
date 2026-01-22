public class Artwork extends GalleryItem {

    private final double price;
    private final Artist artist;

    public Artwork(String title, int year, double price, Artist artist) {
        super(title, year);
        this.price = price;
        this.artist = artist;
    }

    @Override
    public double getPrice() {
        return price;
    }

    public Artist getArtist() {
        return artist;
    }

    @Override
    public String toString() {
        return getTitle() + " (" + getYear() + "), $" + price + ", " + artist;
    }
}
