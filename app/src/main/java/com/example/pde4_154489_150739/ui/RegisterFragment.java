package com.example.pde4_154489_150739.ui;

import android.os.Bundle;
import android.util.Patterns;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;

import com.example.pde4_154489_150739.R;
import com.example.pde4_154489_150739.databinding.FragmentRegisterBinding;
import com.google.firebase.auth.FirebaseAuth;

import java.util.regex.Pattern;

public class RegisterFragment extends Fragment {

    private FragmentRegisterBinding binding;
    private FirebaseAuth auth;

    private static final Pattern PASSWORD_PATTERN =
            Pattern.compile("^" +
                    "(?=.*[0-9])" +
                    "(?=.*[A-Z])" +
                    "(?=\\S+$)" +
                    ".{8,}" +
                    "$");

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentRegisterBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        auth = FirebaseAuth.getInstance();

        binding.btnDoRegister.setOnClickListener(v -> {
            String email = binding.etEmailReg.getText().toString().trim();
            String pass = binding.etPasswordReg.getText().toString();
            String confirmPass = binding.etPasswordConfirm.getText().toString();

            if (validateInput(email, pass, confirmPass)) {
                registerUser(email, pass);
            }
        });
    }

    private boolean validateInput(String email, String pass, String confirmPass) {
        if (email.isEmpty() || pass.isEmpty() || confirmPass.isEmpty()) {
            Toast.makeText(getContext(), "Rellena todos los campos", Toast.LENGTH_SHORT).show();
            return false;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            binding.etEmailReg.setError("Email inválido");
            return false;
        }

        if (!pass.equals(confirmPass)) {
            binding.etPasswordConfirm.setError("Las contraseñas no coinciden");
            return false;
        }

        if (!PASSWORD_PATTERN.matcher(pass).matches()) {
            binding.etPasswordReg.setError("Mínimo 8 caracteres, 1 número y 1 mayúscula");
            return false;
        }

        return true;
    }

    private void registerUser(String email, String password) {
        auth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        Toast.makeText(getContext(), "¡Bienvenido a la UAX Marketplace!", Toast.LENGTH_LONG).show();
                        Navigation.findNavController(requireView())
                                .navigate(R.id.action_registerFragment_to_productListFragment);
                    } else {
                        Toast.makeText(getContext(), "Error: " + task.getException().getMessage(), Toast.LENGTH_LONG).show();
                    }
                });
    }
}