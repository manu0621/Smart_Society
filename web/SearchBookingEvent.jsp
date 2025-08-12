<%-- 
    Document   : SearchBookingEvent
    Created on : 11 Feb, 2025, 12:17:49 PM
    Author     : HP
--%>

<%@include file="dbconnection.jsp" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">

<head>
    <title> Login</title>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">

    <link rel="stylesheet" href="css/bootstrap.min.css">
    <link rel="stylesheet" href="css/templatemo.css">
    <link rel="stylesheet" href="css/custom.css">

    <!-- Load fonts style after rendering the layout styles -->
    <link rel="stylesheet" href="https://fonts.googleapis.com/css2?family=Roboto:wght@100;200;300;400;500;700;900&display=swap">
    <link rel="stylesheet" href="css/fontawesome.min.css">

   
</head>

<body>
    <!-- Start Top Nav -->
    <nav class="navbar navbar-expand-lg bg-dark navbar-light d-none d-lg-block" id="templatemo_nav_top">
        <div class="container text-light">
            
        </div>
    </nav>
    <!-- Close Top Nav -->


    <!-- Header -->
    <nav class="navbar navbar-expand-lg navbar-light shadow">
        <div class="container d-flex justify-content-between align-items-center">

            <a class="navbar-brand text-success logo h1 align-self-center" href="index.html">
              Smart Society
            </a>

            <button class="navbar-toggler border-0" type="button" data-bs-toggle="collapse" data-bs-target="#templatemo_main_nav" aria-controls="navbarSupportedContent" aria-expanded="false" aria-label="Toggle navigation">
                <span class="navbar-toggler-icon"></span>
            </button>

            <div class="align-self-center collapse navbar-collapse flex-fill  d-lg-flex justify-content-lg-between" id="templatemo_main_nav">
                <div class="flex-fill">
                    <ul class="nav navbar-nav d-flex justify-content-between mx-lg-auto">
                         <li class="nav-item">
                             <a class="nav-link" href="AdminHomePage.jsp">Home</a>
                        </li>
                        <li class="nav-item">
                            <a class="nav-link" href="CommonCharges.jsp">Charges</a>
                        </li>
                        <li class="nav-item">
                            <a class="nav-link" href="EventInfo.jsp">Event</a>
                        </li>
                        <li class="nav-item">
                            <a class="nav-link" href="logout.jsp">Logout</a>
                        </li>
                    </ul>
                </div>
                

        </div>
    </nav>
    <!-- Close Header -->
    

    <!-- Start Content Page -->
    <div class="container-fluid bg-light py-5">
        <div class="col-md-6 m-auto text-center">
            <h1 class="h1">Search Booking Event</h1>
          
        </div>
    </div>

   

    <!-- Start Contact -->
    <div class="container py-5">
               
        <div class="row py-5">
            <form class="col-md-9 m-auto" method="post" name="form">
                <div class="row">
                    
                    <div class="form-group col-md-6 mb-3">
                        <label for="inputemail">Date</label>
                      <input type="date" class="form-control mt-1"  name="txtbdate" value="" >
                    </div>
                </div>
                 
               
                <div class="row">
                    <div class="col text-end mt-2">
                        <button type="submit" class="btn btn-success btn-lg px-3" >Search</button>
                    </div>
                </div>
                <table>
                     <tr><td width="100px" align="center" height="20px" style="border: medium solid #000;" >Pay Id</td>
                        <td width="100px" height=30px" align="center" style=" border: medium solid #000;">Date</td>
                        <td width="100px" height="30px" align="center" style=" border: medium solid #000;">Name</td>
                         <td width="100px" height=30px" align="center" style=" border: medium solid #000;">Mobile No.</td>
                        <td width="100px" height="30px" align="center" style=" border: medium solid #000;">Event</td>
                        <td width="100px" height=30px" align="center" style=" border: medium solid #000;">Charges</td>
                        <td width="100px" height="30px" align="center" style=" border: medium solid #000;">Event Date</td>
                        <td width="100px" height=30px" align="center" style=" border: medium solid #000;">Event Time</td>
                        
                           
                    </tr>
                <%
                     int bid=0;
                     String bdate=request.getParameter("txtbdate");
                     String rnm=request.getParameter("txtnm");
                     String mob=request.getParameter("txtmno");
                     String eventnm=request.getParameter("txtenm");
                     int eventcharges=0;
                     String edate=request.getParameter("txtedate");
                     String etime=request.getParameter("txtetime");
             
                    
                 
                   
                   Statement st=con.createStatement();
                   
                   String str="select * from bookingevent  where bdate='"+bdate+"'"; 
                   ResultSet rs=st.executeQuery(str);
                   while(rs.next())
                   {
                     bid=rs.getInt(1);
                     bdate=rs.getString(2);
                     rnm=rs.getString(3);
                     mob=rs.getString(4);
                     eventnm=rs.getString(5);
                     eventcharges=rs.getInt(6);
                     edate=rs.getString(7);
                     etime=rs.getString(8);
                    
                   %>
                   
                
                   
                   <tr><td width="100px" align="center" style="border: medium solid #000;" ><%=bid%></td>
                       <td width="100px" align="center" style="border: medium solid #000;" ><%=bdate%></td>
                       <td width="100px" align="center" style="border: medium solid #000;" ><%=rnm%></td> 
                       <td width="100px" align="center" style="border: medium solid #000;" ><%=mob%></td>
                       <td width="100px" align="center" style="border: medium solid #000;" ><%=eventnm%></td>
                       <td width="100px" align="center" style="border: medium solid #000;" ><%=eventcharges%></td> 
                       <td width="100px" align="center" style="border: medium solid #000;" ><%=edate%></td>
                       <td width="100px" align="center" style="border: medium solid #000;" ><%=etime%></td>
                      
     </tr>
                   <%
                   

                   }
                   %>
                </table>
            
            </form>
        </div>
        
    </div>
    <!-- End Contact -->


    

    <!-- Start Script -->
    <script src="assets/js/jquery-1.11.0.min.js"></script>
    <script src="assets/js/jquery-migrate-1.2.1.min.js"></script>
    <script src="assets/js/bootstrap.bundle.min.js"></script>
    <script src="assets/js/templatemo.js"></script>
    <script src="assets/js/custom.js"></script>
    <!-- End Script -->
</body>

</html>