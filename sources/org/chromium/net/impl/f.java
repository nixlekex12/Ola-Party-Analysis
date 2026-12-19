package org.chromium.net.impl;

import org.chromium.base.annotations.CheckDiscard;

/* JADX INFO: loaded from: classes10.dex */
@CheckDiscard
final class f implements CronetUrlRequestContext.f {
    public static final org.chromium.base.g<CronetUrlRequestContext.f> a = null;

    class a implements org.chromium.base.g<CronetUrlRequestContext.f> {
        a() {
        }
    }

    static {
        a = new a();
    }

    f() {
    }

    public static CronetUrlRequestContext.f j() {
        org.chromium.base.j.a(false);
        return new f();
    }

    @Override // org.chromium.net.impl.CronetUrlRequestContext.f
    public long a(long r1) {
        return org.chromium.base.natives.a.R(r1);
    }

    @Override // org.chromium.net.impl.CronetUrlRequestContext.f
    public void b(long r1, CronetUrlRequestContext r3, boolean r4) {
        org.chromium.base.natives.a.V(r1, r3, r4);
    }

    @Override // org.chromium.net.impl.CronetUrlRequestContext.f
    public void c(long r1, String r3, byte[][] r4, boolean r5, long r6) {
        org.chromium.base.natives.a.O(r1, r3, r4, r5, r6);
    }

    @Override // org.chromium.net.impl.CronetUrlRequestContext.f
    public void d(long r1, CronetUrlRequestContext r3, String r4, String r5) {
        org.chromium.base.natives.a.Q(r1, r3, r4, r5);
    }

    @Override // org.chromium.net.impl.CronetUrlRequestContext.f
    public void e(long r1, CronetUrlRequestContext r3) {
        org.chromium.base.natives.a.T(r1, r3);
    }

    @Override // org.chromium.net.impl.CronetUrlRequestContext.f
    public void f(long r1, CronetUrlRequestContext r3, int r4, String[] r5) {
        org.chromium.base.natives.a.U(r1, r3, r4, r5);
    }

    @Override // org.chromium.net.impl.CronetUrlRequestContext.f
    public void g(long r1, String r3, int r4, int r5) {
        org.chromium.base.natives.a.P(r1, r3, r4, r5);
    }

    @Override // org.chromium.net.impl.CronetUrlRequestContext.f
    public long h(String r3, String r4, boolean r5, String r6, boolean r7, boolean r8, boolean r9, int r10, long r11, String r13, boolean r14, long r15, boolean r17, boolean r18, int r19, int r20, int r21) {
        return org.chromium.base.natives.a.S(r3, r4, r5, r6, r7, r8, r9, r10, r11, r13, r14, r15, r17, r18, r19, r20, r21);
    }

    @Override // org.chromium.net.impl.CronetUrlRequestContext.f
    public int i(int r1) {
        return org.chromium.base.natives.a.W(r1);
    }
}
