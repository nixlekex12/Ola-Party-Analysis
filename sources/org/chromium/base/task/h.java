package org.chromium.base.task;

import org.chromium.base.annotations.CheckDiscard;

/* JADX INFO: loaded from: classes10.dex */
@CheckDiscard
final class h implements PostTask.a {
    public static final org.chromium.base.g<PostTask.a> a = null;

    class a implements org.chromium.base.g<PostTask.a> {
        a() {
        }
    }

    static {
        a = new a();
    }

    h() {
    }

    public static PostTask.a b() {
        org.chromium.base.j.a(false);
        return new h();
    }

    @Override // org.chromium.base.task.PostTask.a
    public void a(int r1, boolean r2, boolean r3, byte r4, byte[] r5, Runnable r6, long r7, String r9) {
        org.chromium.base.natives.a.q(r1, r2, r3, r4, r5, r6, r7, r9);
    }
}
