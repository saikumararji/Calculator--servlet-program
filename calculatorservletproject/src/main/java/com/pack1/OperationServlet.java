package com.pack1;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/op")
public class OperationServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {

        int firstNumber = Integer.parseInt(req.getParameter("first"));
        int secondNumber = Integer.parseInt(req.getParameter("second"));

        String op = req.getParameter("operation");  

        int result = 0;

        switch (op) {
            case "+":
                result = firstNumber + secondNumber;
                break;
            case "-":
                result = firstNumber - secondNumber;
                break;
            case "*":
                result = firstNumber * secondNumber;
                break;
            case "/":
                result = firstNumber / secondNumber;
                break;
            case "%":
                result = firstNumber % secondNumber;
                break;
        }

        req.setAttribute("op", result);
        req.getRequestDispatcher("result.jsp").forward(req, res);
    }
}