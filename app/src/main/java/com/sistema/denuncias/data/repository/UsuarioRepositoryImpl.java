package com.sistema.denuncias.data.repository;

import com.sistema.denuncias.domain.entities.Alerta;
import com.sistema.denuncias.domain.entities.Usuario;
import com.sistema.denuncias.domain.repository.UsuarioRepository;

import java.util.ArrayList;
import java.util.List;

public class UsuarioRepositoryImpl implements UsuarioRepository {

    // TODO: Implementação temporaria usando lista como memória
    List<Usuario> usuarios = new ArrayList<>();
    @Override
    public Usuario salvar(Usuario usuario) {
        if(usuario.getId() == null){
            usuario.setId((long)(usuarios.size() + 1));
        }
        usuarios.add(usuario);

        return usuario;
    }

    // Verificar se o email já existe
    @Override
    public Usuario buscarEmail(String email) {

        for(Usuario list: usuarios){
            if(list.getEmail().equals(email)){
                return list;
            }
        }
        return null;
    }

    // Verificar se o usuário existe
    @Override
    public Usuario buscarPorId(Long id) {

        for (Usuario list: usuarios){
            if(list.getId().equals(id)){
                return list;
            }
        }

        return null;
    }
}
