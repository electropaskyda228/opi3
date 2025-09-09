package com.electropaskyda.web5.PointTest;
import com.electropaskyda.web5.Points.Point;
import com.electropaskyda.web5.Points.PointRepository;
import com.electropaskyda.web5.Points.PointService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PointServiceTest {

    @Mock
    private PointRepository pointRepository;

    @InjectMocks
    private PointService pointService;

    @Test
    void getPointsByUsername_ReturnsPointsList() {
        String username = "testUser";
        Point point = new Point();
        point.setUsername(username);
        when(pointRepository.findByUsername(username)).thenReturn(Collections.singletonList(point));

        List<Point> result = pointService.getPointsByUsername(username);

        assertEquals(1, result.size());
        assertEquals(username, result.get(0).getUsername());
        verify(pointRepository).findByUsername(username);
    }

    @Test
    void createPoint_SavesPointWithResult() {
        Point point = new Point();
        point.setX(1.0);
        point.setY(1.0);
        point.setR(4.0);
        point.setUsername("testUser");

        when(pointRepository.save(any(Point.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Point result = pointService.createPoint(point);

        assertNotNull(result.getResult());
        verify(pointRepository).save(point);
    }
}
