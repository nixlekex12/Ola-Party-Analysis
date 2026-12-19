package kotlin.coroutines.jvm.internal;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.SinceKotlin;
import kotlin.jvm.JvmName;

/* JADX WARN: Method from annotation default annotation not found: i */
/* JADX WARN: Method from annotation default annotation not found: n */
/* JADX WARN: Method from annotation default annotation not found: s */
/* JADX INFO: loaded from: classes10.dex */
@Target({ElementType.TYPE})
@SinceKotlin
@kotlin.annotation.Target
@Retention(RetentionPolicy.RUNTIME)
public @interface DebugMetadata {
    @JvmName
    String c() default "";

    @JvmName
    String f() default "";

    @JvmName
    int[] l() default {};

    @JvmName
    String m() default "";

    @JvmName
    int v() default 1;
}
