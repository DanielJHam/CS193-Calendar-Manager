# CS193-Calendar-Manager

The Problem:
  I got tired of having to go to 3 different websites, just to find the assignments and keep track of the due dates that I needed to worry about.

How it works:
  It uses Http package to create a request and send the request in order to take data from Brightspace and Edstem.

<img width="928" height="343" alt="image" src="https://github.com/user-attachments/assets/6f4c41c1-0cb5-46e3-8561-38660792fa0b" />

  ^Example from the Edstem Code
  In the case of Edstem, the data was formatted as a JSON, so I used JSON packages in order to turn the String to a JSON to grab the name and Due Date(which were given in JSON)
  Then I filtered out the ones that were done by checking if there was a submission on the actual assignment and or the assignment was closed

<img width="540" height="192" alt="image" src="https://github.com/user-attachments/assets/f2662a3c-8b31-4813-a753-95fcf1392d79" />

  I used the Name and time to turn it into a Assignment object, which is the class all the assignments will be turned into. 
  I have a 3rd filter in case the previous 2 don't catch it by checking if the due date had passed (This was not my first thought of filtering, but probably would have been easier)
  
  <img width="936" height="161" alt="image" src="https://github.com/user-attachments/assets/66c383a2-2a67-4b06-95c2-eab530189325" />
  
  This filter is run when returning the assignment

  For Brightspace a similar Http approach is used, but using a link that gives a ical(Calendar)
  
  <img width="923" height="247" alt="image" src="https://github.com/user-attachments/assets/76757116-a2fd-44c9-9d44-4d0a8f6bf387" />
  
  In this case, I turned the String response into a Calendar, so I can look at each individual event in a easier fashion
  Then I grabbed the data by grabbing the Summary(which were the names for all of my assignments) and the Start Time(which was due date in all of mine)
  I also set them null in case they were empty. I then compared the Due Date, to make sure they were after now, and only added the assignments that were after

<img width="957" height="378" alt="image" src="https://github.com/user-attachments/assets/7a6515c9-cec5-4ef8-ba8c-1f34fde5e323" />

Brightspace has this giant if block, as the way time was Stored was not uniform(which was cauing issue when the brightspace class was first uploaded)

  MyLab was the trickiest. I had originally looked at using playwright in order to automatically grab the data from myLab, as Pearson does not offer API keys to students
  However, I found that it was against the policy, and there was risk of account getting suspended if it happened too often(which was probably goona happen as it would do it every time I   tested). Because of this, I decided that just copying over the html of the table in the Assignments tab would be the best option, as myLab, does not really change assignments as All of them are posted at the beginning of the year.

  <img width="1607" height="687" alt="image" src="https://github.com/user-attachments/assets/1ce4929a-8518-487b-a3a4-dcb3854ea9b1" />
  *My MyLab HTML file

  I would then ask of the file path to the html file.
  I used jsoup in order to take data, looking at each row as its own thing and grabbing the Name and Due date Time before turning it into Assignment 

  <img width="836" height="165" alt="image" src="https://github.com/user-attachments/assets/c0c40e55-bb35-42a2-a7bf-d32621cac4e2" />

  Again, the due date was compared to now, to decide wether or not to add the Assignment. 

  For all 3, Assignments were stored as ArrayLists.

  For the actual Assignment class, it had two constructors: 

  <img width="750" height="420" alt="image" src="https://github.com/user-attachments/assets/c66d90c0-c4bd-41cd-8d74-83acf1c00726" />

  One was used for Edstem, and the other 2 was used for the other 2 classes. This was done as Edstem saved Time as an OffsetDateTime, but the other two did not,
  and I thought it would be easier to convert ZoneDate Time then parsing Strings to reattach them to one another. 

  Another important method in this class was creating the ID used in ical.

  <img width="945" height="106" alt="image" src="https://github.com/user-attachments/assets/fb112239-ae1c-4be7-8bb9-3e4984e9a617" />

  This was done by combining the name and dueDate and then making all the characters ical friendly.

  In main I had two parts.

  Part 1:

  <img width="1105" height="315" alt="image" src="https://github.com/user-attachments/assets/bba51627-78a4-49e3-bdc6-25d3d2716bf4" />

  This was the setup for Part 2. 
  It actually uses the methods built meaning this is where the assignemnts are grabbed and made. For all 3 classes, I added a method called Automate, which just run the methods needed to grab the Assignments. Then the assignments are placed into the arraylist.

  I used a class called ReaderWriter to handle non Special File Inputs, such as logging errors, or reading the info file. 

  Part 2 of the Main file is a while loop with switch statements.

  <img width="985" height="303" alt="image" src="https://github.com/user-attachments/assets/584341ce-47c3-404a-b973-9c3578279ac8" />

  This was not in the MVP, but near the end of the project, I thought it would be nice to be able to have a bit more control on what the actual program does.
  It allows the User to see the Assignments on the Terminal or Export them, and even see or export just one of the assignments. If it isn't a valid number, or not a number, I just sent the user back to the Main choice. When Exporting, the program ends as the export file only shows up, when the program actually ends.

  ExportCal was the class that was used to actually create the ical file.

  <img width="459" height="150" alt="image" src="https://github.com/user-attachments/assets/c551dc3f-b435-47e8-adfe-c235cb81e5ac" />

  It uses a String builder to build a giant VCALENDER, which is how ical stores its data.

  For Each Assignment I took the data that was necessary to actually build the VEvent that goes inside the VCalender

  <img width="862" height="459" alt="image" src="https://github.com/user-attachments/assets/fdb66b0d-58a8-4ba8-992a-95d1fd43bf9c" />

  I changed the OffsetDateTime to the Format needed for ical: yyyyMMddTHHmmssZ, as well as changing some String to be friendly for being put into ical(adding \)

  This was not supposed to be an MVP, but I decided to move it up to one, as having the program just connect, grab and read, didn't feel that useful.(Also, I forgot to make it into a branch before committing). This now allowed users to import it to a calendar app. 

For Libraries, I used:
  net.fortuna.ical4j
  java.net.http
  java.net.URIY
  org.json.simple
  org.jsoup
  java.io
  java.time

  DataStorage is with txt files 
  Java was the only language I used
  

How To:
  After pulling the github repo, you will need to go into info.txt.
  Then you want to head to https://edstem.org/us/settings/api-tokens
  and create an API token, and paste it to at the end of line 1 of info.txt
  Then go to Brightspace click on Calendar and click the Subscribe
    If Subscribe isn't there, hit Settings and Enable Calendar Feeds.
  Paste the link into Line 2.
  Then you want to exit out and create a html file.
  In MyLab you want to Inspect on the Assignments page, then find the line that highlights over the table. 
  You want to RightClick and copy as outerHTML. Then paste all of it to the html file. You want to then put the file path in line 3 of info .txt

  You then want to run main, using lib as the library.
  
  <img width="1299" height="629" alt="image" src="https://github.com/user-attachments/assets/b4df4f93-bfcf-4221-ab12-420200a77d31" />
  
  Then use the Interface to print and or Export. 
  Then after if you exported something, you can take that ics file and export it to a calender if it supports it.

ROADMAP:

  [X] Take data from Edstem 
  
  [X] Take data from Brightspace
  
  [X] Take data from MyLab
  
  [ ] Import it to Calendar
  
  [X] Export as importable File
  
  [ ] Finished Percentages
  
  [X] Filtered out assignments

  Video:

  https://youtu.be/ecUJNYCQ6lU



  
