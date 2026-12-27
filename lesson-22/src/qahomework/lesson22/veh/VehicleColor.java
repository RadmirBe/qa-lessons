package qahomework.lesson22.veh;

public enum VehicleColor {
  RED("#FF0000"),
  GREEN("#00FF00"),
  BLUE("#0000FF");

  private final String cssColor;

  VehicleColor(String cssColor) {
    this.cssColor = cssColor;
  }

  public String getCssColor() {
    return cssColor;
  }
}
