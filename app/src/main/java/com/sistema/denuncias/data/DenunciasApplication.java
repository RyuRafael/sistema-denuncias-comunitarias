package com.sistema.denuncias.data;

import android.app.Application;

import com.sistema.denuncias.data.database.AppDatabase;

import java.util.concurrent.Executors;

// Classe para inicialização de dados
public class DenunciasApplication extends Application {

    @Override
    public void onCreate() {
        super.onCreate();

        AppDatabase db = AppDatabase.getInstance(this);

        Executors.newSingleThreadExecutor().execute(
                new DataInitializer(
                        this,
                        db.usuarioDao(),
                        db.denunciaDao(),
                        db.imagemDao(),
                        db.localizacaoDao(),
                        db.alertaDao()
                )
        );
    }
}