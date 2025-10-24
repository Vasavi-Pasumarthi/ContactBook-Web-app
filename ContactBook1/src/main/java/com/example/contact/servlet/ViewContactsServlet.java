package com.example.contact.servlet;

import com.example.contact.dao.ContactDAO;
import com.example.contact.model.Contact;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.*;
import java.util.List;

@WebServlet("/viewContacts")
public class ViewContactsServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        List<Contact> contacts = new ContactDAO().getAllContacts();

        out.println("<html><head><title>View Contacts</title></head><body>");
        out.println("<h1>Contact List</h1>");
        out.println("<table border='1'><tr><th>ID</th><th>Name</th><th>Email</th><th>Phone</th><th>Actions</th></tr>");
        for (Contact c : contacts) {
            out.println("<tr>");
            out.println("<td>" + c.getId() + "</td>");
            out.println("<td>" + c.getName() + "</td>");
            out.println("<td>" + c.getEmail() + "</td>");
            out.println("<td>" + c.getPhone() + "</td>");
            out.println("<td><a href='editContact?id=" + c.getId() + "'>Edit</a> | "
                    + "<a href='deleteContact?id=" + c.getId() + "'>Delete</a></td>");
            out.println("</tr>");
        }
        out.println("</table>");
        out.println("<br><a href='addContact.html'>Add New Contact</a>");
        out.println("</body></html>");
    }
}
