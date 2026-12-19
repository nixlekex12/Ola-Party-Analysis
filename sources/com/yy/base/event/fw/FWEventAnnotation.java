package com.yy.base.event.fw;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes5.dex */
@Target({ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
public @interface FWEventAnnotation {
    int flag() default 0;

    FWEventActionKey name();

    int priority() default 0;

    int thread() default 0;
}
