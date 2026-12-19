package org.chromium.base;

import org.chromium.base.annotations.CheckDiscard;
import org.chromium.base.annotations.MainDex;

/* JADX INFO: loaded from: classes10.dex */
@CheckDiscard
@MainDex
final class e implements JavaExceptionReporter.a {
    public static final g<JavaExceptionReporter.a> a = null;

    class a implements g<JavaExceptionReporter.a> {
        a() {
        }
    }

    static {
        a = new a();
    }

    e() {
    }

    public static JavaExceptionReporter.a b() {
        j.a(true);
        return new e();
    }

    @Override // org.chromium.base.JavaExceptionReporter.a
    public void a(boolean r1, Throwable r2) {
        org.chromium.base.natives.a.g(r1, r2);
    }
}
