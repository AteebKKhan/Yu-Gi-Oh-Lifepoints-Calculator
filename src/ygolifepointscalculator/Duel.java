
package ygolifepointscalculator;

/**
 *
 * @author Ateeb
 */
public class Duel {
    //initializing both players life points
    private int player1LP;
    private int player2LP;
    
    public Duel() {
        player1LP = 8000;
        player2LP = 8000;
    }
    
    /**
     * getLP method - returns life point amount of a player
     * @param player - player to obtain amount of LP for
     * @return player LP amount
     */
    public int getLP(int player) {
        if (player == 1) {
            return player1LP;
        } else if (player == 2) {
            return player2LP;
        }
        throw new IllegalArgumentException("Player must be 1 or 2");
    }
    
    /**
     * takeDamage - method to take damage from 
     * @param lostLP - hp to be lost
     */
    public void takeDamage(int player, int lostLP) {
        int remainingLP = Math.max(0, getLP(player) - lostLP);
        if (player == 1) {
            player1LP = remainingLP;
        } else if (player == 2) {
            player2LP = remainingLP;
        }
    }
}
