package com.bykv.vk.openvk.preload.a.b.a;

import com.bykv.vk.openvk.preload.a.q;
import com.bykv.vk.openvk.preload.a.t;
import com.bykv.vk.openvk.preload.a.u;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class l<T> extends t<T> {
    final com.bykv.vk.openvk.preload.a.f a;
    private final q<T> b;
    private final com.bykv.vk.openvk.preload.a.j<T> c;
    private final com.bykv.vk.openvk.preload.a.c.a<T> d;
    private final u e;
    private final l<T>.a f;
    private t<T> g;

    final class a {
        final /* synthetic */ l a;

        private a(l r1) {
            this.a = r1;
        }

        /* synthetic */ a(l r1, byte r2) {
            this(r1);
        }
    }

    public l(q<T> r3, com.bykv.vk.openvk.preload.a.j<T> r4, com.bykv.vk.openvk.preload.a.f r5, com.bykv.vk.openvk.preload.a.c.a<T> r6) {
        this.f = new a(this, 0);
        this.b = r3;
        this.c = r4;
        this.a = r5;
        this.d = r6;
        this.e = null;
    }

    private t<T> b() {
        t<T> r0 = this.g;
        if (r0 == null) goto L5;
        return r0;
    L5:
        t<T> r1 = this.a.a(this.e, this.d);
        this.g = r1;
        return r1;
    }

    @Override // com.bykv.vk.openvk.preload.a.t
    public final T a(com.bykv.vk.openvk.preload.a.d.a r2) throws IOException {
        if (this.c != null) goto L7;
        return b().a(r2);
    L7:
        if ((com.bykv.vk.openvk.preload.a.b.k.a(r2) instanceof com.bykv.vk.openvk.preload.a.m) == false) goto L11;
        return null;
    L11:
        return this.c.a();
    }

    @Override // com.bykv.vk.openvk.preload.a.t
    public final void a(com.bykv.vk.openvk.preload.a.d.c r2, T r3) throws IOException {
        q<T> r0 = this.b;
        if (r0 != null) goto L6;
        b().a(r2, r3);
        return;
    L6:
        if (r3 != null) goto L9;
        r2.e();
        return;
    L9:
        com.bykv.vk.openvk.preload.a.b.k.a(r0.a(), r2);
    }
}
