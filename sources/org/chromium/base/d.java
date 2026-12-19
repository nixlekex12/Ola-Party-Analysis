package org.chromium.base;

import org.chromium.base.annotations.CheckDiscard;
import org.chromium.base.annotations.MainDex;

/* JADX INFO: loaded from: classes10.dex */
@CheckDiscard
@MainDex
final class d implements EarlyTraceEvent.c {
    public static final g<EarlyTraceEvent.c> a = null;

    class a implements g<EarlyTraceEvent.c> {
        a() {
        }
    }

    static {
        a = new a();
    }

    d() {
    }

    public static EarlyTraceEvent.c g() {
        j.a(true);
        return new d();
    }

    @Override // org.chromium.base.EarlyTraceEvent.c
    public void a(String r1, long r2, long r4) {
        org.chromium.base.natives.a.b(r1, r2, r4);
    }

    @Override // org.chromium.base.EarlyTraceEvent.c
    public void b(String r1, long r2, int r4, long r5) {
        org.chromium.base.natives.a.c(r1, r2, r4, r5);
    }

    @Override // org.chromium.base.EarlyTraceEvent.c
    public void c(String r1, long r2, int r4, long r5) {
        org.chromium.base.natives.a.f(r1, r2, r4, r5);
    }

    @Override // org.chromium.base.EarlyTraceEvent.c
    public void d(String r1, long r2, long r4) {
        org.chromium.base.natives.a.a(r1, r2, r4);
    }

    @Override // org.chromium.base.EarlyTraceEvent.c
    public void e(String r1, long r2, int r4, long r5) {
        org.chromium.base.natives.a.e(r1, r2, r4, r5);
    }

    @Override // org.chromium.base.EarlyTraceEvent.c
    public void f(String r1, long r2, int r4, long r5) {
        org.chromium.base.natives.a.d(r1, r2, r4, r5);
    }
}
