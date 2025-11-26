package matus;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;

public class Genre {
  private SimpleIntegerProperty id = new SimpleIntegerProperty();
  private SimpleStringProperty name = new SimpleStringProperty();

  public Genre(int id, String name) {
    this.id.set(id);
    this.name.set(name);
  }

  public SimpleIntegerProperty getId() {
    return id;
  }

  public void setId(int id) {
    this.id.set(id);
  }

  public SimpleStringProperty getName() {
    return name;
  }

  public void setName(String name) {
    this.name.set(name);
  }

}
