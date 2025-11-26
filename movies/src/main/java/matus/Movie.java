package matus;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;

public class Movie {
  private SimpleIntegerProperty id = new SimpleIntegerProperty();
  private SimpleIntegerProperty length = new SimpleIntegerProperty();
  private SimpleIntegerProperty year = new SimpleIntegerProperty();
  private SimpleStringProperty title = new SimpleStringProperty();
  private SimpleStringProperty link = new SimpleStringProperty();

  public Movie(int id, int length, int year,
      String title, String link) {
    this.id.set(id);
    this.length.set(length);
    this.year.set(year);
    this.title.set(title);
    this.link.set(link);
  }

  public int getIdValue() {
    return id.get();
  }

  public SimpleIntegerProperty getId() {
    return id;
  }

  public void setId(int id) {
    this.id.set(id);
  }

  public SimpleIntegerProperty getLength() {
    return length;
  }

  public void setLength(int length) {
    this.length.set(length);
  }

  public SimpleIntegerProperty getYear() {
    return year;
  }

  public void setYear(int year) {
    this.year.set(year);
  }

  public SimpleStringProperty getTitle() {
    return title;
  }

  public void setTitle(String title) {
    this.title.set(title);
  }

  public SimpleStringProperty getLink() {
    return link;
  }

  public void setLink(String link) {
    this.link.set(link);
  }
}
