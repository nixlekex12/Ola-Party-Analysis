package com.bykv.vk.openvk.preload.a.b.a;

import com.bykv.vk.openvk.preload.a.t;
import com.bykv.vk.openvk.preload.a.u;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class h extends t<Object> {
    public static final u a = null;
    private final com.bykv.vk.openvk.preload.a.f b;

    /* JADX INFO: renamed from: com.bykv.vk.openvk.preload.a.b.a.h$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[com.bykv.vk.openvk.preload.a.d.b.values().length];
            a = r0;
            r0[com.bykv.vk.openvk.preload.a.d.b.a.ordinal()] = 1;     // Catch: NoSuchFieldError -> L10
        L16:
            a[com.bykv.vk.openvk.preload.a.d.b.c.ordinal()] = 2;     // Catch: NoSuchFieldError -> L11
        L20:
            a[com.bykv.vk.openvk.preload.a.d.b.f.ordinal()] = 3;     // Catch: NoSuchFieldError -> L12
        L26:
            a[com.bykv.vk.openvk.preload.a.d.b.g.ordinal()] = 4;     // Catch: NoSuchFieldError -> L13
        L18:
            a[com.bykv.vk.openvk.preload.a.d.b.h.ordinal()] = 5;     // Catch: NoSuchFieldError -> L14
        L22:
            a[com.bykv.vk.openvk.preload.a.d.b.i.ordinal()] = 6;     // Catch: NoSuchFieldError -> L15
            return;
        }
    }

    static {
        a = new AnonymousClass1();
    }

    h(com.bykv.vk.openvk.preload.a.f r1) {
        this.b = r1;
    }

    @Override // com.bykv.vk.openvk.preload.a.t
    public final Object a(com.bykv.vk.openvk.preload.a.d.a r4) throws IOException {
        com.bykv.vk.openvk.preload.a.d.b r0 = r4.f();
        switch(AnonymousClass2.a[r0.ordinal()]) {
            case 1: goto L20;
            case 2: goto L14;
            case 3: goto L13;
            case 4: goto L11;
            case 5: goto L9;
            case 6: goto L6;
            default: goto L5;
        };
    L6:
        r4.k();
        return null;
    L14:
        com.bykv.vk.openvk.preload.a.b.h r1 = new com.bykv.vk.openvk.preload.a.b.h();
        r4.c();
    L16:
        if (r4.e() == false) goto L18;
        r1.put(r4.h(), a(r4));
        goto L16
    L18:
        r4.d();
        return r1;
    L20:
        ArrayList r2 = new ArrayList();
        r4.a();
    L22:
        if (r4.e() == false) goto L24;
        r2.add(a(r4));
        goto L22
    L24:
        r4.b();
        return r2;
    L5:
        throw new IllegalStateException();
    L9:
        return Boolean.valueOf(r4.j());
    L11:
        return Double.valueOf(r4.l());
    L13:
        return r4.i();
    }

    @Override // com.bykv.vk.openvk.preload.a.t
    public final void a(com.bykv.vk.openvk.preload.a.d.c r3, Object r4) throws IOException {
        if (r4 != null) goto L5;
        r3.e();
        return;
    L5:
        t r0 = this.b.a(r4.getClass());
        if ((r0 instanceof h) == false) goto L9;
        r3.c();
        r3.d();
        return;
    L9:
        r0.a(r3, r4);
    }
}
