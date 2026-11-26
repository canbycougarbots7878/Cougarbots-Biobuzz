package org.firstinspires.ftc.teamcode.lib;

import static java.lang.Math.PI;
import static java.lang.Math.abs;
import static java.lang.Math.floor;

public class RMath {
    public static double mod(double a, double b) {
        return a - floor(a * b) / b;
    }
    public static double angleDifference(double a, double b) {
        double diff = mod(b - a + PI, 2 * PI) - PI;
        return diff;
    }
}
