package org.chromium.net.impl;

import java.nio.ByteBuffer;
import org.chromium.base.annotations.CheckDiscard;

/* JADX INFO: loaded from: classes10.dex */
@CheckDiscard
final class g implements CronetUrlRequest.i {
    public static final org.chromium.base.g<CronetUrlRequest.i> a = null;

    class a implements org.chromium.base.g<CronetUrlRequest.i> {
        a() {
        }
    }

    static {
        a = new a();
    }

    g() {
    }

    public static CronetUrlRequest.i h() {
        org.chromium.base.j.a(false);
        return new g();
    }

    @Override // org.chromium.net.impl.CronetUrlRequest.i
    public boolean a(long r1, CronetUrlRequest r3, String r4) {
        return org.chromium.base.natives.a.c0(r1, r3, r4);
    }

    @Override // org.chromium.net.impl.CronetUrlRequest.i
    public boolean b(long r1, CronetUrlRequest r3, String r4, String r5) {
        return org.chromium.base.natives.a.X(r1, r3, r4, r5);
    }

    @Override // org.chromium.net.impl.CronetUrlRequest.i
    public void c(long r1, CronetUrlRequest r3) {
        org.chromium.base.natives.a.d0(r1, r3);
    }

    @Override // org.chromium.net.impl.CronetUrlRequest.i
    public long d(CronetUrlRequest r1, long r2, String r4, int r5, boolean r6, boolean r7, boolean r8, boolean r9, int r10, boolean r11, int r12, int r13) {
        return org.chromium.base.natives.a.Y(r1, r2, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    }

    @Override // org.chromium.net.impl.CronetUrlRequest.i
    public void e(long r1, CronetUrlRequest r3, boolean r4) {
        org.chromium.base.natives.a.Z(r1, r3, r4);
    }

    @Override // org.chromium.net.impl.CronetUrlRequest.i
    public boolean f(long r1, CronetUrlRequest r3, ByteBuffer r4, int r5, int r6) {
        return org.chromium.base.natives.a.b0(r1, r3, r4, r5, r6);
    }

    @Override // org.chromium.net.impl.CronetUrlRequest.i
    public void g(long r1, CronetUrlRequest r3) {
        org.chromium.base.natives.a.a0(r1, r3);
    }
}
