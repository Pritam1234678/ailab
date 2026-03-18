public class reverse {
    public static void main(String[] args) {
        String str = "Hello";
        char[] ch = str.toCharArray();
        int i = 0;
        int j = str.length() - 1;
        while (i < j) {
            char a = ch[i];
            ch[i] = ch[j];
            ch[j] = a;
            i++;
            j--;
        }
        for (int k = 0; k < 5; k++) {
            System.out.print(ch[k]);
        }
    }
}
