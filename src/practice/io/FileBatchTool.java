package practice.io;

import java.io.IOException;
import java.net.URI;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

public class FileBatchTool {
    public static void main(String[] args)throws Exception{
        Map<String,Integer> count = new HashMap<>();
        Path dir =Path.of("D:\\CODE\\IDE\\test1 11_1\\src");
        try(Stream<Path> s = Files.walk(dir)){
            s.filter(Files::isRegularFile).forEach(path -> {
                String name  = path.getFileName().toString();
                int dot = name.lastIndexOf('.');
                String ext = (dot < 0) ? "(无扩展名)":name.substring(dot+1).toLowerCase();
                count.merge(ext,1,Integer::sum);
            });
        }
//        count.forEach((k,v)->System.out.println(k+" "+v));
//            System.out.println(" ");
       List<Map.Entry<String,Integer>> list = new ArrayList<>(count.entrySet());
       list.sort((a,b)->b.getValue()-a.getValue());
       list.forEach(a->System.out.println(String.format("%-8s %3d", a.getKey(), a.getValue())));
    }


}
