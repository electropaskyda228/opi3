package com.electropaskyda.web5.PointTest;

import com.electropaskyda.web5.Points.Point;
import com.electropaskyda.web5.Points.PointController;
import com.electropaskyda.web5.Points.PointService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PointControllerTest {

    @Mock
    private PointService pointService;

    @InjectMocks
    private PointController pointController;

    @Test
    void getAllPoints_ReturnsPointsList() {
        String username = "testUser";
        Point point = new Point();
        point.setUsername(username);
        when(pointService.getPointsByUsername(username)).thenReturn(Collections.singletonList(point));

        List<Point> result = pointController.getAllPoints(username);

        assertEquals(1, result.size());
        assertEquals(username, result.get(0).getUsername());
    }

    @Test
    void createPoint_ReturnsCreatedPoint() {
        Point point = new Point();
        point.setX(1.0);
        point.setY(1.0);
        point.setR(4.0);
        point.setUsername("testUser");

        when(pointService.createPoint(any(Point.class))).thenReturn(point);

        Point result = pointController.createPoint(point);

        assertNotNull(result);
        assertEquals(point.getX(), result.getX());
        assertEquals(point.getY(), result.getY());
        assertEquals(point.getR(), result.getR());
    }
}
