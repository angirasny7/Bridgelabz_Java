package Annotation;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;

/*
 * Q1. Java Annotation Demonstration
 * Demonstrate built-in annotations and custom annotations
 * by retrieving annotation details using Reflection.
 */

public class AnnotationExample {

    // Overriding the toString method with custom annotation
    @Override
    @MethodInfo(
            author = "Angira Yadav",
            date = "05-Dec-2026",
            revision = 1,
            comments = "Custom information added to overridden method"
    )
    public String toString() {
        return "Java Custom Annotation Demo";
    }

    // Deprecated method with custom annotation
    @Deprecated
    @MethodInfo(
            author = "Angira Yadav",
            date = "05-Dec-2026",
            comments = "This method is retained for demonstration purposes"
    )
    public static void legacyMethod() {
        System.out.println("Executing a deprecated method.");
    }

    // Method with revision number 2
    @MethodInfo(
            author = "Angira Yadav",
            date = "05-Dec-2026",
            revision = 2,
            comments = "Prints a simple greeting message"
    )
    public void showMessage() {
        System.out.println("Hello! Learning Java Annotations.");
    }

    // Normal method without any custom annotation
    public void displayInfo() {
        System.out.println("This is a normal Java method.");
    }

    // Read annotation information using Reflection
    public static void readAnnotations() {

        Method[] methods = AnnotationExample.class.getDeclaredMethods();

        for (Method method : methods) {

            if (method.isAnnotationPresent(MethodInfo.class)) {

                System.out.println("\nMethod Name: " + method.getName());

                // Get custom annotation details
                MethodInfo info = method.getAnnotation(MethodInfo.class);

                System.out.println("Author: " + info.author());
                System.out.println("Date: " + info.date());
                System.out.println("Revision: " + info.revision());
                System.out.println("Comments: " + info.comments());

                // Display annotations applied to the method
                Annotation[] annotations = method.getDeclaredAnnotations();

                System.out.println("Available Annotations:");

                for (Annotation annotation : annotations) {
                    System.out.println(annotation);
                }

                // Identify methods with revision 1
                if (info.revision() == 1) {
                    System.out.println("Revision 1 method identified.");
                }
            }
        }
    }

    public static void main(String[] args) {

        AnnotationExample obj = new AnnotationExample();

        System.out.println(obj);

        obj.showMessage();
        obj.displayInfo();

        legacyMethod();

        readAnnotations();
    }
}