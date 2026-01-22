import java.sql.*;

public class ArtGalleryDB {

    private static final String URL = "jdbc:postgresql://localhost:5432/artgallery";
    private static final String USER = "postgres";
    private static final String PASSWORD = "Rollan123";

    public static Connection connect() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static void addArtist(Artist artist) throws SQLException {
        String sql = "INSERT INTO artists(name, country) VALUES (?, ?)";
        try (Connection c = connect();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, artist.getName());
            ps.setString(2, artist.getCountry());
            ps.executeUpdate();
        }
    }

    public static void addArtwork(Artwork artwork, int artistId) throws SQLException {
        String sql = "INSERT INTO artworks(title, year, price, artist_id) VALUES (?, ?, ?, ?)";
        try (Connection c = connect();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, artwork.getTitle());
            ps.setInt(2, artwork.getYear());
            ps.setDouble(3, artwork.getPrice());
            ps.setInt(4, artistId);
            ps.executeUpdate();
        }
    }

    public static void showArtworks() throws SQLException {
        String sql = "SELECT title, year, price FROM artworks";
        try (Connection c = connect();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                System.out.println(
                        rs.getString("title") + " | " +
                                rs.getInt("year") + " | $" +
                                rs.getDouble("price")
                );
            }
        }
    }
}
