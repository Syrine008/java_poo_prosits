import java.util.Scanner;
public class ZooManagement {
    int nbrCages;
    String zooName;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ZooManagement firstZoo = new ZooManagement();

        System.out.println("Veuillez saisir le nom du zoo : ");
        firstZoo.zooName = sc.nextLine();
        while (firstZoo.zooName.isEmpty()) {
            System.out.println("Le nom ne peut pas etre vide ");
            firstZoo.zooName = sc.nextLine();
        }

        System.out.println("Veuillez saisir le nombre de cages : ");
        firstZoo.nbrCages = sc.nextInt();
        while (firstZoo.nbrCages < 0){
            System.out.println("Le nombre de cages doit etre positif");
            firstZoo.nbrCages = sc.nextInt();
        }


        System.out.println("Welcome to "+ firstZoo.zooName + ". We have " + firstZoo.nbrCages + " cages .");

        sc.close();
        }
}
