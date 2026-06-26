package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;

public final class index_jsp extends org.apache.jasper.runtime.HttpJspBase
    implements org.apache.jasper.runtime.JspSourceDependent {

  private static final JspFactory _jspxFactory = JspFactory.getDefaultFactory();

  private static java.util.List<String> _jspx_dependants;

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
      out.write("<!DOCTYPE html>\n");
      out.write("<html>\n");
      out.write("<head>\n");
      out.write("    <title>Bank Client</title>\n");
      out.write("\n");
      out.write("    <style>\n");
      out.write("        body {\n");
      out.write("            font-family: Arial, Helvetica, sans-serif;\n");
      out.write("            background: linear-gradient(135deg, #1e3c72, #2a5298);\n");
      out.write("            min-height: 100vh;\n");
      out.write("            margin: 0;\n");
      out.write("            display: flex;\n");
      out.write("            justify-content: center;\n");
      out.write("            align-items: center;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        .container {\n");
      out.write("            background: #ffffff;\n");
      out.write("            width: 420px;\n");
      out.write("            padding: 25px 30px;\n");
      out.write("            border-radius: 10px;\n");
      out.write("            box-shadow: 0 10px 25px rgba(0,0,0,0.2);\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        h2 {\n");
      out.write("            text-align: center;\n");
      out.write("            color: #2a5298;\n");
      out.write("            margin-bottom: 20px;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        label {\n");
      out.write("            font-weight: bold;\n");
      out.write("            display: block;\n");
      out.write("            margin-top: 12px;\n");
      out.write("            color: #333;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        input[type=\"text\"],\n");
      out.write("        input[type=\"password\"] {\n");
      out.write("            width: 100%;\n");
      out.write("            padding: 8px 10px;\n");
      out.write("            margin-top: 5px;\n");
      out.write("            border-radius: 5px;\n");
      out.write("            border: 1px solid #ccc;\n");
      out.write("            font-size: 14px;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        .buttons {\n");
      out.write("            margin-top: 20px;\n");
      out.write("            display: grid;\n");
      out.write("            grid-template-columns: repeat(2, 1fr);\n");
      out.write("            gap: 10px;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        button {\n");
      out.write("            padding: 10px;\n");
      out.write("            border: none;\n");
      out.write("            border-radius: 6px;\n");
      out.write("            cursor: pointer;\n");
      out.write("            font-size: 14px;\n");
      out.write("            font-weight: bold;\n");
      out.write("            color: #fff;\n");
      out.write("            transition: 0.3s;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        button[value=\"login\"]    { background: #2a5298; }\n");
      out.write("        button[value=\"balance\"]  { background: #17a2b8; }\n");
      out.write("        button[value=\"deposit\"]  { background: #28a745; }\n");
      out.write("        button[value=\"withdraw\"] { background: #ffc107; color: #000; }\n");
      out.write("        button[value=\"transfer\"] { background: #dc3545; }\n");
      out.write("\n");
      out.write("        button:hover {\n");
      out.write("            opacity: 0.85;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        .result {\n");
      out.write("            margin-top: 20px;\n");
      out.write("            padding: 10px;\n");
      out.write("            border-radius: 5px;\n");
      out.write("            background: #f1f1f1;\n");
      out.write("            color: #333;\n");
      out.write("            font-weight: bold;\n");
      out.write("            text-align: center;\n");
      out.write("        }\n");
      out.write("    </style>\n");
      out.write("</head>\n");
      out.write("\n");
      out.write("<body>\n");
      out.write("\n");
      out.write("<div class=\"container\">\n");
      out.write("    <h2>🏦 Bank Web Service Client</h2>\n");
      out.write("\n");
      out.write("    <form method=\"post\">\n");
      out.write("        <label>Username</label>\n");
      out.write("        <input type=\"text\" name=\"user\">\n");
      out.write("\n");
      out.write("        <label>Password</label>\n");
      out.write("        <input type=\"password\" name=\"pass\">\n");
      out.write("\n");
      out.write("        <label>Amount</label>\n");
      out.write("        <input type=\"text\" name=\"amount\">\n");
      out.write("\n");
      out.write("        <label>Transfer To</label>\n");
      out.write("        <input type=\"text\" name=\"target\">\n");
      out.write("\n");
      out.write("        <div class=\"buttons\">\n");
      out.write("            <button name=\"action\" value=\"login\">Login</button>\n");
      out.write("            <button name=\"action\" value=\"balance\">Balance</button>\n");
      out.write("            <button name=\"action\" value=\"deposit\">Deposit</button>\n");
      out.write("            <button name=\"action\" value=\"withdraw\">Withdraw</button>\n");
      out.write("            <button name=\"action\" value=\"transfer\">Transfer</button>\n");
      out.write("        </div>\n");
      out.write("    </form>\n");
      out.write("\n");
      out.write("    ");

        try {
            String action = request.getParameter("action");

            bankservice.BankService_Service service =
                    new bankservice.BankService_Service();
            bankservice.BankService port =
                    service.getBankServicePort();

            if (action != null) {
                out.println("<div class='result'>");

                if (action.equals("login")) {
                    String user = request.getParameter("user");
                    String pass = request.getParameter("pass");

                    if (port.login(user, pass)) {
                        session.setAttribute("user", user);
                        out.println("Login successful ✅");
                    } else {
                        out.println("Login failed ❌");
                    }
                }

                if (action.equals("balance")) {
                    String user = (String) session.getAttribute("user");
                    if (user == null)
                        out.println("Please login first ⚠️");
                    else
                        out.println("Balance: " + port.getBalance(user));
                }

                if (action.equals("deposit")) {
                    String user = (String) session.getAttribute("user");
                    double amt = Double.parseDouble(request.getParameter("amount"));
                    out.println(port.deposit(user, amt));
                }

                if (action.equals("withdraw")) {
                    String user = (String) session.getAttribute("user");
                    double amt = Double.parseDouble(request.getParameter("amount"));
                    out.println(port.withdraw(user, amt));
                }

                if (action.equals("transfer")) {
                    String user = (String) session.getAttribute("user");
                    String target = request.getParameter("target");
                    double amt = Double.parseDouble(request.getParameter("amount"));
                    out.println(port.transfer(user, target, amt));
                }

                out.println("</div>");
            }
        } catch (Exception e) {
            out.println("<div class='result'>Error: " + e.getMessage() + "</div>");
        }
    
      out.write("\n");
      out.write("</div>\n");
      out.write("\n");
      out.write("</body>\n");
      out.write("</html>\n");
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
