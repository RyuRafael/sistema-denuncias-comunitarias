package com.sistema.denuncias.presentation.ui;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.sistema.denuncias.R;
import com.sistema.denuncias.application.injector.DetalheDenunciaInjector;
import com.sistema.denuncias.presentation.viewmodel.DetalheDenunciaViewModel;


// Classe responsavel por mostra os detalhes completos da denúncia
public class DetalheDenunciaActivity extends AppCompatActivity {

    private DetalheDenunciaViewModel viewModel;

    // Variáveis que recebe os detalhes da denúncia
    private TextView txtTipo, txtDescricao, txtStatus, txtUrgencia, txtData;
    private ImageView imgDenuncia;
    private Button btnMapa;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalhe_denuncia); // Definir o Layout da tela(arquivo xml em res.layout)

        // Receber o id enviado
        Long idDenuncia = getIntent().getLongExtra("idDenuncia", -1);
        // Verificar se o id e inválido
        if (idDenuncia == -1) {
            Toast.makeText(this, "ID inválido", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        // Liga as views do XML com o código
        txtTipo = findViewById(R.id.txtTipo);
        txtDescricao = findViewById(R.id.txtDescricao);
        txtStatus = findViewById(R.id.txtStatus);
        txtUrgencia = findViewById(R.id.txtUrgencia);
        txtData = findViewById(R.id.txtData);
        imgDenuncia = findViewById(R.id.imgDenuncia);
        btnMapa = findViewById(R.id.btnMapa);

        viewModel = new ViewModelProvider(this, DetalheDenunciaInjector.providerDetalheDenunciaVMF(this)).get(DetalheDenunciaViewModel.class);

        // Chamar observador de dados
        configurarObservadores();
        // Busca denúncia pelo id, o viewModel vai retornar erro/sucesso
        viewModel.carregarDenuncia(idDenuncia);
    }

    private void configurarObservadores() {

        // Observa mudancas na denúncia, caso o viewModel encontre o id da denúncia ele recupera dados
        viewModel.getSucesso().observe(this, denuncia -> {
            if (denuncia == null) return;

            // Preencher dados
            txtTipo.setText(denuncia.getTipoOcorrencia().name());
            txtDescricao.setText(denuncia.getDescricao());
            txtStatus.setText(denuncia.getStatus().name());
            txtUrgencia.setText(denuncia.getNivelUrgencia().name());
            txtData.setText(denuncia.getDataHora());

            // Recuperar imagem
            byte[] imagem = denuncia.getImagem();
            if (imagem != null && imagem.length > 0) {
                Bitmap bitmap =
                        BitmapFactory.decodeByteArray(imagem, 0, imagem.length);
                imgDenuncia.setImageBitmap(bitmap);
                imgDenuncia.setVisibility(View.VISIBLE);
            } else {
                imgDenuncia.setVisibility(View.GONE);
            }

            // Recuperar localização através das coordenadas e encaminha para o google maps
            if (denuncia.getLatitude() != null && denuncia.getLongitude() != null) {
                btnMapa.setVisibility(View.VISIBLE);
                btnMapa.setOnClickListener(v -> {
                    String uri = "geo:" + denuncia.getLatitude() + "," +
                            denuncia.getLongitude() +
                            "?q=" + denuncia.getLatitude() + "," +
                            denuncia.getLongitude();

                    Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(uri));
                    intent.setPackage("com.google.android.apps.maps");
                    startActivity(intent);
                });
            } else {
                btnMapa.setVisibility(View.GONE);
            }
        });
            // erro, não conseguiu encontrar a denúncia
        viewModel.getErro().observe(this, mensagem -> {
            if (mensagem != null) {
                Toast.makeText(this, mensagem, Toast.LENGTH_SHORT).show();
            }
        });
    }
}
