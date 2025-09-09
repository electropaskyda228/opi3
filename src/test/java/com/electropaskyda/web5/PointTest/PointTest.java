package com.electropaskyda.web5.PointTest;
import com.electropaskyda.web5.Points.Point;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PointTest {

    @Test
    void check_FirstQuadrantInsideRectangle_ReturnsTrue() {
        Point point = new Point();
        point.setX(-1.0);
        point.setY(1.0);
        point.setR(2.0);
        point.check();
        assertTrue(point.getResult());
    }

    @Test
    void check_FirstQuadrantOutsideRectangle_ReturnsFalse() {
        Point point = new Point();
        point.setX(-3.0);
        point.setY(1.0);
        point.setR(2.0);
        point.check();
        assertFalse(point.getResult());
    }

    @Test
    void check_SecondQuadrantInsideTriangle_ReturnsTrue() {
        Point point = new Point();
        point.setX(1.0);
        point.setY(1.0);
        point.setR(4.0);
        point.check();
        assertTrue(point.getResult());
    }

    @Test
    void check_SecondQuadrantOnTriangleBorder_ReturnsTrue() {
        Point point = new Point();
        point.setX(2.0);
        point.setY(0.0);
        point.setR(4.0);
        point.check();
        assertTrue(point.getResult());
    }

    @Test
    void check_SecondQuadrantOutsideTriangle_ReturnsFalse() {
        Point point = new Point();
        point.setX(3.0);
        point.setY(3.0);
        point.setR(4.0);
        point.check();
        assertFalse(point.getResult());
    }

    @Test
    void check_ThirdQuadrantInsideCircle_ReturnsTrue() {
        Point point = new Point();
        point.setX(-1.0);
        point.setY(-1.0);
        point.setR(2.0);
        point.check();
        assertTrue(point.getResult());
    }

    @Test
    void check_ThirdQuadrantOnCircleBorder_ReturnsTrue() {
        Point point = new Point();
        point.setX(-Math.sqrt(2));
        point.setY(-Math.sqrt(2));
        point.setR(2.1);
        point.check();
        assertTrue(point.getResult());
    }

    @Test
    void check_ThirdQuadrantOutsideCircle_ReturnsFalse() {
        Point point = new Point();
        point.setX(-2.0);
        point.setY(-2.0);
        point.setR(2.0);
        point.check();
        assertFalse(point.getResult());
    }

    @Test
    void check_FourthQuadrant_AlwaysReturnsFalse() {
        Point point = new Point();
        point.setX(1.0);
        point.setY(-1.0);
        point.setR(2.0);
        point.check();
        assertFalse(point.getResult());
    }

    @Test
    void check_ZeroCoordinates_ReturnsTrue() {
        Point point = new Point();
        point.setX(0.0);
        point.setY(0.0);
        point.setR(2.0);
        point.check();
        assertTrue(point.getResult());
    }
}
