package com.yy.base.event.kvo.helper;

import androidx.annotation.NonNull;
import com.yy.base.event.core.helper.c;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.event.kvo.e;
import com.yy.base.event.kvo.map.s;
import com.yy.base.logger.m;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public class b {
    private static ConcurrentHashMap<Class<?>, ConcurrentHashMap<Class<?>, ArrayList<C0805b>>> a;
    private static ConcurrentHashMap<Class<? extends e>, HashMap<String, a>> b;

    public static class a {
        public Field a;
        public KvoFieldAnnotation b;
        public com.yy.base.event.core.a c;

        public a() {
        }
    }

    /* JADX INFO: renamed from: com.yy.base.event.kvo.helper.b$b, reason: collision with other inner class name */
    public static class C0805b {
        public Method a;
        public KvoMethodAnnotation b;

        public C0805b() {
        }
    }

    static {
        a = new ConcurrentHashMap();
        b = new ConcurrentHashMap();
    }

    private static com.yy.base.event.core.a a(@NonNull String r1, @NonNull Field r2) {
        Class<?> r3 = r2.getType();
        if (com.yy.base.event.kvo.list.a.class.isAssignableFrom(r3) == false) goto L6;
        int r4 = 196608;
    L13:
        return new com.yy.base.event.core.a(r1, r4);
    L6:
        if (s.class.isAssignableFrom(r3) == false) goto L8;
    L11:
        r4 = 65536;
        goto L13
    L8:
        if (com.yy.base.event.kvo.set.b.class.isAssignableFrom(r3) == true) goto L11;
        r4 = 0;
        goto L13
    }

    private static HashMap<String, a> b(@NonNull Class<? extends e> r7) {
        HashMap<String, a> r0 = new HashMap();
        Iterator<Field> r1 = c.d(r7).iterator();
    L4:
        if (r1.hasNext() == false) goto L14;
        Field r2 = r1.next();
        KvoFieldAnnotation r3 = (KvoFieldAnnotation) r2.getAnnotation(KvoFieldAnnotation.class);
        if (r3 == null) goto L4;
        a r4 = r0.get(r3.name());
        if (r4 == null) goto L9;
        m.w("KvoEvent", "two field in sub class and superclass has the same annotation name in souceclass : " + r7.getSimpleName() + "; we will only pick the field in subclass, field name : " + r3.name() + "; superclass : " + r2.getDeclaringClass().getSimpleName() + "; subclass : " + r4.a.getDeclaringClass().getSimpleName(), new Object[0]);
        goto L4
    L9:
        a r5 = new a();
        r5.a = r2;
        r5.b = r3;
        r5.c = a(r3.name(), r2);
        if (r2.isAccessible() == true) goto L12;
        r2.setAccessible(true);
    L12:
        r0.put(r3.name(), r5);
        goto L4
    L14:
        return r0;
    }

    @NonNull
    public static ArrayList<C0805b> c(@NonNull e r3, @NonNull Object r4) {
        Class<?> r5 = r4.getClass();
        Class<?> r0 = r3.getClass();
        ConcurrentHashMap<Class<?>, ArrayList<C0805b>> r1 = a.get(r5);
        if (r1 != null) goto L13;
        monitor-enter(r5);
        r1 = a.get(r5);     // Catch: Throwable -> L10
        if (r1 != null) goto L8;
        r1 = new ConcurrentHashMap();     // Catch: Throwable -> L10
        a.put(r5, r1);     // Catch: Throwable -> L10
    L8:
        monitor-exit(r5);     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    L13:
        ArrayList<C0805b> r2 = r1.get(r0);
        if (r2 == null) goto L16;
        return r2;
    L16:
        monitor-enter(r0);
        ArrayList<C0805b> r6 = r1.get(r0);     // Catch: Throwable -> L24
        if (r6 == null) goto L21;
        monitor-exit(r0);     // Catch: Throwable -> L24
        return r6;
    L21:
        ArrayList<C0805b> r7 = d(r3, r5, r0);     // Catch: Throwable -> L24
        r1.put(r0, r7);     // Catch: Throwable -> L24
        monitor-exit(r0);     // Catch: Throwable -> L24
        return r7;
    L24:
        th = move-exception;
        throw th;
    }

    @NonNull
    private static ArrayList<C0805b> d(@NonNull e r7, @NonNull Class<?> r8, @NonNull Class<?> r9) {
        ArrayList<C0805b> r0 = new ArrayList();
        List<Method> r10 = c.e(r8);
        HashMap r1 = new HashMap();
        Iterator<Method> r11 = r10.iterator();
    L4:
        if (r11.hasNext() == false) goto L22;
        Method r2 = r11.next();
        KvoMethodAnnotation r3 = (KvoMethodAnnotation) r2.getAnnotation(KvoMethodAnnotation.class);
        if (r3 == null) goto L4;
        if (r3.sourceClass().isAssignableFrom(r9) == false) goto L4;
        String r4 = r3.name();
        if (r7.declaredKvoField(r4) == null) goto L4;
        Method r5 = (Method) r1.get(r4);
        if (r5 == null) goto L19;
        if (r5.getName().equals(r2.getName()) == true) goto L4;
    L19:
        if (r2.isAccessible() == true) goto L21;
        r2.setAccessible(true);
    L21:
        C0805b r6 = new C0805b();
        r6.a = r2;
        r6.b = r3;
        r0.add(r6);
        r1.put(r4, r2);
        goto L4
    L22:
        return r0;
    }

    @NonNull
    public static HashMap<String, a> e(@NonNull Class<? extends e> r2) {
        HashMap<String, a> r0 = b.get(r2);
        if (r0 == null) goto L5;
        return r0;
    L5:
        monitor-enter(r2);
        HashMap<String, a> r1 = b.get(r2);     // Catch: Throwable -> L13
        if (r1 == null) goto L10;
        monitor-exit(r2);     // Catch: Throwable -> L13
        return r1;
    L10:
        HashMap<String, a> r3 = b(r2);     // Catch: Throwable -> L13
        b.put(r2, r3);     // Catch: Throwable -> L13
        monitor-exit(r2);     // Catch: Throwable -> L13
        return r3;
    L13:
        th = move-exception;
        throw th;
    }
}
