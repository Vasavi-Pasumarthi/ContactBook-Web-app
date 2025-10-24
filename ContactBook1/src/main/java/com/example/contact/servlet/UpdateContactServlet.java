package com.example.contact.servlet;

import com.example.contact.dao.ContactDAO;
import com.example.contact.model.Contact;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/updateContact")
public class UpdateContactServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");

        Contact contact = new Contact(id, name, email, phone);
        new ContactDAO().updateContact(contact);

        response.sendRedirect("viewContacts");
    }
}
