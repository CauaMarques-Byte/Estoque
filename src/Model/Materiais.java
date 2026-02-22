package Model;

public class Materiais {

    private Integer id;
    private String nome;
    private Integer quantidade;
    private String setor;

    public Materiais(Integer id, String nome, Integer quantidade, String setor) {
        this.id = id;
        this.nome = nome;
        this.quantidade = quantidade;
        this.setor = setor;
    }

    public Materiais() {

    }

    public void setId (Integer id){

        this.id = id;
    }

    public Integer getId(){

        return this.id;
    }

    public void setNome(String nome){
        this.nome = nome;
    }

    public String getNome(){

        return this.nome;
    }

    public void setQuantidade(Integer quantidade){

        this.quantidade = quantidade;
    }

    public Integer getQuantidade(){
        return this.quantidade;
    }

    public void setSetor(String setor){
        this.setor = setor;
    }

    public String getSetor(){
        return this.setor;
    }

    @Override
    public String toString() {
        return "Materiais{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", quantidade=" + quantidade +
                ", setor='" + setor + '\'' +
                '}';
    }
}
