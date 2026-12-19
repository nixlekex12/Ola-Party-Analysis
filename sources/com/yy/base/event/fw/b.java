package com.yy.base.event.fw;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.base.event.core.c;
import com.yy.base.event.core.d;
import com.yy.base.event.core.g;
import com.yy.base.event.core.i;
import com.yy.base.logger.m;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public class b {
    private static final c a = null;
    private static ConcurrentHashMap<Class<?>, ArrayList<C0804b>> b;
    private static ConcurrentHashMap<FWEventActionKey, com.yy.base.event.core.a> c;

    static /* synthetic */ class a {
    }

    /* JADX INFO: renamed from: com.yy.base.event.fw.b$b, reason: collision with other inner class name */
    private static class C0804b {
        public Method a;
        public FWEventAnnotation b;

        private C0804b() {
        }

        /* synthetic */ C0804b(a r1) {
            this();
        }
    }

    static {
        a = new c();
        b = new ConcurrentHashMap();
        c = new ConcurrentHashMap();
    }

    public static /* synthetic */ void a(Object r0, FWEventActionKey r1, Object[] r2) {
        k(r0, r1, r2);
    }

    public static void b(@NonNull Object r5) {
        Iterator<C0804b> r0 = j(r5).iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        C0804b r1 = r0.next();
        a.addBinding(h(r1.b.name()), g(r1.b, r5, r1.a));
        goto L4
    }

    public static void c(@NonNull Object r5) {
        Iterator<C0804b> r0 = j(r5).iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        C0804b r1 = r0.next();
        a.removeBinding(h(r1.b.name()), g(r1.b, r5, r1.a));
        goto L4
    }

    public static void d(@NonNull Object r3, @NonNull Method r4) {
        FWEventAnnotation r0 = (FWEventAnnotation) r4.getAnnotation(FWEventAnnotation.class);
        if (r0 == null) goto L6;
        a.addBinding(h(r0.name()), g(r0, r3, r4));
        return;
    }

    public static void e(@NonNull Object r4, @NonNull String r5) {
        d(r4, r4.getClass().getMethod(r5, new Class[]{d.class}));     // Catch: Throwable -> L5
        return;
    L5:
        m.d("FWEvent", "bind event failed no method : " + r5 + " in " + r4.toString(), new Object[0]);
    }

    private static d f(@Nullable Object r2, @NonNull FWEventActionKey r3) {
        return new d(new i(r2), h(r3), false);
    }

    private static g g(@NonNull FWEventAnnotation r7, @NonNull Object r8, @NonNull Method r9) {
        return new g(r8, r9, com.yy.base.event.core.helper.b.c(r7.thread()), r7.priority(), r7.flag());
    }

    @NonNull
    private static com.yy.base.event.core.a h(@NonNull FWEventActionKey r2) {
        com.yy.base.event.core.a r0 = c.get(r2);
        if (r0 == null) goto L5;
        return r0;
    L5:
        monitor-enter(r2);
        com.yy.base.event.core.a r1 = c.get(r2);     // Catch: Throwable -> L17
        if (r1 == null) goto L11;
        monitor-exit(r2);     // Catch: Throwable -> L17
        return r1;
    L11:
        if (r2.sticky == false) goto L13;
        int r3 = 1;
    L14:
        com.yy.base.event.core.a r4 = new com.yy.base.event.core.a(r2, r3);     // Catch: Throwable -> L17
        c.put(r2, r4);     // Catch: Throwable -> L17
        monitor-exit(r2);     // Catch: Throwable -> L17
        return r4;
    L13:
        r3 = 0;
    L17:
        th = move-exception;
        throw th;
    }

    @NonNull
    private static ArrayList<C0804b> i(@NonNull Class<?> r6) {
        ArrayList<C0804b> r0 = new ArrayList();
        List<Method> r7 = com.yy.base.event.core.helper.c.e(r6);
        HashMap r1 = new HashMap();
        Iterator<Method> r8 = r7.iterator();
    L4:
        if (r8.hasNext() == false) goto L17;
        Method r2 = r8.next();
        FWEventAnnotation r3 = (FWEventAnnotation) r2.getAnnotation(FWEventAnnotation.class);
        if (r3 == null) goto L4;
        Method r4 = (Method) r1.get(r3.name());
        if (r4 == null) goto L14;
        if (r4.getName().equals(r2.getName()) == true) goto L4;
    L14:
        if (r2.isAccessible() == true) goto L16;
        r2.setAccessible(true);
    L16:
        C0804b r5 = new C0804b(null);
        r5.a = r2;
        r5.b = r3;
        r0.add(r5);
        r1.put(r3.name(), r2);
        goto L4
    L17:
        return r0;
    }

    @NonNull
    private static ArrayList<C0804b> j(@NonNull Object r2) {
        Class<?> r3 = r2.getClass();
        ArrayList<C0804b> r0 = b.get(r3);
        if (r0 == null) goto L5;
        return r0;
    L5:
        monitor-enter(r3);
        ArrayList<C0804b> r1 = b.get(r3);     // Catch: Throwable -> L13
        if (r1 == null) goto L10;
        monitor-exit(r3);     // Catch: Throwable -> L13
        return r1;
    L10:
        ArrayList<C0804b> r4 = i(r3);     // Catch: Throwable -> L13
        b.put(r3, r4);     // Catch: Throwable -> L13
        monitor-exit(r3);     // Catch: Throwable -> L13
        return r4;
    L13:
        th = move-exception;
        throw th;
    }

    private static /* synthetic */ void k(Object r0, FWEventActionKey r1, Object[] r2) {
        l(r0, r1, r2);
    }

    public static void l(@Nullable Object r0, @NonNull FWEventActionKey r1, @Nullable Object... r2) {
        d r3 = f(r0, r1);
        r3.a(r2);
        a.notifyEvent(r3);
    }

    public static void m(int r1, @Nullable final Object r2, @NonNull final FWEventActionKey r3, @Nullable final Object... r4) {
        com.yy.base.thread.c.e(r1, new com.yy.base.event.fw.a(r2, r3, r4));
    }
}
