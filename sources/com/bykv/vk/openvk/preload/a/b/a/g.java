package com.bykv.vk.openvk.preload.a.b.a;

import com.bykv.vk.openvk.preload.a.p;
import com.bykv.vk.openvk.preload.a.r;
import com.bykv.vk.openvk.preload.a.t;
import com.bykv.vk.openvk.preload.a.u;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class g implements u {
    final boolean a;
    private final com.bykv.vk.openvk.preload.a.b.c b;

    final class a<K, V> extends t<Map<K, V>> {
        final /* synthetic */ g a;
        private final t<K> b;
        private final t<V> c;
        private final com.bykv.vk.openvk.preload.a.b.i<? extends Map<K, V>> d;

        public a(g r1, com.bykv.vk.openvk.preload.a.f r2, Type r3, t<K> r4, Type r5, t<V> r6, com.bykv.vk.openvk.preload.a.b.i<? extends Map<K, V>> r7) {
            this.a = r1;
            this.b = new m(r2, r4, r3);
            this.c = new m(r2, r6, r5);
            this.d = r7;
        }

        @Override // com.bykv.vk.openvk.preload.a.t
        public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a r5) throws IOException {
            com.bykv.vk.openvk.preload.a.d.b r0 = r5.f();
            if (r0 != com.bykv.vk.openvk.preload.a.d.b.i) goto L6;
            r5.k();
            return null;
        L6:
            Map<K, V> r1 = this.d.a();
            if (r0 != com.bykv.vk.openvk.preload.a.d.b.a) goto L17;
            r5.a();
        L10:
            if (r5.e() == false) goto L16;
            r5.a();
            K r2 = this.b.a(r5);
            if (r1.put(r2, this.c.a(r5)) != null) goto L15;
            r5.b();
            goto L10
        L15:
            throw new r("duplicate key: ".concat(String.valueOf(r2)));
        L16:
            r5.b();
        L26:
            return r1;
        L17:
            r5.c();
        L19:
            if (r5.e() == false) goto L25;
            com.bykv.vk.openvk.preload.a.b.f.a.a(r5);
            K r3 = this.b.a(r5);
            if (r1.put(r3, this.c.a(r5)) == null) goto L19;
            throw new r("duplicate key: ".concat(String.valueOf(r3)));
        L25:
            r5.d();
            goto L26
        }

        @Override // com.bykv.vk.openvk.preload.a.t
        public final /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c r8, Object r9) throws IOException {
            Map r10 = (Map) r9;
            if (r10 != null) goto L7;
            r8.e();
            return;
        L7:
            if (this.a.a == true) goto L14;
            r8.c();
            Iterator<Map.Entry<K, V>> r11 = r10.entrySet().iterator();
        L10:
            if (r11.hasNext() == false) goto L12;
            Map.Entry<K, V> r0 = r11.next();
            r8.a(String.valueOf(r0.getKey()));
            this.c.a(r8, r0.getValue());
            goto L10
        L12:
            r8.d();
            return;
        L14:
            ArrayList r1 = new ArrayList(r10.size());
            ArrayList r2 = new ArrayList(r10.size());
            Iterator<Map.Entry<K, V>> r12 = r10.entrySet().iterator();
            int r3 = 0;
            boolean r4 = false;
        L16:
            if (r12.hasNext() == false) goto L25;
            Map.Entry<K, V> r5 = r12.next();
            com.bykv.vk.openvk.preload.a.k r6 = this.b.a(r5.getKey());
            r1.add(r6);
            r2.add(r5.getValue());
            if ((r6 instanceof com.bykv.vk.openvk.preload.a.i) == false) goto L20;
        L23:
            boolean r7 = true;
        L24:
            r4 = r4 | r7;
            goto L16
        L20:
            if ((r6 instanceof com.bykv.vk.openvk.preload.a.n) == true) goto L23;
            r7 = false;
            goto L24
        L25:
            if (r4 == false) goto L31;
            r8.a();
            int r13 = r1.size();
        L27:
            if (r3 >= r13) goto L29;
            r8.a();
            com.bykv.vk.openvk.preload.a.b.k.a((com.bykv.vk.openvk.preload.a.k) r1.get(r3), r8);
            this.c.a(r8, (V) r2.get(r3));
            r8.b();
            r3 = r3 + 1;
            goto L27
        L29:
            r8.b();
            return;
        L31:
            r8.c();
            int r14 = r1.size();
        L32:
            if (r3 >= r14) goto L52;
            com.bykv.vk.openvk.preload.a.k r15 = (com.bykv.vk.openvk.preload.a.k) r1.get(r3);
            if ((r15 instanceof p) == false) goto L47;
            p r16 = r15.g();
            Object r17 = r16.a;
            if ((r17 instanceof Number) == false) goto L39;
            String r18 = String.valueOf(r16.a());
        L49:
            r8.a(r18);
            this.c.a(r8, (V) r2.get(r3));
            r3 = r3 + 1;
            goto L32
        L39:
            if ((r17 instanceof Boolean) == false) goto L42;
            r18 = Boolean.toString(r16.f());
            goto L49
        L42:
            if ((r17 instanceof String) == false) goto L45;
            r18 = r16.b();
            goto L49
        L45:
            throw new AssertionError();
        L47:
            if ((r15 instanceof com.bykv.vk.openvk.preload.a.m) == false) goto L51;
            r18 = "null";
            goto L49
        L51:
            throw new AssertionError();
        L52:
            r8.d();
        }
    }

    public g(com.bykv.vk.openvk.preload.a.b.c r1, boolean r2) {
        this.b = r1;
        this.a = r2;
    }

    @Override // com.bykv.vk.openvk.preload.a.u
    public final <T> t<T> a(com.bykv.vk.openvk.preload.a.f r12, com.bykv.vk.openvk.preload.a.c.a<T> r13) {
        Type r0 = r13.c;
        if (Map.class.isAssignableFrom(r13.b) == true) goto L6;
        return null;
    L6:
        Type[] r1 = com.bykv.vk.openvk.preload.a.b.b.b(r0, com.bykv.vk.openvk.preload.a.b.b.b(r0));
        Type r2 = r1[0];
        if (r2 != Boolean.TYPE) goto L9;
    L12:
        t<Boolean> r3 = n.f;
    L13:
        t<T> r9 = r12.a(com.bykv.vk.openvk.preload.a.c.a.a(r1[1]));
        com.bykv.vk.openvk.preload.a.b.i<T> r10 = this.b.a(r13);
        Type r6 = r1[0];
        return new a(this, r12, r6, r3, r1[1], r9, r10);
    L9:
        if (r2 == Boolean.class) goto L12;
        r3 = r12.a(com.bykv.vk.openvk.preload.a.c.a.a(r2));
        goto L13
    }
}
