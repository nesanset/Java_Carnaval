package mephi.carnaval;

import org.yaml.snakeyaml.Yaml;
import java.io.*;
import java.util.*;

public class YamlReader{
    public List<Dancer> readDancers(String fileLocation){
        List<Dancer> dancersList = new ArrayList<>();
        try{
            FileInputStream fileStream=new FileInputStream(fileLocation);
            Yaml yaml=new Yaml();
            List<Map<String, Object>> dancersData=yaml.load(fileStream);

            for (Map<String, Object> dancerInfo : dancersData){
                String dancerName = (String) dancerInfo.get("name");
                String danceStyle = (String) dancerInfo.get("style");

                Dancer dancer=new Dancer(dancerName, danceStyle);
                dancersList.add(dancer);
            }
            fileStream.close();
        }catch (Exception e){
            System.out.println("Ошибка чтения файла " + e.getMessage());
        }

        return dancersList;
    }
}