package org.chromium.net;

import org.chromium.base.annotations.CheckDiscard;

/* JADX INFO: loaded from: classes10.dex */
@CheckDiscard
final class u implements ProxyChangeListener.c {
    public static final org.chromium.base.g<ProxyChangeListener.c> a = null;

    class a implements org.chromium.base.g<ProxyChangeListener.c> {
        a() {
        }
    }

    static {
        a = new a();
    }

    u() {
    }

    public static ProxyChangeListener.c c() {
        org.chromium.base.j.a(false);
        return new u();
    }

    @Override // org.chromium.net.ProxyChangeListener.c
    public void a(long r1, ProxyChangeListener r3) {
        org.chromium.base.natives.a.C(r1, r3);
    }

    @Override // org.chromium.net.ProxyChangeListener.c
    public void b(long r1, ProxyChangeListener r3, String r4, int r5, String r6, String[] r7) {
        org.chromium.base.natives.a.D(r1, r3, r4, r5, r6, r7);
    }
}
