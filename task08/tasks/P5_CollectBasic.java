package task08.tasks;

import task08.data.TestData;
import task08.model.Post;

import java.util.List;
import java.util.Map;
import java.util.Set;
// import java.util.stream.Collector;
import java.util.stream.Collectors;

public class P5_CollectBasic {

    public static void go() {

        printHeader("Problem P5 – collect() podstawowe");

        List<Post> posts = TestData.getPosts();

        // TODO 23
        List<Post> techPosts = posts.stream()
                .filter(p -> p.getCategory().equals("TECH"))
                .collect(Collectors.toList());

        System.out.println("Liczba postów TECH: " + techPosts.size());
        // TODO 24
        techPosts.forEach(p -> IO.println(p.toString()));

        System.out.println("\n--- [2] toSet() – unikalne kategorie ---");
        // TODO 25
        Set<String> categories = posts.stream()
                .map(Post::getCategory)
                .collect(Collectors.toSet());

        System.out.println("Unikalne kategorie: " + categories);

        System.out.println("\n--- [2b] Porównanie List vs Set z duplikatami ---");
        // TODO 26
        List<String> authorsList = posts.stream()
                .map(p -> p.getAuthor().getUsername())
                .collect(Collectors.toList());

        Set<String> authorsSet = posts.stream()
                .map(p -> p.getAuthor().getUsername())
                .collect(Collectors.toSet());

        System.out.println("List (z duplikatami): " + authorsList.size() + " elementów -> " + authorsList);
        System.out.println("Set (bez duplikatów): " + authorsSet.size() + " elementów -> " + authorsSet);

        System.out.println("\n--- [3] toMap() – id posta -> liczba lajków ---");
        // TODO 27
        Map<String, Integer> likesById = posts.stream()
                .collect(Collectors.toMap(Post::getId, Post::getLikes));

        likesById.forEach((id, likes) -> System.out.println(String.format(" %-5s -> %d %n", id, likes)));

        System.out.println("\n--- [4] Lista autorów (z duplikatami) ---");
        // TODO 28
        List<String> authorsWithDuplicates = posts.stream()
                .map(p -> p.getAuthor().getUsername())
                .collect(Collectors.toList());

        IO.println("Rozmiar listy autorów (z duplikatami): " + authorsWithDuplicates.size());
        IO.println("Lista: " + authorsWithDuplicates.toString());

        System.out.println("\n--- [BONUS] toUnmodifiableList() ---");
        // TODO 29
        List<String> immutable = posts.stream()
                .map(Post::getCategory)
                .distinct()
                .collect(Collectors.toUnmodifiableList());

        IO.println("Niemodyfikowalna lista kategorii: " + immutable.toString());

        try {
            immutable.add("SPORT");
        } catch (UnsupportedOperationException e) {
            IO.println("Próba modyfikacji niemodyfikowalnej listy: " + e.getClass().getSimpleName());
        }
    }

    private static void printHeader(String title) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println(" " + title);
        System.out.println("=".repeat(60));
    }
}