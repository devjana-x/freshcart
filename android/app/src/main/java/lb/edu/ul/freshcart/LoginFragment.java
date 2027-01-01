package lb.edu.ul.freshcart;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;

public class LoginFragment extends Fragment {

    public LoginFragment() {
        super(R.layout.fragment_login);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        EditText username = view.findViewById(R.id.etUsername);
        EditText password = view.findViewById(R.id.etPassword);

        view.findViewById(R.id.btnLogin).setOnClickListener(v -> {
            String name = username.getText().toString().trim();

            if (name.isEmpty()) {
                username.setError("Enter a username");
            } else if (password.getText().length() == 0) {
                password.setError("Enter your password");
            } else {
                startActivity(new Intent(requireContext(), MainActivity.class));
                requireActivity().finish();
            }
        });

        view.findViewById(R.id.btnBackWelcome).setOnClickListener(v ->
                NavHostFragment.findNavController(this).popBackStack());
    }
}