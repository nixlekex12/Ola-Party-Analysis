package org.chromium.net.impl;

import org.chromium.base.annotations.CheckDiscard;

/* JADX INFO: loaded from: classes10.dex */
@CheckDiscard
public final class h implements CronetWebSocket.h {
    public static final org.chromium.base.g<CronetWebSocket.h> a = null;

    class a implements org.chromium.base.g<CronetWebSocket.h> {
        a() {
        }
    }

    static {
        a = new a();
    }

    public h() {
    }

    public static CronetWebSocket.h f() {
        org.chromium.base.j.a(false);
        return new h();
    }

    @Override // org.chromium.net.impl.CronetWebSocket.h
    public boolean a(long r1, CronetWebSocket r3, int r4, byte[] r5, int r6) {
        return org.chromium.base.natives.a.i0(r1, r3, r4, r5, r6);
    }

    @Override // org.chromium.net.impl.CronetWebSocket.h
    public void b(long r1, CronetWebSocket r3) {
        org.chromium.base.natives.a.g0(r1, r3);
    }

    @Override // org.chromium.net.impl.CronetWebSocket.h
    public long c(CronetWebSocket r1, long r2, boolean r4) {
        return org.chromium.base.natives.a.f0(r1, r2, r4);
    }

    @Override // org.chromium.net.impl.CronetWebSocket.h
    public boolean d(long r1, CronetWebSocket r3, int r4, String r5) {
        return org.chromium.base.natives.a.e0(r1, r3, r4, r5);
    }

    @Override // org.chromium.net.impl.CronetWebSocket.h
    public boolean e(long r1, CronetWebSocket r3, String r4, String[] r5, String[] r6) {
        return org.chromium.base.natives.a.h0(r1, r3, r4, r5, r6);
    }
}
