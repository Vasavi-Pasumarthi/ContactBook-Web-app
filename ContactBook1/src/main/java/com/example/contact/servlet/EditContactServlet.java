package com.example.contact.servlet;

import com.example.contact.dao.ContactDAO;
import com.example.contact.model.Contact;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/editContact")
public class EditContactServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));
        Contact contact = new ContactDAO().getContactById(id);

        response.sendRedirect("editContact.html?id=" + contact.getId()
                + "&name=" + contact.getName()
                + "&email=" + contact.getEmail()
                + "&phone=" + contact.getPhone());
    }
}
