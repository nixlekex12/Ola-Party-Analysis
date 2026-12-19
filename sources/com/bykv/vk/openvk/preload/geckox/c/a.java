package com.bykv.vk.openvk.preload.geckox.c;

import com.bykv.vk.openvk.preload.a.d.c;
import com.bykv.vk.openvk.preload.a.o;
import com.bykv.vk.openvk.preload.a.t;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class a extends t<Boolean> {

    /* JADX INFO: renamed from: com.bykv.vk.openvk.preload.geckox.c.a$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[com.bykv.vk.openvk.preload.a.d.b.values().length];
            a = r0;
            r0[com.bykv.vk.openvk.preload.a.d.b.h.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L10:
            a[com.bykv.vk.openvk.preload.a.d.b.i.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L12:
            a[com.bykv.vk.openvk.preload.a.d.b.g.ordinal()] = 3;     // Catch: NoSuchFieldError -> L9
            return;
        }
    }

    public a() {
    }

    @Override // com.bykv.vk.openvk.preload.a.t
    public final /* synthetic */ Boolean a(com.bykv.vk.openvk.preload.a.d.a r5) throws IOException {
        com.bykv.vk.openvk.preload.a.d.b r0 = r5.f();
        int r1 = AnonymousClass1.a[r0.ordinal()];
        boolean r2 = true;
        if (r1 == 1) goto L19;
        if (r1 != 2) goto L7;
        r5.k();
        return null;
    L7:
        if (r1 != 3) goto L15;
        if (r5.n() != 0) goto L13;
        r2 = false;
    L13:
        return Boolean.valueOf(r2);
    L15:
        throw new o("Expected BOOLEAN or NUMBER but was ".concat(String.valueOf(r0)));
    L19:
        return Boolean.valueOf(r5.j());
    }

    @Override // com.bykv.vk.openvk.preload.a.t
    public final /* synthetic */ void a(c r1, Boolean r2) throws IOException {
        Boolean r3 = r2;
        if (r3 != null) goto L6;
        r1.e();
        return;
    L6:
        r1.a(r3);
    }
}
