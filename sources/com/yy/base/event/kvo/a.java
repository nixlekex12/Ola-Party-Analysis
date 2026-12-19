package com.yy.base.event.kvo;

import androidx.annotation.NonNull;
import com.yy.base.g;
import com.yy.base.logger.m;
import java.lang.reflect.Method;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    public static void a(@NonNull e r4, @NonNull Object r5, @NonNull String r6) {
        b(r4, r5, r5.getClass().getMethod(r6, new Class[]{b.class}));     // Catch: NoSuchMethodException -> L5
        return;
    L5:
        e = move-exception;
        m.d("KvoEvent", "add kvo binding failed :" + e.toString(), new Object[0]);
        if (g.f == true) goto L10;
        return;
    L10:
        throw new RuntimeException("method " + r6 + " not found in class " + r5.getClass().getName() + ", please check again");
    }

    public static void b(@NonNull e r2, @NonNull Object r3, @NonNull Method r4) {
        KvoMethodAnnotation r0 = (KvoMethodAnnotation) r4.getAnnotation(KvoMethodAnnotation.class);
        if (r0 == null) goto L6;
        r2.addBinding(r2.declaredKvoField(r0.name()).c, g(r0, r3, r4));
        return;
    }

    public static void c(@NonNull e r4, @NonNull Object r5) {
        Iterator<com.yy.base.event.kvo.helper.b.C0805b> r0 = com.yy.base.event.kvo.helper.b.c(r4, r5).iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        com.yy.base.event.kvo.helper.b.C0805b r1 = r0.next();
        KvoMethodAnnotation r2 = r1.b;
        r4.addBinding(r4.declaredKvoField(r2.name()).c, g(r2, r5, r1.a));
        goto L4
    }

    public static void d(@NonNull e r4, @NonNull Object r5, int r6) {
        Iterator<com.yy.base.event.kvo.helper.b.C0805b> r0 = com.yy.base.event.kvo.helper.b.c(r4, r5).iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        com.yy.base.event.kvo.helper.b.C0805b r1 = r0.next();
        KvoMethodAnnotation r2 = r1.b;
        if (r2.flag() != r6) goto L4;
        r4.addBinding(r4.declaredKvoField(r2.name()).c, g(r2, r5, r1.a));
        goto L4
    }

    public static void e(@NonNull e r4, @NonNull Object r5) {
        Iterator<com.yy.base.event.kvo.helper.b.C0805b> r0 = com.yy.base.event.kvo.helper.b.c(r4, r5).iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        com.yy.base.event.kvo.helper.b.C0805b r1 = r0.next();
        KvoMethodAnnotation r2 = r1.b;
        r4.removeBinding(r4.declaredKvoField(r2.name()).c, g(r2, r5, r1.a));
        goto L4
    }

    public static void f(@NonNull e r4, @NonNull Object r5, int r6) {
        Iterator<com.yy.base.event.kvo.helper.b.C0805b> r0 = com.yy.base.event.kvo.helper.b.c(r4, r5).iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        com.yy.base.event.kvo.helper.b.C0805b r1 = r0.next();
        KvoMethodAnnotation r2 = r1.b;
        if (r2.flag() != r6) goto L4;
        r4.removeBinding(r4.declaredKvoField(r2.name()).c, g(r2, r5, r1.a));
        goto L4
    }

    private static com.yy.base.event.core.g g(@NonNull KvoMethodAnnotation r7, @NonNull Object r8, @NonNull Method r9) {
        return new c(r8, r9, com.yy.base.event.core.helper.b.c(r7.thread()), r7.priority(), r7.flag());
    }

    public static void h(@NonNull e r4, @NonNull Object r5, @NonNull String r6) {
        i(r4, r5, r5.getClass().getMethod(r6, new Class[]{b.class}));     // Catch: NoSuchMethodException -> L5
        return;
    L5:
        e = move-exception;
        m.d("KvoEvent", "remove kvo binding failed :" + e.toString(), new Object[0]);
    }

    public static void i(@NonNull e r2, @NonNull Object r3, @NonNull Method r4) {
        KvoMethodAnnotation r0 = (KvoMethodAnnotation) r4.getAnnotation(KvoMethodAnnotation.class);
        if (r0 == null) goto L6;
        r2.removeBinding(r2.declaredKvoField(r0.name()).c, g(r0, r3, r4));
        return;
    }
}
