package com.sistema.denuncias.presentation.ui;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Log;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.RequiresPermission;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.lifecycle.ViewModelProvider;

import com.sistema.denuncias.R;
import com.sistema.denuncias.application.injector.DenunciaInjector;
import com.sistema.denuncias.domain.enums.NivelUrgencia;
import com.sistema.denuncias.domain.enums.TipoOcorrencia;
import com.sistema.denuncias.presentation.viewmodel.RegistrarDenunciaViewModel;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;

import java.io.ByteArrayOutputStream;


public class RegistrarDenunciaActivity extends AppCompatActivity {

    private RegistrarDenunciaViewModel viewModel;

    // Variáveis que recebe dados da denúncia
    private Spinner spnOcorrencia;
    private RadioGroup rgUrgencia;
    private TextView txtDescricao;
    private Button btnFoto,btnEnviarDenuncia;
    private double latitude;
    private double longitude;
    private byte[] imagem;

    private static final int REQ_CAMERA = 2001; // vaiável de controle de permição da camera
    private static final int REQ_GALERIA = 2002; // vaiável de controle de permição da galeria


    protected void  onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registrar_denuncia);

        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            // TODO: Consider calling
            //    ActivityCompat#requestPermissions
            // here to request the missing permissions, and then overriding
            //   public void onRequestPermissionsResult(int requestCode, String[] permissions,
            //                                          int[] grantResults)
            // to handle the case where the user grants the permission. See the documentation
            // for ActivityCompat#requestPermissions for more details.
            return;
        }
        verificarLocalizacao(); // buscar localização do usuário


        // Liga as views do XML com o código
        spnOcorrencia = findViewById(R.id.spnOcorrencia);
        rgUrgencia = findViewById(R.id.rgUrgencia);
        txtDescricao = findViewById(R.id.txtDescricao);
        btnFoto = findViewById(R.id.btnFoto);
        btnEnviarDenuncia = findViewById(R.id.btnEnviarDenuncia);
        btnEnviarDenuncia.setEnabled(false); // Bloquear botão para evitar enviar uma denúncia sem localização

        // Popula o Spinner com a lista de tipo de ocorrência
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this,
                R.array.tipo_ocorrencia,
                android.R.layout.simple_spinner_item
                );

        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spnOcorrencia.setAdapter(adapter);

        // Instância o viewModel utilizando o DenunciaInjector
        viewModel = new ViewModelProvider(this, DenunciaInjector.provideRegistrarDenunciaViewModelFactory(this)).get(RegistrarDenunciaViewModel.class);

        // Evita o envio de localização sem latitude o longitude
        if(latitude == 0 && longitude == 0.0 ){
            return;
        }

        configurarObservadores();
        configurarClique();

    }

    // Observa o ViewModel, se der sucesso mostra mensagem, erro avisa o usuário
    private void  configurarObservadores(){
        viewModel.getSucesso().observe(this, output -> {
            if(output != null){
                Toast.makeText(this, "Denúncia enviada com sucesso!", Toast.LENGTH_SHORT).show();
            }
        });

        viewModel.getErro().observe(this, erro ->{
            if(erro != null){
                Toast.makeText(this, erro, Toast.LENGTH_SHORT).show();
            }
        });
    }

    // Configurar botões
    private void configurarClique(){

        btnFoto.setOnClickListener(V ->{
            mostrarOpcoesImagem();
        });

        // Configura botão para enviar denúncia
        btnEnviarDenuncia.setOnClickListener(V -> {

            if (imagem == null) {
                Toast.makeText(this, "Adicione uma imagem", Toast.LENGTH_SHORT).show();
                return;
            }

            TipoOcorrencia tipo = obterTipoOcorrenciaSelecionado();
            NivelUrgencia nivel = obterNivelUrgenciaSelecionado();
            String descricao = txtDescricao.getText().toString();

            viewModel.registrar(
                    tipo,
                    nivel,
                    descricao,
                    latitude,
                    longitude,
                    imagem

            );
        });
    }

    private void mostrarOpcoesImagem() {
        new AlertDialog.Builder(this)
                .setTitle("Selecionar imagem")
                .setItems(new CharSequence[]{"Tirar foto", "Escolher da galeria"}, (dialog, which) -> {
                    if (which == 0) {
                        abrirCamera();
                    } else {
                        abrirGaleria();
                    }
                })
                .show();
    }

    // Permissão para abrir câmera
    private void abrirCamera() {
        Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        startActivityForResult(intent, REQ_CAMERA);
    }

    // Permissão para abrir galeria
    private void abrirGaleria() {
        Intent intent = new Intent(
                Intent.ACTION_PICK,
                MediaStore.Images.Media.EXTERNAL_CONTENT_URI
        );
        startActivityForResult(intent, REQ_GALERIA);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (resultCode != RESULT_OK || data == null) return;

        try {
            if (requestCode == REQ_CAMERA) {
                Bitmap bitmap = (Bitmap) data.getExtras().get("data");
                imagem = bitmapParaByteArray(bitmap);
                Toast.makeText(this, "Foto capturada", Toast.LENGTH_SHORT).show();
            }

            if (requestCode == REQ_GALERIA) {
                Uri uri = data.getData();
                Bitmap bitmap = MediaStore.Images.Media.getBitmap(getContentResolver(), uri);
                imagem = bitmapParaByteArray(bitmap);
                Toast.makeText(this, "Imagem selecionada", Toast.LENGTH_SHORT).show();
            }
        } catch (Exception e) {
            Toast.makeText(this, "Erro ao processar imagem", Toast.LENGTH_SHORT).show();
        }
    }

    // Transforma objeto Bitmap em byte[]
    private byte[] bitmapParaByteArray(Bitmap bitmap) {
        ByteArrayOutputStream stream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 80, stream);
        return stream.toByteArray();
    }

    // Retorna o tipo de ocorrencia de acordo com o clique do usuário
    private TipoOcorrencia obterTipoOcorrenciaSelecionado() {

        int posicao = spnOcorrencia.getSelectedItemPosition();

        switch (posicao) {
            case 1:
                return TipoOcorrencia.REDE_DE_ESGOTO;
            case 2:
                return TipoOcorrencia.REDE_ELETRICA;
            case 3:
                return TipoOcorrencia.VAZAMENTO_DE_AGUA;
            default:
                return null;
        }
    }

    // Retorna o tipo de Urgência de acordo com o clique do usuário
    private NivelUrgencia obterNivelUrgenciaSelecionado() {

        int idSelecionado = rgUrgencia.getCheckedRadioButtonId();

        if (idSelecionado == R.id.rbBaixa) {
            return NivelUrgencia.BAIXA;
        } else if (idSelecionado == R.id.rbMedia) {
            return NivelUrgencia.MEDIA;
        } else if (idSelecionado == R.id.rbAlta) {
            return NivelUrgencia.ALTA;
        } else {
            return null;
        }
    }

    // Verifica se o usuário deu permissão para acessar o gps.
    @RequiresPermission(Manifest.permission.ACCESS_COARSE_LOCATION)
    private void verificarLocalizacao() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            // Solicita as permissões
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION},
                    1001);
        } else {
            obterLocalizacao();
        }
    }
    // Captura coordenadas geograficas do gps
    @RequiresPermission(allOf = {Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION})
    private void obterLocalizacao() {
        FusedLocationProviderClient fusedLocationClient = LocationServices.getFusedLocationProviderClient(this);

        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            // TODO: Consider calling
            //    ActivityCompat#requestPermissions
            // here to request the missing permissions, and then overriding
            //   public void onRequestPermissionsResult(int requestCode, String[] permissions,
            //                                          int[] grantResults)
            // to handle the case where the user grants the permission. See the documentation
            // for ActivityCompat#requestPermissions for more details.
            return;
        }
        fusedLocationClient.getLastLocation()
                .addOnSuccessListener(location -> {
                    if (location != null) {
                         latitude = location.getLatitude();
                         longitude = location.getLongitude();
                        Log.d("GPS", "Lat: " + latitude + " | Long: " + longitude);
                    }
                })
                .addOnFailureListener(e -> Log.e("GPS", "Erro ao obter local", e));
    }
}
