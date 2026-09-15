public class Magpie
{
    /**
     * Pick a default response to use if nothing else fits.
     * @return a non-committal string
     */
    private String getRandomResponse()
    {
        final int NUMBER_OF_RESPONSES = 6;
        int whichResponse = 0;
        whichResponse = ((int)(Math.random()*6));     
        String response = "";

        if (whichResponse == 0)
        {
            response = "Interesting.";
        }
        else if (whichResponse == 1)
        {
            response = "Okay.";
        }
        else if (whichResponse == 2)
        {
            response = "I haven't heard that before.";
        }
        else if (whichResponse == 3)
        {
            response = "What else could you tell me about that?";
        }
        else if (whichResponse == 4){
            response = "cool";
        }
        else if (whichResponse == 5){
            response = "not funny, didnt laugh";
        }
        return response;
    }

     /**
     * Get a default greeting 	
     * @return a greeting
     */
    public String getGreeting()
    {
        return "Hello, let's talk. Type in \"Bye\" to end our chat.";
    }

    /**
     * Gives a response to a user statement
     * 
     * @param statement the user statement
     * @return a response based on the rules given
     */
    public String getResponse(String statement)
    {
        String response = "";        
         
        if ((statement.indexOf("math")) != -1 || (statement.indexOf("science")) != -1){
            response = "is that your favorite class?";
        }
        else if ((statement.indexOf("independent Bellevue")) != -1 || statement.indexOf("Independent Bellevue") != -1 || statement.indexOf("independent bellevue") != -1 || statement.indexOf("Independent bellevue") != -1){
            response = "basis independnet bellevue is the best school";
        }
        else if ((statement.indexOf("day") != -1)){
            response = "how was it?";
        }
        else {
            response = getRandomResponse();
        }
        return response;
    }
}

