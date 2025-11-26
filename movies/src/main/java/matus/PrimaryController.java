package matus;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.input.MouseEvent;

public class PrimaryController {

    @FXML
    private TableColumn<Genre, String> genreCol;

    @FXML
    private Label genresCountLabel;

    @FXML
    private TableColumn<Movie, Number> lengthCol;

    @FXML
    private TableColumn<Movie, String> linkCol;

    @FXML
    private TableView<Genre> tableGenre;

    @FXML
    private TableView<Movie> tableMovie;

    @FXML
    private TableColumn<Movie, String> titleCol;

    @FXML
    private TableColumn<Movie, Number> yearCol;

    private ObservableList<Movie> movieData = FXCollections.observableArrayList();
    private ObservableList<Genre> genreData = FXCollections.observableArrayList();

    @FXML
    private void initialize() {
        tableMovie.setItems(movieData);
        tableGenre.setItems(genreData);
        lengthCol.setCellValueFactory(c -> c.getValue().getLength());
        yearCol.setCellValueFactory(c -> c.getValue().getYear());
        linkCol.setCellValueFactory(c -> c.getValue().getLink());
        titleCol.setCellValueFactory(c -> c.getValue().getTitle());
        genreCol.setCellValueFactory(c -> c.getValue().getName());

        try {
            Connection con = getConnection();
            PreparedStatement ps = con.prepareStatement("SELECT * FROM movie");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                movieData.add(new Movie(rs.getInt("id"), rs.getInt("length"), rs.getInt("year"), rs.getString("title"),
                        rs.getString("link")));
            }

            con.close();
        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection("jdbc:mysql://localhost:3306/javafx_db", "root", "root");
    }

    @FXML
    void loadGenres(MouseEvent event) {
        genreData.clear();
        try {
            Connection con = getConnection();
            PreparedStatement ps = con.prepareStatement(
                    "SELECT m.id, g.name FROM genre g JOIN movie_genres mg ON mg.genre_id = g.id JOIN movie m ON mg.movie_id = m.id WHERE m.id = ?;");
            ps.setInt(1, tableMovie.getSelectionModel().getSelectedItem().getIdValue());
            ResultSet rs = ps.executeQuery();

            int count = 0;
            while (rs.next()) {
                genreData.add(new Genre(rs.getInt("m.id"), rs.getString("g.name")));
                count++;
            }
            genresCountLabel.setText("Film má " + count + "  žánrov");

            con.close();
        } catch (SQLException e) {
            System.out.println(e);
        }
    }

}
