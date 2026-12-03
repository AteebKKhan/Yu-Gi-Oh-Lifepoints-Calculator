
package ygolifepointscalculator;

/**
 *
 * @author Ateeb
 */
public class YGOLifePointsCalculator {
    public static void main(String[] args) {
        Duel duel = new Duel();
        
        System.out.println(duel.getLP(1));
        System.out.println(duel.getLP(2));
        
        duel.takeDamage(1, 2000);
        duel.takeDamage(2, 1500);
        
        System.out.println(duel.getLP(1));
        System.out.println(duel.getLP(2));
        
        duel.takeDamage(1, 7500);
        duel.takeDamage(2, 2300);
        
        System.out.println(duel.getLP(1));
        System.out.println(duel.getLP(2));
    }
    
}
