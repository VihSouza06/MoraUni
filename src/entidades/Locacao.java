package entidades;

import java.sql.Date;

public class Locacao {
    private int id;
    private int idImovel;
    private int idUsuario;
    private Date dataInicio;
    private Date dataFim;
    private String status; // "ativa" ou "finalizada"

    public Locacao() {}

    public Locacao(int id, int idImovel, int idEstudante, Date dataInicio, Date dataFim, String status) {
        this.id = id;
        this.idImovel = idImovel;
        this.idUsuario = idEstudante;
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdImovel() {
        return idImovel;
    }

    public void setIdImovel(int idImovel) {
        this.idImovel = idImovel;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public Date getDataInicio() {
        return dataInicio;
    }

    public void setDataInicio(Date dataInicio) {
        this.dataInicio = dataInicio;
    }

    public Date getDataFim() {
        return dataFim;
    }

    public void setDataFim(Date dataFim) {
        this.dataFim = dataFim;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
