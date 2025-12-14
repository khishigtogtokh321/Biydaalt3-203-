package dataStructures;

import java.util.Scanner;
import java.util.Stack;

public class Expression extends LinkedBinaryTree {

    public Expression() {
        super();
    }

   
    public Expression(String expr, String type) {
        super();
        if (type.equalsIgnoreCase("prefix")) {
            root = buildFromPrefix(expr);
        } else if (type.equalsIgnoreCase("postfix")) {
            root = buildFromPostfix(expr);
        } else if (type.equalsIgnoreCase("infix")) {
            root = buildFromInfix(expr);
        } else {
            throw new IllegalArgumentException("Буруу төрөл: prefix, postfix эсвэл infix байх ёстой");
        }
    }

   
    private BinaryTreeNode buildFromPrefix(String expr) {
        String[] tokens = expr.trim().split("\\s+");
        Stack<BinaryTreeNode> stack = new Stack<>();
        
        for (int i = tokens.length - 1; i >= 0; i--) {
            String token = tokens[i];
            BinaryTreeNode node = new BinaryTreeNode(token);
            
            if (isOperator(token)) {
                node.leftChild = stack.pop();
                node.rightChild = stack.pop();
            }
            stack.push(node);
        }
        return stack.pop();
    }

    private BinaryTreeNode buildFromPostfix(String expr) {
        String[] tokens = expr.trim().split("\\s+");
        Stack<BinaryTreeNode> stack = new Stack<>();
      
        for (String token : tokens) {
            BinaryTreeNode node = new BinaryTreeNode(token);
            
            if (isOperator(token)) {
                node.rightChild = stack.pop();
                node.leftChild = stack.pop();
            }
            stack.push(node);
        }
        return stack.pop();
    }

    private BinaryTreeNode buildFromInfix(String expr) {
        String postfix = convertInfixToPostfix(expr);
        return buildFromPostfix(postfix);
    }

    private String convertInfixToPostfix(String infix) {
        StringBuilder result = new StringBuilder();
        Stack<String> stack = new Stack<>();
        String[] tokens = infix.trim().split("\\s+");
        
        for (String token : tokens) {
            if (isOperand(token)) {
                result.append(token).append(" ");
            } else if (token.equals("(")) {
                stack.push(token);
            } else if (token.equals(")")) {
                while (!stack.isEmpty() && !stack.peek().equals("(")) {
                    result.append(stack.pop()).append(" ");
                }
                stack.pop(); 
            } else if (isOperator(token)) {
                while (!stack.isEmpty() && !stack.peek().equals("(") && 
                       getPrecedence(stack.peek()) >= getPrecedence(token)) {
                    result.append(stack.pop()).append(" ");
                }
                stack.push(token);
            }
        }
        
        while (!stack.isEmpty()) {
            result.append(stack.pop()).append(" ");
        }
        
        return result.toString().trim();
    }

    public void printInfix() {
        printInfix(root);
        System.out.println();
    }
    
    private void printInfix(BinaryTreeNode node) {
        if (node != null) {
            String value = (String) node.element;
            
            if (isOperator(value)) {
                System.out.print("(");
                printInfix(node.leftChild);
                System.out.print(" " + value + " ");
                printInfix(node.rightChild);
                System.out.print(")");
            } else {
                if (node.leftChild != null) printInfix(node.leftChild);
                System.out.print(value);
                if (node.rightChild != null) printInfix(node.rightChild);
            }
        }
    }
    public void printPrefix() {
        printPrefix(root);
        System.out.println();
    }
    
    private void printPrefix(BinaryTreeNode node) {
        if (node != null) {
            System.out.print(node.element + " ");
            printPrefix(node.leftChild);
            printPrefix(node.rightChild);
        }
    }

    public void printPostfix() {
        printPostfix(root);
        System.out.println();
    }
    
    private void printPostfix(BinaryTreeNode node) {
        if (node != null) {
            printPostfix(node.leftChild);
            printPostfix(node.rightChild);
            System.out.print(node.element + " ");
        }
    }

    public double evaluate() {
        Scanner scanner = new Scanner(System.in);
        return evaluate(root, scanner);
    }
    
    private double evaluate(BinaryTreeNode node, Scanner scanner) {
        if (node == null) return 0;
        
        String value = (String) node.element;
        
        if (isOperand(value)) {
            if (isNumber(value)) {
                return Double.parseDouble(value);
            } else {
                System.out.print(value + " хувьсагчийн утгыг оруулна уу: ");
                return scanner.nextDouble();
            }
        } else {
            double left = evaluate(node.leftChild, scanner);
            double right = evaluate(node.rightChild, scanner);
            
            switch (value) {
                case "+": return left + right;
                case "-": return left - right;
                case "*": return left * right;
                case "/": 
                    if (right == 0) throw new ArithmeticException("Тэгээр хуваах боломжгүй");
                    return left / right;
                case "^": return Math.pow(left, right);
                default: throw new IllegalArgumentException("Буруу оператор: " + value);
            }
        }
    }

    private boolean isOperator(String token) {
        return token.equals("+") || token.equals("-") || 
               token.equals("*") || token.equals("/") || 
               token.equals("^");
    }

    private boolean isOperand(String token) {
        return token.matches("[a-zA-Z0-9]+");
    }

    private boolean isNumber(String token) {
        return token.matches("[0-9]+(\\.[0-9]+)?");
    }
    private int getPrecedence(String operator) {
        switch (operator) {
            case "+":
            case "-": return 1;
            case "*":
            case "/": return 2;
            case "^": return 3;
            default: return 0;
        }
    }
    public void printTree() {
        printTree(root, "");
    }
    
    private void printTree(BinaryTreeNode node, String indent) {
        if (node != null) {
            System.out.println(indent + node.element);
            if (node.leftChild != null || node.rightChild != null) {
                if (node.leftChild != null) {
                    printTree(node.leftChild, indent + "  ├── ");
                }
                if (node.rightChild != null) {
                    printTree(node.rightChild, indent + "  └── ");
                }
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("=== ИЛЭРХИЙЛЛИЙН МОДНЫ ТЕСТ ===\n");
        System.out.println("1. Postfix: 'a b + c *'");
        Expression expr1 = new Expression("a b + c *", "postfix");
        System.out.print("   Infix: "); expr1.printInfix();
        System.out.print("   Prefix: "); expr1.printPrefix();
        System.out.print("   Postfix: "); expr1.printPostfix();
        System.out.println("   Модны бүтэц:");
        expr1.printTree();
     
        System.out.println("\n2. Infix: '(a + b) * c'");
        Expression expr2 = new Expression("( a + b ) * c", "infix");
        System.out.print("   Infix: "); expr2.printInfix();
        System.out.print("   Prefix: "); expr2.printPrefix();
        System.out.print("   Postfix: "); expr2.printPostfix();
        
        System.out.println("\n3. Prefix: '* + a b c'");
        Expression expr3 = new Expression("* + a b c", "prefix");
        System.out.print("   Infix: "); expr3.printInfix();
        System.out.print("   Prefix: "); expr3.printPrefix();
        System.out.print("   Postfix: "); expr3.printPostfix();
        
        System.out.println("\n4. Тоон илэрхийлэл: '2 3 * 4 +'");
        Expression expr4 = new Expression("2 3 * 4 +", "postfix");
        System.out.print("   Infix: "); expr4.printInfix();
        System.out.print("   Утга: " + expr4.evaluate());
        
        System.out.println("\n\n5. Нарийн илэрхийлэл: 'a + b * c - d / e'");
        Expression expr5 = new Expression("a + b * c - d / e", "infix");
        System.out.print("   Infix: "); expr5.printInfix();
        System.out.print("   Postfix: "); expr5.printPostfix();
        System.out.println("   Модны бүтэц:");
        expr5.printTree();
        
        System.out.println("\n=== ТЕСТ ДУУССАН ===");
    }
}