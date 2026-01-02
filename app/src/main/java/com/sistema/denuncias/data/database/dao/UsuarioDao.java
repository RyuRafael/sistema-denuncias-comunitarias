package com.sistema.denuncias.data.database.dao;

import androidx.room.Insert;
import androidx.room.Query;

import com.sistema.denuncias.data.database.entities.UsuarioEntity;
import com.sistema.denuncias.domain.entities.Usuario;

import java.util.List;

public interface UsuarioDao {

    @Insert()
    void salvar(UsuarioEntity usuario);

    @Query("SELECT * FROM usuario WHERE email = :email LIMIT 1")
    UsuarioEntity buscarPorEmail(String email);

    @Query("SELECT * FROM usuario WHERE id_usuario = :id LIMIT 1")
    UsuarioEntity buscarPorId(Long id);

    @Query("select * FROM usuario")
    List<UsuarioEntity> listarTodos();

}
