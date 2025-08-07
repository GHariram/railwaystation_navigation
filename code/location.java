
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/process")
public class location extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int choice = Integer.parseInt(request.getParameter("location"));
        String distanceMessage = "";
        String timeMessage = "";

        switch (choice) {
            case 1:
                distanceMessage = "The distance is 180 meters.";
                timeMessage = "The time taken to reach your destination is 3 minutes.";
                break;
            case 2:
                distanceMessage = "The distance is 98 meters.";
                timeMessage = "The time taken to reach your destination is 2 minutes.";
                break;
            case 3:
                distanceMessage = "The distance is 93 meters.";
                timeMessage = "The time taken to reach your destination is 2 minutes.";
                break;
            case 4:
                distanceMessage = "The distance is 106 meters.";
                timeMessage = "The time taken to reach your destination is 2 minutes.";
                break;
            case 5:
                distanceMessage = "The distance is 30 meters.";
                timeMessage = "The time taken to reach your destination is 1 minute.";
                break;
            default:
                distanceMessage = "Location not found!";
                timeMessage = "";
                break;
        }

        response.setContentType("text/html");
        response.getWriter().println("<html><body>");
        response.getWriter().println("<h1>" + distanceMessage + "</h1>");
        response.getWriter().println("<p>" + timeMessage + "</p>");
        response.getWriter().println("<a href='index.html'>Go Back</a>");
        response.getWriter().println("</body></html>");
    }
}
