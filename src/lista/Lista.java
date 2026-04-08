package lista;

import modelo.Produto;

public class Lista {
    private No inicio, aux, atual;

    public void inserir(Produto produto){
        No novo = new No(produto, null);
        if(inicio == null){
            inicio = novo;
            aux = inicio;
        } else {
            atual = novo;
            aux.setProx(atual);
            aux=atual;
        }
    }

    public void exibir(){
        No temp = inicio;
        while(temp != null){
            System.out.println(temp.getProduto());
            temp = temp.getProx();
        }
    }

    public Produto pesquisar(int id){
        No temp = inicio;
        while(temp != null){
            if(temp.getProduto().getId() == id){
                return temp.getProduto();
            }
            temp = temp.getProx();
        }
        return null;
    }

    public boolean remover(int id){
        No temp = inicio;
        No anterior = null;
        while(temp != null){
            if(temp.getProduto().getId() == id){
                if(anterior == null){
                    inicio = temp.getProx();
                } else {
                    anterior.setProx(temp.getProx());
                }
                return true;
            }
            anterior = temp;
            temp = temp.getProx();
        }
        return false;
    }

    public boolean atualizar(int id, float preco){
        No temp = inicio;
        while(temp != null){
            if(temp.getProduto().getId() == id){
                temp.getProduto().setPreco(preco);
                return true;
            }
            temp = temp.getProx();
        }
        return false;
    }

    public void apagarLista() {
        inicio = null;
        aux = null;
        atual = null;
        System.out.println("Lista deletada com sucesso");
    }

    public void atualizarLista(float p) {
        double fatorAjuste = 1 + (p / 100.0);
        No temp = inicio;

        while (temp != null) {
            Produto produtoAtual = temp.getProduto();
            double novoPreco = produtoAtual.getPreco() * fatorAjuste;
            produtoAtual.setPreco(novoPreco);
            temp = temp.getProx();
        }
    }
}
