package lb.edu.ul.freshcart;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;

public class RegisterFragment extends Fragment {

    public RegisterFragment() {
        super(R.layout.fragment_register);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        EditText username = view.findViewById(R.id.etUsername);
        EditText password = view.findViewById(R.id.etPassword);
        EditText confirm = view.findViewById(R.id.etConfirmPassword);

        view.findViewById(R.id.btnCreate).setOnClickListener(v -> {
            String name = username.getText().toString().trim();
            String pass = password.getText().toString();

            if (name.isEmpty()) {
                username.setError("Enter a username");
            } else if (pass.length() < 6) {
                password.setError("Use at least 6 characters");
            } else if (!pass.equals(confirm.getText().toString())) {
                confirm.setError("Passwords do not match");
            } else {
                // TODO: send to register.php with Volley
                Toast.makeText(requireContext(), "Account created (demo)",
                        Toast.LENGTH_SHORT).show();
                NavHostFragment.findNavController(this)
                        .navigate(R.id.action_register_to_login);
            }
        });

        view.findViewById(R.id.btnBackWelcome).setOnClickListener(v ->
                NavHostFragment.findNavController(this).popBackStack());
    }
}