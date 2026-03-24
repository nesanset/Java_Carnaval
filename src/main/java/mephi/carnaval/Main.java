package mephi.carnaval;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        DanceFestival festival=new DanceFestival();
        try{
            YamlReader reader=new YamlReader();
            List<Dancer> dancers=reader.readDancers("dancers.yaml");

            for (Dancer dancer : dancers){
                festival.addDancer(dancer);
            }

            festival.start();
        }catch (Exception exception){
            System.out.println("Ошибка " + exception.getMessage());
        }
    }
}