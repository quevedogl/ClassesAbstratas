package Funcionarios;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Funcionario> funcionarios = new ArrayList<>();

        funcionarios.add(new Gerente("Ana", 8000));
        funcionarios.add(new Vendedor("Carlos", 3000));
        funcionarios.add(new Vendedor("Mariana", 3500));

        for (Funcionario f : funcionarios) {
            System.out.println(f.getNome() + " - Bônus: R$ " + f.calcularBonus());
        }
    }
}
