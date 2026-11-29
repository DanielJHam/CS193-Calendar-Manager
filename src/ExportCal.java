import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class ExportCal {
    private static final DateTimeFormatter ICS_FORMAT = DateTimeFormatter.ofPattern("yyyyMMdd'T'HHmmss'Z'");

    public static void export(ArrayList<Assignment> assignments) {
        StringBuilder icsString = new StringBuilder();
        icsString.append("""
                BEGIN:VCALENDAR
                VERSION:2.0
                PRODID:-//MyJavaApp//CalendarExporter//EN
                """);
        String dtStamp = OffsetDateTime.now(ZoneOffset.UTC).format(ICS_FORMAT);

        for (Assignment assignment : assignments) {
            icsString.append("""
                    BEGIN:VEVENT
                    UID:%s
                    DTSTAMP:%s
                    DTSTART;VALUE=DATE:%s
                    DTEND;VALUE=DATE:%s
                    SUMMARY:%s
                    BEGIN:VALARM
                    ACTION:DISPLAY
                    DESCRIPTION:%s
                    TRIGGER:-PT15H
                    END:VALARM
                    END:VEVENT
                    """.formatted(assignment.getID(), dtStamp,
                    assignment.getDueDate().withOffsetSameInstant(ZoneOffset.UTC).format(ICS_FORMAT),
                    assignment.getDueDate().withOffsetSameInstant(ZoneOffset.UTC).format(ICS_FORMAT),
                    adjustText(assignment.getName()), "Assignment"));

        }
        icsString.append("END:VCALENDAR\n");
        try {
            Files.writeString(Path.of("assignments.ics"), icsString.toString());
        } catch (IOException i) {
            ReaderWriter.writeError("Problem with Exporting");
            return;
        }
    }

    public static String adjustText(String s){
        if(s == null) {
            return null;
        }
        return s.replace("\\", "\\\\")
                .replace(";","\\;")
                .replace(",", "\\,")
                .replace("\n", "\\n");
    }
}