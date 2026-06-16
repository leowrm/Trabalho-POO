import java.util.Scanner;
//Wesley moura // Emily Quevedo // Matheus Martini
public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        SistemaAgencia sistema = new SistemaAgencia();

        CepService cepService = new CepService();

        System.out.print("Digite o CEP: ");
        String cep = scanner.nextLine();

        String retorno = cepService.consultarCep(cep);

        String logradouro = extrairCampo(retorno, "logradouro");
        String bairro = extrairCampo(retorno, "bairro");
        String cidade = extrairCampo(retorno, "localidade");
        String uf = extrairCampo(retorno, "uf");
        String estado = extrairCampo(retorno, "estado");
        String ddd = extrairCampo(retorno, "ddd");

        System.out.println("Logradouro: " + logradouro);
        System.out.println("Bairro: " + bairro);
        System.out.println("Cidade: " + cidade);
        System.out.println("UF: " + uf);
        System.out.println("Estado: " + estado);
        System.out.println("DDD: " + ddd);

        sistema.cadastrarCliente();
        sistema.cadastraPacote();
    }

    public static String extrairCampo(String json, String campo) {

        String procura = "\"" + campo + "\": \"";

        int inicio = json.indexOf(procura);

        if (inicio == -1) {
            return "";
        }

        inicio = inicio + procura.length();

        int fim = json.indexOf("\"", inicio);

        return json.substring(inicio, fim);

    }

}