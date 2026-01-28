public class Zoo {

    Animal [] animals;
    String name;
    String city;
    int nbrCages;

    public Zoo () {

    }

    public Zoo (String n, String c,int nbr) {

        this.name=n;
        this.city=c;
        this.nbrCages=nbr;
        this.animals=new Animal[25];

    }

    public void displayZoo (){

        System.out.println("zoo name : " + name);
        System.out.println("city : " + city);
        System.out.println("number of cages : " + nbrCages);

    }

    @Override
    public String toString(){
        return "Zoo {" + "name = " + name + ", " + "city = " + city + ", "+ "Cages = " + nbrCages +"}";

    }
}
