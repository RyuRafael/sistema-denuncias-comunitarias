package com.sistema.denuncias.domain.usecases.admin;

import com.sistema.denuncias.domain.enums.NivelPerigo;
import java.time.LocalDateTime;

public class AdminOutPut {
    private final String titulo;
    private final String descricao;
    private final NivelPerigo nivelPerigo;
    private final String dataHora;


    public AdminOutPut(String titulo, String descricao, NivelPerigo nivelPerigo, String dataHora) {
        this.titulo = titulo;
        this.descricao = descricao;
        this.nivelPerigo = nivelPerigo;
        this.dataHora = dataHora;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public NivelPerigo getNivelPerigo() {
        return nivelPerigo;
    }

    public String getDataHora() {
        return dataHora;
    }
}
