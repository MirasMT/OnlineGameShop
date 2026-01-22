public class Game {
    private int id;
    private String title;
    private String genre;
    private double price;
    private String developer;
    private int releaseYear;
    private double rating;

    public Game(int id, String title, String genre, double price, String developer, int releaseYear, double rating) {
        this.id = id;
        this.title = title;
        this.genre = genre;
        this.price = price;
        this.developer = developer;
        this.releaseYear = releaseYear;
        this.rating = rating;
    }

    @Override
    public String toString() {
        return "ID: " + id + " | " + title + " (" + releaseYear + ") | " + genre +
                " | $" + price + " | Dev: " + developer + " | Rating: " + rating;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getGenre() { return genre; }
    public double getPrice() { return price; }
    public String getDeveloper() { return developer; }
    public int getReleaseYear() { return releaseYear; }
    public double getRating() { return rating; }
}
