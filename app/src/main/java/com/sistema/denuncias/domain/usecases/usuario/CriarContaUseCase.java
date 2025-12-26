package com.sistema.denuncias.domain.usecases.usuario;

import com.sistema.denuncias.domain.repository.UsuarioRepository;
import com.sistema.denuncias.domain.entities.Usuario;
import com.sistema.denuncias.domain.enums.TipoUsuario;

public class CriarContaUseCase {

    private final UsuarioRepository usuarioRepository;

    public CriarContaUseCase(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public CriarContaOutPut criar(CriarContaInput input){

        Usuario usuarioBusca = usuarioRepository.buscarEmail(input.email);

        // Verifica se E-mail já foi cadastrado
        if(usuarioBusca != null){
            throw new RuntimeException("Email já cadastrado");
        }

        // Cria um novo usuário
        Usuario usuario = new Usuario(input.nome, input.email, input.senha, input.cep, TipoUsuario.CIDADAO, false);
        // Salva usuário
        Usuario salvar = usuarioRepository.salvar(usuario);

        return new CriarContaOutPut(salvar.getId(), salvar.getEmail(), salvar.getCep(), false);
    }
}
