package ru.job4j.todo.controller;


import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.job4j.todo.persistence.User;
import ru.job4j.todo.service.HibernateStore;
import ru.job4j.todo.service.MockStore;
import ru.job4j.todo.service.Store;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class AuthServletTest {
    @Test
    @Disabled("Статическая подмена HibernateStore.instOf() не настроена; тест был отключён и раньше (@Ignore во времена PowerMock)")
    void whenAuth() throws IOException, ServletException {
        HttpServletRequest req = mock(HttpServletRequest.class);
        HttpServletResponse resp = mock(HttpServletResponse.class);
        HttpSession sc = mock(HttpSession.class);
        when(req.getSession()).thenReturn(sc);
        when(req.getParameter("password")).thenReturn("password");
        Store store = MockStore.instOf();
        try (MockedStatic<MockStore> mockedStore = Mockito.mockStatic(MockStore.class)) {
            when(HibernateStore.instOf()).thenReturn(store);

            User user = new User(1, "Alex", "email", "password");
            String email = user.getEmail();
            String password = "password";
            when(HibernateStore.instOf().findUserByEmail(email)).thenReturn(user);
            User actual = store.findUserByEmail("email");
            new AuthServlet().doPost(req, resp);
            assertEquals("email", user.getEmail());
        }
    }


}
