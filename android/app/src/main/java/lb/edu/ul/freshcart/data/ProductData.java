package lb.edu.ul.freshcart.data;

import java.util.ArrayList;
import java.util.List;

import lb.edu.ul.freshcart.R;
import lb.edu.ul.freshcart.models.Product;

public class ProductData {

    // {category, icon, "name,unit,price;..."}
    private static final String[][] DATA = {
            {"Fruits & Veg", "🥬",
                    "Apples,1 kg,2.50;Bananas,1 kg,1.60;Oranges,1 kg,1.85;Strawberries,500 g,2.50;Tomatoes,1 kg,2.25;Potatoes,1 kg,1.30;Cucumbers,1 kg,1.50;Carrots,1 kg,1.40;Lettuce,1 head,1.30;Onions,1 kg,1.20"},
            {"Dairy & Eggs", "🥛",
                    "Fresh Milk,1 L,1.95;Greek Yogurt,150 g,1.35;Plain Yogurt,1 kg,2.50;Cheddar Cheese,200 g,2.50;Mozzarella Cheese,200 g,2.80;Butter,200 g,2.50;Labneh,400 g,2.50;Eggs,12 pieces,2.75;Cooking Cream,200 ml,1.80"},
            {"Bakery", "🥖",
                    "Arabic Bread,1 pack,1.00;White Toast Bread,1 loaf,1.50;Brown Toast Bread,1 loaf,1.75;Baguette,1 piece,0.60;Croissant,1 piece,1.05;Burger Buns,4 pieces,2.00;Hot Dog Buns,6 pieces,3.10"},
            {"Meat", "🍗",
                    "Chicken Breast,1 kg,10.50;Whole Chicken,1 kg,5.50;Chicken Wings,1 kg,4.50;Minced Beef,1 kg,12.00;Beef Steak,1 kg,15.00;Beef Cubes,1 kg,12.50;Chicken Nuggets,500 g,4.00"},
            {"Seafood", "🐟",
                    "Fresh Salmon,1 kg,18.00;Fresh Tilapia,1 kg,7.00;Shrimp,500 g,7.00;Frozen Fish Fillets,1 kg,9.00;Canned Tuna,185 g,1.40"},
            {"Grains", "🍝",
                    "White Rice,1 kg,1.90;Basmati Rice,1 kg,2.50;Spaghetti,500 g,1.25;Penne Pasta,500 g,1.30;Vermicelli,500 g,1.20;Red Lentils,1 kg,1.50;Chickpeas,1 kg,2.00;Bulgur,1 kg,1.50;Oats,500 g,2.00"},
            {"Canned", "🥫",
                    "Tomato Paste,70 g,0.60;Canned Corn,340 g,1.00;Canned Mushrooms,400 g,1.95;Canned Beans,400 g,1.10;Canned Chickpeas,400 g,0.80;Green Olives,500 g,2.50;Pickles,500 g,2.00;Tomato Sauce,400 g,1.75"},
            {"Drinks", "🥤",
                    "Mineral Water,1.5 L,0.70;Orange Juice,1 L,2.25;Apple Juice,1 L,1.80;Coca-Cola,330 ml,0.75;Pepsi,330 ml,0.75;Iced Tea,500 ml,1.00;Energy Drink,250 ml,1.45;Sparkling Water,1 L,1.20"},
            {"Snacks", "🍫",
                    "Potato Chips,150 g,1.20;Pringles,40 g,0.95;Chocolate Bar,1 piece,1.00;Oreo Biscuits,1 pack,1.50;Digestive Biscuits,200 g,1.75;Popcorn,100 g,1.00;Mixed Nuts,250 g,4.00;Gummy Candies,100 g,1.00"},
            {"Frozen", "🧊",
                    "French Fries,1 kg,3.00;Frozen Peas,400 g,1.75;Frozen Mixed Vegetables,400 g,2.00;Frozen Pizza,1 piece,4.00;Chicken Nuggets,500 g,4.00;Frozen Burger Patties,4 pieces,4.50"},
            {"Cleaning", "🧹",
                    "Dishwashing Liquid,500 ml,1.75;Laundry Detergent,1 kg,4.00;Floor Cleaner,1 L,2.50;Bleach,1 L,1.50;Glass Cleaner,500 ml,2.00;Trash Bags,1 roll,2.00;Paper Towels,2 rolls,2.50;Kitchen Sponges,3 pieces,1.25"},
            {"Personal Care", "🧴",
                    "Shampoo,400 ml,3.50;Conditioner,400 ml,3.50;Body Wash,500 ml,3.00;Hand Soap,250 ml,1.50;Toothpaste,100 ml,2.00;Toothbrush,1 piece,1.50;Deodorant,150 ml,3.00;Toilet Paper,4 rolls,3.00"}
    };

    public static List<String> categories() {
        List<String> list = new ArrayList<>();
        list.add("All");
        for (String[] row : DATA) list.add(row[0]);
        return list;
    }

    public static String iconFor(String category) {
        for (String[] row : DATA) {
            if (row[0].equals(category)) return row[1];
        }
        return "🛒";
    }

    public static List<Product> products() {
        List<Product> list = new ArrayList<>();
        int id = 1;
        for (String[] row : DATA) {
            for (String item : row[2].split(";")) {
                String[] p = item.split(",");
                list.add(new Product(id++, p[0], p[1],
                        Double.parseDouble(p[2]), row[0], imageFor(p[0])));
            }
        }
        return list;
    }

    // 0 means no photo yet, so the category icon is shown
    private static int imageFor(String name) {
        switch (name) {
            case "Apples": return R.drawable.apples;
            case "Bananas": return R.drawable.banana;
            case "Fresh Milk": return R.drawable.milk;
            case "Eggs": return R.drawable.eggs;
            case "Orange Juice": return R.drawable.orange_juice;
            case "Brown Toast Bread": return R.drawable.loaf;
            default: return 0;
        }
    }
}
