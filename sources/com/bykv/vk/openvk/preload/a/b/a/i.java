package com.bykv.vk.openvk.preload.a.b.a;

import com.bykv.vk.openvk.preload.a.r;
import com.bykv.vk.openvk.preload.a.t;
import com.bykv.vk.openvk.preload.a.u;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class i implements u {
    private final com.bykv.vk.openvk.preload.a.b.c a;
    private final com.bykv.vk.openvk.preload.a.e b;
    private final com.bykv.vk.openvk.preload.a.b.d c;
    private final d d;
    private final com.bykv.vk.openvk.preload.a.b.b.b e;

    public static final class a<T> extends t<T> {
        private final com.bykv.vk.openvk.preload.a.b.i<T> a;
        private final Map<String, b> b;

        a(com.bykv.vk.openvk.preload.a.b.i<T> r1, Map<String, b> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.bykv.vk.openvk.preload.a.t
        public final T a(com.bykv.vk.openvk.preload.a.d.a r4) throws IOException {
            if (r4.f() != com.bykv.vk.openvk.preload.a.d.b.i) goto L6;
            r4.k();
            return null;
        L6:
            T r0 = this.a.a();
            r4.c();     // Catch: IllegalAccessException -> L20 IllegalStateException -> L23
        L8:
            if (r4.e() == false) goto L18;
            String r1 = r4.h();     // Catch: IllegalAccessException -> L20 IllegalStateException -> L23
            b r2 = this.b.get(r1);     // Catch: IllegalAccessException -> L20 IllegalStateException -> L23
            if (r2 == null) goto L16;
            if (r2.j == false) goto L16;
            r2.a(r4, r0);     // Catch: IllegalAccessException -> L20 IllegalStateException -> L23
        L16:
            r4.o();     // Catch: IllegalAccessException -> L20 IllegalStateException -> L23
            goto L8
        L18:
            r4.d();
            return r0;
        L20:
            e = move-exception;
            throw new AssertionError(e);
        L23:
            e = move-exception;
            throw new r(e);
        }

        @Override // com.bykv.vk.openvk.preload.a.t
        public final void a(com.bykv.vk.openvk.preload.a.d.c r4, T r5) throws IOException {
            if (r5 != null) goto L5;
            r4.e();
            return;
        L5:
            r4.c();
            Iterator<b> r0 = this.b.values().iterator();     // Catch: IllegalAccessException -> L15
        L8:
            if (r0.hasNext() == false) goto L13;
            b r1 = r0.next();     // Catch: IllegalAccessException -> L15
            if (r1.a(r5) == false) goto L8;
            r4.a(r1.h);     // Catch: IllegalAccessException -> L15
            r1.a(r4, r5);     // Catch: IllegalAccessException -> L15
            goto L8
        L13:
            r4.d();
            return;
        L15:
            e = move-exception;
            throw new AssertionError(e);
        }
    }

    static abstract class b {
        final String h;
        final boolean i;
        final boolean j;

        protected b(String r1, boolean r2, boolean r3) {
            this.h = r1;
            this.i = r2;
            this.j = r3;
        }

        abstract void a(com.bykv.vk.openvk.preload.a.d.a r1, Object r2) throws IOException, IllegalAccessException;

        abstract void a(com.bykv.vk.openvk.preload.a.d.c r1, Object r2) throws IOException, IllegalAccessException;

        abstract boolean a(Object r1) throws IOException, IllegalAccessException;
    }

    public i(com.bykv.vk.openvk.preload.a.b.c r2, com.bykv.vk.openvk.preload.a.e r3, com.bykv.vk.openvk.preload.a.b.d r4, d r5) {
        this.e = com.bykv.vk.openvk.preload.a.b.b.b.a();
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
    }

    private List<String> a(Field r5) {
        com.bykv.vk.openvk.preload.a.a.c r0 = (com.bykv.vk.openvk.preload.a.a.c) r5.getAnnotation(com.bykv.vk.openvk.preload.a.a.c.class);
        if (r0 == null) goto L5;
        String r6 = r0.a();
        String[] r1 = r0.b();
        if (r1.length == 0) goto L9;
        ArrayList r2 = new ArrayList(r1.length + 1);
        r2.add(r6);
        int r7 = r1.length;
        int r3 = 0;
    L11:
        if (r3 >= r7) goto L13;
        r2.add(r1[r3]);
        r3 = r3 + 1;
        goto L11
    L13:
        return r2;
    L9:
        return Collections.singletonList(r6);
    L5:
        return Collections.singletonList(this.b.a(r5));
    }

    private Map<String, b> a(final com.bykv.vk.openvk.preload.a.f r33, com.bykv.vk.openvk.preload.a.c.a<?> r34, Class<?> r35) {
        LinkedHashMap r13 = new LinkedHashMap();
        if (r35.isInterface() == false) goto L5;
        return r13;
    L5:
        Type r14 = r34.c;
        Class<?> r10 = r35;
        com.bykv.vk.openvk.preload.a.c.a<?> r15 = r34;
    L7:
        if (r10 == Object.class) goto L46;
        Field[] r9 = r10.getDeclaredFields();
        int r8 = r9.length;
        boolean r7 = false;
        int r6 = 0;
    L9:
        if (r6 >= r8) goto L45;
        final Field r5 = r9[r6];
        boolean r0 = this.a(r5, true);
        final boolean r16 = this.a(r5, r7);
        if (r0 == true) goto L15;
        if (r16 == true) goto L15;
        int r30 = r6;
        int r23 = r8;
        Field[] r31 = r9;
        Class<?> r36 = r10;
        Type r20 = r14;
    L42:
        r6 = r30 + 1;
        final i this = this;
        r15 = r15;
        r10 = r36;
        r14 = r20;
        r8 = r23;
        r9 = r31;
        r7 = false;
    L15:
        this.e.a(r5);
        Type r17 = com.bykv.vk.openvk.preload.a.b.b.a(r15.c, r10, r5.getGenericType());
        List<String> r3 = this.a(r5);
        int r2 = r3.size();
        b r18 = null;
        int r1 = 0;
    L16:
        if (r1 >= r2) goto L40;
        Type r21 = r14;
        final String r19 = r3.get(r1);
        if (r1 == 0) goto L20;
        boolean r110 = false;
    L21:
        final com.bykv.vk.openvk.preload.a.c.a<?> r4 = com.bykv.vk.openvk.preload.a.c.a.a(r17);
        Class<? super Object> r11 = r4.b;
        if ((r11 instanceof Class) == true) goto L24;
    L26:
        boolean r22 = false;
    L27:
        com.bykv.vk.openvk.preload.a.a.b r12 = (com.bykv.vk.openvk.preload.a.a.b) r5.getAnnotation(com.bykv.vk.openvk.preload.a.a.b.class);
        if (r12 == null) goto L30;
        t<?> r24 = d.a(this.a, r33, r4, r12);
    L31:
        if (r24 == null) goto L33;
        boolean r25 = true;
    L34:
        if (r24 != null) goto L36;
        r24 = r33.a(r4);
    L36:
        final t<?> r26 = r24;
        int r27 = r1;
        int r28 = r2;
        List<String> r29 = r3;
        final boolean r32 = r110;
        Field r210 = r5;
        int r37 = r6;
        final boolean r38 = r25;
        int r211 = r8;
        Field[] r39 = r9;
        Class<?> r310 = r10;
        final boolean r111 = r22;
        b r40 = (b) r13.put(r19, new AnonymousClass1(this, r19, r32, r16, r5, r38, r26, r33, r4, r111));
        if (r18 != null) goto L39;
        r18 = r40;
    L39:
        r1 = r27 + 1;
        this = this;
        r10 = r310;
        r0 = r110;
        r14 = r21;
        r8 = r211;
        r2 = r28;
        r3 = r29;
        r5 = r210;
        r6 = r37;
        r9 = r39;
        goto L16
    L33:
        r25 = false;
        goto L34
    L30:
        r24 = null;
        goto L31
    L24:
        if (r11.isPrimitive() == false) goto L26;
        r22 = true;
        goto L27
    L20:
        r110 = r0;
        goto L21
    L40:
        r30 = r6;
        r23 = r8;
        r31 = r9;
        r36 = r10;
        r20 = r14;
        if (r18 == null) goto L42;
        throw new IllegalArgumentException(r20 + " declares multiple JSON fields named " + r18.h);
    L45:
        Class<?> r311 = r10;
        r15 = com.bykv.vk.openvk.preload.a.c.a.a(com.bykv.vk.openvk.preload.a.b.b.a(r15.c, r311, r311.getGenericSuperclass()));
        r10 = r15.b;
        goto L7
    L46:
        return r13;
    }

    private boolean a(Field r9, boolean r10) {
        com.bykv.vk.openvk.preload.a.b.d r0 = this.c;
        if (r0.a(r9.getType()) == false) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L11;
    L54:
        return false;
    L11:
        if ((r0.c & r9.getModifiers()) == 0) goto L14;
    L12:
        boolean r11 = true;
    L52:
        if (r11 == true) goto L54;
        return true;
    L14:
        if (r0.b == (-1.0d)) goto L19;
        if (r0.a((com.bykv.vk.openvk.preload.a.a.d) r9.getAnnotation(com.bykv.vk.openvk.preload.a.a.d.class), (com.bykv.vk.openvk.preload.a.a.e) r9.getAnnotation(com.bykv.vk.openvk.preload.a.a.e.class)) == false) goto L12;
    L19:
        if (r9.isSynthetic() == true) goto L12;
        if (r0.e == false) goto L33;
        com.bykv.vk.openvk.preload.a.a.a r2 = (com.bykv.vk.openvk.preload.a.a.a) r9.getAnnotation(com.bykv.vk.openvk.preload.a.a.a.class);
        if (r2 == null) goto L12;
        if (r10 == false) goto L30;
        if (r2.a() == true) goto L33;
    L30:
        if (r2.b() == false) goto L12;
    L33:
        if (r0.d == true) goto L38;
        if (com.bykv.vk.openvk.preload.a.b.d.c(r9.getType()) == true) goto L12;
    L38:
        if (com.bykv.vk.openvk.preload.a.b.d.b(r9.getType()) == true) goto L12;
        if (r10 == false) goto L42;
        List<com.bykv.vk.openvk.preload.a.b> r12 = r0.f;
    L44:
        if (r12.isEmpty() == true) goto L51;
        new com.bykv.vk.openvk.preload.a.c(r9);
        Iterator<com.bykv.vk.openvk.preload.a.b> r13 = r12.iterator();
    L47:
        if (r13.hasNext() == false) goto L51;
        if (r13.next().a() == false) goto L47;
    L51:
        r11 = false;
        goto L52
    L42:
        r12 = r0.g;
        goto L44
    L5:
        if (r0.a(r10) == true) goto L8;
        r1 = false;
        goto L9
    }

    @Override // com.bykv.vk.openvk.preload.a.u
    public final <T> t<T> a(com.bykv.vk.openvk.preload.a.f r4, com.bykv.vk.openvk.preload.a.c.a<T> r5) {
        Class<? super T> r0 = r5.b;
        if (Object.class.isAssignableFrom(r0) == true) goto L7;
        return null;
    L7:
        return new a(this.a.a(r5), a(r4, r5, r0));
    }
}
