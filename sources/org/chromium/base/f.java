package org.chromium.base;

import org.chromium.base.annotations.CheckDiscard;
import org.chromium.base.annotations.MainDex;

/* JADX INFO: loaded from: classes10.dex */
@CheckDiscard
@MainDex
final class f implements JavaHandlerThread.d {
    public static final g<JavaHandlerThread.d> a = null;

    class a implements g<JavaHandlerThread.d> {
        a() {
        }
    }

    static {
        a = new a();
    }

    f() {
    }

    public static JavaHandlerThread.d c() {
        j.a(true);
        return new f();
    }

    @Override // org.chromium.base.JavaHandlerThread.d
    public void a(long r1, long r3) {
        org.chromium.base.natives.a.h(r1, r3);
    }

    @Override // org.chromium.base.JavaHandlerThread.d
    public void b(long r1) {
        org.chromium.base.natives.a.i(r1);
    }
}
