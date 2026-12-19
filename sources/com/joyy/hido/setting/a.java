package com.joyy.hido.setting;

import com.yy.hiyo.dyres.inner.c;
import com.yy.hiyo.dyres.inner.d;
import com.yy.hiyo.dyres.inner.n;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements n {
    public static final d a = null;
    public static final d b = null;
    public static final d c = null;
    public static final d d = null;
    private static volatile List<d> e;
    private static final Object f = null;

    /* JADX INFO: renamed from: com.joyy.hido.setting.a$a, reason: collision with other inner class name */
    class C0568a implements Comparator<d> {
        final /* synthetic */ a a;

        C0568a(a r1) {
            this.a = r1;
        }

        public int a(d r3, d r4) {
            return Long.compare(r3.e(), r4.e());
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(d r1, d r2) {
            return a(r1, r2);
        }
    }

    static {
        a = new d("setting", "account_security_status_big_Facebook.png", "cbc60bbf5599d6a37c02c19703d9b93c", "https://o-static.ihago.net/cdyres/cbc60bbf5599d6a37c02c19703d9b93c/account_security_status_big_Facebook.png", 0, 0);
        b = new d("setting", "account_security_status_big_google.png", "73fc037b7c6d7fef5268c2680f875fd1", "https://o-static.ihago.net/cdyres/73fc037b7c6d7fef5268c2680f875fd1/account_security_status_big_google.png", 0, 0);
        c = new d("setting", "account_security_status_big_phone.png", "d8fd15902dd3ac99f7f3fea707a2c102", "https://o-static.ihago.net/cdyres/d8fd15902dd3ac99f7f3fea707a2c102/account_security_status_big_phone.png", 0, 0);
        d = new d("setting", "account_security_status_big_tiktok.png", "e89bccb6f1ea4f0ed78cfdecee80a93f", "https://o-static.ihago.net/cdyres/e89bccb6f1ea4f0ed78cfdecee80a93f/account_security_status_big_tiktok.png", 0, 0);
        f = new Object();
        c.a.b(new a());
    }

    private a() {
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final List<d> getAllRes() {
        if (e != null) goto L15;
        Object r0 = f;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (e != null) goto L9;
        List r1 = Arrays.asList(new d[]{a, b, c, d});     // Catch: Throwable -> L11
        Collections.sort(r1, new C0568a(this));     // Catch: Throwable -> L11
        e = Collections.unmodifiableList(r1);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L15:
        return e;
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final String moduleId() {
        return "setting";
    }
}
