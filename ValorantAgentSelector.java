import java.util.*;


/** This is a small project that is made to randomly help me select a 
    valorant agent to play whenever we have random stacks

    @Author Calvin Phuong
    @Date_Started 9/30/25
*/
public class ValorantAgentSelector {

    public static void main(String[] args) {

        // Current Lineup of Valorant agents as of 9/30/25
    String[] agents = {"Astra", "Breach", "Brimstone", "Chamber",
                                "Clove", "Cypher", "Deadlock", "Fade",
                                "Gekko", "Harbor", "Iso", "Jett",
                                "KAY/O", "Killjoy", "Neon", "Omen",
                                "Phoenix", "Raze", "Reyna", "Sage",
                                "Skye", "Sova", "Tejo", "Viper",
                                "Vyse", "Waylay", "Yoru"};
                                
        String agent = selectValorantAgent(agents);
        System.out.println("\n\nYour Agent for this game is: " + agent + "\n\n");
    }

    public static String selectValorantAgent(String[] agents) {
        
        // Create new Random
        Random random = new Random();

        // Generate a random number up to number of agents, currently 27
        int randomNumber = random.nextInt(27);

        return agents[randomNumber];
    }
}
