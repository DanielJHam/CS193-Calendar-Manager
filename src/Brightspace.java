import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import net.fortuna.ical4j.data.CalendarBuilder;
import net.fortuna.ical4j.data.ParserException;
import net.fortuna.ical4j.model.Calendar;
import net.fortuna.ical4j.model.Component;
import net.fortuna.ical4j.model.component.VEvent;
import net.fortuna.ical4j.model.property.DtStart;
import net.fortuna.ical4j.model.property.Summary;
import java.time.OffsetDateTime;
import java.io.StringReader;
import java.time.Instant;
import java.time.ZoneId;

public class Brightspace {
    private String URL;
    private HttpClient client;
    private ArrayList<Assignment> assignments;
    public Brightspace(String url){
        this.URL = url;
        this.client = HttpClient.newBuilder().followRedirects((HttpClient.Redirect.NORMAL)).build();
        assignments = new ArrayList<>();
    }

    public void grabAssignments() {
        try {
            HttpRequest request = HttpRequest.newBuilder().uri(URI.create(URL)).GET().build();
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() != 200) {
                ReaderWriter.writeError("BrightSpace Error " + response.statusCode());
                return;
            }
            Calendar calendar = makeCal(response.body());
            getEvents(calendar);
        } catch (RuntimeException e) {
            ReaderWriter.writeError("Brightspace: Ran too long");
            return;
        } catch (IOException i){
            ReaderWriter.writeError("Brightspace: Wrong input");
            return;
        } catch (InterruptedException n){
            ReaderWriter.writeError("Brightspace: Interrupted");
            return;
        }
    }

    //converted to Calendar because felt like it was easier than parsing through strings
    public Calendar makeCal(String ical) {
        try {
            CalendarBuilder builder = new CalendarBuilder();
            return builder.build(new StringReader(ical));
        } catch (IOException e){
            ReaderWriter.writeError("Wrong input");
        } catch (ParserException e) {
            ReaderWriter.writeError("Parsing Error");
        }
        return null;
    }


    public void getEvents(Calendar calendar) {
        for (VEvent event : calendar.<VEvent>getComponents(Component.VEVENT)) {
            String name = event.getSummary().map(Summary::getValue).orElse(null);
            //All the ifs because Time didn't have one format and could have multiple.
            OffsetDateTime dueDate = event.getDateTimeStart().map(DtStart::getDate)
                    .map(temporal -> {
                        if (temporal instanceof  Instant i) {
                            return i.atZone(ZoneId.systemDefault()).toOffsetDateTime();
                        } else if (temporal instanceof java.time.LocalDateTime ldt) {
                            return ldt.atZone(ZoneId.systemDefault()).toOffsetDateTime();
                        } else if(temporal instanceof java.time.LocalDate d) {
                            return d.atTime(23, 59).atZone(ZoneId.systemDefault()).toOffsetDateTime();
                        } else if(temporal instanceof java.time.ZonedDateTime zd) {
                            return zd.withZoneSameInstant(ZoneId.systemDefault()).toOffsetDateTime();
                        } else if(temporal instanceof java.time.OffsetDateTime ot) {
                            return ot;
                        }
                            return null;
                    }).orElse(null);
            //Filter for here
            if(dueDate != null &&dueDate.isAfter(OffsetDateTime.now())) {
                assignments.add(new Assignment(name, dueDate));
            }
        }
    }

    public void automate() {
        grabAssignments();
    }

    public ArrayList<Assignment> getAssignments() {
        return assignments;
    }
}