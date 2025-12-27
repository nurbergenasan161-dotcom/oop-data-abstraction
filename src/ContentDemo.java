import java.util.ArrayList;

public class ContentDemo {

    public static void main(String[] args) {

        ArrayList<ContentItem> items = new ArrayList<>();

        items.add(new VideoLecture("Java Basics", 2023, 60, "HD"));
        items.add(new VideoLecture("OOP Concepts", 2022, 45, "4K"));

        items.add(new PodcastEpisode("Tech Talk", 2024, 30, "John Smith"));
        items.add(new PodcastEpisode("Coding Life", 2021, 50, "Anna Brown"));

        int currentYear = java.time.Year.now().getValue();

        for (ContentItem item : items) {
            System.out.println(item +
                    " | licenseCost=" + item.getLicenseCost(currentYear));

            if (item instanceof Downloadable) {
                Downloadable d = (Downloadable) item;
                d.download();
                System.out.println("Max downloads per day: " +
                        d.getMaxDownloadsPerDay());
            }

            System.out.println();
        }
    }
}
