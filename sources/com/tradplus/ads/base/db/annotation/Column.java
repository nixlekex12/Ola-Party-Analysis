package com.tradplus.ads.base.db.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes4.dex */
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface Column {
    boolean autoGen() default false;

    boolean ignore() default false;

    boolean isId() default false;

    String name() default "";

    String property() default "";
}
