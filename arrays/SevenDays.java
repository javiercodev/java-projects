public class SevenDays {
    
    public static void main(String[] args) {
        String[] days = {"Monday", "Tueday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"};
        printWithIndex(days);
        printWithHyphen(days);
    }

    private static void printWithIndex(String[] values) {
        for (int i = 0; i < values.length; i++) {
            int index = i + 1;
            System.out.print(index + " - " + values[i]);
            if (i != values.length - 1) { System.out.print(" | ");}
        }
        System.out.println();
    }

    private static void printWithHyphen(String[] values) {
        for (String value : values) {
            System.out.print(value);
            if (value != values[values.length - 1]) { System.out.print(" - ");}
        }
    }
}
