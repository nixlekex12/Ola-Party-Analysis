package org.chromium.net.impl;

import org.chromium.base.annotations.CheckDiscard;

/* JADX INFO: loaded from: classes10.dex */
@CheckDiscard
final class e implements CronetUploadDataStream.d {
    public static final org.chromium.base.g<CronetUploadDataStream.d> a = null;

    class a implements org.chromium.base.g<CronetUploadDataStream.d> {
        a() {
        }
    }

    static {
        a = new a();
    }

    e() {
    }

    public static CronetUploadDataStream.d e() {
        org.chromium.base.j.a(false);
        return new e();
    }

    @Override // org.chromium.net.impl.CronetUploadDataStream.d
    public void a(long r1) {
        org.chromium.base.natives.a.L(r1);
    }

    @Override // org.chromium.net.impl.CronetUploadDataStream.d
    public long b(CronetUploadDataStream r1, long r2, long r4) {
        return org.chromium.base.natives.a.K(r1, r2, r4);
    }

    @Override // org.chromium.net.impl.CronetUploadDataStream.d
    public void c(long r1, CronetUploadDataStream r3, int r4, boolean r5) {
        org.chromium.base.natives.a.M(r1, r3, r4, r5);
    }

    @Override // org.chromium.net.impl.CronetUploadDataStream.d
    public void d(long r1, CronetUploadDataStream r3) {
        org.chromium.base.natives.a.N(r1, r3);
    }
}
