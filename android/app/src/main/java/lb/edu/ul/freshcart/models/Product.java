
package lb.edu.ul.freshcart.models;

public class Product {

    private int id;
    private String name;
    private String unit;
    private double price;
    private String category;
    private int imageResId;

    public Product(int id, String name, String unit,
                   double price, String category, int imageResId) {
        this.id = id;
        this.name = name;
        this.unit = unit;
        this.price = price;
        this.category = category;
        this.imageResId = imageResId;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getUnit() {
        return unit;
    }

    public double getPrice() {
        return price;
    }

    public String getCategory() {
        return category;
    }

    public int getImageResId() {
        return imageResId;
    }
}
