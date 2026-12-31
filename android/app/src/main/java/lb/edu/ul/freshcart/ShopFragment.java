package lb.edu.ul.freshcart;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import lb.edu.ul.freshcart.models.Product;
import lb.edu.ul.freshcart.adapters.ProductAdapter;
import lb.edu.ul.freshcart.adapters.CategoryAdapter;

public class ShopFragment extends Fragment {

    // RecyclerViews
    private RecyclerView productsRecyclerView;
    private RecyclerView categoriesRecyclerView;

    // Search and text views
    private EditText searchEditText;
    private TextView greetingText;
    private TextView cartCountText;

    // Adapters
    private ProductAdapter productAdapter;
    private CategoryAdapter categoryAdapter;

    // Product lists
    private List<Product> allProducts;
    private List<Product> filteredProducts;

    // Selected category
    private String selectedCategory = "All";

    public ShopFragment() {
        // Required empty public constructor
    }

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_shop, container, false);

        // 1. Connect XML views
        productsRecyclerView =
                view.findViewById(R.id.productsRecyclerView);

        categoriesRecyclerView =
                view.findViewById(R.id.categoriesRecyclerView);

        searchEditText =
                view.findViewById(R.id.searchEditText);

        greetingText =
                view.findViewById(R.id.greetingText);

        cartCountText =
                view.findViewById(R.id.cartCountText);


        // 2. Display greeting
        greetingText.setText("Hello, Maya");

        // 3. Initialize product lists
        allProducts = new ArrayList<>();
        filteredProducts = new ArrayList<>();

        // 4. Add sample products
        loadProducts();

        // 5. Set up product RecyclerView
        setupProductsRecyclerView();

        // 6. Set up category RecyclerView
        setupCategoriesRecyclerView();

        // 7. Set up search
        setupSearch();

        // 8. Cart navigation
        cartCountText.setOnClickListener(v -> {
            BottomNavigationView bottomNav =
                    requireActivity().findViewById(R.id.bottom_nav_view);
            bottomNav.setSelectedItemId(R.id.cartFragment);
        });

        return view;
    }

    // Add sample products
    private void loadProducts() {

        allProducts.add(new Product(
                1, "Red Apples", "1 kg", 2.50,
                "Fruit", R.drawable.apples
        ));

        allProducts.add(new Product(
                2, "Fresh Orange Juice", "1 L", 1.80,
                "Fruit", R.drawable.orange_juice
        ));

        allProducts.add(new Product(
                3, "Fresh Milk", "1 L", 2.00,
                "Dairy", R.drawable.milk
        ));

        allProducts.add(new Product(
                4, "Rustic Bread", "1 loaf", 3.00,
                "Bakery", R.drawable.loaf
        ));

        allProducts.add(new Product(
                5, "Eggs", "1 carton", 1.75,
                "Dairy", R.drawable.eggs
        ));

        allProducts.add(new Product(
                6, "Bananas", "1 kg", 1.25,
                "Fruit", R.drawable.banana
        ));

        filteredProducts.addAll(allProducts);
    }

    // Configure product RecyclerView
    private void setupProductsRecyclerView() {

        // Display products in two columns
        productsRecyclerView.setLayoutManager(
                new GridLayoutManager(requireContext(), 2)
        );

        // Create adapter
        productAdapter = new ProductAdapter(
                filteredProducts,
                product -> Toast.makeText(
                        requireContext(),
                        product.getName(),
                        Toast.LENGTH_SHORT
                ).show()
        );

        // Attach adapter
        productsRecyclerView.setAdapter(productAdapter);
    }

    // Configure category RecyclerView
    private void setupCategoriesRecyclerView() {

        List<String> categories = Arrays.asList(
                "All", "Fruit", "Dairy", "Bakery"
        );

        // Display categories horizontally
        categoriesRecyclerView.setLayoutManager(
                new LinearLayoutManager(
                        requireContext(),
                        LinearLayoutManager.HORIZONTAL,
                        false
                )
        );

        // Create category adapter
        categoryAdapter = new CategoryAdapter(
                categories,
                category -> {
                    selectedCategory = category;
                    filterProducts();
                }
        );

        // Attach adapter
        categoriesRecyclerView.setAdapter(categoryAdapter);
    }

    // Search products
    private void setupSearch() {

        searchEditText.addTextChangedListener(new TextWatcher() {

            @Override
            public void beforeTextChanged(
                    CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(
                    CharSequence s, int start, int before, int count) {

                filterProducts();
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });
    }

    // Apply category and search filters together
    private void filterProducts() {

        String searchText =
                searchEditText.getText().toString()
                        .trim()
                        .toLowerCase();

        filteredProducts.clear();

        for (Product product : allProducts) {

            boolean matchesCategory =
                    selectedCategory.equals("All")
                            || product.getCategory().equalsIgnoreCase(
                            selectedCategory
                    );

            boolean matchesSearch =
                    product.getName().toLowerCase()
                            .contains(searchText);

            if (matchesCategory && matchesSearch) {
                filteredProducts.add(product);
            }
        }

        productAdapter.setProducts(filteredProducts);
    }
}