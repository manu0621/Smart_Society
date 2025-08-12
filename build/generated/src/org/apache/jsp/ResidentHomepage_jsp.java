package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import java.sql.*;

public final class ResidentHomepage_jsp extends org.apache.jasper.runtime.HttpJspBase
    implements org.apache.jasper.runtime.JspSourceDependent {

  private static final JspFactory _jspxFactory = JspFactory.getDefaultFactory();

  private static java.util.List<String> _jspx_dependants;

  static {
    _jspx_dependants = new java.util.ArrayList<String>(1);
    _jspx_dependants.add("/dbconnection.jsp");
  }

  private org.glassfish.jsp.api.ResourceInjector _jspx_resourceInjector;

  public java.util.List<String> getDependants() {
    return _jspx_dependants;
  }

  public void _jspService(HttpServletRequest request, HttpServletResponse response)
        throws java.io.IOException, ServletException {

    PageContext pageContext = null;
    HttpSession session = null;
    ServletContext application = null;
    ServletConfig config = null;
    JspWriter out = null;
    Object page = this;
    JspWriter _jspx_out = null;
    PageContext _jspx_page_context = null;

    try {
      response.setContentType("text/html;charset=UTF-8");
      pageContext = _jspxFactory.getPageContext(this, request, response,
      			null, true, 8192, true);
      _jspx_page_context = pageContext;
      application = pageContext.getServletContext();
      config = pageContext.getServletConfig();
      session = pageContext.getSession();
      out = pageContext.getOut();
      _jspx_out = out;
      _jspx_resourceInjector = (org.glassfish.jsp.api.ResourceInjector) application.getAttribute("com.sun.appserv.jsp.resource.injector");

      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("<!DOCTYPE html>\n");
      out.write("<html>\n");
      out.write("    <head>\n");
      out.write("        <meta http-equiv=\"Content-Type\" content=\"text/html; charset=UTF-8\">\n");
      out.write("        <title>JSP Page</title>\n");
      out.write("    </head>\n");
      out.write("    <body>\n");
      out.write("      \n");
      out.write("        ");

            Class.forName("com.mysql.jdbc.Driver");
            java.sql.Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/login","root","root");
           
        
      out.write("\n");
      out.write("    </body>\n");
      out.write("</html>\n");
      out.write("\n");
      out.write("\n");
      out.write("<!DOCTYPE html>\n");
      out.write("<html lang=\"en\">\n");
      out.write("<head>\n");
      out.write("    <link rel=\"stylesheet\" type=\"text/css\" href=\"css/demo.css\">\n");
      out.write("    <link rel=\"stylesheet\" type=\"text/css\" href=\"css/new3.css\">\n");
      out.write("</head>\n");
      out.write("<body>\n");
      out.write("    ");

         String unm=(String)session.getAttribute("unm1");
        
    
      out.write("\n");
      out.write("<header>\n");
      out.write("        <div class=\"main\">\n");
      out.write("        <div class=\"container\">\n");
      out.write("        <nav>\n");
      out.write("            <ul>\n");
      out.write("                <h1>Smart Society</h1>\n");
      out.write("                <li ><a href=\"MainHomepage.jsp\">Home<br></a></li>\n");
      out.write("                <li><a href=\"SearchTotalCharges.jsp\">Search Charges</a></li>\n");
      out.write("                <li><a href=\"SearchService.jsp\">Services</a></li>                \n");
      out.write("                <li><a href=\"SearchEvent.jsp\">Event</a></li>\n");
      out.write("                <li><a href=\"Suggestion.jsp\">Feedback</a></li>\n");
      out.write("          \n");
      out.write("  <div class=\"dropdown\">\n");
      out.write("    <button class=\"dropbtn\">Account\n");
      out.write("      <i class=\"fa fa-caret-down\"></i>\n");
      out.write("    </button>\n");
      out.write("    <div class=\"dropdown-content\">\n");
      out.write("      <a href=\"#\">");
      out.print(unm);
      out.write("</a>\n");
      out.write("      <a href=\"#\">Logout</a>\n");
      out.write("    \n");
      out.write("    </div>\n");
      out.write("  </div>\n");
      out.write("  \n");
      out.write("    </ul>\n");
      out.write("        </nav>\n");
      out.write("        </div>\n");
      out.write("        </div>\n");
      out.write("            \n");
      out.write("        <div class=\"title\">\n");
      out.write("             <h3 align=\"center\">We help you to make your Society - Smarter and Well Managed</h3>\n");
      out.write("            <h1 align=\"center\">SMART SOCIETY UTILITIES</h1>\n");
      out.write("            \n");
      out.write("        </div>\n");
      out.write("      \n");
      out.write("</header>\n");
      out.write("<marquee>");
      out.print(unm);
      out.write("</marquee>\n");
      out.write("    <br><br><br>\n");
      out.write("   \n");
      out.write("    <!--about us-->\n");
      out.write("    <div class=\"title4\"><h1 align=\"center\">MAKE SOCIETY DIGITAL & PAPERLESS</h1></div>\n");
      out.write("    <div class=\"about\">\n");
      out.write("        \n");
      out.write("    <div class=\"about-section\">\n");
      out.write("        <div class=\"inner-container\">\n");
      out.write("            <h1>Benefit of our Website</h1>\n");
      out.write("            <p class=\"text\">“Managing residential societies using these Online society management solutions keep all concerned people aware of the events. With sophisticated Email and SMS alerts, instant notification, and contact and document management modules; members discover it convenient and fast.”</p>\n");
      out.write("        </div>\n");
      out.write("    </div>\n");
      out.write("    </div>\n");
      out.write("    <div class=\"news\">\n");
      out.write("       <marquee><h2> Happy Communities are made of Delightful Resident Experiences! Here's the website Devoted to it!</h2></marquee>\n");
      out.write("    </div>\n");
      out.write("<!--</about-->\n");
      out.write("\n");
      out.write("<div class=\"Gallery\">\n");
      out.write("        <div class=\"title2\">\n");
      out.write("            <br>\n");
      out.write("            <h1 align=\"center\">Services</h1><br><br>\n");
      out.write("        </div>\n");
      out.write("       \n");
      out.write("   <div class=\"box\"><img src=\"img/security.jpg\"> <a class=\"destination-overlay text-white text-decoration-none\">\n");
      out.write("            <h2 class=\"text-white\" align=\"center\">SECURITY</h2>\n");
      out.write("    </a></div>\n");
      out.write("    \n");
      out.write("    <div class=\"box\"><img src=\"img/cleaning.jpg\">  <a class=\"destination-overlay text-white text-decoration-none\" >\n");
      out.write("                            <h2 class=\"text-white\" align=\"center\">CLEANING</h2>\n");
      out.write("    </a></div>\n");
      out.write("    \n");
      out.write("    <div class=\"box\"><img src=\"img/water.jpg\"> <a class=\"destination-overlay text-white text-decoration-none\">\n");
      out.write("                            <h2 class=\"text-white\" align=\"center\">WATER AND PLUMBING</h2>\n");
      out.write("    </a></div>\n");
      out.write("    <br><br><br>\n");
      out.write("    <div class=\"box\"><img src=\"img/electricity.jpg\"> <a class=\"destination-overlay text-white text-decoration-none\">\n");
      out.write("                              <h2 class=\"text-white\" align=\"center\">ELECTRICITY</h2>\n");
      out.write("    </a></div>\n");
      out.write("    \n");
      out.write("    <div class=\"box\"><img src=\"img/event.jpg\"> <a class=\"destination-overlay text-white text-decoration-none\">\n");
      out.write("                            <h2 class=\"text-white\" align=\"center\">EVENTS</h2>\n");
      out.write("    </a></div>\n");
      out.write("    \n");
      out.write("    <div class=\"box\"><img src=\"img/others.jpg\"> <a class=\"destination-overlay text-white text-decoration-none\">\n");
      out.write("                            <h2 class=\"text-white\" align=\"center\">OTHER SERVICES</h2>\n");
      out.write("    </a></div>\n");
      out.write(" </div>\n");
      out.write("<br><br><br><br><br><br><br><br><br><br><br><br><br><br><br><br><br><br><br><br><br><br><br>\n");
      out.write("\n");
      out.write("\n");
      out.write("<div class=\"Yojana\">\n");
      out.write("<div class=\"title3\">\n");
      out.write("        <p class=\"text\"><h3 align=\"centre\"><b>As soon as you refuse to accept the change, you fail!\n");
      out.write("        You must choose smart society management software to keep your society running smoothly with the lowest effort.\n");
      out.write("        If you are looking for the best solution, our website might be the right choice. \n");
      out.write("        Our website incorporates each necessary feature and keeps upgrading itself as per the requirement.\n");
      out.write("        Now you can manage the entire society with just a few clicks using this website.</b></h3></p>\n");
      out.write("       \n");
      out.write("\n");
      out.write("</div>\n");
      out.write("</div> \n");
      out.write("<br><br><br><br><br>\n");
      out.write("<!--footer start-->\n");
      out.write("<div class=\"footer\" style=\"color: black;\">\n");
      out.write("    <marquee> <p class=\"design\">Designed By:Shweta and Sanika</marquee>\n");
      out.write("</div>\n");
      out.write("</body>\n");
      out.write("</html>\n");
      out.write("\n");
      out.write("\n");
    } catch (Throwable t) {
      if (!(t instanceof SkipPageException)){
        out = _jspx_out;
        if (out != null && out.getBufferSize() != 0)
          out.clearBuffer();
        if (_jspx_page_context != null) _jspx_page_context.handlePageException(t);
        else throw new ServletException(t);
      }
    } finally {
      _jspxFactory.releasePageContext(_jspx_page_context);
    }
  }
}
