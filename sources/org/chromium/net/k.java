package org.chromium.net;

import org.chromium.base.annotations.CheckDiscard;

/* JADX INFO: loaded from: classes10.dex */
@CheckDiscard
final class k implements HttpNegotiateAuthenticator.c {
    public static final org.chromium.base.g<HttpNegotiateAuthenticator.c> a = null;

    class a implements org.chromium.base.g<HttpNegotiateAuthenticator.c> {
        a() {
        }
    }

    static {
        a = new a();
    }

    k() {
    }

    public static HttpNegotiateAuthenticator.c b() {
        org.chromium.base.j.a(false);
        return new k();
    }

    @Override // org.chromium.net.HttpNegotiateAuthenticator.c
    public void a(long r1, HttpNegotiateAuthenticator r3, int r4, String r5) {
        org.chromium.base.natives.a.u(r1, r3, r4, r5);
    }
}
