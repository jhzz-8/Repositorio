import java.util.ArrayList;

public class ejem{
        public static void main(String[] args) {
            ArrayList<String> colors = new ArrayList<>();
            colors.add("blue");
            colors.add("red");
            colors.add("green");
            System.out.println("ArrayList: " + colors);
            String color = colors.remove(1);
            System.out.println("ArrayList: " + colors);
            System.out.println("Removed Element: " + color);
        }
    }
