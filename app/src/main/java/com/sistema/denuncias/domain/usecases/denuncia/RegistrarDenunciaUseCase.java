package com.sistema.denuncias.domain.usecases.denuncia;


import com.sistema.denuncias.domain.entities.Denuncia;
import com.sistema.denuncias.domain.entities.Imagem;
import com.sistema.denuncias.domain.entities.Localizacao;
import com.sistema.denuncias.domain.entities.Usuario;
import com.sistema.denuncias.domain.repository.DenunciaRepository;
import com.sistema.denuncias.domain.repository.UsuarioRepository;
import com.sistema.denuncias.domain.services.ImagemService;
import com.sistema.denuncias.domain.services.LocalizacaoService;

import java.time.LocalDateTime;

public class RegistrarDenunciaUseCase {

    private final UsuarioRepository usuarioRepository;
    private final DenunciaRepository denunciaRepository;

    private final ImagemService imagemService;
    private final LocalizacaoService localizacaoService;

    public RegistrarDenunciaUseCase(UsuarioRepository usuarioRepository, DenunciaRepository denunciaRepository, ImagemService imagemService, LocalizacaoService localizacaoService) {
        this.usuarioRepository = usuarioRepository;
        this.denunciaRepository = denunciaRepository;
        this.imagemService = imagemService;
        this.localizacaoService = localizacaoService;
    }


    public DenunciaOutput execute(DenunciaInput input) {

        // Buscar usuário.
        Usuario usuario = usuarioRepository.buscarPorId(input.usuarioId);


        if (usuario == null) {
            throw new RuntimeException("Usuário não encontrado");
        }

        if (usuario.isBloqueado()) {
            throw new RuntimeException("Usuário bloqueado");
        }

        // Cria denúncia
        Denuncia denuncia = new Denuncia(input.tipoOcorrencia, input.nivelUrgencia, input.descricao, usuario, LocalDateTime.now());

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

        // Retorno

        return new DenunciaOutput(salva.getId(), salva.getStatus(), salva.getDescricao());
    }
}
