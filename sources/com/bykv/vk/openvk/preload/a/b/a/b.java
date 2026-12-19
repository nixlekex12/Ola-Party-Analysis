package com.bykv.vk.openvk.preload.a.b.a;

import com.bykv.vk.openvk.preload.a.t;
import com.bykv.vk.openvk.preload.a.u;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class b implements u {
    private final com.bykv.vk.openvk.preload.a.b.c a;

    static final class a<E> extends t<Collection<E>> {
        private final t<E> a;
        private final com.bykv.vk.openvk.preload.a.b.i<? extends Collection<E>> b;

        public a(com.bykv.vk.openvk.preload.a.f r2, Type r3, t<E> r4, com.bykv.vk.openvk.preload.a.b.i<? extends Collection<E>> r5) {
            this.a = new m(r2, r4, r3);
            this.b = r5;
        }

        @Override // com.bykv.vk.openvk.preload.a.t
        public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a r3) throws IOException {
            if (r3.f() != com.bykv.vk.openvk.preload.a.d.b.i) goto L6;
            r3.k();
            return null;
        L6:
            Collection<E> r0 = this.b.a();
            r3.a();
        L8:
            if (r3.e() == false) goto L10;
            r0.add(this.a.a(r3));
            goto L8
        L10:
            r3.b();
            return r0;
        }

        @Override // com.bykv.vk.openvk.preload.a.t
        public final /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c r3, Object r4) throws IOException {
            Collection r5 = (Collection) r4;
            if (r5 != null) goto L6;
            r3.e();
            return;
        L6:
            r3.a();
            Iterator<E> r6 = r5.iterator();
        L8:
            if (r6.hasNext() == false) goto L10;
            E r0 = r6.next();
            this.a.a(r3, r0);
            goto L8
        L10:
            r3.b();
        }
    }

    public b(com.bykv.vk.openvk.preload.a.b.c r1) {
        this.a = r1;
    }

    @Override // com.bykv.vk.openvk.preload.a.u
    public final <T> t<T> a(com.bykv.vk.openvk.preload.a.f r4, com.bykv.vk.openvk.preload.a.c.a<T> r5) {
        Type r0 = r5.c;
        Class<? super T> r1 = r5.b;
        if (Collection.class.isAssignableFrom(r1) == true) goto L6;
        return null;
    L6:
        Type r2 = com.bykv.vk.openvk.preload.a.b.b.a(r0, r1);
        return new a(r4, r2, r4.a(com.bykv.vk.openvk.preload.a.c.a.a(r2)), this.a.a(r5));
    }
}
