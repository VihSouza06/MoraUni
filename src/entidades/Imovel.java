package entidades;

public class Imovel {
    private int id;
    private int idProprietario;
    private String titulo;
    private String descricao;
    private String endereco;
    private String cidade;
    private String estado;
    private double precoMensal;
    private int vagasQuarto;
    private boolean disponivel;

    public Imovel() {}

    public Imovel(int id, int idProprietario, String titulo, String descricao, String endereco,
                  String cidade, String estado, double precoMensal, int vagasQuarto, boolean disponivel) {
        this.id = id;
        this.idProprietario = idProprietario;
        this.titulo = titulo;
        this.descricao = descricao;
        this.endereco = endereco;
        this.cidade = cidade;
        this.estado = estado;
        this.precoMensal = precoMensal;
        this.vagasQuarto = vagasQuarto;
        this.disponivel = disponivel;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdProprietario() {
        return idProprietario;
    }

    public void setIdProprietario(int idProprietario) {
        this.idProprietario = idProprietario;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public double getPrecoMensal() {
        return precoMensal;
    }

    public void setPrecoMensal(double precoMensal) {
        this.precoMensal = precoMensal;
    }

    public int getVagasQuarto() {
        return vagasQuarto;
    }

    public void setVagasQuarto(int vagasQuarto) {
        this.vagasQuarto = vagasQuarto;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }
}
