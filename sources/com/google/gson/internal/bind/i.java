package com.google.gson.internal.bind;

import com.google.gson.JsonSyntaxException;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.internal.C$Gson$Types;
import com.google.gson.r;
import com.google.gson.s;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class i implements s {
    private final com.google.gson.internal.b a;
    private final com.google.gson.d b;
    private final com.google.gson.internal.c c;
    private final d d;
    private final com.google.gson.internal.reflect.b f;

    class a extends c {
        final /* synthetic */ Field d;
        final /* synthetic */ boolean e;
        final /* synthetic */ r f;
        final /* synthetic */ com.google.gson.e g;
        final /* synthetic */ com.google.gson.reflect.a h;
        final /* synthetic */ boolean i;
        final /* synthetic */ i j;

        a(i r1, String r2, boolean r3, boolean r4, Field r5, boolean r6, r r7, com.google.gson.e r8, com.google.gson.reflect.a r9, boolean r10) {
            this.j = r1;
            this.d = r5;
            this.e = r6;
            this.f = r7;
            this.g = r8;
            this.h = r9;
            this.i = r10;
            super(r2, r3, r4);
        }

        @Override // com.google.gson.internal.bind.i.c
        void a(com.google.gson.stream.a r2, Object r3) throws IOException, IllegalAccessException {
            Object r4 = this.f.read(r2);
            if (r4 == null) goto L5;
        L6:
            this.d.set(r3, r4);
            return;
        L5:
            if (this.i == false) goto L6;
        }

        @Override // com.google.gson.internal.bind.i.c
        void b(com.google.gson.stream.b r5, Object r6) throws IOException, IllegalAccessException {
            Object r7 = this.d.get(r6);
            if (this.e == false) goto L5;
            r r0 = this.f;
        L6:
            r0.write(r5, r7);
            return;
        L5:
            r0 = new m(this.g, this.f, this.h.getType());
            goto L6
        }

        @Override // com.google.gson.internal.bind.i.c
        public boolean c(Object r3) throws IOException, IllegalAccessException {
            if (this.b == true) goto L6;
            return false;
        L6:
            if (this.d.get(r3) == r3) goto L9;
            return true;
        L9:
            return false;
        }
    }

    public static final class b<T> extends r<T> {
        private final com.google.gson.internal.f<T> a;
        private final Map<String, c> b;

        b(com.google.gson.internal.f<T> r1, Map<String, c> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.google.gson.r
        public T read(com.google.gson.stream.a r4) throws IOException {
            if (r4.R() != JsonToken.NULL) goto L6;
            r4.C();
            return null;
        L6:
            T r0 = this.a.construct();
            r4.b();     // Catch: IllegalAccessException -> L20 IllegalStateException -> L23
        L8:
            if (r4.j() == false) goto L18;
            String r1 = r4.w();     // Catch: IllegalAccessException -> L20 IllegalStateException -> L23
            c r2 = this.b.get(r1);     // Catch: IllegalAccessException -> L20 IllegalStateException -> L23
            if (r2 == null) goto L16;
            if (r2.c == false) goto L16;
            r2.a(r4, r0);     // Catch: IllegalAccessException -> L20 IllegalStateException -> L23
        L16:
            r4.h0();     // Catch: IllegalAccessException -> L20 IllegalStateException -> L23
            goto L8
        L18:
            r4.h();
            return r0;
        L20:
            e = move-exception;
            throw new AssertionError(e);
        L23:
            e = move-exception;
            throw new JsonSyntaxException(e);
        }

        @Override // com.google.gson.r
        public void write(com.google.gson.stream.b r4, T r5) throws IOException {
            if (r5 != null) goto L5;
            r4.p();
            return;
        L5:
            r4.d();
            Iterator<c> r0 = this.b.values().iterator();     // Catch: IllegalAccessException -> L15
        L8:
            if (r0.hasNext() == false) goto L13;
            c r1 = r0.next();     // Catch: IllegalAccessException -> L15
            if (r1.c(r5) == false) goto L8;
            r4.m(r1.a);     // Catch: IllegalAccessException -> L15
            r1.b(r4, r5);     // Catch: IllegalAccessException -> L15
            goto L8
        L13:
            r4.h();
            return;
        L15:
            e = move-exception;
            throw new AssertionError(e);
        }
    }

    static abstract class c {
        final String a;
        final boolean b;
        final boolean c;

        protected c(String r1, boolean r2, boolean r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        abstract void a(com.google.gson.stream.a r1, Object r2) throws IOException, IllegalAccessException;

        abstract void b(com.google.gson.stream.b r1, Object r2) throws IOException, IllegalAccessException;

        abstract boolean c(Object r1) throws IOException, IllegalAccessException;
    }

    public i(com.google.gson.internal.b r2, com.google.gson.d r3, com.google.gson.internal.c r4, d r5) {
        this.f = com.google.gson.internal.reflect.b.a();
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
    }

    private c a(com.google.gson.e r14, Field r15, String r16, com.google.gson.reflect.a<?> r17, boolean r18, boolean r19) {
        boolean r10 = com.google.gson.internal.h.a(r17.getRawType());
        JsonAdapter r0 = (JsonAdapter) r15.getAnnotation(JsonAdapter.class);
        if (r0 == null) goto L5;
        r<?> r1 = this.d.a(this.a, r14, r17, r0);
    L6:
        if (r1 == null) goto L8;
        boolean r6 = true;
    L9:
        if (r1 != null) goto L12;
        r1 = r14.n(r17);
    L12:
        return new a(this, r16, r18, r19, r15, r6, r1, r14, r17, r10);
    L8:
        r6 = false;
        goto L9
    L5:
        r1 = null;
        goto L6
    }

    static boolean c(Field r1, boolean r2, com.google.gson.internal.c r3) {
        if (r3.c(r1.getType(), r2) == false) goto L5;
    L7:
        return false;
    L5:
        if (r3.g(r1, r2) == true) goto L7;
        return true;
    }

    private Map<String, c> d(com.google.gson.e r24, com.google.gson.reflect.a<?> r25, Class<?> r26) {
        LinkedHashMap r8 = new LinkedHashMap();
        if (r26.isInterface() == false) goto L5;
        return r8;
    L5:
        Type r9 = r25.getType();
        com.google.gson.reflect.a<?> r10 = r25;
        Class<?> r11 = r26;
    L7:
        if (r11 == Object.class) goto L31;
        Field[] r12 = r11.getDeclaredFields();
        int r13 = r12.length;
        boolean r14 = false;
        int r15 = 0;
    L9:
        if (r15 >= r13) goto L30;
        Field r6 = r12[r15];
        boolean r0 = b(r6, true);
        boolean r16 = b(r6, r14);
        if (r0 == true) goto L14;
        if (r16 == true) goto L14;
    L27:
        r15 = r15 + 1;
        r14 = false;
    L14:
        this.f.b(r6);
        Type r17 = C$Gson$Types.resolve(r10.getType(), r11, r6.getGenericType());
        List<String> r5 = e(r6);
        int r4 = r5.size();
        c r3 = null;
        int r2 = 0;
    L15:
        if (r2 >= r4) goto L25;
        String r1 = r5.get(r2);
        if (r2 == 0) goto L19;
        boolean r18 = false;
    L20:
        int r20 = r2;
        c r19 = r3;
        int r21 = r4;
        List<String> r110 = r5;
        Field r22 = r6;
        c r7 = (c) r8.put(r1, a(r24, r6, r1, com.google.gson.reflect.a.get(r17), r18, r16));
        if (r19 != null) goto L23;
        r3 = r7;
    L24:
        r2 = r20 + 1;
        r0 = r18;
        r5 = r110;
        r4 = r21;
        r6 = r22;
        goto L15
    L23:
        r3 = r19;
        goto L24
    L19:
        r18 = r0;
        goto L20
    L25:
        c r111 = r3;
        if (r111 == null) goto L27;
        throw new IllegalArgumentException(r9 + " declares multiple JSON fields named " + r111.a);
    L30:
        r10 = com.google.gson.reflect.a.get(C$Gson$Types.resolve(r10.getType(), r11, r11.getGenericSuperclass()));
        r11 = r10.getRawType();
        goto L7
    L31:
        return r8;
    }

    private List<String> e(Field r5) {
        SerializedName r0 = (SerializedName) r5.getAnnotation(SerializedName.class);
        if (r0 == null) goto L5;
        String r6 = r0.value();
        String[] r1 = r0.alternate();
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
        return Collections.singletonList(this.b.translateName(r5));
    }

    public boolean b(Field r2, boolean r3) {
        return c(r2, r3, this.c);
    }

    @Override // com.google.gson.s
    public <T> r<T> create(com.google.gson.e r4, com.google.gson.reflect.a<T> r5) {
        Class<? super T> r0 = r5.getRawType();
        if (Object.class.isAssignableFrom(r0) == true) goto L7;
        return null;
    L7:
        return new b(this.a.a(r5), d(r4, r5, r0));
    }
}
