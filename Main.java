import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        convToRim(1234);
    }
    public static void convToRim(int value){
        HashMap<Integer, String> baseVs = new HashMap<>();
        baseVs.put(1000, "M");
        baseVs.put(500, "D");
        baseVs.put(100, "C");
        baseVs.put(50, "L");
        baseVs.put(10, "X");
        baseVs.put(5, "V");
        baseVs.put(1, "I");
        List<Integer> base = new ArrayList<>();
        base.add(100000);
        Set<Integer> baseInt = baseVs.keySet();
        baseInt.stream().sorted(Comparator.reverseOrder()).forEach(s -> {
            int tempValue = value % (base.size() > 0 ? (int)base.getLast() : 3999);
            int i = tempValue / s.intValue();

            int beforeLast = ((int)base.getLast() - i * (int)s)/s;
            if (beforeLast < i){
                System.out.print(baseVs.get(s).repeat(beforeLast));
                System.out.print(baseVs.get(base.getLast()));
                base.add(s);
            }
            else {
                base.add(s);
                System.out.print(baseVs.get(s).repeat(i));
            }
        });
    }
}

