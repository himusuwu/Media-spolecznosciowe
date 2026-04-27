package task08.tasks;

import task08.data.TestData;
import task08.model.Post;
import task08.model.User;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class P4_TerminalOperations {

    public static void go() {

        printHeader("Problem P4 – Operacje Terminalne");

        List<Post> posts = TestData.getPosts();
        List<User> users = TestData.getUsers();

        System.out.println("--- [1] count() – liczba postów NEWS ---");
        // TODO 16
        long newsCount = posts.stream()
                .filter(p -> p.getCategory().equals("NEWS"))
                .count();

        System.out.println("Liczba postów NEWS: " + newsCount);

        System.out.println("\n--- [2] anyMatch() – czy jest post z tagiem 'docker'? ---");
        // TODO 17
        boolean hasDocker = posts.stream()
                .anyMatch(p -> p.getTags().contains("docker"));

        System.out.println("Czy jest post z 'docker': " + hasDocker);

        System.out.println("\n--- [3] allMatch() – czy wszystkie mają przynajmniej 1 komentarz? ---");
        // TODO 18
        boolean allHaveComments = posts.stream()
                .allMatch(p -> p.getComments() > 0);

        System.out.println("Czy wszystkie mają komentarze: " + allHaveComments);

        System.out.println("\n--- [4] noneMatch() – czy żaden post nie ma ujemnych lajków? ---");
        // TODO 19
        boolean noNegativeLikes = posts.stream()
                .noneMatch(p -> p.getLikes() < 0);

        System.out.println("Czy żaden nie ma ujemnych lajków: " + noNegativeLikes);

        System.out.println("\n--- [5] findFirst() – pierwszy post LIFESTYLE ---");
        // TODO 20
        Optional<Post> firstLifestyle = posts.stream()
                .filter(p -> p.getCategory().equals("LIFESTYLE"))
                .findFirst();

        firstLifestyle.ifPresentOrElse(
                p -> System.out.println("Znaleziono: " + p.getContent()),
                () -> System.out.println("Brak wpisów kategorii LIFESTYLE"));

        String content = firstLifestyle.map(Post::getContent)
                .orElse("Brak tresci");

        System.out.println("Treść (orElse): " + content);

        System.out.println("\n--- [6] findFirst() – niezweryfikowany użytkownik z Krakowa ---");
        // TODO 21
        Optional<User> unverifiedKrakow = users.stream()
                .filter(u -> !u.isVerified() && u.getCity().equals("Kraków"))
                .findFirst();

        unverifiedKrakow.ifPresentOrElse(
                u -> System.out.println("Znaleziono: " + u.getUsername()),
                () -> System.out.println("Brak wpisów kategorii LIFESTYLE"));

        System.out.println("\n--- [7] Optional – demonstracja metod ---");
        // TODO 22
        Optional<Post> maybePost = posts.stream()
                .filter(p -> p.getLikes() > 1000)
                .findFirst();

        IO.println("isPresent(): " + maybePost.isPresent());

        IO.println("orElse(): " + maybePost.orElse(null));

        IO.println("orElseGet(): " +
                maybePost.orElseGet(() -> new Post(
                        "Brak",
                        new User("Brak", "", 0, false),
                        "Brak",
                        List.of(),
                        0,
                        0,
                        LocalDate.now(),
                        "Brak")).getContent());
        try {
            IO.println("orElseThrow(): " +
                    maybePost.orElseThrow(() -> new RuntimeException("Post nie istnieje!")));
        } catch (RuntimeException e) {
            IO.println("orElseThrow() złapano: " + e.getMessage());
        }

    }

    private static void printHeader(String title) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println(" " + title);
        System.out.println("=".repeat(60));
    }
}