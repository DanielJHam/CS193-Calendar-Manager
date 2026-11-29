import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Locale;
//using HTML files because scraping the MyLab page is against Pearson Policy, and Pearson does not have API or iCal
public class MyLab {
    private ArrayList<Assignment> assignments;
    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("MM/dd/yy h:mma", Locale.US);
    private String HTMLPath;

    public MyLab(String HTMLPath) {
        this.HTMLPath = HTMLPath;
        assignments = new ArrayList<>();
    }

    //Using HTML related objects, because it was more appealing than going through a String
    public void grabAssignments() {
        try {
            Document doc = Jsoup.parse(new File(HTMLPath), "UTF-8");
            Elements rows = doc.select("table.assignement-list-table tbody tr");
            for(Element row : rows) {
                Element datePart = row.selectFirst("td div");
                Element titlePart = row.selectFirst("th.assignmentNameColumn a");

                if (datePart == null || titlePart == null) {
                    continue;
                }

                String rawDate = datePart.text().trim().toUpperCase(Locale.US).replaceAll("\\s+", " ");
                String title = titlePart.text().trim();

                if(rawDate.isEmpty() || title.isEmpty()) {
                    continue;
                }

                try {
                    LocalDateTime ldt = LocalDateTime.parse(rawDate, FORMATTER);
                    OffsetDateTime dueDate = ldt.atZone(ZoneId.systemDefault()).toOffsetDateTime();

                    if (dueDate.isAfter(OffsetDateTime.now())) {
                       this.assignments.add(new Assignment(title, dueDate));
                    }
                } catch (RuntimeException e) {
                    ReaderWriter.writeError("MyLab Ran too Long");
                }
            }
        } catch (IOException i) {
            ReaderWriter.writeError("Input is Wrong");
            return;
        }
    }

    public ArrayList<Assignment> getAssignments() {
        return this.assignments;
    }
}