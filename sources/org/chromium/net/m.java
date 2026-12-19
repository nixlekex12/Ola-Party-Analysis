package org.chromium.net;

import org.chromium.base.annotations.CheckDiscard;

/* JADX INFO: loaded from: classes10.dex */
@CheckDiscard
final class m implements NetworkActivationRequest.a {
    public static final org.chromium.base.g<NetworkActivationRequest.a> a = null;

    class a implements org.chromium.base.g<NetworkActivationRequest.a> {
        a() {
        }
    }

    static {
        a = new a();
    }

    m() {
    }

    public static NetworkActivationRequest.a b() {
        org.chromium.base.j.a(false);
        return new m();
    }

    @Override // org.chromium.net.NetworkActivationRequest.a
    public void a(long r1, long r3) {
        org.chromium.base.natives.a.v(r1, r3);
    }
}
