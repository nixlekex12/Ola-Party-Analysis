package com.yy.hiyo.module.download;

import com.yy.base.g;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.e;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;

/* JADX INFO: loaded from: classes8.dex */
public class a implements downloader.client.a, t {
    private boolean a;
    private long b;

    /* JADX INFO: renamed from: com.yy.hiyo.module.download.a$a, reason: collision with other inner class name */
    class RunnableC2111a implements Runnable {
        final /* synthetic */ com.yy.mobile.backgroundprocess.services.downloadcenter.base.a a;
        final /* synthetic */ long b;
        final /* synthetic */ boolean c;
        final /* synthetic */ a d;

        RunnableC2111a(a r1, com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r2, long r3, boolean r5) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r5;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.hiyo.module.download.b.a(g.b, this.a, this.b, this.c);
        }
    }

    class b implements Runnable {
        final /* synthetic */ com.yy.mobile.backgroundprocess.services.downloadcenter.base.a a;
        final /* synthetic */ long b;
        final /* synthetic */ boolean c;
        final /* synthetic */ a d;

        b(a r1, com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r2, long r3, boolean r5) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r5;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.hiyo.module.download.b.b(g.b, this.a, this.b, this.c);
        }
    }

    public a() {
        this.a = true;
        this.b = -1;
        z.i().p(e.q, this);
        z.i().p(e.r, this);
    }

    private void f() {
        downloader.b.u().G(this.b);
    }

    @Override // downloader.client.a
    public void a(com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r8, long r9, boolean r11) {
        u.q(new b(this, r8, r9, r11));
    }

    @Override // downloader.client.a
    public void b(com.yy.mobile.backgroundprocess.services.downloadcenter.base.a r8, long r9, boolean r11) {
        u.q(new RunnableC2111a(this, r8, r9, r11));
    }

    @Override // downloader.client.a
    public boolean c() {
        return this.a;
    }

    public void d(long r4) {
        if (this.b != r4) goto L5;
        return;
    L5:
        this.b = r4;
        f();
    }

    public void e() {
        if (this.b != 0) goto L5;
        return;
    L5:
        this.b = 0;
        f();
    }

    @Override // downloader.client.a
    public long getUid() {
        long r0 = this.b;
        if (r0 == (-1)) goto L5;
        return r0;
    L5:
        return com.yy.appbase.account.b.n();
    }

    @Override // com.yy.framework.core.t
    public void notify(y r3) {
        int r4 = r3.a;
        if (r4 != e.q) goto L6;
        d(com.yy.appbase.account.b.n());
        return;
    L6:
        if (r4 != e.r) goto L10;
        e();
        return;
    }
}
