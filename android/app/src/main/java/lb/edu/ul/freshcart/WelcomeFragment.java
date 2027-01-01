package lb.edu.ul.freshcart;

import android.os.Bundle;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;

public class WelcomeFragment extends Fragment {

    public WelcomeFragment() {
        super(R.layout.fragment_welcome);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        view.findViewById(R.id.btnCreateAccount).setOnClickListener(v ->
                NavHostFragment.findNavController(this).navigate(R.id.registerFragment));

        view.findViewById(R.id.btnLogin).setOnClickListener(v ->
                NavHostFragment.findNavController(this).navigate(R.id.loginFragment));
    }
}