
package com.servelet;
import jakarta.ejb.EJB;
import com.example.singleton.AppCache;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.*;


@WebServlet("/cache")

 public class CacheServlet extends HttpServlet {
    @EJB
    
     private AppCache cache;
    
  // @Override  
    
    protected void doGet(HttpServlet req, HttpServletResponse resp) throws  IOException {
        cache.log("Servlet accessed");
        
           String appName = cache.getSetting("appName");
           
           resp.setContentType("text/plain");
           resp.getWriter().println("App Name from Cache: " + appName);
           resp.getWriter().println("----LOGS -S---");
           resp.getWriter().println(cache.getLogs());
    }
}