    import java.util.ArrayList;
    import java.time.OffsetDateTime;
    public class main {
        public static void main(String[] args) {
            ArrayList<Assignment> assignments = new ArrayList<>();
            String[] information = ReaderWriter.readInfo();
            Edstem edstem = new Edstem(information[0]);
            //put these two in seperate because the other 2 places isn't guaranteed a JSON or put directly into the calendar
            edstem.automate();
            assignments.addAll(edstem.getAssignments());
            MyLab myLab = new MyLab(information[2]);
            myLab.grabAssignments();
            assignments.addAll(myLab.getAssignments());
            Brightspace brightspace = new Brightspace(information[1]);
            brightspace.automate();
            assignments.addAll(brightspace.getAssignments());

            //This line is because assignments that have not been submitted even when done were going through
            //An example would be HW11, where edstem does not show Submitted, just Closed and DueDate
            assignments.removeIf(a -> a.getDueDate().isBefore((OffsetDateTime.now())));
            int input;
            boolean running = true;
            //Allows user to just get one Calendar or Just see it in the Terminal
            while(running) {
                try {
                    input = Integer.parseInt(IO.readln("0 - exit \n1 - Print Assignments\n2 - Print From One Source" +
                            "\n3 - Export Assignments\n4 - Export From One Source\n"));
                    switch(input) {
                        case 0 -> {
                            IO.println("Thank you for using this!");
                            running = false;
                        }
                        case 1 -> {
                            for(Assignment a : assignments) {
                                IO.println(a.toString());
                            }
                        }
                        case 2 -> {
                            int input2;
                            try {
                                input2 = Integer.parseInt(IO.readln("0 - Go Back\n1 - BrightSpace\n" +
                                        "2 - Edstem\n3 - MyLab\n"));
                                switch(input2){
                                    case 0 -> {
                                        continue;
                                    }
                                    case 1 -> {
                                        for(Assignment a : brightspace.getAssignments()) {
                                            IO.println(a.toString());
                                        }
                                    }
                                    case 2 -> {
                                        for(Assignment a : edstem.getAssignments()) {
                                            IO.println(a.toString());
                                        }
                                    }
                                    case 3 -> {
                                        for(Assignment a : myLab.getAssignments()) {
                                            IO.println(a.toString());
                                        }
                                    }
                                }
                            } catch(NumberFormatException n) {
                                IO.println("Not a valid Response, Back to Main Menu");
                            }
                        }
                        case 3 -> {
                            ExportCal.export(assignments);
                        }
                        case 4 -> {
                            int input2;
                            try {
                                input2 = Integer.parseInt(IO.readln("0 - Go Back\n1 - BrightSpace\n" +
                                        "2 - Edstem\n3 - MyLab\n"));
                                switch(input2){
                                    case 0 -> {
                                        continue;
                                    }
                                    case 1 -> {
                                        ExportCal.export(brightspace.getAssignments());
                                    }
                                    case 2 -> {
                                        ExportCal.export(edstem.getAssignments());
                                    }
                                    case 3 -> {
                                        ExportCal.export(myLab.getAssignments());
                                    }
                                }
                            } catch(NumberFormatException n) {
                                IO.println("Not a valid Response, Back to Main Menu");
                            }
                        }
                    }
                } catch (NumberFormatException n){
                    IO.println("Not a Valid Input, Try Again");
                }
            }
        }

    }

