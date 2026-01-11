package com.sistema.denuncias.presentation.ui;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.sistema.denuncias.R;
import com.sistema.denuncias.application.injector.AdminAlterarInjector;
import com.sistema.denuncias.domain.enums.StatusDenuncia;
import com.sistema.denuncias.presentation.viewmodel.AdminAlterarDenunciaViewModel;
import com.sistema.denuncias.presentation.viewmodelfactory.AdminAlterarDenunciaViewModelFactory;

public class AdminAlterarDenunciaActivity extends AppCompatActivity {

    private AdminAlterarDenunciaViewModel viewModel;

    // Variáveis que recebe os detalhes da denúncia
    private TextView txtTipo, txtDescricao, txtStatus, txtUrgencia, txtData;
    private ImageView imgDenuncia;
    private Long idDenuncia;
    private RadioGroup rgStatus;

    // Botão de alterar Status da denúncia e abrir mapa
    private Button btnAlterar,btnMapa;

    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_alterar);

        btnAlterar = findViewById(R.id.btnAlterar);

        idDenuncia = getIntent().getLongExtra("idDenuncia", -1);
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

        rgStatus = findViewById(R.id.rgStatus);

        AdminAlterarDenunciaViewModelFactory factory = AdminAlterarInjector.providerAlterar(this);
        viewModel = new ViewModelProvider(this, factory).get(AdminAlterarDenunciaViewModel.class);

        viewModel.carregarDetalhes(idDenuncia);
        configurarObservador();
        configurarClique();
    }

    private void configurarObservador(){
        // Observar detalhes denúncia
        viewModel.getSucessoDetalhes().observe(this, denuncia ->{
            if(denuncia != null){

                // Preencher dados
                txtTipo.setText(denuncia.getTipoOcorrencia().name());
                txtDescricao.setText(denuncia.getDescricao());
                txtStatus.setText(denuncia.getStatus().name());
                txtUrgencia.setText(denuncia.getNivelUrgencia().name());

                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                    txtData.setText(denuncia.getDataFormatada());
                }

                // Status atual da denúncia
                if (denuncia.getStatus() == StatusDenuncia.PENDENTE) {
                    rgStatus.check(R.id.rbPendente);
                } else if (denuncia.getStatus() == StatusDenuncia.CONCLUIDO) {
                    rgStatus.check(R.id.rbConcluido);
                }

                // Desabilita botão de alterar status se a denúncia já foi concluida
                if (denuncia.getStatus() == StatusDenuncia.CONCLUIDO) {
                    btnAlterar.setEnabled(false);
                    rgStatus.setEnabled(false);
                }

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
            }
        });

        // Observar AlterarDenuncia
        viewModel.getSucesso().observe(this, alterar ->{
            if(alterar != null){
                txtStatus.setText(alterar.getStatus().name()); // Atualizar texto do status da denúncia
                Toast.makeText(this, "Denúncia atualizada!", Toast.LENGTH_SHORT).show();
            }
        });

        // Erro alterar Denúncia
        viewModel.getErro().observe(this, erro ->{
            if(erro != null){
                Toast.makeText(this, erro, Toast.LENGTH_SHORT).show();
            }
        });

        // Erro detalhe denúncia
        viewModel.getErroDetalhes().observe(this, erro -> {
            if(erro != null){
                Toast.makeText(this, erro, Toast.LENGTH_SHORT).show();
            }
        });
    }
    private void configurarClique(){

        // Botão para alterar e salvar denúncia
        btnAlterar.setOnClickListener(V ->{

            StatusDenuncia statusDenuncia = obterStatusDenuncia();

            if (statusDenuncia != null) {
                viewModel.alterar(idDenuncia, statusDenuncia);
            } else {
                Toast.makeText(this, "Selecione um status", Toast.LENGTH_SHORT).show();
            }
        });
    }

    // Selecionar Status denúncia
    private StatusDenuncia obterStatusDenuncia() {

        int idSelecionado = rgStatus.getCheckedRadioButtonId();

        if (idSelecionado == R.id.rbPendente) {
            return StatusDenuncia.PENDENTE;
        } else if (idSelecionado == R.id.rbConcluido) {
            return StatusDenuncia.CONCLUIDO;
        } else {
            return null;
        }
    }
}
