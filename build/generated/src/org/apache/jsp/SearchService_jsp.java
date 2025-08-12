package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import java.sql.*;

public final class SearchService_jsp extends org.apache.jasper.runtime.HttpJspBase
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

      out.write('\n');
      out.write('\n');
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
      out.write("\n");
      out.write("<head>\n");
      out.write("    <title> Login</title>\n");
      out.write("    <meta charset=\"utf-8\">\n");
      out.write("    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1\">\n");
      out.write("\n");
      out.write("    <link rel=\"stylesheet\" href=\"css/bootstrap.min.css\">\n");
      out.write("    <link rel=\"stylesheet\" href=\"css/templatemo.css\">\n");
      out.write("    <link rel=\"stylesheet\" href=\"css/custom.css\">\n");
      out.write("\n");
      out.write("    <!-- Load fonts style after rendering the layout styles -->\n");
      out.write("    <link rel=\"stylesheet\" href=\"https://fonts.googleapis.com/css2?family=Roboto:wght@100;200;300;400;500;700;900&display=swap\">\n");
      out.write("    <link rel=\"stylesheet\" href=\"css/fontawesome.min.css\">\n");
      out.write("\n");
      out.write("   \n");
      out.write("</head>\n");
      out.write("\n");
      out.write("<body>\n");
      out.write("    <!-- Start Top Nav -->\n");
      out.write("    <nav class=\"navbar navbar-expand-lg bg-dark navbar-light d-none d-lg-block\" id=\"templatemo_nav_top\">\n");
      out.write("        <div class=\"container text-light\">\n");
      out.write("            \n");
      out.write("        </div>\n");
      out.write("    </nav>\n");
      out.write("    <!-- Close Top Nav -->\n");
      out.write("\n");
      out.write("\n");
      out.write("    <!-- Header -->\n");
      out.write("    <nav class=\"navbar navbar-expand-lg navbar-light shadow\">\n");
      out.write("        <div class=\"container d-flex justify-content-between align-items-center\">\n");
      out.write("\n");
      out.write("            <a class=\"navbar-brand text-success logo h1 align-self-center\" href=\"index.html\">\n");
      out.write("              Smart Society\n");
      out.write("            </a>\n");
      out.write("\n");
      out.write("            <button class=\"navbar-toggler border-0\" type=\"button\" data-bs-toggle=\"collapse\" data-bs-target=\"#templatemo_main_nav\" aria-controls=\"navbarSupportedContent\" aria-expanded=\"false\" aria-label=\"Toggle navigation\">\n");
      out.write("                <span class=\"navbar-toggler-icon\"></span>\n");
      out.write("            </button>\n");
      out.write("\n");
      out.write("            <div class=\"align-self-center collapse navbar-collapse flex-fill  d-lg-flex justify-content-lg-between\" id=\"templatemo_main_nav\">\n");
      out.write("                <div class=\"flex-fill\">\n");
      out.write("                    <ul class=\"nav navbar-nav d-flex justify-content-between mx-lg-auto\">\n");
      out.write("                         <li class=\"nav-item\">\n");
      out.write("                            <a class=\"nav-link\" href=\"ResidentHomepage.jsp\">Home</a>\n");
      out.write("                        </li>\n");
      out.write("                        <li class=\"nav-item\">\n");
      out.write("                            <a class=\"nav-link\" href=\"SearchTotalCharges.jsp\">Charges</a>\n");
      out.write("                        </li>\n");
      out.write("                        <li class=\"nav-item\">\n");
      out.write("                            <a class=\"nav-link\" href=\"SearchEvent.jsp\">Event</a>\n");
      out.write("                        </li>\n");
      out.write("                        <li class=\"nav-item\">\n");
      out.write("                            <a class=\"nav-link\" href=\"\">Logout</a>\n");
      out.write("                        </li>\n");
      out.write("                    </ul>\n");
      out.write("                </div>\n");
      out.write("                \n");
      out.write("\n");
      out.write("        </div>\n");
      out.write("    </nav>\n");
      out.write("    <!-- Close Header -->\n");
      out.write("    \n");
      out.write("\n");
      out.write("    <!-- Start Content Page -->\n");
      out.write("    <div class=\"container-fluid bg-light py-5\">\n");
      out.write("        <div class=\"col-md-6 m-auto text-center\">\n");
      out.write("            <h1 class=\"h1\">Search Service</h1>\n");
      out.write("          \n");
      out.write("        </div>\n");
      out.write("    </div>\n");
      out.write("\n");
      out.write("   \n");
      out.write("\n");
      out.write("    <!-- Start Contact -->\n");
      out.write("    <div class=\"container py-5\">\n");
      out.write("               \n");
      out.write("        <div class=\"row py-5\">\n");
      out.write("            <form class=\"col-md-9 m-auto\" method=\"post\" name=\"form\">\n");
      out.write("                <div class=\"row\">\n");
      out.write("               <table border=\"0px\" align=\"center\" width=\"500px\" height=\"300px\" style=\"background-color: white\">\n");
      out.write("                                                       \n");
      out.write("                 <tr><td width=\"400px\" align=\"center\"><a href=\"Smartsecurity.jsp\">Smartsecurity</a></td></tr>\n");
      out.write("                 <tr><td width=\"400px\" align=\"center\"><a href=\"Smartcorecleaningservices.jsp\">Smart Core Cleaning Services</a></td></tr>\n");
      out.write("                 <tr><td width=\"400px\" align=\"center\"><a href=\"Smartwaterplumbing.jsp\">Smart Plumbing and Water services</a></td></tr>\n");
      out.write("                 <tr><td width=\"400px\" align=\"center\"><a href=\"SmartElectricity.jsp\">Smart Core Electrical Services</a></td></tr>\n");
      out.write("                   \n");
      out.write("                   \n");
      out.write("                \n");
      out.write("                </table>\n");
      out.write("                <div class=\"row\">\n");
      out.write("                    <div class=\"col text-end mt-2\">\n");
      out.write("                        <button type=\"submit\" class=\"btn btn-success btn-lg px-3\" >Search</button>\n");
      out.write("                    </div>\n");
      out.write("                </div>\n");
      out.write("                <table>\n");
      out.write("                 ");

                     int i=0;
                     String date=request.getParameter("txtdate");
                     String rnm=request.getParameter("txtrnm");
                     String mob=request.getParameter("txtmobno");
                     String month=request.getParameter("txtmonth");
                     String year=request.getParameter("txtyear");
                     int echarges=0;
                     int mcharges=0;
                     int tot=0;
                     int srno=0;
                   
                    
                   
                   Statement st=con.createStatement();
                   
                   String str="select * from paycharges where date='"+date+"'";
                   ResultSet rs=st.executeQuery(str);
                   while(rs.next())
                   {
                     i=rs.getInt(1);
                     date=rs.getString(2);
                     rnm=rs.getString(3);
                     mob=rs.getString(4);
                     srno =rs.getInt(5);
                     month=rs.getString(6);
                     year=rs.getString(7);
                     echarges=rs.getInt(8);
                     mcharges=rs.getInt(9);
                     tot=rs.getInt(10);
                   
      out.write("\n");
      out.write("                <tr><td width=\"100px\" align=\"center\" height=\"20px\" style=\"border: medium solid #000;\" >Pay Id</td>\n");
      out.write("                        <td width=\"100px\" height=30px\" align=\"center\" style=\" border: medium solid #000;\">Date</td>\n");
      out.write("                        <td width=\"100px\" height=\"30px\" align=\"center\" style=\" border: medium solid #000;\">Name</td>\n");
      out.write("                         <td width=\"100px\" height=30px\" align=\"center\" style=\" border: medium solid #000;\">Mobile No.</td>\n");
      out.write("                        <td width=\"100px\" height=\"30px\" align=\"center\" style=\" border: medium solid #000;\">sr.no</td>\n");
      out.write("                        <td width=\"100px\" height=30px\" align=\"center\" style=\" border: medium solid #000;\">Month</td>\n");
      out.write("                        <td width=\"100px\" height=\"30px\" align=\"center\" style=\" border: medium solid #000;\">Year</td>\n");
      out.write("                        <td width=\"100px\" height=30px\" align=\"center\" style=\" border: medium solid #000;\">Electrical Charges</td>\n");
      out.write("                        <td width=\"100px\" height=\"30px\" align=\"center\" style=\" border: medium solid #000;\">Maintenance Charges</td>\n");
      out.write("                        <td width=\"100px\" height=\"30px\" align=\"center\" style=\" border: medium solid #000;\"> Total</td>\n");
      out.write("\n");
      out.write("                           \n");
      out.write("                    </tr>\n");
      out.write("                   \n");
      out.write("                   <tr><td width=\"100px\" align=\"center\" style=\"border: medium solid #000;\" >");
      out.print(i);
      out.write("</td>\n");
      out.write("                       <td width=\"100px\" align=\"center\" style=\"border: medium solid #000;\" >");
      out.print(date);
      out.write("</td>\n");
      out.write("                       <td width=\"100px\" align=\"center\" style=\"border: medium solid #000;\" >");
      out.print(rnm);
      out.write("</td> \n");
      out.write("                       <td width=\"100px\" align=\"center\" style=\"border: medium solid #000;\" >");
      out.print(mob);
      out.write("</td>\n");
      out.write("                       <td width=\"100px\" align=\"center\" style=\"border: medium solid #000;\" >");
      out.print(srno);
      out.write("</td>\n");
      out.write("                       <td width=\"100px\" align=\"center\" style=\"border: medium solid #000;\" >");
      out.print(month);
      out.write("</td> \n");
      out.write("                       <td width=\"100px\" align=\"center\" style=\"border: medium solid #000;\" >");
      out.print(year);
      out.write("</td>\n");
      out.write("                       <td width=\"100px\" align=\"center\" style=\"border: medium solid #000;\" >");
      out.print(echarges);
      out.write("</td>\n");
      out.write("                       <td width=\"100px\" align=\"center\" style=\"border: medium solid #000;\" >");
      out.print(mcharges);
      out.write("</td> \n");
      out.write("                       <td width=\"100px\" align=\"center\" style=\"border: medium solid #000;\" >");
      out.print(tot);
      out.write("</td> \n");
      out.write("\n");
      out.write("\n");
      out.write("            </tr>\n");
      out.write("                   ");

                   

                   }
                   
      out.write("\n");
      out.write("                </table>\n");
      out.write("            </form>\n");
      out.write("        </div>\n");
      out.write("        \n");
      out.write("    </div>\n");
      out.write("    <!-- End Contact -->\n");
      out.write("\n");
      out.write("\n");
      out.write("    \n");
      out.write("\n");
      out.write("    <!-- Start Script -->\n");
      out.write("    <script src=\"assets/js/jquery-1.11.0.min.js\"></script>\n");
      out.write("    <script src=\"assets/js/jquery-migrate-1.2.1.min.js\"></script>\n");
      out.write("    <script src=\"assets/js/bootstrap.bundle.min.js\"></script>\n");
      out.write("    <script src=\"assets/js/templatemo.js\"></script>\n");
      out.write("    <script src=\"assets/js/custom.js\"></script>\n");
      out.write("    <!-- End Script -->\n");
      out.write("</body>\n");
      out.write("\n");
      out.write("</html>");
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
