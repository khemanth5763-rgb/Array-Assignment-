public class CommonElements {
    public static void main(String[] args) {
        String[] arr1 = {"Java", "Python", "C++", "JS"};
        String[] arr2 = {"C#", "JS", "Java", "Go"};

        System.out.print("Common elements: ");
        for (String s1 : arr1) {
            for (String s2 : arr2) {
                if (s1.equals(s2)) {
                    System.out.print(s1 + " ");
                }
            }
        }
    }
}