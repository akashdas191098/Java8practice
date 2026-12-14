import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class FlatMap {
    public static void main(String[] args) {
        List<List<String>> departments = Arrays.asList(
                Arrays.asList("Akash", "Amit"),
                Arrays.asList("Rahul", "Priya"),
                Arrays.asList("Neha", "Ravi")
        );

        List<String> name = departments.stream().flatMap(List::stream).collect(Collectors.toList());

        System.out.println(name);
    }
}