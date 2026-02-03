
package com.example;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;


public class HelloServlet extends HttpServlet {

        @Override
        protected void doGet(HttpServletRequest req, HttpServletResponse resp)
                throws ServletException, IOException {

            // Set content type
            resp.setContentType("text/plain");

            // Write response
            resp.getWriter().write("Hello from Step 1 servlet!");
        }
    }


