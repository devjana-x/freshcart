package lb.edu.ul.freshcart;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.ImageView;

import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;

public class ProductFragment extends Fragment {

    ImageView imgProduct;
    TextView txtProductName;
    TextView txtCategory;
    TextView txtPrice;
    TextView txtDescription;
    TextView txtStock;
    TextView txtQuantity;

    Button btnBack;
    Button btnMinus;
    Button btnPlus;
    Button btnAddToCart;

    // Temporary for testing
    String productName = "Red apples";
    String category = "Fruit / 1 kg bag";
    String description =
            "Crisp, sweet apples for snacking or slicing into salads.";

    double price = 2.50;
    int stock = 18;
    int quantity = 1;
    int productImage = 0;

    // Connect the Fragment to its XML layout
    public ProductFragment() {
        super(R.layout.fragment_product);
    }

    @Override
    public void onViewCreated(View view,
                              Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        // Receive selected product information
        Bundle args = getArguments();

        if (args != null) {

            productName = args.getString(
                    "productName", productName);
            category = args.getString(
                    "category", category);
            description = args.getString(
                    "description", description);
            price = args.getDouble("price", price);
            stock = args.getInt("stock", stock);
            productImage = args.getInt("productImage", 0);
        }

        // Connect Java components to XML views
        imgProduct = view.findViewById(R.id.imgProduct);

        txtProductName = view.findViewById(R.id.txtProductName);
        txtCategory = view.findViewById(R.id.txtCategory);
        txtPrice = view.findViewById(R.id.txtPrice);
        txtDescription = view.findViewById(R.id.txtDescription);
        txtStock = view.findViewById(R.id.txtStock);
        txtQuantity = view.findViewById(R.id.txtQuantity);

        btnBack = view.findViewById(R.id.btnBack);
        btnMinus = view.findViewById(R.id.btnMinus);
        btnPlus = view.findViewById(R.id.btnPlus);
        btnAddToCart = view.findViewById(R.id.btnAddToCart);

        // Display selected product information
        txtProductName.setText(productName);
        txtCategory.setText(category);
        txtDescription.setText(description);

        // Display the selected product image if provided
        if (productImage != 0) {
            imgProduct.setImageResource(productImage);
        }

        // Display unit price with two decimal places
        txtPrice.setText("$" + String.format(
                java.util.Locale.US, "%.2f", price));

        // Check product availability
        if (stock <= 0) {
            quantity = 0;
            txtStock.setText("Out of stock");
            btnPlus.setEnabled(false);
            btnMinus.setEnabled(false);
            btnAddToCart.setEnabled(false);

        } else {
            quantity = 1;
            txtStock.setText(stock + " bags");
            btnPlus.setEnabled(true);
            btnMinus.setEnabled(true);
            btnAddToCart.setEnabled(true);
        }

        // Display initial quantity and total price
        updateTotal();

        // Increase quantity without exceeding stock
        btnPlus.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {
                if (quantity < stock) {
                    quantity++;
                    updateTotal();
                } else {
                    Toast.makeText(
                            getActivity(),
                            "Maximum stock reached",
                            Toast.LENGTH_SHORT
                    ).show();
                }
            }
        });

        // Decrease quantity without going below one
        btnMinus.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {

                if (quantity > 1) {
                    quantity--;
                    updateTotal();
                }
            }
        });


        // Actual cart integration will be added later
        btnAddToCart.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {
                Toast.makeText(
                        getActivity(),
                        quantity + " x " + productName + " selected",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });

        // Return to the previous navigation destination
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                NavHostFragment.findNavController(ProductFragment.this)
                        .popBackStack();
            }
        });

    }

    // Calculate and display the total price
    public void updateTotal() {
        double total = price * quantity;
        txtQuantity.setText(String.valueOf(quantity));
        btnAddToCart.setText(
                "Add to cart · $" + String.format(
                        java.util.Locale.US, "%.2f", total)
        );
    }
}