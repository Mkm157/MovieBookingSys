package model;

public class Movie {

    private int id;
    private String movieName;
    private String genre;
    private String language;
    private String duration;
    private double price;

    public Movie() {
    }

    public Movie(String movieName,
                 String genre,
                 String language,
                 String duration,
                 double price) {

        this.movieName = movieName;
        this.genre = genre;
        this.language = language;
        this.duration = duration;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMovieName() {
        return movieName;
    }

    public void setMovieName(String movieName) {
        this.movieName = movieName;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public String getDuration() {
        return duration;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}