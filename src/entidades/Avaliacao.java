package entidades;

import java.sql.Timestamp;

public class Avaliacao {
    private int id;
    private int idUsuario;
    private int idImovel;
    private int nota;
    private String comentario;
    private Timestamp dataAvaliacao;

    public Avaliacao() {}

    public Avaliacao(int id, int idUsuario, int idImovel, int nota, String comentario, Timestamp dataAvaliacao) {
        this.id = id;
        this.idUsuario = idUsuario;
        this.idImovel = idImovel;
        this.nota = nota;
        this.comentario = comentario;
        this.dataAvaliacao = dataAvaliacao;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public int getIdImovel() {
        return idImovel;
    }

    public void setIdImovel(int idImovel) {
        this.idImovel = idImovel;
    }

    public int getNota() {
        return nota;
    }

    public void setNota(int nota) {
        this.nota = nota;
    }

    public String getComentario() {
        return comentario;
    }

    public void setComentario(String comentario) {
        this.comentario = comentario;
    }

    public Timestamp getDataAvaliacao() {
        return dataAvaliacao;
    }

    public void setDataAvaliacao(Timestamp dataAvaliacao) {
        this.dataAvaliacao = dataAvaliacao;
    }
}
