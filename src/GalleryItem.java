public abstract class GalleryItem {

    private final String title;
    private final int year;

    public GalleryItem(String title, int year) {
        this.title = title;
        this.year = year;
    }

    public String getTitle() {
        return title;
    }

    public int getYear() {
        return year;
    }

    public abstract double getPrice();
}
