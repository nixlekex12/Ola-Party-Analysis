package kotlin.jvm.internal;

import java.util.Arrays;
import java.util.Collections;
import kotlin.SinceKotlin;
import kotlin.reflect.KTypeProjection;

/* JADX INFO: loaded from: classes10.dex */
public class z {
    private static final a0 a = null;
    private static final kotlin.reflect.c[] b = null;

    static {
        a0 r0 = null;
        r0 = (a0) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();     // Catch: Throwable -> L5
    L6:
        if (r0 != null) goto L9;
        r0 = new a0();
    L9:
        a = r0;
        b = new kotlin.reflect.c[0];
    }

    public static kotlin.reflect.g a(FunctionReference r1) {
        return a.a(r1);
    }

    public static kotlin.reflect.c b(Class r1) {
        return a.b(r1);
    }

    @SinceKotlin
    public static kotlin.reflect.f c(Class r2) {
        return a.c(r2, "");
    }

    public static kotlin.reflect.i d(MutablePropertyReference0 r1) {
        return a.d(r1);
    }

    public static kotlin.reflect.j e(MutablePropertyReference1 r1) {
        return a.e(r1);
    }

    public static kotlin.reflect.k f(MutablePropertyReference2 r1) {
        return a.f(r1);
    }

    @SinceKotlin
    public static kotlin.reflect.p g(Class r3) {
        return a.l(b(r3), Collections.emptyList(), true);
    }

    public static kotlin.reflect.m h(PropertyReference0 r1) {
        return a.g(r1);
    }

    public static kotlin.reflect.n i(PropertyReference1 r1) {
        return a.h(r1);
    }

    public static kotlin.reflect.o j(PropertyReference2 r1) {
        return a.i(r1);
    }

    @SinceKotlin
    public static String k(t r1) {
        return a.j(r1);
    }

    @SinceKotlin
    public static String l(Lambda r1) {
        return a.k(r1);
    }

    @SinceKotlin
    public static kotlin.reflect.p m(Class r3) {
        return a.l(b(r3), Collections.emptyList(), false);
    }

    @SinceKotlin
    public static kotlin.reflect.p n(Class r2, KTypeProjection r3) {
        return a.l(b(r2), Collections.singletonList(r3), false);
    }

    @SinceKotlin
    public static kotlin.reflect.p o(Class r3, KTypeProjection r4, KTypeProjection r5) {
        return a.l(b(r3), Arrays.asList(new KTypeProjection[]{r4, r5}), false);
    }
}
