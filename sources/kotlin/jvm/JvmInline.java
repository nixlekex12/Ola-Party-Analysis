package kotlin.jvm;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.SinceKotlin;
import kotlin.annotation.MustBeDocumented;

/* JADX INFO: loaded from: classes10.dex */
@Target({ElementType.TYPE})
@SinceKotlin
@kotlin.annotation.Target
@Retention(RetentionPolicy.RUNTIME)
@kotlin.annotation.Retention
@MustBeDocumented
@Documented
public @interface JvmInline {
}
