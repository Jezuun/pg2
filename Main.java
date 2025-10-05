import java.util.*;

class Animal{
    String name;
    int age;
    String diet;
    String type;
    Animal(String name,int age,String diet){
        this.name=name;
        this.age=age;
        this.diet=diet; // Carnivore, Herbivore


    }
    public String toString(){
        return "name:"+name+",age:"+age+",diet:"+diet;
    }
    public int getDailyFoodCost(){
        return (int) (age*2.5); // mammal costs 2 per age, aquatic is 3x age
    }
    class mammal extends Animal{


        mammal(String name,int age,String diet){
            super(name,age,diet);
            this.type="mammal";
        }
@Override
        public int getDailyFoodCost(){
            return age*2 ;
}
    }


    class bird extends Animal{
        double wingspan;
        bird(String name,int age,String diet,double wingspan){
            super(name,age,diet);
            this.type="bird";
            this.wingspan=wingspan;
        }
    }
    class reptile extends Animal{
        boolean isVenomous; // cost if venomous age x 1.2 if not age x 1. 8
        reptile(String name, int age, String diet) {
            super(name, age, diet);
            this.type="reptile";
        }
    }
}