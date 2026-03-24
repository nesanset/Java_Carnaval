package mephi.carnaval;

public class Dancer{
    private String name;
    private String danceStyle;

    public Dancer(String name, String danceStyle){
        this.name=name;
        this.danceStyle=danceStyle;
    }

    public void perform(){
        System.out.println(name + " танцует под " +danceStyle);
    }
}