package practice.io;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class CsvReader {
    public static List<String[]> read(Path path) throws IOException, CsvFormatException{
        List<String[]> arr =new ArrayList<>();
        try(BufferedReader br = Files.newBufferedReader(path, StandardCharsets.UTF_8)){
            br.readLine();
            String line;
            int count = 1;//表头被读取
            while((line=br.readLine())!=null){
                count++;
                if(line.isEmpty()){
                    continue;
                }
              String[]  s = line.split(",");
                if(s.length!=3){
                    throw new CsvFormatException(
                            "第 " + count + " 行列数应为 3，实际 " + s.length, count, null);
                }
              try {
                  int age = Integer.parseInt(s[1]);
              }catch (NumberFormatException e){
                  throw new CsvFormatException(
                          "第 " + count + " 行第 2 列不是数字：" + s[1], count, e);}
                arr.add(s);
            }

        }
        return arr;
    }

}
