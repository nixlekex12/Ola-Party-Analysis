package com.yy.base.event.kvo;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes5.dex */
@Target({ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
public @interface KvoMethodAnnotation {
    int flag() default 0;

    String name();

    int priority() default 0;

    Class<? extends e> sourceClass();

    int thread() default 0;
}
