
package ygolifepointscalculator;

/**
 *
 * @author Ateeb
 */
public class Duel {
    //initializing both players life points
    int player1LP;
    int player2LP;
    
    public Duel() {
        player1LP = 8000;
        player2LP = 8000;
    }
    
    public int getLP(int player) {
        return player;
    }
    
    /**
     * 
     * @param lostLP
     * @return 
     */
    public int takeDamage(int player, int lostLP) {
        return player - lostLP;
    }
}
