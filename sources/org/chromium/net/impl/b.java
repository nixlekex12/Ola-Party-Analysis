package org.chromium.net.impl;

import org.chromium.base.annotations.CheckDiscard;

/* JADX INFO: loaded from: classes10.dex */
@CheckDiscard
final class b implements CronetHostVerifier.a {
    public static final org.chromium.base.g<CronetHostVerifier.a> a = null;

    class a implements org.chromium.base.g<CronetHostVerifier.a> {
        a() {
        }
    }

    static {
        a = new a();
    }

    b() {
    }

    public static CronetHostVerifier.a b() {
        org.chromium.base.j.a(false);
        return new b();
    }

    @Override // org.chromium.net.impl.CronetHostVerifier.a
    public long a(CronetHostVerifier r3) {
        return org.chromium.base.natives.a.H(r3);
    }
}
