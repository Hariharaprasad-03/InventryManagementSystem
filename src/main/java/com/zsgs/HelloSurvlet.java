package com.zsgs;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/Add")
public class HelloSurvlet extends HttpServlet {


    public HelloSurvlet(){

    }
    protected void service(HttpServletRequest req , HttpServletResponse response)
    throws IOException {

        response.setContentType("text/html");

        int a = Integer.parseInt(req.getParameter("number1"));
        int b = Integer.parseInt(req.getParameter("number2"));

        int k = a+b;

        PrintWriter out = response.getWriter();
        out.println("Answer of Additoin is " + k);

    }
}
