package com.sistema.denuncias.data;

import android.content.Context;
import android.content.SharedPreferences;

import com.sistema.denuncias.R;
import com.sistema.denuncias.data.database.dao.AlertaDao;
import com.sistema.denuncias.data.database.dao.DenunciaDao;
import com.sistema.denuncias.data.database.dao.ImagemDao;
import com.sistema.denuncias.data.database.dao.LocalizacaoDao;
import com.sistema.denuncias.data.database.dao.UsuarioDao;
import com.sistema.denuncias.data.database.entities.AlertaEntity;
import com.sistema.denuncias.data.database.entities.DenunciaEntity;
import com.sistema.denuncias.data.database.entities.ImagemEntity;
import com.sistema.denuncias.data.database.entities.LocalizacaoEntity;
import com.sistema.denuncias.data.database.entities.UsuarioEntity;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;

public class DataInitializer implements Runnable {

    private final Context context;
    private final UsuarioDao usuarioDao;
    private final DenunciaDao denunciaDao;
    private final ImagemDao imagemDao;
    private final LocalizacaoDao localizacaoDao;
    private final AlertaDao alertaDao;

    public DataInitializer(
            Context context,
            UsuarioDao usuarioDao,
            DenunciaDao denunciaDao,
            ImagemDao imagemDao,
            LocalizacaoDao localizacaoDao,
            AlertaDao alertaDao
    ) {
        this.context = context;
        this.usuarioDao = usuarioDao;
        this.denunciaDao = denunciaDao;
        this.imagemDao = imagemDao;
        this.localizacaoDao = localizacaoDao;
        this.alertaDao = alertaDao;
    }
    @Override
    public void run() {

        SharedPreferences prefs =
                context.getSharedPreferences("app_prefs", Context.MODE_PRIVATE);

        if (prefs.getBoolean("dados_iniciais", false)) return;

        try {
            // Add usuário cidadão
            UsuarioEntity cidadao = new UsuarioEntity();
            cidadao.setNome("Cidadão");
            cidadao.setEmail("cidadao@sistema.com");
            cidadao.setSenhaHash("12345678");
            cidadao.setCep("1111");
            cidadao.setTipoUsuario("CIDADAO");
            cidadao.setBloqueado(false);
            cidadao.setDataHora("16/01/2026 16:37:05");
            usuarioDao.salvar(cidadao);

            // Add usuário administrador
            UsuarioEntity admin = new UsuarioEntity();
            admin.setNome("Administrador");
            admin.setEmail("admin@sistema.com");
            admin.setSenhaHash("12345678");
            admin.setCep("1111");
            admin.setTipoUsuario("ADMIN");
            admin.setBloqueado(false);
            admin.setDataHora("16/01/2026 16:37:05");
            usuarioDao.salvar(admin);

            // Salvar imagens
            long[] imagens = new long[]{
                    salvarImagem(R.raw.cano_estourado),
                    salvarImagem(R.raw.vazamento_agua),
                    salvarImagem(R.raw.esgoto_aberto),
                    salvarImagem(R.raw.poste_sem_luz),
                    salvarImagem(R.raw.poste_caido)
            };

            // Criar denúncias
            criarDenuncia(imagens[0], -15.7942, -47.8822,
                    "VAZAMENTO_DE_AGUA",
                    "Cano estourado jorrando água na calçada.",
                    "ALTA",
                    "16/01/2026 19:45");

            criarDenuncia(imagens[1], -5.09100, -42.80210,
                    "VAZAMENTO_DE_AGUA",
                    "Vazamento constante em via pública desperdiçando água há vários dias.",
                    "MEDIA",
                    "14/01/2026 09:20");

            criarDenuncia(imagens[2], -5.08830, -42.79980,
                    "REDE_DE_ESGOTO",
                    "Bueiro estourado causando mau cheiro e risco de doenças.",
                    "ALTA",
                    "13/01/2026 21:10");

            criarDenuncia(imagens[3], -5.08710, -42.80300,
                    "REDE_ELETRICA",
                    "Lâmpada de poste queimada deixando a rua totalmente escura.",
                    "BAIXA",
                    "12/01/2026 22:45");

            criarDenuncia(imagens[4], -5.09050, -42.80040,
                    "REDE_ELETRICA",
                    "Queda de poste deixou moradores sem energia.",
                    "ALTA",
                    "11/01/2026 07:30");

            prefs.edit().putBoolean("dados_iniciais", true).apply();

            // Criar alertas

            criarAlerta(
                    "Vazamento de água na região central",
                    "Foi identificado um vazamento de grande porte próximo à avenida principal.",
                    "ALTO",
                    "16/01/2026 20:10"
            );

            criarAlerta(
                    "Poste sem iluminação",
                    "Ruas estão ficando escuras devido a falhas na iluminação pública.",
                    "BAIXO",
                    "16/01/2026 19:30"
            );

            criarAlerta(
                    "Risco elétrico",
                    "Fiação exposta após queda de poste representa risco de choque.",
                    "ALTO",
                    "15/01/2026 22:00"
            );

            criarAlerta(
                    "Esgoto a céu aberto",
                    "Esgoto rompido causando mau cheiro e risco à saúde.",
                    "ALTO",
                    "15/01/2026 18:45"
            );

            criarAlerta(
                    "Alagamento em via pública",
                    "Acúmulo de água dificulta tráfego de veículos e pedestres.",
                    "MODERADO",
                    "14/01/2026 07:50"
            );

            criarAlerta(
                    "Queda de árvore",
                    "Árvore caída bloqueia parcialmente a rua após fortes ventos.",
                    "MODERADO",
                    "13/01/2026 16:20"
            );

            criarAlerta(
                    "Risco de curto-circuito",
                    "Transformador apresentando faíscas durante a noite.",
                    "ALTO",
                    "12/01/2026 23:10"
            );

            prefs.edit().putBoolean("dados_iniciais", true).commit();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Salvar imagem no banco de dados
    private long salvarImagem(int rawId) throws Exception {
        InputStream is = context.getResources().openRawResource(rawId);
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        byte[] data = new byte[4096];
        int n;
        while ((n = is.read(data)) != -1) {
            buffer.write(data, 0, n);
        }

        ImagemEntity imagem = new ImagemEntity();
        imagem.setArquivo(buffer.toByteArray());
        return imagemDao.anexarImagem(imagem);
    }

    // Criar denuncia com dados iniciais
    private void criarDenuncia(
            long idImagem,
            double latitude,
            double longitude,
            String tipo,
            String descricao,
            String urgencia,
            String dataHora
    ) {
        LocalizacaoEntity loc = new LocalizacaoEntity();
        loc.setLatitude(latitude);
        loc.setLongitude(longitude);
        long idLoc = localizacaoDao.anexarLocalizacao(loc);

        DenunciaEntity d = new DenunciaEntity();
        d.setIdUsuario(1L);
        d.setIdImagem(idImagem);
        d.setIdLocalizacao(idLoc);
        d.setTipoOcorrencia(tipo);
        d.setDescricao(descricao);
        d.setStatusDenuncia("PENDENTE");
        d.setNivelUrgencia(urgencia);
        d.setVericidade(true);
        d.setDataHora(dataHora);

        // Salvar denuncia
        denunciaDao.salvar(d);
    }
    private void criarAlerta(
            String titulo,
            String descricao,
            String nivelPerigo,
            String dataHora
    ) {
        AlertaEntity alerta = new AlertaEntity();
        alerta.setIdUsuario(1L); // FIXO
        alerta.setTitulo(titulo);
        alerta.setDescricao(descricao);
        alerta.setNivelPerigo(nivelPerigo);
        alerta.setDataHora(dataHora);

        alertaDao.salvar(alerta);
    }
}