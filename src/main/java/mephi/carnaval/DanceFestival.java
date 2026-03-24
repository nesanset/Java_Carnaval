package mephi.carnaval;

import java.util.ArrayList;
import java.util.List;

public class DanceFestival{
    private List<Dancer> dancers;

    public DanceFestival(){
        dancers=new ArrayList<>();
    }

    public void addDancer(Dancer dancer){
        dancers.add(dancer);
    }

    public void start(){
        System.out.println("Начинается танцевальный фестиваль");
        System.out.println("---------------------------------\n");
        for(Dancer dancer : dancers){
            dancer.perform();
        }
    }
}