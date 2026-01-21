public class MailingSystem {

    public static int cityResidents(String[][] customerData, String city){
        int count = 0;
        for (int i = 0; i < customerData.length; i++) {
            if(customerData[i][5].equals(city)) count++;
        }
        return count;
    }

    public static void mailingLabels(String[][] customerData, String receiverName, String receiverCity){
        for (int i = 0; i < customerData.length; i++) {
            if (customerData[i][1].equals(receiverName) && customerData[i][5].equals(receiverCity)) {
                for (int j = 0; j < customerData[0].length; j++) {
                    if(j == 0) {
                        System.out.print(customerData[i][j] + " ");
                        continue;
                    }
                    System.out.println(customerData[i][j]);
                }

                System.out.println(" ");
            }
        }

    }

    public static void main(String[] args) {
        String[][] customers = new String[][]{
                {"Shinji", "Ikari", "Ring 1", "Bamboo 12", "Egg White 8", "Cardiff", "92145"},
                {"Asuka", "Jones", "Ring 3", "Bamboo 51", "Egg White 1", "Cardiff", "92235"},
                {"Rei", "Ayanami", "Ring 96", "Bamboo -13", "Egg White 0", "Not Cardiff","13535"},
                {"Mari", "Jones", "Beanz 123", "Gasoline 98", "Avocado Pit 1", "New York City", "69697"},
                {"Gendo", "Jones", "Ring 21", "Gasoline 95", "Avocado Pit 2 8", "Cardiff", "15840"},
        };

        // (a)
        System.out.println("Number of customers living in Cardiff: " + cityResidents(customers, "Cardiff"));

        // (b)
        mailingLabels(customers, "Jones", "Cardiff");
    }
}
