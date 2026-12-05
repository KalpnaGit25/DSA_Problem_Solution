
public class Strings {

    public static float getShortestPath(String path) {

        int x = 0;
        int y = 0;

        // Calculate final position
        for (int i = 0; i < path.length(); i++) {

            char dir = path.charAt(i);

            if (dir == 'S') {
                y--;
            }

            else if (dir == 'N') {
                y++;
            }
            else if (dir == 'W') {
                x--;
            }

            else if (dir == 'E') {
                x++;
            }
        }

        // Calculate shortest distance
        int x2 = x * x;
        int y2 = y * y;

        return (float) Math.sqrt(x2 + y2);
    }

    public static void main(String args[]) {

        String path = "WNEENESENNN";

        System.out.println("Shortest Path: " + getShortestPath(path));
    }
}

           


    //Time Complexity is linear  i.e. O(n)....because we run only loop....
