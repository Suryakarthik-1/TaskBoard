package com.taskboard;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.net.URLDecoder;
import java.net.URLEncoder;

@WebServlet("/tasks")
public class TaskServlet extends HttpServlet {

    private TaskDAO dao; // will be given to us by Spring

    // Runs ONCE when Tomcat starts — Spring loads here
    @Override
    public void init() {
        ApplicationContext spring = new ClassPathXmlApplicationContext("spring-context.xml");
        dao = (TaskDAO) spring.getBean("taskDAO"); // Spring gives us the TaskDAO object
    }

    // ── GET: show the page ──────────────────────────────────────────
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // SESSION — counts how many times user visited this page
        HttpSession session = req.getSession(true);
        int visits = (session.getAttribute("visits") == null)
                     ? 1 : (int) session.getAttribute("visits") + 1;
        session.setAttribute("visits", visits);

        // COOKIE — reads saved name from browser cookie
        String name = "Guest";
        if (req.getCookies() != null) {
            for (Cookie c : req.getCookies()) {
                if ("userName".equals(c.getName())) {
                    name = URLDecoder.decode(c.getValue(), "UTF-8"); // decode spaces
                }
            }
        }

        // Pass data to JSP and show the page
        req.setAttribute("tasks",  dao.getAll());
        req.setAttribute("name",   name);
        req.setAttribute("visits", visits);
        req.getRequestDispatcher("/WEB-INF/tasks.jsp").forward(req, resp);
    }

    // ── POST: add task / delete task / save name ────────────────────
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");

        if ("add".equals(action)) {
            Task t = new Task();
            t.setTitle(req.getParameter("title"));
            dao.add(t); // Hibernate saves to DB

        } else if ("delete".equals(action)) {
            dao.delete(Integer.parseInt(req.getParameter("id"))); // Hibernate deletes from DB

        } else if ("saveName".equals(action)) {
            String n = req.getParameter("name").trim();
            // COOKIE — save name in browser for 30 days
            // URLEncoder turns spaces into "+" so the cookie value is safe
            Cookie c = new Cookie("userName", URLEncoder.encode(n, "UTF-8"));
            c.setMaxAge(30 * 24 * 60 * 60); // 30 days in seconds
            resp.addCookie(c);
        }

        resp.sendRedirect(req.getContextPath() + "/tasks"); // back to GET
    }

    // ── PUT: toggle task status (called from JavaScript) ────────────
    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        Task t = dao.get(Integer.parseInt(req.getParameter("id")));
        t.setStatus("Pending".equals(t.getStatus()) ? "Done" : "Pending");
        dao.update(t); // Hibernate updates DB
        resp.getWriter().write("OK");
    }

    // ── TRACE: echoes back request info (used for debugging) ────────
    @Override
    protected void doTrace(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/plain");
        resp.getWriter().write(
            "Method : " + req.getMethod()      + "\n" +
            "URI    : " + req.getRequestURI()  + "\n" +
            "Session: " + req.getSession().getId()
        );
    }

    // ── OPTIONS: tells client which HTTP methods are allowed ─────────
    @Override
    protected void doOptions(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setHeader("Allow", "GET, POST, PUT, TRACE, OPTIONS");
        resp.getWriter().write("Allowed: GET, POST, PUT, TRACE, OPTIONS");
    }
}
