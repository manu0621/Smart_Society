package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import java.sql.*;

public final class BookingEvent_jsp extends org.apache.jasper.runtime.HttpJspBase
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
      out.write("    <title> Contact</title>\n");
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
      out.write("     ");

        String unm=(String)session.getAttribute("unm1");
        String id=request.getParameter("bid");
    
      out.write("\n");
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
      out.write("            <h1 class=\"h1\">Booking Event</h1>\n");
      out.write("          \n");
      out.write("        </div>\n");
      out.write("    </div>\n");
      out.write("\n");
      out.write("   \n");
      out.write("\n");
      out.write("    <!-- Start Contact -->\n");
      out.write("    <div class=\"container py-5\">\n");
      out.write("              ");

                     int i=0;
                     Statement st=con.createStatement();
                     String str="select count(*)from bookingevent;";
                     ResultSet rs=st.executeQuery(str);
                     if(rs.next())
                     {
                     i=rs.getInt(1);
                     i++;
                     }
                     
                     
      out.write("                 \n");
      out.write("        <div class=\"row py-5\">\n");
      out.write("            <form class=\"col-md-9 m-auto\" method=\"post\" role=\"form\">\n");
      out.write("                <div class=\"row\">\n");
      out.write("                    <div class=\"form-group col-md-6 mb-3\">\n");
      out.write("                        <label for=\"inputname\">Booking id</label>\n");
      out.write("                        <input type=\"text\" class=\"form-control mt-1\"  name=\"txtbid\" value=\"");
      out.print(i);
      out.write("\" readonly=\"true\" placeholder=\"\">\n");
      out.write("                    </div>\n");
      out.write("                    <div class=\"form-group col-md-6 mb-3\">\n");
      out.write("                        <label for=\"inputemail\">Booking Date</label>\n");
      out.write("                        <input type=\"date\" class=\"form-control mt-1\"   name=\"txtbdate\" value=\"\" >\n");
      out.write("                    </div>\n");
      out.write("                      ");

                    String rnm=null;
                    String mob=null;
                    Statement st2=con.createStatement();
                    String str2="select * from registration where username='"+unm+"'";
                    ResultSet rs2=st2.executeQuery(str2);
                    while(rs2.next())
                    {
                      rnm=rs2.getString(2);
                      mob=rs2.getString(4);
                    }
                    
      out.write("\n");
      out.write("                \n");
      out.write("                 <div class=\"form-group col-md-6 mb-3\">\n");
      out.write("                    <label for=\"inputsubject\">Name</label>\n");
      out.write("                    <input type=\"text\" class=\"form-control mt-1\"  name=\"txtnm\" value=\"");
      out.print(rnm);
      out.write("\" readonly=\"true\" placeholder=\"Name\">\n");
      out.write("                </div>\n");
      out.write("               <div class=\"form-group col-md-6 mb-3\">\n");
      out.write("                        <label for=\"inputname\">Mobile No.</label>\n");
      out.write("                        <input type=\"text\" class=\"form-control mt-1\"  name=\"txtmno\" value=\"");
      out.print(mob);
      out.write("\" readonly=\"true\"  placeholder=\"\">\n");
      out.write("                    </div>\n");
      out.write("                    ");

                    String eventnm=null;
                    int eventcharges=0;
                    Statement st3=con.createStatement();
                    String str3="select * from addevent where eventid="+id+"";
                    ResultSet rs3=st3.executeQuery(str3);
                    while(rs3.next())
                    {
                      eventnm=rs3.getString(2);
                      eventcharges=rs3.getInt(3);
                    }
                    
      out.write("\n");
      out.write("                    <div class=\"form-group col-md-6 mb-3\">\n");
      out.write("                        <label for=\"inputemail\">Event Name</label>\n");
      out.write("                        <input type=\"text\" class=\"form-control mt-1\" name=\"txtenm\" value=\"");
      out.print(eventnm);
      out.write("\" readonly=\"true\">\n");
      out.write("                    </div>\n");
      out.write("               \n");
      out.write("                <div class=\"form-group col-md-6 mb-3\">\n");
      out.write("                    <label for=\"inputsubject\">Event Charges</label>\n");
      out.write("                    <input type=\"text\" class=\"form-control mt-1\"  name=\"txtecharges\" value=\"");
      out.print(eventcharges);
      out.write("\" readonly=\"true\">\n");
      out.write("                </div>\n");
      out.write("               <div class=\"form-group col-md-6 mb-3\">\n");
      out.write("                        <label for=\"inputname\">Event Date</label>\n");
      out.write("                        <input type=\"date\" class=\"form-control mt-1\"  name=\"txtedate\" value=\"\" >\n");
      out.write("                    </div>\n");
      out.write("                    <div class=\"form-group col-md-6 mb-3\">\n");
      out.write("                        <label for=\"inputemail\">Event Time</label>\n");
      out.write("                        <input type=\"text\" class=\"form-control mt-1\"  name=\"txtetime\" value=\"\" >\n");
      out.write("                    </div>\n");
      out.write("                \n");
      out.write("               <div class=\"form-group col-md-6 mb-3\">\n");
      out.write("                    <label for=\"inputsubject\">QR Code</label>\n");
      out.write("                    <img class=\"img-fluid\" src=\"img/qr.jpg\" alt=\"\" width=\"100px\" height=\"100px\">\n");
      out.write("                </div>\n");
      out.write("             \n");
      out.write("                <div class=\"row\">\n");
      out.write("                    <div class=\"col text-end mt-2\">\n");
      out.write("                        <button type=\"submit\" class=\"btn btn-success btn-lg px-3\">Book</button>\n");
      out.write("                    </div>\n");
      out.write("                      </div>\n");
      out.write("                 </div>\n");
      out.write("                </div>\n");
      out.write("                 ");

                    String bdate1=request.getParameter("txtbdate");
                    String rnm1=request.getParameter("txtnm");   
                    String mob1=request.getParameter("txtmno");
                    String eventnm1=request.getParameter("txtenm");
                    String eventcharges1=request.getParameter("txtecharges");
                    String edate1=request.getParameter("txtedate");
                    String etime1=request.getParameter("txtetime");
                    Statement st1=con.createStatement();
                     if(bdate1!=null && bdate1!="" && rnm1!=null && rnm1!="" && mob1!=null && mob1!="" && eventnm1!=null && eventnm1!="" && eventcharges1!=null && eventcharges1!="" && edate1!=null && edate1!="" && etime1!=null && etime1!="")
                     {
                  String str1="insert into bookingevent(bid,bdate,rname,mob,ename,echarges,edate,etime)values("+i+",'"+bdate1+"','"+rnm1+"','"+mob1+"','"+eventnm1+"',"+eventcharges1+",'"+edate1+"','"+etime1+"')";
                  int a=st1.executeUpdate(str1);
                  out.println("<script>alert('Event Booking is successfully done..')</script>");
                     }
                           
                    
                   
      out.write("\n");
      out.write("            </form>\n");
      out.write("        </div>\n");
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
