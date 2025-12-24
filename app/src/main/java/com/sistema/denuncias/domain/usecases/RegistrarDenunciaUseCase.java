package com.sistema.denuncias.domain.usecases;

import com.sistema.denuncias.data.repository.DenunciaRepository;
import com.sistema.denuncias.data.repository.UsuarioRepository;
import com.sistema.denuncias.domain.entities.Denuncia;
import com.sistema.denuncias.domain.entities.Imagem;
import com.sistema.denuncias.domain.entities.Localizacao;
import com.sistema.denuncias.domain.entities.Usuario;
import com.sistema.denuncias.domain.enums.StatusDenuncia;

import java.util.ArrayList;
import java.util.List;

public class RegistrarDenunciaUseCase {

    private final UsuarioRepository usuarioRepository;
    private final DenunciaRepository denunciaRepository;

    public RegistrarDenunciaUseCase(UsuarioRepository usuarioRepository, DenunciaRepository denunciaRepository){
        this.usuarioRepository = usuarioRepository;
        this.denunciaRepository = denunciaRepository;
    }


    public RegistrarDenunciaOutput execute(RegistrarDenunciaInput input) {

        // Buscar usuário.
        Usuario usuario = UsuarioRepository.buscarPorId(input.usuarioId);

        if (usuario == null) {
            throw new RuntimeException("Usuário não encontrado");
        }

        if (usuario.isBloqueado()) {
            throw new RuntimeException("Usuário bloqueado");
        }

        // Validar dados obrigatórios
        if (input.descricao == null || input.descricao.isEmpty()) {
            throw new RuntimeException("Descrição obrigatória");
        }

        if (input.tipoOcorrencia == null || input.nivelUrgencia == null){
            throw new RuntimeException("Tipo e nível são obrigatórios");
        }

        if(input.imagens == null || input.imagens.isEmpty()){
            throw new RuntimeException("Denúncia precisa de imagem");
        }

        if(input.localizacao == null){
            throw new RuntimeException("Localização obrigatória");
        }

        // Cria denúncia
        Denuncia denuncia = new Denuncia(input.tipoOcorrencia, input.nivelUrgencia, input.descricao, usuario);
        denuncia.setStatus(StatusDenuncia.PENDENTE);

        // Localização

        Localizacao localizacao = new Localizacao(input.localizacao);
        denuncia.setLocalizacao(localizacao);

        // Imagens

        List<Imagem> imagens = new ArrayList<>();

        for (String caminho: input.imagens) {
            imagens.add(new Imagem(caminho));
        }
        denuncia.setImagens(imagens);

        // Salva

        Denuncia salva = denunciaRepository.salvar(denuncia);

        // Retorno

        return new RegistrarDenunciaOutput(salva.getId(), salva.getStatus(), salva.getDescricao());

    }


}
