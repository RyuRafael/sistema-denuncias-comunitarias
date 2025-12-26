package com.sistema.denuncias.domain.usecases.admin;

import com.sistema.denuncias.domain.entities.Denuncia;
import com.sistema.denuncias.domain.entities.Usuario;
import com.sistema.denuncias.domain.enums.TipoUsuario;
import com.sistema.denuncias.domain.repository.DenunciaRepository;
import com.sistema.denuncias.domain.repository.UsuarioRepository;

import java.util.ArrayList;
import java.util.List;

public class BloquearUsuarioUseCase {

    private final UsuarioRepository usuarioRepository;
    private final DenunciaRepository denunciaRepository;

    public BloquearUsuarioUseCase(UsuarioRepository usuarioRepository, DenunciaRepository denunciaRepository) {
        this.usuarioRepository = usuarioRepository;
        this.denunciaRepository = denunciaRepository;
    }


    public BloquearUsuarioOutPut bloquear(BloquearUsuarioInput input){
        Usuario usuario = usuarioRepository.buscarPorId(input.idUsuario);

        if(usuario == null){
            throw new RuntimeException("Usuário não encontrado");
        }

        int quantidade = 0;
        for(Denuncia d: denunciaRepository.listarDenuncias(input.idUsuario)){
            if(!d.isVericidade()){
                quantidade += 1;
            }
        }
        if (quantidade > 3){
            usuario.setBloqueado(true);
        }

        return new BloquearUsuarioOutPut(usuario.getId(), usuario.isBloqueado());

    }
}
