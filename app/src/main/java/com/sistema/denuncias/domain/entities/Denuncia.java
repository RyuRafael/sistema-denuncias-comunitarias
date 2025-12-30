    package com.sistema.denuncias.domain.entities;

    import android.os.Build;

    import androidx.annotation.RequiresApi;

    import com.sistema.denuncias.domain.enums.NivelUrgencia;
    import com.sistema.denuncias.domain.enums.StatusDenuncia;
    import com.sistema.denuncias.domain.enums.TipoOcorrencia;

    import java.time.LocalDateTime;
    import java.util.ArrayList;
    import java.util.List;


    public class Denuncia {
        private Long id;
        private TipoOcorrencia tipoOcorrencia;
        private String descricao;
        private StatusDenuncia status;
        private NivelUrgencia nivelUrgencia;
        private boolean vericidade;
        private LocalDateTime dataHora;
        private Usuario usuario;
        private Localizacao localizacao;
        private Imagem imagem;

        public Denuncia(TipoOcorrencia tipoOcorrencia, NivelUrgencia nivelUrgencia, String descricao, Usuario usuario, LocalDateTime dataHora){

            if(validarDescricao(descricao)){
                throw new RuntimeException("Descrição obrigatória");
            }
            if(validarTipo(tipoOcorrencia)){
                throw new RuntimeException("Tipo de ocorrência é obrigatório");
            }
            if (validarNivel(nivelUrgencia)){
                throw new RuntimeException("Nível de urgência é obrigatórios");
            }
            validarDenpendenciasTemporarias(localizacao, imagem);

            this.tipoOcorrencia = tipoOcorrencia;
            this.nivelUrgencia = nivelUrgencia;
            this.descricao = descricao;
            this.usuario = usuario;
            this.status = StatusDenuncia.PENDENTE;
            this.dataHora = dataHora;

        }

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public StatusDenuncia getStatus() {
            return status;
        }

        public void setStatus(StatusDenuncia status) {
            this.status = status;
        }

        public String getDescricao() {
            return descricao;
        }

        public Usuario getUsuario() {
            return usuario;
        }

        public boolean isVericidade() {
            return vericidade;
        }

        // Anexar imagem
        public void anexarImagem(Imagem imagem){
            this.imagem = imagem;
        }

        // Definir localização
        public void definirLocalizacao(Localizacao localizacao){
            this.localizacao = localizacao;
        }

        // Validar Descrição
        private boolean validarDescricao(String descricao){
            return descricao == null || descricao.isEmpty();
        }
        // Validar tipo de ocorrência
        private  boolean validarTipo(TipoOcorrencia tipoOcorrencia){
            return tipoOcorrencia == null;
        }
        // Validar tipo de ocorrência
        private  boolean validarNivel(NivelUrgencia nivelUrgencia){
            return nivelUrgencia == null;
        }
        // TODO: Validação temporária enquanto as entidades
        // Localizacao e Imagem não possuem regras próprias
        private void validarDenpendenciasTemporarias(Localizacao localizacao, Imagem imagem){
            if(imagem == null){
                throw new RuntimeException("Imagem obrigatória");
            }
            if(localizacao == null){
                throw new RuntimeException("Localização obrigatoria");
            }
        }
    }
