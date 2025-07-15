package com.kdman.springboot.myfirstwebapp.todo;


import java.time.LocalDate;
import java.util.List;

public class TodoService {
    private static List<Todo> todos;

    static {
        todos.add(new Todo(1, "kdman", "Learn Spring MVC", LocalDate.now().plusDays(2), false));
        todos.add(new Todo(2, "kdman", "Learn AWS EC2", LocalDate.now().plusDays(30), false));
        todos.add(new Todo(3, "kdman", "Learn MySQL", LocalDate.now().plusDays(50), false));
    }

    public List<Todo> findByUserName(String username) {
        return todos;
    }
}
