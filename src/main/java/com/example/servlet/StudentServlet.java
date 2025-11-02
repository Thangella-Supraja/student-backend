package com.example.servlet;

import com.example.store.StudentStore;
import com.fasterxml.jackson.databind.ObjectMapper;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/api/student")
public class StudentServlet extends HttpServlet {
    private final ObjectMapper mapper = new ObjectMapper();
    private final StudentStore store = StudentStore.getInstance();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        store.add(req.getParameter("name"), req.getParameter("id"), req.getParameter("department"));
        resp.getWriter().write("{\"success\":true}");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json");
        mapper.writeValue(resp.getWriter(), store.getAll());
    }
}