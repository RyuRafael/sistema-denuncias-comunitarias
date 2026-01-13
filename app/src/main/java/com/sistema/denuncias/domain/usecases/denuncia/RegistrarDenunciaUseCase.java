package com.sistema.denuncias.domain.usecases.denuncia;

import android.os.Build;

import com.sistema.denuncias.application.auth.AuthSession;
import com.sistema.denuncias.domain.entities.Denuncia;
import com.sistema.denuncias.domain.entities.Imagem;
import com.sistema.denuncias.domain.entities.Localizacao;
import com.sistema.denuncias.domain.entities.Usuario;
import com.sistema.denuncias.domain.repository.DenunciaRepository;
import com.sistema.denuncias.domain.repository.UsuarioRepository;
import com.sistema.denuncias.domain.services.ImagemService;
import com.sistema.denuncias.domain.services.LocalizacaoService;

public class RegistrarDenunciaUseCase {

    private final UsuarioRepository usuarioRepository;
    private final DenunciaRepository denunciaRepository;
    private final ImagemService imagemService;
    private final LocalizacaoService localizacaoService;
    private final AuthSession authSession;

    public RegistrarDenunciaUseCase(UsuarioRepository usuarioRepository, DenunciaRepository denunciaRepository, ImagemService imagemService, LocalizacaoService localizacaoService, AuthSession authSession) {
        this.usuarioRepository = usuarioRepository;
        this.denunciaRepository = denunciaRepository;
        this.imagemService = imagemService;
        this.localizacaoService = localizacaoService;
        this.authSession = authSession;
    }

    public DenunciaOutput execute(DenunciaInput input) {

        // Verificar se o usuário está logado
        if(!authSession.isAutenticado()){
            throw new RuntimeException("Usuário não autenticado");
        }

        // obter id do usuário logado.
        Long idUsuario = authSession.getUsuarioId();

        // Buscar usuário.
        Usuario usuario = usuarioRepository.buscarPorId(idUsuario);

        if (usuario == null) {
            throw new RuntimeException("Usuário não encontrado");
        }

        if (usuario.isBloqueado()) {
            throw new RuntimeException("Usuário bloqueado");
        }


        // Cria denúncia
        Denuncia denuncia = null;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            denuncia = new Denuncia(input.tipoOcorrencia, input.nivelUrgencia, input.descricao, usuario);
        }

        if (input.imagem != null) {
            Imagem imagem = imagemService.anexarImagem(input.imagem);
            denuncia.anexarImagem(imagem);
        }

        if (input.latitude != null && input.longitude != null) {
            Localizacao localizacao = localizacaoService.anexarLocalizacao(
                    input.latitude, input.longitude
            );
            denuncia.definirLocalizacao(localizacao);
        }

        Denuncia salva = denunciaRepository.salvar(denuncia);

        DenunciaOutput output = new DenunciaOutput(salva.getId(), salva.getStatus(), salva.getDescricao(), salva.getDataHora());

        // Retorno

        return output;
    }
}
