package coderslab;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.AfterEach;

import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.*;

public class TaskTest {

    private Task task1;


    @BeforeEach
    public void setUp() {
        Task task1 = new Task("task1", "description1", "new");
    }

    @AfterEach
    public void tearDown() {
        task1 = null;
    }

    @Test
    public void testChangeStatus() {
        task1.changeStatus("zmieniony");
        assertEquals("zmieniony", task1.getStatus());
    }

    @Test
    public void testCompleteTask(){
        task1.completeTask();
        assertEquals("completed", task1.getStatus());
    }

}