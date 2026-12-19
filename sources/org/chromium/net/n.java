package org.chromium.net;

import org.chromium.base.annotations.CheckDiscard;

/* JADX INFO: loaded from: classes10.dex */
@CheckDiscard
final class n implements NetworkChangeNotifier.c {
    public static final org.chromium.base.g<NetworkChangeNotifier.c> a = null;

    class a implements org.chromium.base.g<NetworkChangeNotifier.c> {
        a() {
        }
    }

    static {
        a = new a();
    }

    n() {
    }

    public static NetworkChangeNotifier.c g() {
        org.chromium.base.j.a(false);
        return new n();
    }

    @Override // org.chromium.net.NetworkChangeNotifier.c
    public void a(long r1, NetworkChangeNotifier r3, long[] r4) {
        org.chromium.base.natives.a.B(r1, r3, r4);
    }

    @Override // org.chromium.net.NetworkChangeNotifier.c
    public void b(long r1, NetworkChangeNotifier r3, int r4) {
        org.chromium.base.natives.a.x(r1, r3, r4);
    }

    @Override // org.chromium.net.NetworkChangeNotifier.c
    public void c(long r1, NetworkChangeNotifier r3, long r4) {
        org.chromium.base.natives.a.A(r1, r3, r4);
    }

    @Override // org.chromium.net.NetworkChangeNotifier.c
    public void d(long r1, NetworkChangeNotifier r3, long r4) {
        org.chromium.base.natives.a.z(r1, r3, r4);
    }

    @Override // org.chromium.net.NetworkChangeNotifier.c
    public void e(long r1, NetworkChangeNotifier r3, int r4, long r5) {
        org.chromium.base.natives.a.w(r1, r3, r4, r5);
    }

    @Override // org.chromium.net.NetworkChangeNotifier.c
    public void f(long r1, NetworkChangeNotifier r3, long r4, int r6) {
        org.chromium.base.natives.a.y(r1, r3, r4, r6);
    }
}
