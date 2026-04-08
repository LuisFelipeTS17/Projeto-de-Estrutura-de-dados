package principal;

import lista.Lista;
import modelo.Pet;
import modelo.Produto;

public class UsaLista {
    public static void main(String[] args) {


        Lista lista = new Lista();
        lista.inserir(new Produto("Café", 23.34f));
        lista.inserir(new Produto("Leite", 5.67f));
        lista.inserir(new Produto("Pão", 3.45f));

        lista.exibir();
        System.out.println("------------------------");

        System.out.println("Pesquisado: "+lista.pesquisar(2));
        lista.atualizar(2, 2.1f);
        lista.exibir();

        System.out.println("----------------------------");
        System.out.println("Lista atualizada com 20%");
        lista.atualizarLista(20f);
        lista.exibir();

        System.out.println("---------Deletando-------------------");
        System.out.println("Lista deletada");
        lista.apagarLista();
        lista.exibir();

        array.ArrayPet array = new array.ArrayPet(5);
        array.inserir(new Pet("Rex", 3, "Cachorro"));
        array.inserir(new Pet("Mimi", 2, "Gato"));
        array.inserir(new Pet("Bob", 5, "Papagaio"));
        array.inserir(new Pet("Lila", 1, "Coelho"));
        array.inserir(new Pet("Apolo", 4, "Cachorro"));

        System.out.println("=== Lista original ===");
        array.exibir();

        System.out.println("\n=== Busca binária por id=3 ===");
        Pet encontrado = array.buscar(3);
        System.out.println(encontrado != null ? encontrado : "Pet não encontrado");

        System.out.println("\n=== Ordenado por nome ===");
        array.ordenarPorNome();
        array.exibir();

    }
}