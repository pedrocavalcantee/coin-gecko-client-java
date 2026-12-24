import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) throws Exception {
        Scanner leitura = new Scanner(System.in);
        System.out.println("Qual criptomoeda deseja buscar informações?: ");
        var busca = leitura.nextLine();
        String endereco = "https://api.coingecko.com/api/v3/simple/price?vs_currencies=usd&ids=" + busca + "&x_cg_demo_api_key=CG-5oAZkFrUc6JeLBXzVXNqV2Jm";

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create(endereco))
            .build(); 
        HttpResponse<String> response = client
            .send(request, BodyHandlers.ofString());

        System.out.println(response.body());
    }
}
