<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
  <title>TaskBoard</title>
  <style>
    body        { font-family: Arial, sans-serif; background: #f0f2f5; margin: 0; }
    .topbar     { background: #2c3e50; color: white; padding: 12px 24px;
                  display: flex; justify-content: space-between; align-items: center; }
    .box        { background: white; max-width: 600px; margin: 20px auto;
                  padding: 20px; border-radius: 8px; box-shadow: 0 2px 6px rgba(0,0,0,0.1); }
    h3          { margin: 0 0 12px; }
    input[type=text] { padding: 8px 10px; border: 1px solid #ccc;
                       border-radius: 4px; width: 65%; font-size: 14px; }
    button      { padding: 8px 16px; background: #27ae60; color: white;
                  border: none; border-radius: 4px; cursor: pointer; font-size: 14px; }
    button:hover { opacity: 0.85; }
    .del        { background: #e74c3c; }
    .tog        { background: #2980b9; }
    .task-row   { display: flex; justify-content: space-between;
                  align-items: center; padding: 10px 0; border-bottom: 1px solid #eee; }
    .done-text  { text-decoration: line-through; color: #aaa; }
    .btns       { display: flex; gap: 6px; }
    .badge      { font-size: 12px; padding: 2px 8px; border-radius: 10px; margin-left: 6px; }
    .Pending    { background: #d6eaf8; color: #1a5276; }
    .Done       { background: #d5f5e3; color: #1e8449; }
  </style>
</head>
<body>

<!-- Top bar — shows cookie name + session visit count -->
<div class="topbar">
  <span><b>TaskBoard</b></span>
  <span>Hi, <b>${name}</b> &nbsp;|&nbsp; Visits this session: <b>${visits}</b></span>
</div>

<!-- Box 1: Save your name as a Cookie -->
<div class="box">
  <h3>Your Name <small style="color:#888;font-size:12px;">(stored in Cookie)</small></h3>
  <form method="post" action="tasks">
    <input type="hidden" name="action" value="saveName" />
    <input type="text"   name="name"   value="${name}" placeholder="Enter your name..." />
    <button type="submit">Save</button>
  </form>
</div>

<!-- Box 2: Add a new task (POST request) -->
<div class="box">
  <h3>Add Task</h3>
  <form method="post" action="tasks">
    <input type="hidden" name="action" value="add" />
    <input type="text"   name="title"  placeholder="What needs to be done?" required />
    <button type="submit">Add</button>
  </form>
</div>

<!-- Box 3: Task list -->
<div class="box">
  <h3>Tasks &nbsp;<small style="color:#888;font-size:13px;">${tasks.size()} total</small></h3>

  <c:if test="${empty tasks}">
    <p style="color:#aaa;">No tasks yet. Add one above!</p>
  </c:if>

  <c:forEach var="t" items="${tasks}">
    <div class="task-row">

      <!-- Task title + status badge -->
      <span class="${t.status == 'Done' ? 'done-text' : ''}">
        ${t.title}
        <span class="badge ${t.status}">${t.status}</span>
      </span>

      <div class="btns">
        <!-- Toggle Done/Pending — calls HTTP PUT via JavaScript -->
        <button class="tog" onclick="toggle(${t.id})">Toggle</button>

        <!-- Delete — HTTP POST -->
        <form method="post" action="tasks" style="display:inline">
          <input type="hidden" name="action" value="delete" />
          <input type="hidden" name="id"     value="${t.id}" />
          <button class="del" type="submit"
                  onclick="return confirm('Delete this task?')">Delete</button>
        </form>
      </div>

    </div>
  </c:forEach>
</div>

<script>
  // HTTP PUT — toggles task between Pending and Done
  function toggle(id) {
    fetch('tasks?id=' + id, { method: 'PUT' })
      .then(function() { location.reload(); });
  }
</script>

</body>
</html>
