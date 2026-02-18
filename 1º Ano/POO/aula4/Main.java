import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<FiguraGeometrica> figuras = new ArrayList<>();

        while (true) {
            System.out.println("\nMenu:");
            System.out.println("1. Adicionar Círculo");
            System.out.println("2. Adicionar Triângulo");
            System.out.println("3. Adicionar Retângulo");
            System.out.println("4. Listar Figuras");
            System.out.println("5. Comparar Figuras");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");
            int opcao = scanner.nextInt();

            switch (opcao) {
                case 1:
                    System.out.print("Digite o raio do círculo: ");
                    double raio = scanner.nextDouble();
                    figuras.add(new Circulo(raio));
                    break;
                case 2:
                    System.out.print("Digite o lado 1 do triângulo: ");
                    double lado1 = scanner.nextDouble();
                    System.out.print("Digite o lado 2 do triângulo: ");
                    double lado2 = scanner.nextDouble();
                    System.out.print("Digite o lado 3 do triângulo: ");
                    double lado3 = scanner.nextDouble();
                    figuras.add(new Triangulo(lado1, lado2, lado3));
                    break;
                case 3:
                    System.out.print("Digite o comprimento do retângulo: ");
                    double comprimento = scanner.nextDouble();
                    System.out.print("Digite a altura do retângulo: ");
                    double altura = scanner.nextDouble();
                    figuras.add(new Retangulo(comprimento, altura));
                    break;
                case 4:
                    for (FiguraGeometrica figura : figuras) {
                        System.out.println(figura);
                    }
                    break;
                case 5:
                    System.out.print("Digite o tipo da figura (Círculo/Triângulo/Retângulo): ");
                    String tipo = scanner.next();
                    List<FiguraGeometrica> selecionadas = new ArrayList<>();
                    for (FiguraGeometrica figura : figuras) {
                        if (figura.getClass().getSimpleName().equalsIgnoreCase(tipo)) {
                            selecionadas.add(figura);
                        }
                    }
                    for (int i = 0; i < selecionadas.size(); i++) {
                        for (int j = i + 1; j < selecionadas.size(); j++) {
                            System.out.println("Comparando: " + selecionadas.get(i) + " e " + selecionadas.get(j) +
                                    " -> Igual: " + selecionadas.get(i).equals(selecionadas.get(j)));
                        }
                    }
                    break;
                case 0:
                    scanner.close();
                    return;
                default:
                    System.out.println("Opção inválida!");
            }
        }
    }
}
