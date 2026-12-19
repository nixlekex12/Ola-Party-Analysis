package com.google.gson.internal.bind;

import com.google.gson.JsonSyntaxException;
import com.google.gson.internal.C$Gson$Types;
import com.google.gson.o;
import com.google.gson.r;
import com.google.gson.s;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class g implements s {
    private final com.google.gson.internal.b a;
    final boolean b;

    private final class a<K, V> extends r<Map<K, V>> {
        private final r<K> a;
        private final r<V> b;
        private final com.google.gson.internal.f<? extends Map<K, V>> c;
        final /* synthetic */ g d;

        public a(g r1, com.google.gson.e r2, Type r3, r<K> r4, Type r5, r<V> r6, com.google.gson.internal.f<? extends Map<K, V>> r7) {
            this.d = r1;
            this.a = new m(r2, r4, r3);
            this.b = new m(r2, r6, r5);
            this.c = r7;
        }

        private String a(com.google.gson.k r2) {
            if (r2.k() == false) goto L19;
            o r3 = r2.f();
            if (r3.q() == false) goto L9;
            return String.valueOf(r3.n());
        L9:
            if (r3.o() == false) goto L13;
            return Boolean.toString(r3.a());
        L13:
            if (r3.r() == false) goto L17;
            return r3.g();
        L17:
            throw new AssertionError();
        L19:
            if (r2.i() == false) goto L23;
            return "null";
        L23:
            throw new AssertionError();
        }

        public Map<K, V> b(com.google.gson.stream.a r5) throws IOException {
            JsonToken r0 = r5.R();
            if (r0 != JsonToken.NULL) goto L6;
            r5.C();
            return null;
        L6:
            Map<K, V> r1 = this.c.construct();
            if (r0 != JsonToken.BEGIN_ARRAY) goto L17;
            r5.a();
        L10:
            if (r5.j() == false) goto L16;
            r5.a();
            K r2 = this.a.read(r5);
            if (r1.put(r2, this.b.read(r5)) != null) goto L15;
            r5.g();
            goto L10
        L15:
            throw new JsonSyntaxException("duplicate key: " + r2);
        L16:
            r5.g();
        L26:
            return r1;
        L17:
            r5.b();
        L19:
            if (r5.j() == false) goto L25;
            com.google.gson.internal.e.a.a(r5);
            K r3 = this.a.read(r5);
            if (r1.put(r3, this.b.read(r5)) == null) goto L19;
            throw new JsonSyntaxException("duplicate key: " + r3);
        L25:
            r5.h();
            goto L26
        }

        public void c(com.google.gson.stream.b r8, Map<K, V> r9) throws IOException {
            if (r9 != null) goto L6;
            r8.p();
            return;
        L6:
            if (this.d.b == true) goto L13;
            r8.d();
            Iterator<Map.Entry<K, V>> r10 = r9.entrySet().iterator();
        L9:
            if (r10.hasNext() == false) goto L11;
            Map.Entry<K, V> r0 = r10.next();
            r8.m(String.valueOf(r0.getKey()));
            this.b.write(r8, r0.getValue());
            goto L9
        L11:
            r8.h();
            return;
        L13:
            ArrayList r1 = new ArrayList(r9.size());
            ArrayList r2 = new ArrayList(r9.size());
            Iterator<Map.Entry<K, V>> r11 = r9.entrySet().iterator();
            int r3 = 0;
            boolean r4 = false;
        L15:
            if (r11.hasNext() == false) goto L24;
            Map.Entry<K, V> r5 = r11.next();
            com.google.gson.k r6 = this.a.toJsonTree(r5.getKey());
            r1.add(r6);
            r2.add(r5.getValue());
            if (r6.h() == false) goto L19;
        L22:
            boolean r7 = true;
        L23:
            r4 = r4 | r7;
            goto L15
        L19:
            if (r6.j() == true) goto L22;
            r7 = false;
            goto L23
        L24:
            if (r4 == false) goto L29;
            r8.c();
            int r12 = r1.size();
        L26:
            if (r3 >= r12) goto L28;
            r8.c();
            com.google.gson.internal.i.b((com.google.gson.k) r1.get(r3), r8);
            this.b.write(r8, (V) r2.get(r3));
            r8.g();
            r3 = r3 + 1;
            goto L26
        L28:
            r8.g();
            return;
        L29:
            r8.d();
            int r13 = r1.size();
        L30:
            if (r3 >= r13) goto L32;
            r8.m(a((com.google.gson.k) r1.get(r3)));
            this.b.write(r8, (V) r2.get(r3));
            r3 = r3 + 1;
            goto L30
        L32:
            r8.h();
        }

        @Override // com.google.gson.r
        public /* bridge */ /* synthetic */ Object read(com.google.gson.stream.a r1) throws IOException {
            return b(r1);
        }

        @Override // com.google.gson.r
        public /* bridge */ /* synthetic */ void write(com.google.gson.stream.b r1, Object r2) throws IOException {
            c(r1, (Map) r2);
        }
    }

    public g(com.google.gson.internal.b r1, boolean r2) {
        this.a = r1;
        this.b = r2;
    }

    private r<?> a(com.google.gson.e r2, Type r3) {
        if (r3 == Boolean.TYPE) goto L9;
        if (r3 == Boolean.class) goto L9;
        return r2.n(com.google.gson.reflect.a.get(r3));
    L9:
        return n.f;
    }

    @Override // com.google.gson.s
    public <T> r<T> create(com.google.gson.e r12, com.google.gson.reflect.a<T> r13) {
        Type r0 = r13.getType();
        if (Map.class.isAssignableFrom(r13.getRawType()) == true) goto L6;
        return null;
    L6:
        Type[] r1 = C$Gson$Types.getMapKeyAndValueTypes(r0, C$Gson$Types.getRawType(r0));
        r<?> r7 = a(r12, r1[0]);
        r<T> r9 = r12.n(com.google.gson.reflect.a.get(r1[1]));
        com.google.gson.internal.f<T> r10 = this.a.a(r13);
        return new a(this, r12, r1[0], r7, r1[1], r9, r10);
    }
}
