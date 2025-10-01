package yenipabka;

public class NullXetasi {

    public static void main(String[] args) {

        try {


            String a = null;
            a.length();
        } catch (NullPointerException e) {
            System.out.println("Obyekt 'null' olduğu üçün əməliyyat aparmaq olmaz.");
        }
    }

}
