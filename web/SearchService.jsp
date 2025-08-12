<%-- 
    Document   : SearchService
    Created on : 11 Feb, 2025, 2:33:56 PM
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
                            <a class="nav-link" href="ResidentHomepage.jsp">Home</a>
                        </li>
                        <li class="nav-item">
                            <a class="nav-link" href="SearchTotalCharges.jsp">Charges</a>
                        </li>
                        <li class="nav-item">
                            <a class="nav-link" href="SearchEvent.jsp">Event</a>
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
            <h1 class="h1">Search Service</h1>
          
        </div>
    </div>

   

    <!-- Start Contact -->
    <div class="container py-5">
               
        <div class="row py-5">
            <form class="col-md-9 m-auto" method="post" name="form">
                <div class="row">
               <table border="0px" align="center" width="500px" height="300px" style="background-color: white">
                                                       
                 <tr><td width="400px" align="center"><a href="Smartsecurity.jsp">Smartsecurity</a></td></tr>
                 <tr><td width="400px" align="center"><a href="Smartcorecleaningservices.jsp">Smart Core Cleaning Services</a></td></tr>
                 <tr><td width="400px" align="center"><a href="Smartwaterplumbing.jsp">Smart Plumbing and Water services</a></td></tr>
                 <tr><td width="400px" align="center"><a href="SmartElectricity.jsp">Smart Core Electrical Services</a></td></tr>
                   
                   
                
                </table>
                <div class="row">
                    <div class="col text-end mt-2">
                        <button type="submit" class="btn btn-success btn-lg px-3" >Search</button>
                    </div>
                </div>
                <table>
                 <%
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
                   %>
                <tr><td width="100px" align="center" height="20px" style="border: medium solid #000;" >Pay Id</td>
                        <td width="100px" height=30px" align="center" style=" border: medium solid #000;">Date</td>
                        <td width="100px" height="30px" align="center" style=" border: medium solid #000;">Name</td>
                         <td width="100px" height=30px" align="center" style=" border: medium solid #000;">Mobile No.</td>
                        <td width="100px" height="30px" align="center" style=" border: medium solid #000;">sr.no</td>
                        <td width="100px" height=30px" align="center" style=" border: medium solid #000;">Month</td>
                        <td width="100px" height="30px" align="center" style=" border: medium solid #000;">Year</td>
                        <td width="100px" height=30px" align="center" style=" border: medium solid #000;">Electrical Charges</td>
                        <td width="100px" height="30px" align="center" style=" border: medium solid #000;">Maintenance Charges</td>
                        <td width="100px" height="30px" align="center" style=" border: medium solid #000;"> Total</td>

                           
                    </tr>
                   
                   <tr><td width="100px" align="center" style="border: medium solid #000;" ><%=i%></td>
                       <td width="100px" align="center" style="border: medium solid #000;" ><%=date%></td>
                       <td width="100px" align="center" style="border: medium solid #000;" ><%=rnm%></td> 
                       <td width="100px" align="center" style="border: medium solid #000;" ><%=mob%></td>
                       <td width="100px" align="center" style="border: medium solid #000;" ><%=srno%></td>
                       <td width="100px" align="center" style="border: medium solid #000;" ><%=month%></td> 
                       <td width="100px" align="center" style="border: medium solid #000;" ><%=year%></td>
                       <td width="100px" align="center" style="border: medium solid #000;" ><%=echarges%></td>
                       <td width="100px" align="center" style="border: medium solid #000;" ><%=mcharges%></td> 
                       <td width="100px" align="center" style="border: medium solid #000;" ><%=tot%></td> 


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