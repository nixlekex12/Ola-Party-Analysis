package org.chromium.net;

import org.chromium.base.annotations.CheckDiscard;
import org.chromium.base.annotations.MainDex;

/* JADX INFO: loaded from: classes10.dex */
@CheckDiscard
@MainDex
final class h0 implements g0.b {
    public static final org.chromium.base.g<g0.b> a = null;

    class a implements org.chromium.base.g<g0.b> {
        a() {
        }
    }

    static {
        a = new a();
    }

    h0() {
    }

    public static g0.b b() {
        org.chromium.base.j.a(true);
        return new h0();
    }

    @Override // org.chromium.net.g0.b
    public void a() {
        org.chromium.base.natives.a.E();
    }
}
