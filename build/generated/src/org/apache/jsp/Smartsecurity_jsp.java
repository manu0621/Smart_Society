package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import java.sql.*;

public final class Smartsecurity_jsp extends org.apache.jasper.runtime.HttpJspBase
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
      out.write("    <title>Utility services</title>\n");
      out.write("    <meta charset=\"utf-8\">\n");
      out.write("    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1\">\n");
      out.write("\n");
      out.write("   <link rel=\"stylesheet\" href=\"css/bootstrap.min.css\">\n");
      out.write("    <link rel=\"stylesheet\" href=\"css/templatemo.css\">\n");
      out.write("    <link rel=\"stylesheet\" href=\"css/custom.css\">\n");
      out.write("\n");
      out.write("    <!-- Load fonts style after rendering the layout styles -->\n");
      out.write("    <link rel=\"stylesheet\" href=\"https://fonts.googleapis.com/css2?family=Roboto:wght@100;200;300;400;500;700;900&display=swap\">\n");
      out.write("    <link rel=\"stylesheet\" href=\"css/fontawesome.min.css\">\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("    <link rel=\"stylesheet\" href=\"css/main2.css\">\n");
      out.write("    \n");
      out.write("</head>\n");
      out.write("\n");
      out.write("\n");
      out.write("    \n");
      out.write("    <!-- Header -->\n");
      out.write("    <nav class=\"navbar navbar-expand-lg navbar-light shadow\">\n");
      out.write("        <div class=\"container d-flex justify-content-between align-items-center\">\n");
      out.write("\n");
      out.write("            <a class=\"navbar-brand text-success logo h1 align-self-center\" href=\"Smartsecurity.jsp\">\n");
      out.write("                Smart Society\n");
      out.write("            </a>\n");
      out.write("\n");
      out.write("            <button class=\"navbar-toggler border-0\" type=\"button\" data-bs-toggle=\"collapse\" data-bs-target=\"#templatemo_main_nav\" aria-controls=\"navbarSupportedContent\" aria-expanded=\"false\" aria-label=\"Toggle navigation\">\n");
      out.write("                <span class=\"navbar-toggler-icon\"></span>\n");
      out.write("            </button>\n");
      out.write("\n");
      out.write("            <div class=\"align-self-center collapse navbar-collapse flex-fill  d-lg-flex justify-content-lg-between\" id=\"templatemo_main_nav\">\n");
      out.write("                <div class=\"flex-fill\">\n");
      out.write("                    <ul class=\"nav navbar-nav d-flex justify-content-between mx-lg-auto\">\n");
      out.write("                        <li class=\"nav-item\">\n");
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
      out.write("                <div class=\"navbar align-self-center d-flex\">\n");
      out.write("                    <div class=\"d-lg-none flex-sm-fill mt-3 mb-4 col-7 col-sm-auto pr-3\">\n");
      out.write("                       \n");
      out.write("                    </div>\n");
      out.write("                   \n");
      out.write("                    \n");
      out.write("                </div>\n");
      out.write("            </div>\n");
      out.write("\n");
      out.write("        </div>\n");
      out.write("    </nav>\n");
      out.write("    <!-- Close Header -->\n");
      out.write("\n");
      out.write("    \n");
      out.write("\n");
      out.write("\n");
      out.write("    <!-- Start Banner Hero -->\n");
      out.write("    <div id=\"template-mo-zay-hero-carousel\" class=\"carousel slide\" data-bs-ride=\"carousel\">\n");
      out.write("       \n");
      out.write("       \n");
      out.write("                <div class=\"container\">\n");
      out.write("                    <div class=\"row p-5\">\n");
      out.write("                        <div class=\"mx-auto col-md-8 col-lg-6 order-lg-last\">\n");
      out.write("                            <img class=\"img-fluid\" src=\"./img/smartsecurity1.jpg\" alt=\"\">\n");
      out.write("                        </div>\n");
      out.write("                        <div class=\"col-lg-6 mb-0 d-flex align-items-center\">\n");
      out.write("                            <div class=\"text-align-left align-self-center\">\n");
      out.write("                                <h1 class=\"h1 text-success\"><b>Smart</b>Security</h1>\n");
      out.write("                                <h3 class=\"h2\"></h3>\n");
      out.write("                                <p>\n");
      out.write("                              Our comprehensive Society security solution will cover:\n");
      out.write("\n");
      out.write("                                <ol>\n");
      out.write("                                    <li>Intrusion Alarm Solution</li>\n");
      out.write("                                    <li>Fire Alarm Solution</li>\n");
      out.write("                                    <li>Guard Monitoring and Assistance</li>\n");
      out.write("                                    <li>Emergency Response</li>\n");
      out.write("                                    <li>Central Monitoring Services</li>\n");
      out.write("                                    <li>Peripheral Security Solution</li>\n");
      out.write("                                </ol>\n");
      out.write("                            </p>\n");
      out.write("                            </div>\n");
      out.write("                        </div>\n");
      out.write("                    </div>\n");
      out.write("                </div>\n");
      out.write("            </div>\n");
      out.write("    <div class=\"input-group-text btn-success text-light\" align=\"center\"><tr><td width=\"400px\" align=\"center\"><a href=\"payment1.jsp\">Subscription</a></div>\n");
      out.write("            \n");
      out.write("            \n");
      out.write("            \n");
      out.write("    <!-- Start Categories of The Month -->\n");
      out.write("    <section class=\"container py-5\">\n");
      out.write("        <div class=\"row text-center pt-3\">\n");
      out.write("            <div class=\"col-lg-6 m-auto\">\n");
      out.write("                <h2></h2>\n");
      out.write("                <h1 class=\"h1\">Contact us</h1>\n");
      out.write("                \n");
      out.write("                \n");
      out.write("            </div>\n");
      out.write("        </div>\n");
      out.write("        <table align=\"center\">\n");
      out.write("          <tr>\n");
      out.write("                        <td width=\"100px\" align=\"center\"  style=\"border: medium solid #000;\">Service</td>\n");
      out.write("                        <td width=\"100px\" align=\"center\"  style=\"border: medium solid #000;\">Provider name</td>\n");
      out.write("                        <td width=\"100px\" align=\"center\"  style=\"border: medium solid #000;\">Address</td>\n");
      out.write("                        <td width=\"100px\" align=\"center\"  style=\"border: medium solid #000;\">Mobile no.</td>\n");
      out.write("                    </tr>\n");
      out.write("        \n");
      out.write("                   ");

                   
                    String snm="Smart Security";
                    String pnm=null;
                    String add=null;
                    String mob=null;
                   Statement st=con.createStatement();
                   String str="select * from otherservices where servicename='"+snm+"'";
                   ResultSet rs=st.executeQuery(str);
                   while(rs.next())
                   {
                      
                       snm=rs.getString(2);
                       pnm=rs.getString(3);
                       add=rs.getString(4);
                       mob=rs.getString(5);
                       
                  
      out.write("\n");
      out.write("                   <tr>\n");
      out.write("                       <td width=\"100px\" align=\"center\" style=\"border: medium solid #000;\" >");
      out.print(snm);
      out.write("</td>\n");
      out.write("                       <td width=\"100px\" align=\"center\" style=\"border: medium solid #000;\" >");
      out.print(pnm );
      out.write("</td>\n");
      out.write("                       <td width=\"100px\" align=\"center\" style=\"border: medium solid #000;\" >");
      out.print(add);
      out.write("</td>\n");
      out.write("                       <td width=\"100px\" align=\"center\" style=\"border: medium solid #000;\" >");
      out.print(mob);
      out.write("</td> \n");
      out.write("                       \n");
      out.write("            </tr>\n");
      out.write("            ");

            }
                   
      out.write("\n");
      out.write("        </table>\n");
      out.write("\n");
      out.write("   \n");
      out.write("\n");
      out.write("    <!-- Start Footer -->\n");
      out.write("    <!-- <footer class=\"bg-dark\" id=\"tempaltemo_footer\">\n");
      out.write("        <div class=\"container\">\n");
      out.write("           \n");
      out.write("            <div class=\"row text-light mb-4\">\n");
      out.write("                <div class=\"col-12 mb-3\">\n");
      out.write("                    <div class=\"w-100 my-3 border-top border-light\"></div>\n");
      out.write("                </div>\n");
      out.write("                \n");
      out.write("                <div class=\"col-auto\">\n");
      out.write("                    <label class=\"sr-only\" for=\"subscribeEmail\">Email address</label>\n");
      out.write("                    <div class=\"input-group mb-2\">\n");
      out.write("                        <input type=\"text\" class=\"form-control bg-dark border-light\" id=\"subscribeEmail\" placeholder=\"Email address\">\n");
      out.write("                        <div class=\"input-group-text btn-success text-light\">Subscribe</div>\n");
      out.write("                    </div>\n");
      out.write("                </div>\n");
      out.write("            </div>\n");
      out.write("        </div>\n");
      out.write("\n");
      out.write("       \n");
      out.write("    </footer> -->\n");
      out.write("    <!-- End Footer -->\n");
      out.write("\n");
      out.write("    <!-- Start Script -->\n");
      out.write("    <script src=\"assets/js/jquery-1.11.0.min.js\"></script>\n");
      out.write("    <script src=\"assets/js/jquery-migrate-1.2.1.min.js\"></script>\n");
      out.write("    <script src=\"assets/js/bootstrap.bundle.min.js\"></script>\n");
      out.write("    <script src=\"assets/js/templatemo.js\"></script>\n");
      out.write("    <script src=\"assets/js/custom.js\"></script>\n");
      out.write("    <!-- End Script -->\n");
      out.write("\n");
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
