import java.util.Scanner;

public class Main {
    private final static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int option;
        GeometricForm geometricForm = null;

        while (true) {
            System.out.println("==============================================");
            System.out.println("Escolha a forma Geometrica para calcular: ");
            System.out.println("1. Calcular Quadrado");
            System.out.println("2. Calcular Retangulo");
            System.out.println("3. Calcular Circulo");
            System.out.println("4. Sair do programa.");
            System.out.println("==============================================");

            option = scanner.nextInt();

            if (option == 1) {
                geometricForm = createSquare();
            } else if (option == 2) {
                geometricForm = createRectangle();
            } else if (option == 3) {
                geometricForm = createCircle();
            } else if (option == 4) {
                break;
            } else {
                System.out.println("Opção Inválida!");
                continue;
            }

            System.out.println("O resultado do cálculo da área foi de " + geometricForm.getArea());
        }
    }

    private static GeometricForm createSquare() {
        System.out.println("Digite o valor do lado do quadrado: ");
        var area = scanner.nextDouble();
        return new Square((int) area);
    }

    private static GeometricForm createRectangle() {
        System.out.println("Digite o valor da base: ");
        var base = scanner.nextDouble();
        System.out.println("Digite o valor da Altura: ");
        var height = scanner.nextDouble();
        return new Rectangle(height, base);
    }

    private static GeometricForm createCircle() {
        System.out.println("Digite o valor do raio: ");
        var radius = scanner.nextDouble();
        return new Circle(radius);
    }
}