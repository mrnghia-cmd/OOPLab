package Lab01;


import javax.swing.JOptionPane;

public class EquationSolver {
    public static void main(String[] args) {
        String menu = "Choose equation type to solve:\n"
                    + "1. First-degree equation (ax + b = 0)\n"
                    + "2. System of first-degree equations (2 variables)\n"
                    + "3. Second-degree equation (ax^2 + bx + c = 0)";
        String choice = JOptionPane.showInputDialog(null, menu,
                "Equation Solver", JOptionPane.QUESTION_MESSAGE);

        if (choice == null) {
            System.exit(0);
        }

        switch (choice.trim()) {
            case "1":
                solveLinearEquation();
                break;
            case "2":
                solveLinearSystem();
                break;
            case "3":
                solveQuadraticEquation();
                break;
            default:
                JOptionPane.showMessageDialog(null, "Invalid choice!");
        }
        System.exit(0);
    }

    // 1. Giải phương trình bậc nhất: ax + b = 0
    private static void solveLinearEquation() {
        double a = Double.parseDouble(JOptionPane.showInputDialog("Enter a:"));
        double b = Double.parseDouble(JOptionPane.showInputDialog("Enter b:"));

        String result;
        if (a == 0) {
            if (b == 0) {
                result = "The equation has infinitely many solutions.";
            } else {
                result = "The equation has no solution.";
            }
        } else {
            double x = -b / a;
            result = "Unique solution: x = " + x;
        }
        JOptionPane.showMessageDialog(null, result, "Linear Equation Result",
                JOptionPane.INFORMATION_MESSAGE);
    }

    // 2. Giải hệ phương trình bậc nhất 2 ẩn bằng định thức Cramer
    private static void solveLinearSystem() {
        double a11 = Double.parseDouble(JOptionPane.showInputDialog("Enter a11:"));
        double a12 = Double.parseDouble(JOptionPane.showInputDialog("Enter a12:"));
        double b1  = Double.parseDouble(JOptionPane.showInputDialog("Enter b1:"));
        double a21 = Double.parseDouble(JOptionPane.showInputDialog("Enter a21:"));
        double a22 = Double.parseDouble(JOptionPane.showInputDialog("Enter a22:"));
        double b2  = Double.parseDouble(JOptionPane.showInputDialog("Enter b2:"));

        double D  = a11 * a22 - a21 * a12;
        double D1 = b1 * a22 - b2 * a12;
        double D2 = a11 * b2 - a21 * b1;

        String result;
        if (D != 0) {
            double x1 = D1 / D;
            double x2 = D2 / D;
            result = "Unique solution:\nx1 = " + x1 + "\nx2 = " + x2;
        } else {
            if (D1 == 0 && D2 == 0) {
                if (a11 == 0 && a12 == 0 && a21 == 0 && a22 == 0 && (b1 != 0 || b2 != 0)) {
                    result = "The system has no solution.";
                } else {
                    result = "The system has infinitely many solutions.";
                }
            } else {
                result = "The system has no solution.";
            }
        }
        JOptionPane.showMessageDialog(null, result, "Linear System Result",
                JOptionPane.INFORMATION_MESSAGE);
    }

    // 3. Giải phương trình bậc hai: ax^2 + bx + c = 0
    private static void solveQuadraticEquation() {
        double a = Double.parseDouble(JOptionPane.showInputDialog("Enter a:"));
        double b = Double.parseDouble(JOptionPane.showInputDialog("Enter b:"));
        double c = Double.parseDouble(JOptionPane.showInputDialog("Enter c:"));

        String result;
        if (a == 0) {
            // Suy biến về phương trình bậc nhất bx + c = 0
            if (b == 0) {
                result = (c == 0) ? "Infinitely many solutions." : "No solution.";
            } else {
                result = "Linear equation solution: x = " + (-c / b);
            }
        } else {
            double delta = b * b - 4 * a * c;
            if (delta < 0) {
                result = "The equation has no real roots.";
            } else if (delta == 0) {
                double x = -b / (2 * a);
                result = "Double root: x1 = x2 = " + x;
            } else {
                double x1 = (-b + Math.sqrt(delta)) / (2 * a);
                double x2 = (-b - Math.sqrt(delta)) / (2 * a);
                result = "Two distinct real roots:\nx1 = " + x1 + "\nx2 = " + x2;
            }
        }
        JOptionPane.showMessageDialog(null, result, "Quadratic Equation Result",
                JOptionPane.INFORMATION_MESSAGE);
    }
}

