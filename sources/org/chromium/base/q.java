package org.chromium.base;

import org.chromium.base.annotations.CheckDiscard;
import org.chromium.base.annotations.MainDex;

/* JADX INFO: loaded from: classes10.dex */
@CheckDiscard
@MainDex
final class q implements TraceEvent.e {
    public static final g<TraceEvent.e> a = null;

    class a implements g<TraceEvent.e> {
        a() {
        }
    }

    static {
        a = new a();
    }

    q() {
    }

    public static TraceEvent.e f() {
        j.a(true);
        return new q();
    }

    @Override // org.chromium.base.TraceEvent.e
    public void a(String r1) {
        org.chromium.base.natives.a.o(r1);
    }

    @Override // org.chromium.base.TraceEvent.e
    public void b(String r1) {
        org.chromium.base.natives.a.m(r1);
    }

    @Override // org.chromium.base.TraceEvent.e
    public void c(String r1, String r2) {
        org.chromium.base.natives.a.n(r1, r2);
    }

    @Override // org.chromium.base.TraceEvent.e
    public void d(String r1, String r2) {
        org.chromium.base.natives.a.l(r1, r2);
    }

    @Override // org.chromium.base.TraceEvent.e
    public void e(String r1, String r2) {
        org.chromium.base.natives.a.p(r1, r2);
    }
}
