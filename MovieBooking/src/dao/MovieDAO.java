package dao;

import database.DBConnection;
import model.Movie;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class MovieDAO {

    public ArrayList<Movie> getAllMovies() {

        ArrayList<Movie> list = new ArrayList<>();

        try {

            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM movies";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Movie movie = new Movie();

                movie.setId(rs.getInt("id"));
                movie.setMovieName(
                        rs.getString("movie_name")
                );

                movie.setGenre(
                        rs.getString("genre")
                );

                movie.setLanguage(
                        rs.getString("language")
                );

                movie.setDuration(
                        rs.getString("duration")
                );

                movie.setPrice(
                        rs.getDouble("price")
                );

                list.add(movie);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}