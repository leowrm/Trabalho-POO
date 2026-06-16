import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SistemaAgencia {
    private ArrayList<Cliente> clientes = new ArrayList<>();
    PacoteViagem pacoteViagem = new PacoteViagem();


    public void cadastrarCliente(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite o nome do Cliente: ");
        String n = sc.nextLine();
        System.out.println("Digite o CPF do Cliente: ");
        String c = sc.nextLine();
        System.out.println("Digite a idade: ");
        int idade = sc.nextInt();
        sc.nextLine();
        System.out.println("Digite o telefone do cliente: ");
        String cell = sc.nextLine();

        Cliente cliente = new Cliente(n,c,idade,cell);

        clientes.add(cliente);

    }
    public void cadastraPacote(){
        Scanner sc = new Scanner(System.in);
        pacoteViagem.adicionaDestino();
        pacoteViagem.adicionarAcompanhante();
        pacoteViagem.calcularValor();
        System.out.println("Data de inicio da viagem");
        String inicio = sc.nextLine();
        pacoteViagem.setDataInicio(inicio);
        System.out.println("Duração");
        int duracao = sc.nextInt();
        pacoteViagem.setDuracaoDias(duracao);
    }
    public void listaClientes(){

    }
    public void listarPacotesClientes(){

    }

}
