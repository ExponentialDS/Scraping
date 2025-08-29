// javac -cp jsoup-1.17.2.jar Scraper.java && java -cp .;jsoup-1.17.2.jar Scraper
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

public class Scraper {
    public static void main(String[] args) throws Exception {
        String url = "http://quotes.toscrape.com/";
        Document doc = Jsoup.connect(url).timeout(15000).get();
        Elements quotes = doc.select(".quote");
        for (Element q : quotes) {
            String text = q.selectFirst(".text").text();
            String author = q.selectFirst(".author").text();
            System.out.println(text + " — " + author);
        }
    }
}
