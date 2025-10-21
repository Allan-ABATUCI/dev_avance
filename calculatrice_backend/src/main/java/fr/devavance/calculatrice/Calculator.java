package fr.devavance.calculatrice;

import fr.devavance.calculatrice.exceptions.OperatorException;

/**
 *
 * @author blemaire
 */
public class Calculator {
    private String operator;
    private int operande1;
    private int operande2;

    

    public double Calculate()
    {
    Double result;
    
    if (operator.equals("add"))
            result = addition(operande1, operande2);
        else if (operator.equals("sub"))
            result = soustraction(operande1, operande2);
        else if (operator.equals("div"))
            result = division(operande1, operande2);
        else if (operator.equals("mul"))
            result = multiplication(operande1, operande2);
        else throw new OperatorException();
        return result;
    }
    
    /**
     * Addition
     * @param operande_1 : première opérande
     * @param operande_2 : seconde opérande
     * @return somme des deux opérances
     */
    public static Double addition(Integer operande_1, Integer operande_2)  {
        
        return Double.valueOf(operande_1 + operande_2);
       
    }
	
    /**
     * Soustraction
     * @param operande_1 : première opérande
     * @param operande_2 : seconde opérande
     * @return somme des deux opérances
     */
    public static Double soustraction(Integer operande_1, Integer operande_2) {
            
        return Double.valueOf(operande_1 - operande_2);
       
    }
    
     /**
     * Division
     * @param operande_1 : première opérande
     * @param operande_2 : seconde opérande
     * @return somme des deux opérances
     * @throws ArithmeticException 
     */
    public static Double division(Integer operande_1, 
                                  Integer operande_2) {
        
        if (operande_2.intValue()==0) throw new ArithmeticException();
        
        return Double.valueOf(operande_1 / (float) operande_2);
       
    }
    
     /**
     * Multiplication
     * @param operande_1 : première opérande
     * @param operande_2 : seconde opérande
     * @return somme des deux opérances
     * @throws NumberFormatException 
     */
    public static Double multiplication(Integer operande_1, 
                                        Integer operande_2)  {
        return Double.valueOf(operande_1 * operande_2);
       
    }
        
    
}
