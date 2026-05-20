# TaskBoard — CS602 Full Stack Web Development with Java

> Assignment 2 | Department of CSE – Artificial Intelligence  
> Course: CS602 — Full Stack Web Development with Java

---

## What is this project?

A simple **Task Manager web application** built using Java's server-side technologies.  
You can add tasks, mark them as Done, and delete them — all from one clean page.  
Your display name is saved in a **Cookie** and your visit count is tracked using a **Session**.

---

## Tech Stack

| Technology | Purpose |
|---|---|
| **Java Servlet** | Handles all HTTP requests (GET, POST, PUT, TRACE, OPTIONS) |
| **JSP** | The only UI page — displays tasks dynamically |
| **Hibernate** | Maps Java class to database table, handles all SQL |
| **Spring** | Creates and injects the TaskDAO object (IoC / DI) |
| **H2 Database** | In-memory database — no MySQL install needed |
| **JSTL** | `<c:forEach>` and `<c:if>` tags inside JSP |
| **Apache Tomcat 9** | The web server that runs the app |
| **Maven** | Downloads all libraries automatically |

---

## Project Structure

```
TaskBoard/
│
├── pom.xml                            ← Maven dependencies
│
└── src/main/
    ├── java/com/taskboard/
    │   ├── Task.java                  ← Hibernate Entity (database table)
    │   ├── TaskDAO.java               ← Database operations (Spring Bean)
    │   └── TaskServlet.java           ← All HTTP methods handled here
    │
    ├── resources/
    │   ├── hibernate.cfg.xml          ← H2 database configuration
    │   └── spring-context.xml         ← Spring IoC bean definition
    │
    └── webapp/
        ├── index.jsp                  ← Redirects "/" to "/tasks"
        └── WEB-INF/
            ├── web.xml                ← Session timeout config
            └── tasks.jsp              ← The only UI page
```

**Total: 8 files. Clean and simple.**

---

## Features

- ✅ Add a task
- ✅ Delete a task
- ✅ Toggle task status — Pending ↔ Done
- ✅ Save your display name (stored as a Cookie for 30 days)
- ✅ Visit counter (stored in HTTP Session)
- ✅ All 5 HTTP methods demonstrated — GET, POST, PUT, TRACE, OPTIONS

---

## How to Run

### Prerequisites
- Eclipse IDE for Enterprise Java Developers
- Apache Tomcat 9
- Java 11 or above
- Internet connection (first time — Maven downloads libraries)

### Steps

**1. Clone or download this project**
```
git clone https://github.com/your-username/TaskBoard.git
```

**2. Import into Eclipse**
```
File → Import → Maven → Existing Maven Projects → Browse to TaskBoard folder → Finish
```

**3. Add Tomcat to Eclipse (one time setup)**
```
Window → Preferences → Server → Runtime Environments → Add → Apache Tomcat v9.0
```

**4. Update Maven**
```
Right-click project → Maven → Update Project → OK
```

**5. Run the project**
```
Right-click project → Run As → Run on Server → Select Tomcat 9 → Finish
```

**6. Open in browser**
```
http://localhost:8080/TaskBoard/
```

> Login credentials: **None required** — the app opens directly.

---

## Concepts Covered

### 1. Servlet
`TaskServlet.java` handles all 5 HTTP methods:

```java
doGet()     → shows the task list page
doPost()    → add task / delete task / save name
doPut()     → toggle task Done ↔ Pending (via JavaScript fetch)
doTrace()   → echoes request info back
doOptions() → returns list of allowed HTTP methods
```

### 2. JSP
`tasks.jsp` uses:
- `<%@ page %>` directive — sets content type
- `<%@ taglib %>` directive — imports JSTL tags
- `${name}` Expression Language — prints data from servlet
- `<c:forEach>` — loops over the task list
- `<c:if>` — conditional rendering

### 3. Hibernate
`Task.java` is the entity:
```java
@Entity          // this class = database table
@Table(name = "tasks")
@Id @GeneratedValue  // auto-increment primary key
@Column          // maps field to table column
```

`TaskDAO.java` does all database operations:
```java
s.save(task)     // INSERT
s.createQuery()  // SELECT
s.update(task)   // UPDATE
s.delete(task)   // DELETE
```

### 4. Spring (IoC / Dependency Injection)
`spring-context.xml` defines the bean:
```xml
<bean id="taskDAO" class="com.taskboard.TaskDAO" />
```

`TaskServlet.java` asks Spring for it:
```java
ApplicationContext spring = new ClassPathXmlApplicationContext("spring-context.xml");
dao = (TaskDAO) spring.getBean("taskDAO");
```
> Spring creates the `TaskDAO` object — we never write `new TaskDAO()` ourselves.

### 5. Session
```java
HttpSession session = req.getSession(true);
session.setAttribute("visits", visits);   // stored on server
```
> Tracks how many times the user visited the page. Resets when browser is closed.

### 6. Cookie
```java
Cookie c = new Cookie("userName", URLEncoder.encode(name, "UTF-8"));
c.setMaxAge(30 * 24 * 60 * 60);   // 30 days
resp.addCookie(c);
```
> Saves the user's display name in the browser for 30 days.

---

## How the App Works (Flow)

```
User visits /TaskBoard/
       ↓
index.jsp redirects to /tasks
       ↓
TaskServlet.doGet() runs
  → reads Session (visit count)
  → reads Cookie (display name)
  → calls dao.getAll() → Hibernate → SELECT * FROM tasks
  → sends data to tasks.jsp
       ↓
tasks.jsp renders the page
       ↓
User adds task    → POST → doPost() → dao.add()    → Hibernate INSERT
User deletes task → POST → doPost() → dao.delete() → Hibernate DELETE
User clicks Toggle→ PUT  → doPut()  → dao.update() → Hibernate UPDATE
User saves name   → POST → doPost() → Cookie saved in browser
```

---

## Database

Uses **H2 in-memory database** — no installation required.  
The `tasks` table is created automatically when the app starts.  
Data resets every time the server restarts (because it's in-memory).

```
Table: tasks
┌────┬──────────────────┬─────────┐
│ id │ title            │ status  │
├────┼──────────────────┼─────────┤
│  1 │ Complete project │ Done    │
│  2 │ Write report     │ Pending │
└────┴──────────────────┴─────────┘
```

---

## Assignment Details

| Field | Details |
|---|---|
| Course | CS602 — Full Stack Web Development with Java |
| Assignment | Assignment 2 |
| Topics | Servlet / JSP / Hibernate / Spring |
| Marks | 10 |
| Team Size | Individual / Max 3 Members |

---

## Author

**Surya** — Roll No: XXXXXXXX  
Department of CSE – Artificial Intelligence
