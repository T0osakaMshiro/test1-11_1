package practice.orm;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class SimpleOrm {

    public static String createTable(Class<?> clazz, String tableName) {
        StringBuilder sb = new StringBuilder();
        sb.append("CREATE TABLE ").append(tableName).append(" (");

        Field[] fields = clazz.getDeclaredFields();
        boolean first = true;

        for (Field f : fields) {
            Column c = f.getAnnotation(Column.class);
            if (c == null) {
                continue;
            }
            if (first) {
                first = false;
            } else {
                sb.append(", ");
            }
            sb.append(c.name()).append(" ").append(c.type());

            if (Objects.equals(c.type(), "VARCHAR") && c.length() != 0) {
                sb.append("(").append(c.length()).append(")");
            }
        }

        sb.append(")");
        return sb.toString();
    }
    public static String toInsert(Object obj,String tableName) {
        Objects.requireNonNull(obj, "obj 不能为 null");
            List<Field> c = annotatedFields(obj.getClass());
        String name = columnNames(c);
        String values = columnValues(obj,c);

        if (name.isEmpty()) {
            throw new IllegalArgumentException("类" + obj.getClass().getName() + "没有column函数");
        }
        return "INSERT INTO " + tableName
                + " (" + name + ")"
                + " VALUES (" + values + ")";



    }

    private static String columnValues(Object obj,List<Field> list) {
        StringBuilder sb = new StringBuilder();
        boolean first = true;
        for (Field f : list) {
            f.setAccessible(true);
            Object v;
            try{
                v = f.get(obj);
            } catch (IllegalAccessException e) {
                throw new RuntimeException(e);
            }
            if(first){
                first=false;
            }
            else {
                sb.append(", ");
            }sb.append(toLiteral(v));
        }
        return sb.toString();
    }

    private static String columnNames(List<Field> list) {
        StringBuilder sb = new StringBuilder();
        boolean first = true;

        for (Field f : list) {
            if (first) {
                first = false;
            } else {
                sb.append(", ");
            }
            sb.append(f.getAnnotation(Column.class).name());

        }
        return sb.toString();
    }


    private static String toLiteral(Object v) {
        if (v == null) return "NULL";
        if (v instanceof String) return "'" + v + "'";
        if (v instanceof Number) return v.toString();
        return "'" + v + "'";
    }
    private static List<Field> annotatedFields(Class<?> clazz) {
        List<Field> list = new ArrayList<>();
        Field[] fields = clazz.getDeclaredFields();
        for(Field v :fields){
            Column c = v.getAnnotation(Column.class);
            if(c==null){
                continue;
            }
            else {
                list.add(v);
            }
        }




    return  list;
    }
}
