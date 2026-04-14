public class Main {
    public static void main(String[] args) {
        Post post = new Post();
        post.name = "Иван";
        post.passport = "4444 № 44444444";
        post.patronymic = "Иванович";
        post.phone = "89998887766";
        post.surname = "Иванов";
        post.subscription = true;

        post.birthdate = new FormDate();
        post.birthdate.day = 13;
        post.birthdate.year = 6;
        post.birthdate.month = 1999;

    }
}
