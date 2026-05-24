package ui;

import dao.MovieDAO;
import model.Movie;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;

public class DashboardFrame extends JFrame {

    JTable table;

    public DashboardFrame() {

        setTitle("Dashboard");

        setSize(700, 500);

        setLocationRelativeTo(null);

        String[] columns = {
                "ID",
                "Movie",
                "Genre",
                "Language",
                "Duration",
                "Price"
        };

        DefaultTableModel model =
                new DefaultTableModel(columns, 0);

        table = new JTable(model);

        JScrollPane pane =
                new JScrollPane(table);

        add(pane);

        MovieDAO movieDAO =
                new MovieDAO();

        ArrayList<Movie> list =
                movieDAO.getAllMovies();

        for (Movie movie : list) {

            model.addRow(new Object[]{

                    movie.getId(),
                    movie.getMovieName(),
                    movie.getGenre(),
                    movie.getLanguage(),
                    movie.getDuration(),
                    movie.getPrice()
            });
        }

        setVisible(true);
    }
}