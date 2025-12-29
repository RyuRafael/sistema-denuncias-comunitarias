package com.sistema.denuncias.domain.usecases.admin;

import com.sistema.denuncias.domain.entities.Alerta;
import com.sistema.denuncias.domain.enums.NivelPerigo;
import com.sistema.denuncias.domain.enums.StatusDenuncia;

import java.util.ArrayList;
import java.util.List;

public class AdminOutPut {
    // Atributos Bloquear Usuário
    private Long id;
    private boolean bloqueado;
    private StatusDenuncia status;

    // Atributos publicar alertas
    private String titulo;
    private String descricao;
    private NivelPerigo nivelPerigo;

    // Atributos Lista Alertas
    private List<Alerta> alertas = new ArrayList<>();
    public AdminOutPut(Long id, boolean bloqueado) {
        this.id = id;
        this.bloqueado = bloqueado;
    }

    public AdminOutPut(Long id, StatusDenuncia status) {
        this.id = id;
        this.status = status;
    }

    public AdminOutPut(Long id, String titulo, String descricao, NivelPerigo nivelPerigo) {
        this.id = id;
        this.titulo = titulo;
        this.descricao = descricao;
        this.nivelPerigo = nivelPerigo;
    }

    public AdminOutPut(List<Alerta> alertas) {
        this.alertas = alertas;
    }
}
