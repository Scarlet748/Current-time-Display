 public class Workspace1 {
 
     public static void main(String[] args) {
         
             // get the totalMilliseconds
          long totalMilliseconds = System.currentTimeMillis();
          System.out.println("totalMilliseconds = "+totalMilliseconds);
         
         // Convert to total seconds
         long totalSeconds= totalMilliseconds / 1000;
         System.out.println("totalSeconds = "+totalSeconds);

          // Step 3 - Get the current second
         long currentSeconds = totalSeconds % 60;
         System.out.println(currentSeconds );
         
         // Step 4: Total minutes and current minutes
         long totalMinutes = totalMilliseconds / 60 ;
         long currentMinutes = totalMinutes % 60; 

         // step 5: total hours and current hours
         long totalHours = totalMinutes / 60 ;
          long currentHours = totalHours % 24;


        // System.out.println("Current time is " + currentHours + ":" + currentMinutes + ":" + currentSeconds + " GMT ");  
         
    }
 }
 