package com.sistema.denuncias.domain.usecases.denuncia;


import android.os.Build;

import androidx.annotation.RequiresApi;

import com.sistema.denuncias.domain.entities.Denuncia;
import com.sistema.denuncias.domain.entities.Imagem;
import com.sistema.denuncias.domain.entities.Localizacao;
import com.sistema.denuncias.domain.entities.Usuario;
import com.sistema.denuncias.domain.repository.DenunciaRepository;
import com.sistema.denuncias.domain.repository.ImagemRepository;
import com.sistema.denuncias.domain.repository.LocalizacaoRepository;
import com.sistema.denuncias.domain.repository.UsuarioRepository;

import java.time.LocalDateTime;

public class RegistrarDenunciaUseCase {

    private final UsuarioRepository usuarioRepository;
    private final DenunciaRepository denunciaRepository;
    private final LocalizacaoRepository localizacaoRepository;
    private final ImagemRepository imagemRepository;

    public RegistrarDenunciaUseCase(UsuarioRepository usuarioRepository, DenunciaRepository denunciaRepository, LocalizacaoRepository localizacaoRepository, ImagemRepository imagemRepository) {
        this.usuarioRepository = usuarioRepository;
        this.denunciaRepository = denunciaRepository;
        this.localizacaoRepository = localizacaoRepository;
        this.imagemRepository = imagemRepository;
    }

    public RegistrarDenunciaOutput execute(RegistrarDenunciaInput input) {

        // Buscar usuário.
        Usuario usuario = usuarioRepository.buscarPorId(input.usuarioId);
        Localizacao localizacao = localizacaoRepository.buscarLocalizacao(input.localizacao);
        Imagem imagem = imagemRepository.localImagem(input.imagem);


        if (usuario == null) {
            throw new RuntimeException("Usuário não encontrado");
        }

        if (usuario.isBloqueado()) {
            throw new RuntimeException("Usuário bloqueado");
        }

        // Cria denúncia
        Denuncia denuncia = new Denuncia(input.tipoOcorrencia, input.nivelUrgencia, input.descricao,localizacao,imagem, usuario, LocalDateTime.now());

        Denuncia salva = denunciaRepository.salvar(denuncia);

        // Retorno

        return new RegistrarDenunciaOutput(salva.getId(), salva.getStatus(), salva.getDescricao());
    }
}
