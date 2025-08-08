import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;
import org.json.JSONObject;

public class ConversorMoedasAPI {

    private static final String API_KEY = "678b8dc5d871a3c1a6423f95";

    public static double getTaxa(String moedaBase, String moedaAlvo) {
        try {
            String urlString = "https://v6.exchangerate-api.com/v6/" + API_KEY + "/latest/" + moedaBase;
            URL url = new URL(urlString);
            HttpURLConnection conexao = (HttpURLConnection) url.openConnection();
            conexao.setRequestMethod("GET");
            conexao.connect();

            int codigoResposta = conexao.getResponseCode();
            if (codigoResposta != 200) {
                throw new RuntimeException("Erro na conexão: " + codigoResposta);
            }

            StringBuilder info = new StringBuilder();
            Scanner sc = new Scanner(url.openStream());
            while (sc.hasNext()) {
                info.append(sc.nextLine());
            }
            sc.close();

            JSONObject json = new JSONObject(info.toString());
            return json.getJSONObject("conversion_rates").getDouble(moedaAlvo);

        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("********************************");
            System.out.println("Seja bem-vindo/a ao Conversor de Moeda =]");
            System.out.println("1) Dólar >>> Peso argentino");
            System.out.println("2) Peso argentino >>> Dólar");
            System.out.println("3) Dólar >>> Real brasileiro");
            System.out.println("4) Real brasileiro >>> Dólar");
            System.out.println("5) Dólar >>> Peso colombiano");
            System.out.println("6) Peso colombiano >>> Dólar");
            System.out.println("7) Sair");
            System.out.println("********************************");
            System.out.print("Escolha uma opção válida: ");
            opcao = sc.nextInt();

            if (opcao >= 1 && opcao <= 6) {
                System.out.print("Digite o valor: ");
                double valor = sc.nextDouble();

                double taxa = 0;
                switch (opcao) {
                    case 1: taxa = getTaxa("USD", "ARS"); break;
                    case 2: taxa = getTaxa("ARS", "USD"); break;
                    case 3: taxa = getTaxa("USD", "BRL"); break;
                    case 4: taxa = getTaxa("BRL", "USD"); break;
                    case 5: taxa = getTaxa("USD", "COP"); break;
                    case 6: taxa = getTaxa("COP", "USD"); break;
                }

                if (taxa != -1) {
                    double convertido = valor * taxa;
                    System.out.printf("Valor convertido: %.2f\n", convertido);
                } else {
                    System.out.println("Não foi possível obter a taxa de câmbio.");
                }
            } else if (opcao != 7) {
                System.out.println("Opção inválida! Tente novamente.");
            }

            System.out.println();
        } while (opcao != 7);

        System.out.println("Programa encerrado.");
        sc.close();
    }
}
