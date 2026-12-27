package qahomework.lesson24;

public class Purchase {
  private final int id;

  private final String name;

  public Purchase(int id, String name) {
    this.id = id;
    this.name = name;
  }

  public int getId() {
    return id;
  }

  public String getName() {
    return name;
  }

  @Override
  public String toString() {
    return "Purchase [id=" + id + ", name=" + name + "]";
  }
}
