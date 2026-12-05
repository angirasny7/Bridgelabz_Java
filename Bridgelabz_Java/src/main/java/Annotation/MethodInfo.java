
package Annotation;

import java.lang.annotation.*;

/*
 * Q1. Custom Method Annotation
 * Create a runtime annotation to store additional information about methods.
 */

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface MethodInfo {

    String author() default "Angira Yadav";

    String date();

    int revision() default 1;

    String comments() default "No additional information";
}
