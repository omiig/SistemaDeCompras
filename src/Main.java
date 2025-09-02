import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List compras = new LinkedList();

        int opcao = 1;

        System.out.println("Digite o limite do cartão: ");
        double limite = scanner.nextDouble();

        while (opcao == 1){
            Produto produto = new Produto();

            System.out.println("Digite o produto: ");
            produto.setNome(scanner.next());

            System.out.println("Digite o seu valor ");
            produto.setValor(scanner.nextDouble());

            if (produto.getValor() > limite) {
                System.out.println("Saldo insuficiente!");

                if (compras.size() == 0){
                    break;
                } else {
                    System.out.println("Lista de compras: ");
                    Collections.sort(compras, Comparator.comparing(Produto::getValor));
                    System.out.println(compras.toString());
                    System.out.println("Saldo restante do cartão: R$" + limite);
                    break;
                }
            } else {
                System.out.println("Compra realizada!");
                compras.add(produto);
                limite -= produto.getValor();
                System.out.println(compras.toString());

                System.out.println("Digite 0 para sair, 1 para continuar");
                opcao = scanner.nextInt();
            }

            if (opcao == 1) {
                continue;
            } else {
                Collections.sort(compras, Comparator.comparing(Produto::getValor));
                System.out.println(compras.toString());
            }
        }
    }
}
