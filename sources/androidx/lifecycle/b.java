package androidx.lifecycle;

import androidx.annotation.Nullable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
final class b {
    static b c;
    private final Map<Class<?>, a> a;
    private final Map<Class<?>, Boolean> b;

    @Deprecated
    static class a {
        final Map<Lifecycle.Event, List<C0066b>> a;
        final Map<C0066b, Lifecycle.Event> b;

        a(Map<C0066b, Lifecycle.Event> r5) {
            this.b = r5;
            this.a = new HashMap();
            Iterator<Map.Entry<C0066b, Lifecycle.Event>> r6 = r5.entrySet().iterator();
        L4:
            if (r6.hasNext() == false) goto L9;
            Map.Entry<C0066b, Lifecycle.Event> r0 = r6.next();
            Lifecycle.Event r1 = r0.getValue();
            List<C0066b> r2 = this.a.get(r1);
            if (r2 != null) goto L8;
            r2 = new ArrayList();
            this.a.put(r1, r2);
        L8:
            r2.add(r0.getKey());
            goto L4
        }

        private static void b(List<C0066b> r2, n r3, Lifecycle.Event r4, Object r5) {
            if (r2 == null) goto L6;
            int r0 = r2.size() - 1;
        L4:
            if (r0 < 0) goto L8;
            r2.get(r0).a(r3, r4, r5);
            r0 = r0 - 1;
            goto L4
        L8:
            return;
        }

        void a(n r3, Lifecycle.Event r4, Object r5) {
            b(this.a.get(r4), r3, r4, r5);
            b(this.a.get(Lifecycle.Event.ON_ANY), r3, r4, r5);
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.b$b, reason: collision with other inner class name */
    @Deprecated
    static final class C0066b {
        final int a;
        final Method b;

        C0066b(int r1, Method r2) {
            this.a = r1;
            this.b = r2;
            r2.setAccessible(true);
        }

        void a(n r5, Lifecycle.Event r6, Object r7) {
            int r0 = this.a;     // Catch: IllegalAccessException -> L13 InvocationTargetException -> L16
            if (r0 != 0) goto L5;
            this.b.invoke(r7, new Object[0]);     // Catch: IllegalAccessException -> L13 InvocationTargetException -> L16
            return;
        L5:
            if (r0 != 1) goto L7;
            this.b.invoke(r7, new Object[]{r5});     // Catch: IllegalAccessException -> L13 InvocationTargetException -> L16
            return;
        L7:
            if (r0 != 2) goto L20;
            this.b.invoke(r7, new Object[]{r5, r6});     // Catch: IllegalAccessException -> L13 InvocationTargetException -> L16
            return;
        L20:
            return;
        L13:
            e = move-exception;
            throw new RuntimeException(e);
        L16:
            e = move-exception;
            throw new RuntimeException("Failed to call observer method", e.getCause());
        }

        public boolean equals(Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof C0066b) == true) goto L8;
            return false;
        L8:
            C0066b r6 = (C0066b) r5;
            if (this.a == r6.a) goto L11;
        L13:
            return false;
        L11:
            if (this.b.getName().equals(r6.b.getName()) == false) goto L13;
            return true;
        }

        public int hashCode() {
            return (this.a * 31) + this.b.getName().hashCode();
        }
    }

    static {
        c = new b();
    }

    b() {
        this.a = new HashMap();
        this.b = new HashMap();
    }

    private a a(Class<?> r12, @Nullable Method[] r13) {
        Class<? super Object> r0 = r12.getSuperclass();
        HashMap r1 = new HashMap();
        if (r0 == null) goto L7;
        a r2 = c(r0);
        if (r2 == null) goto L7;
        r1.putAll(r2.b);
    L7:
        Class<?>[] r3 = r12.getInterfaces();
        int r4 = r3.length;
        int r5 = 0;
    L8:
        if (r5 >= r4) goto L14;
        Iterator<Map.Entry<C0066b, Lifecycle.Event>> r6 = c(r3[r5]).b.entrySet().iterator();
    L11:
        if (r6.hasNext() == false) goto L13;
        Map.Entry<C0066b, Lifecycle.Event> r7 = r6.next();
        e(r1, r7.getKey(), r7.getValue(), r12);
        goto L11
    L13:
        r5 = r5 + 1;
        goto L8
    L14:
        if (r13 != null) goto L17;
        r13 = b(r12);
    L17:
        int r8 = r13.length;
        int r9 = 0;
        boolean r10 = false;
    L18:
        if (r9 >= r8) goto L47;
        Method r11 = r13[r9];
        OnLifecycleEvent r14 = (OnLifecycleEvent) r11.getAnnotation(OnLifecycleEvent.class);
        if (r14 == null) goto L44;
        Class<?>[] r15 = r11.getParameterTypes();
        if (r15.length > 0) goto L25;
        int r16 = 0;
    L30:
        Lifecycle.Event r17 = r14.value();
        if (r15.length <= 1) goto L42;
        if (r15[1].isAssignableFrom(Lifecycle.Event.class) == false) goto L40;
        if (r17 != Lifecycle.Event.ON_ANY) goto L38;
        r16 = 2;
        goto L42
    L38:
        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
    L40:
        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
    L42:
        if (r15.length > 2) goto L46;
        e(r1, new C0066b(r16, r11), r17, r12);
        r10 = true;
        goto L44
    L46:
        throw new IllegalArgumentException("cannot have more than 2 params");
    L25:
        if (r15[0].isAssignableFrom(n.class) == false) goto L28;
        r16 = 1;
        goto L30
    L28:
        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
    L44:
        r9 = r9 + 1;
        goto L18
    L47:
        a r18 = new a(r1);
        this.a.put(r12, r18);
        this.b.put(r12, Boolean.valueOf(r10));
        return r18;
    }

    private Method[] b(Class<?> r3) {
        return r3.getDeclaredMethods();
    L4:
        e = move-exception;
        throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e);
    }

    private void e(Map<C0066b, Lifecycle.Event> r4, C0066b r5, Lifecycle.Event r6, Class<?> r7) {
        Lifecycle.Event r0 = r4.get(r5);
        if (r0 == null) goto L8;
        if (r6 == r0) goto L8;
        throw new IllegalArgumentException("Method " + r5.b.getName() + " in " + r7.getName() + " already declared with different @OnLifecycleEvent value: previous value " + r0 + ", new value " + r6);
    L8:
        if (r0 != null) goto L11;
        r4.put(r5, r6);
        return;
    }

    a c(Class<?> r2) {
        a r0 = this.a.get(r2);
        if (r0 == null) goto L6;
        return r0;
    L6:
        return a(r2, null);
    }

    boolean d(Class<?> r7) {
        Boolean r0 = this.b.get(r7);
        if (r0 != null) goto L5;
        Method[] r1 = b(r7);
        int r2 = r1.length;
        int r3 = 0;
    L7:
        if (r3 >= r2) goto L13;
        if (((OnLifecycleEvent) r1[r3].getAnnotation(OnLifecycleEvent.class)) != null) goto L10;
        r3 = r3 + 1;
        goto L7
    L10:
        a(r7, r1);
        return true;
    L13:
        this.b.put(r7, Boolean.FALSE);
        return false;
    L5:
        return r0.booleanValue();
    }
}
