package org.chromium.base.task;

import org.chromium.base.annotations.CheckDiscard;

/* JADX INFO: loaded from: classes10.dex */
@CheckDiscard
final class n implements m.a {
    public static final org.chromium.base.g<m.a> a = null;

    class a implements org.chromium.base.g<m.a> {
        a() {
        }
    }

    static {
        a = new a();
    }

    n() {
    }

    public static m.a d() {
        org.chromium.base.j.a(false);
        return new n();
    }

    @Override // org.chromium.base.task.m.a
    public void a(long r1) {
        org.chromium.base.natives.a.r(r1);
    }

    @Override // org.chromium.base.task.m.a
    public void b(long r1, Runnable r3, long r4, String r6) {
        org.chromium.base.natives.a.t(r1, r3, r4, r6);
    }

    @Override // org.chromium.base.task.m.a
    public long c(int r1, int r2, boolean r3, boolean r4, byte r5, byte[] r6) {
        return org.chromium.base.natives.a.s(r1, r2, r3, r4, r5, r6);
    }
}
