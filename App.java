import java.util.Scanner;

public class App {
    /**
     * @param args
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Car newCar = null;
        System.out.print("Anna auton merkki: ");
        String brand = sc.nextLine();
        System.out.print("Anna auton malli: ");
        String model = sc.nextLine();

        newCar = new Car(brand, model);

        boolean exit = false;
        while(!exit) {
                System.out.println("1) Näytä auton tila");
                System.out.println("2) Muokkaa auton merkkiä ja mallia");
                System.out.println("3) Kiihdytä autoa");
                System.out.println("4) Hidasta autoa");
                System.out.println("0) Lopeta ohjelma");

                if(sc.hasNext()) {
                    int i = 0;
                    String stringInput = sc.nextLine();
                    i = Integer.parseInt(stringInput);

                    switch(i) {
                        case 1:
                            newCar.status();
                            break;
                        case 2:
                            System.out.print("Anna uusi auton merkki: ");
                            String newBrand = sc.nextLine();
                            System.out.print("Anna uusi auton malli: ");
                            String newModel = sc.nextLine();
                            
                            newCar.setBrand(newBrand);
                            newCar.setModel(newModel);
                            break;
                        

                        case 3:
                            System.out.print("Kuinka monta km/h haluat kiihdyttää? ");
                            int y = 0;
                            String stringInput1 = sc.nextLine();
                            y = Integer.parseInt(stringInput1);
                            
                            newCar.accelerate(y);
                            break;
                        
                        case 4:
                            System.out.print("Kuinka monta km/h haluat hidastaa? ");
                            int x = 0;
                            x = Integer.parseInt(sc.nextLine());

                            newCar.decelerate(x);
                            break;

                        
                        case 0:
                            System.out.println("Kiitos ohjelman käytöstä.");
                            exit = true;
                            break;
                        default:
                            System.out.println("Syöte oli väärä.");
                            break;
                    
                        

                    }
                }
        


        }
    }
}



    


