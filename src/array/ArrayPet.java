package array;

import modelo.Pet;

public class ArrayPet {
    private Pet[] pets;
    private int quantidade;

    public ArrayPet(int tamanho) {
        pets = new Pet[tamanho];
        quantidade = 0;
    }

    public void inserir(Pet pet) {
        if (quantidade < pets.length) {
            pets[quantidade] = pet;
            quantidade++;
        } else {
            System.out.println("Array cheio!");
        }
    }

    public void exibir() {
        for (int i = 0; i < quantidade; i++) {
            System.out.println(pets[i]);
        }
    }

    public Pet buscaBinariaRecursiva(int id, int inicio, int fim) {
        if (inicio > fim) {
            return null; // id não encontrado
        }

        int meio = (inicio + fim) / 2;

        if (pets[meio].getId() == id) {
            return pets[meio];
        } else if (id < pets[meio].getId()) {
            return buscaBinariaRecursiva(id, inicio, meio - 1);
        } else {
            return buscaBinariaRecursiva(id, meio + 1, fim);
        }
    }

    // TODO: método auxiliar para chamar sem precisar passar inicio/fim manualmente
    public Pet buscar(int id) {
        return buscaBinariaRecursiva(id, 0, quantidade - 1);
    }

    // c) Ordenar por nome (Bubble Sort)
    public void ordenarPorNome() {
        for (int i = 0; i < quantidade - 1; i++) {
            for (int j = 0; j < quantidade - 1 - i; j++) {
                if (pets[j].getNome().compareTo(pets[j + 1].getNome()) > 0) {
                    Pet temp = pets[j];
                    pets[j] = pets[j + 1];
                    pets[j + 1] = temp;
                }
            }
        }
    }
}