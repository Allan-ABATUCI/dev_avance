package fr.devavance.calculatrice.controller;


import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import fr.devavance.calculatrice.Calculator;
import fr.devavance.calculatrice.exceptions.OperandeException;


import fr.devavance.calculatrice.exceptions.OperatorException;

import java.util.ArrayList;


/**
 *
 * @author B. LEMAIRE
 * Controller pour la calculatrice
 * <p>
 * Ce code utilise volontairement des anti-patterns, il n'a pas un
 * bon "good smell"
 * Ce code doit être refactorisé  pour respecter les
 * principes du "good smell code"
 */


@WebServlet(urlPatterns = {"/calculate/*"})
public class CalculatorController extends HttpServlet {

    private String urloperatorparam="operation";
    private String urloperande1param="operande1";
    private String urloperande2param="operande2";
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request  servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException      if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {
        

        String operator = request.getParameter(urloperatorparam);
        String string_operande1 = request.getParameter(urloperande1param);
        String string_operande2 = request.getParameter(urloperande2param);
        
        this.checkParameters(operator, string_operande1, string_operande2);
        
        int operande1 = Integer.parseInt(string_operande1);
        int operande2 = Integer.parseInt(string_operande2);
        
        String result= 
        response.setContentType("text/html;charset=UTF-8");
        
        PrintWriter out = response.getWriter();
        try {


            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Calculator</title>");
            out.println("</head>");
            out.println("<body>");

            out.println("<div>");
            out.println("<p class=\"operande\">Operande 1 : " + string_operande1 + "</p>");
            out.println("<p class=\"operande\">Operande 2 : " + string_operande2 + "</p>");
            out.println("<p class=\"operation\">Operateur : " + operator + "</p>");
            out.println("<p class=\"resultat\">resultat : " + r + "</p>");
            out.println("</div>");

            out.println("</body>");
            out.println("</html>");
        } finally {
            out.close();
        }
         
    }
    private getPrameters
    private void checkParameters(String operator,String string_operande1,String string_operande2){
            if (operator == null
                    || operator.isEmpty())
                throw new OperatorException();
            else if (string_operande1==null || string_operande1.isEmpty()|| string_operande2==null || string_operande2.isEmpty()){
                throw new NumberFormatException();
            }

        }
    
    
}
     