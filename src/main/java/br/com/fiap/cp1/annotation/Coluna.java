package br.com.fiap.cp1.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
public @interface Coluna {
    String nome() default "";
    String tipo() default "VARCHAR2(100)";
    boolean obrigatorio() default false;
}
