package Service;
import Model.Materiais;
import exception.NegocioException;

import java.util.ArrayList;
import java.util.List;

public class EstoqueService {

    private List<Materiais> materiais = new ArrayList<Materiais>();

    public void cadastrarMaterial(Materiais material){
        if(material != null){
            this.materiais.add(material);
        }
    }

    String resultado = "";
    public String listagemDeMateriais(){
        for(Materiais m : materiais){
         resultado += "id " + m.getId() + " Nome: " + m.getNome()+ " Quantidade: " + m.getQuantidade()
                 + " Setor " + m.getSetor()
                 + System.lineSeparator();
        }
        return resultado;
    }

    public void saidaDeMaterial(Integer id, Integer quantidade) throws NegocioException {
        if(quantidade <= 0){
            throw new NegocioException("Estoque insuficiente");
        }
        materiais.stream().filter(produto -> produto.getId() .equals(id))
                          .findFirst()
                          .ifPresentOrElse(produto -> produto.setQuantidade(produto.getQuantidade() - quantidade),
                          () -> new NegocioException("O material " + id + " não tem no estoque"));
    }

    public void entradaDeMaterial(Integer id, Integer quantidade) throws NegocioException{
                if(quantidade <= 0){
                    throw new NegocioException("Erro");
                }
                materiais.stream().filter(produto -> produto.getId() .equals(id))
                                  .findFirst()
                    .ifPresentOrElse(produto -> produto.setQuantidade(produto.getQuantidade() + quantidade),
                            () -> new NegocioException("O material " + id + " não foi encontrado."));
    }

    public String filtrarPorId(Integer id){
         return materiais.stream().filter(m -> m.getId().equals(id)).toList().toString();
    }

    public String filtrarPorSetor(String setor) throws NegocioException {
        String filtro = "";
        for(Materiais m: materiais){
             if(m.getSetor() .equalsIgnoreCase(setor)){
            filtro +=  "ID: " + m.getId() + " Nome: " + m.getNome()+ " Quantidade: " + m.getQuantidade() + " Setor "+ m.getSetor() +
             System.lineSeparator();
             }
                 throw new NegocioException("Material não encontrado");
        }
        return filtro;
    }

    public List<Materiais> getMateriais() {
        return materiais;
    }

    public void setMateriais(List<Materiais> materiais) {
        this.materiais = materiais;
    }
}
