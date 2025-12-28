package Tutorial;
public class LearnString {
    public static void main(String[] args) {
        projectA(args);
        projectB(args);
    }
    public static void projectA(String[] args) {
        /*Input a word, Print length, Convert to uppercase */
        String Txt = "Ego kill team success";
        System.out.println(Txt);
        System.out.println(Txt.length());
        System.out.println(Txt.toUpperCase());
    }
    public static void projectB(String[] args) {
        String Username = "kimmich";
        System.out.println(Username.length() > 6 ? "valid" : "invalid"); // the part after 6 is kinda an if stagement but i allow it for now even thought i haven't learn it
    }
}
