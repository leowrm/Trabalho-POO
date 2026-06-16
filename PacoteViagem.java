import java.util.ArrayList;
import java.util.Scanner;

public class PacoteViagem {
    private String destino;
    private String dataInicio;
    private String dataFim;
    private int duracaoDias;
    private boolean internacional;
    private double temperatura;
    private ArrayList<Pessoa> acompanhantes;
    private double valorTotal;

    public String getDataInicio() {
        return dataInicio;
    }

    public void setDataInicio(String dataInicio) {
        this.dataInicio = dataInicio;
    }

    public int getDuracaoDias() {
        return duracaoDias;
    }

    public void setDuracaoDias(int duracaoDias) {
        this.duracaoDias = duracaoDias;
    }

    Scanner sc = new Scanner(System.in);

    public void adicionarAcompanhante(){
        System.out.println("Quantas acompanhantes serão: ");
        int qnt = sc.nextInt();

        for (int i = 0; i < qnt; i++) {
            System.out.println("Qual o nome da pessoa: ");
            String n = sc.nextLine();
            System.out.println("Qual o CPF: ");
            String c = sc.nextLine();
            System.out.println("Qual a idade: ");
            int idade = sc.nextInt();

            Pessoa acompanhante = new Pessoa(n,c,idade);
            acompanhantes.add(acompanhante);

        }


    }

    public double calcularValor(){
        double precoBase = 300;
        int totalPessoas = acompanhantes.size()+1;
        valorTotal = 300*totalPessoas;
        if (totalPessoas == 3){
            valorTotal = valorTotal * 0.9;
        }
        if (totalPessoas == 4){
            valorTotal = valorTotal * 0.8;
        }
        if (totalPessoas == 5){
            valorTotal = valorTotal * 0.7;
        }

        double taxa = 0;

        if(internacional){
            taxa = 1000 * 1.6;
        } else {
            taxa = 1000 * 1.2;
        }

        taxa += 400;

        valorTotal += taxa;

        return valorTotal;
    }

    public void adicionaDestino(){
        this.destino = sc.nextLine();

    }

    public String gerarAvisoClima(){
        ClimaService clima = new ClimaService();
        temperatura = clima.consultarTemperatura(destino);
        if(temperatura < 0){
            System.out.println("Alerta: destino muito frio. Recomenda-se levar roupas térmicas.");
        } else if(temperatura <= 10){
            System.out.println("Aviso: destino frio. Recomenda-se levar casacos.");
        } else if (temperatura <=20) {
            System.out.println("Aviso: clima ameno. Recomenda-se levar roupas leves e uma blusa.");
        } else {
            System.out.println("Aviso: destino quente. Recomenda-se levar roupas leves.");
        }

        return "";
    }

    public void apresentar(){
        System.out.println("Destino: " + destino);
        System.out.println("Data de início: " + dataInicio);
        System.out.println("Data do fim: " + dataFim);
        System.out.println("Duração de dias: " + duracaoDias);
        if(internacional){
            System.out.println("Internacional");
        } else {
            System.out.println("Nacional");
        }
        System.out.println("Temperatura: " + temperatura);

        System.out.println("Acompanhantes: ");
        for (Pessoa a: acompanhantes){
            System.out.println("- " + a.getNome());
        }
    }
}
