import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<NodePCD> nodes = new ArrayList<>();
        List<ObserverPCD> listeners = new ArrayList<>();

        // Pedi para o Claude citar as 35 cidades mais notáveis do país

        List<String> cities = new ArrayList<>(Arrays.asList(
                // São Paulo
                "São Paulo",
                "Campinas",
                "Santos",
                "São José dos Campos",
                "Ribeirão Preto",
                "Sorocaba",
                "Osasco",
                "São Bernardo do Campo",

                // Rio de Janeiro
                "Rio de Janeiro",
                "Niterói",
                "Petrópolis",
                "Volta Redonda",

                // Sul
                "Porto Alegre",
                "Curitiba",
                "Florianópolis",
                "Caxias do Sul",
                "Joinville",
                "Blumenau",
                "Londrina",
                "Maringá",

                // Nordeste
                "Salvador",
                "Fortaleza",
                "Recife",
                "Natal",
                "João Pessoa",
                "Maceió",
                "São Luís",
                "Teresina",

                // Centro-Oeste
                "Brasília",
                "Goiânia",
                "Campo Grande",
                "Cuiabá",

                // Norte
                "Manaus",
                "Belém",
                "Porto Velho"
        ));

        double temperature = 0;
        for(String city : cities){

            NodePCD actualNode = new NodePCD(temperature);
            nodes.add(actualNode);
            temperature = 1.5 + (temperature * 1.9);
        }

        for (String city : cities) {

            ObserverPCD actualObs = new ObserverPCD(city);
            listeners.add(actualObs);
        }

        for (NodePCD node : nodes) {

            node.setActualTemp((node.getActualTemp() * 1.9) + 1);
            for(ObserverPCD observer : listeners) {

                node.addObserver(observer);
            }
            node.notifyObserver();
        }
    }
}
