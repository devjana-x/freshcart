package lb.edu.ul.freshcart.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import lb.edu.ul.freshcart.R;
import lb.edu.ul.freshcart.data.ProductData;
import lb.edu.ul.freshcart.models.Product;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ProductViewHolder> {

    private List<Product> productList;
    private OnProductClickListener listener;

    public interface OnProductClickListener {
        void onProductClick(Product product);
    }

    public ProductAdapter(List<Product> productList,
                          OnProductClickListener listener) {
        this.productList = new ArrayList<>(productList);
        this.listener = listener;
    }

    @NonNull
    @Override
    public ProductViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_product, parent, false);

        return new ProductViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ProductViewHolder holder, int position) {

        Product product = productList.get(position);

        holder.productName.setText(product.getName());
        holder.productUnit.setText(product.getUnit());
        holder.productPrice.setText(
                String.format(Locale.US, "$%.2f", product.getPrice())
        );

        boolean hasPhoto = product.getImageResId() != 0;
        holder.productImage.setVisibility(hasPhoto ? View.VISIBLE : View.GONE);
        holder.productIcon.setVisibility(hasPhoto ? View.GONE : View.VISIBLE);
        if (hasPhoto) {
            holder.productImage.setImageResource(product.getImageResId());
        } else {
            holder.productIcon.setText(ProductData.iconFor(product.getCategory()));
        }

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onProductClick(product);
            }
        });
    }

    @Override
    public int getItemCount() {
        return productList.size();
    }

    public void setProducts(List<Product> products) {
        productList.clear();
        productList.addAll(products);
        notifyDataSetChanged();
    }

    public static class ProductViewHolder extends RecyclerView.ViewHolder {

        ImageView productImage;
        TextView productName;
        TextView productUnit;
        TextView productPrice;
        TextView productIcon;

        public ProductViewHolder(@NonNull View itemView) {
            super(itemView);

            productImage = itemView.findViewById(R.id.productImage);
            productName = itemView.findViewById(R.id.productName);
            productUnit = itemView.findViewById(R.id.productUnit);
            productPrice = itemView.findViewById(R.id.productPrice);
            productIcon = itemView.findViewById(R.id.productIcon);
        }
    }
}
