public class App {
    public static void main(String[] args) throws Exception {

        // Un-comment these lines once the classes are completed
        status s = new status();
        int i = s.getStatus();

        while (i == 0) {
            for (int j = 0; j < 20; j++) {
                System.out.println("");
            }

            // When game class ready uncomment
            // game g = new game();
            // g.start();


            i = s.getStatus();
        }
    }

    public static class game{
        
    }

    public static class status {
        public int getStatus() {
            // temporary value
            return -1;
            /*
            if (game.stage == -1) {
                return 0;
            } else {
                return 1;
            }
            */
        }
    }

    public static class player {
        
    }

}