package com.sistema.denuncias.presentation.ui;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.sistema.denuncias.application.auth.AuthSession;
import com.sistema.denuncias.application.injector.AuthInjector;

public class MainActivity extends AppCompatActivity {

    // Salvar login
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        AuthSession authSession = AuthInjector.provideAuthSession();

        if (authSession.isAutenticado()) {
            startActivity(new Intent(this, HomeActivity.class));
        } else {
            startActivity(new Intent(this, LoginActivity.class));
        }

        finish();
    }
}

