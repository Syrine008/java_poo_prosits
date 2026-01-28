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

        Animal lion = new Animal();
        lion.name = "Simba";
        lion.family = "Felidae";
        lion.age=4;
        lion.isMammal= true;

        Zoo myZoo = new Zoo();
        myZoo.name ="myZoo";
        myZoo.city="Ariana";
        myZoo.nbrCages=25;

        Animal chat = new Animal("Felidae","mimi",4,true);
        Zoo myZoo2 = new Zoo("myZoo2","Sfax",23);

        Animal eagle = new Animal("Birds","Sky",3,false);
        Animal elephant = new Animal("Mammals","Dumbo ",10,true);

        myZoo.displayZoo();
        myZoo2.displayZoo();

        System.out.println(myZoo) ;
        System.out.println(lion.toString()) ;
        System.out.println(eagle) ;

    }
}
