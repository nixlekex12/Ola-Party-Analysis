package com.yy.socialplatform.platform.facebook;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Message;
import android.view.ViewGroup;
import com.facebook.AccessToken;
import com.facebook.w;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.socialplatformbase.callback.k;
import com.yy.socialplatformbase.callback.s;
import com.yy.socialplatformbase.data.ShareData;

/* JADX INFO: loaded from: classes10.dex */
public class d extends com.yy.socialplatformbase.a {
    private boolean d;
    private com.yy.socialplatform.platform.facebook.c e;
    private e f;
    private com.yy.socialplatform.platform.facebook.b g;
    private f h;
    private com.yy.socialplatform.platform.facebook.ad.e i;
    private Context j;
    private i k;

    class a implements Runnable {
        final /* synthetic */ com.yy.socialplatformbase.platform.a a;
        final /* synthetic */ d b;

        a(d r1, com.yy.socialplatformbase.platform.a r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            String r2 = "";
            boolean r3 = false;
            PackageInfo r4 = null;
            r4 = com.yy.base.g.b.getPackageManager().getPackageInfo(this.b.g(), 0);     // Catch: PackageManager.NameNotFoundException -> L5
            String r5 = this.b.g();     // Catch: PackageManager.NameNotFoundException -> L5
        L8:
            if (r4 == null) goto L20;
        L13:
            if (r4 == null) goto L15;
            int r0 = r4.versionCode;
            r2 = r4.versionName;
            r3 = true;
        L16:
            com.yy.socialplatformbase.platform.a r1 = this.a;
            if (r1 == null) goto L24;
            r1.a(r3, r0, r2, r5);
            return;
        L24:
            return;
        L15:
            r0 = -1;
            goto L16
        L20:
            r4 = com.yy.base.g.b.getPackageManager().getPackageInfo("com.facebook.lite", 0);     // Catch: PackageManager.NameNotFoundException -> L11
            r5 = "com.facebook.lite";
        L11:
            e = move-exception;
            m.c("AbsPlatformAdapter", "[logGooglePlayServiceVersion]", e, new Object[0]);
        L5:
            e = move-exception;
            m.c("AbsPlatformAdapter", "[logGooglePlayServiceVersion]", e, new Object[0]);
            r5 = "";
            goto L8
        }
    }

    class b implements i {
        final /* synthetic */ d a;

        b(d r1) {
            this.a = r1;
        }

        @Override // com.yy.socialplatform.platform.facebook.i
        public void a(com.yy.socialplatformbase.callback.i r2) {
            this.a.p(r2);
        }

        @Override // com.yy.socialplatform.platform.facebook.i
        public boolean b() {
            return d.E(this.a).n();
        }

        @Override // com.yy.socialplatform.platform.facebook.i
        public void c() {
            if (d.B(this.a) == null) goto L5;
            d.B(this.a).d();
        L5:
            d.C(this.a).d();
            d.D(this.a).d();
        }

        @Override // com.yy.socialplatform.platform.facebook.i
        public boolean d() {
            return this.a.m();
        }

        @Override // com.yy.socialplatform.platform.facebook.i
        public void e() {
            if (d.B(this.a) == null) goto L5;
            d.B(this.a).c();
        L5:
            d.C(this.a).c();
            d.D(this.a).c();
        }
    }

    class c implements com.facebook.applinks.a.b {
        final /* synthetic */ com.yy.socialplatformbase.data.g.a a;
        final /* synthetic */ d b;

        class a implements Runnable {
            final /* synthetic */ com.facebook.applinks.a a;
            final /* synthetic */ c b;

            a(c r1, com.facebook.applinks.a r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.socialplatformbase.data.g.a r0 = this.b.a;
                if (r0 != null) goto L5;
                return;
            L5:
                if (this.a != null) goto L7;
                r0.a(null);
                return;
            L7:
                com.yy.socialplatformbase.data.g r1 = new com.yy.socialplatformbase.data.g();
                r1.a = this.a.g();
                this.b.a.a(r1);
            }
        }

        c(d r1, com.yy.socialplatformbase.data.g.a r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.facebook.applinks.a.b
        public void a(com.facebook.applinks.a r2) {
            u.W(new a(this, r2));
        }
    }

    static {
        w.O(com.yy.base.g.b);
    }

    public d(Context r1, int r2) {
        super(r1, r2);
        this.d = true;
        this.k = new b(this);
        h.a();
        this.j = r1;
    }

    static /* synthetic */ e B(d r0) {
        return r0.f;
    }

    static /* synthetic */ com.yy.socialplatform.platform.facebook.b C(d r0) {
        return r0.g;
    }

    static /* synthetic */ f D(d r0) {
        return r0.h;
    }

    static /* synthetic */ com.yy.socialplatform.platform.facebook.c E(d r0) {
        return r0.e;
    }

    private void F() {
        if (this.e != null) goto L6;
        d1.g("adnotusemultiprocess", false);
        this.e = new com.yy.socialplatform.platform.facebook.c(this.j, this.k);
        this.h = new f(this.j, this.k);
        this.g = new com.yy.socialplatform.platform.facebook.b(this.j, this.k);
        this.e.j();
        return;
    }

    private void G(com.yy.socialplatformbase.data.g.a r3) {
        com.facebook.applinks.a.c(this.j, new c(this, r3));
    }

    private com.yy.socialplatform.platform.facebook.ad.e H() {
        if (this.i != null) goto L6;
        this.i = new com.yy.socialplatform.platform.facebook.ad.e(this.j);
    L6:
        return this.i;
    }

    private e I() {
        F();
        if (this.f != null) goto L6;
        this.f = new e(this.j, this.k);
    L6:
        return this.f;
    }

    @Override // com.yy.socialplatformbase.a
    public void A(ShareData r2, k r3) {
        super.A(r2, r3);
        F();
        r2.systemSharePkgName = g();
        I().h(r2, r3);
    }

    public void J(boolean r2) {
        if (w.p() == r2) goto L6;
        w.X(r2);
        return;
    }

    @Override // com.yy.socialplatformbase.a
    public void a(String r1, int r2, com.yy.socialplatformbase.a.b r3, com.yy.socialplatformbase.callback.a r4) {
        H().l(r1, r2, r4);
    }

    @Override // com.yy.socialplatformbase.a
    public void b() {
        F();
        this.e.i();
    }

    @Override // com.yy.socialplatformbase.a
    public void d(com.yy.socialplatformbase.callback.g r2) {
        F();
        this.g.i(r2);
    }

    @Override // com.yy.socialplatformbase.a
    public String f() {
        return "Facebook";
    }

    @Override // com.yy.socialplatformbase.a
    public String g() {
        return "com.facebook.katana";
    }

    @Override // com.yy.socialplatformbase.a
    public String h() {
        AccessToken r0 = AccessToken.getCurrentAccessToken();
        if (r0 != null) goto L5;
        return "";
    L5:
        return r0.getUserId();
    }

    @Override // com.yy.socialplatformbase.a
    public void i(com.yy.socialplatformbase.platform.a r2) {
        u.q(new a(this, r2));
    }

    @Override // com.yy.socialplatformbase.a
    public void j(s r2) {
        F();
        this.h.i(r2);
    }

    @Override // com.yy.socialplatformbase.a
    public Object k(Message r4) {
        int r0 = r4.what;
        if (r0 != com.yy.socialplatformbase.b.h) goto L8;
        Object r1 = r4.obj;
        if ((r1 instanceof Boolean) == false) goto L8;
        J(((Boolean) r1).booleanValue());
        return "";
    L8:
        if (r0 != com.yy.socialplatformbase.b.i) goto L15;
        Object r2 = r4.obj;
        if ((r2 instanceof com.yy.socialplatformbase.data.g.a) == false) goto L15;
        G((com.yy.socialplatformbase.data.g.a) r2);
        return "";
    L15:
        if (r0 != com.yy.socialplatformbase.b.j) goto L27;
        AccessToken r5 = AccessToken.getCurrentAccessToken();
        if (r5 != null) goto L19;
    L23:
        boolean r6 = false;
    L25:
        return Boolean.valueOf(r6);
    L19:
        if (r5.isExpired() == true) goto L23;
        if (p1.G(r5.getUserId()) == false) goto L23;
        r6 = true;
        goto L25
    L27:
        return super.k(r4);
    }

    @Override // com.yy.socialplatformbase.a
    public void o(String r9, com.yy.socialplatformbase.data.a r10, int r11, ViewGroup r12, com.yy.socialplatformbase.callback.c r13, int r14, com.yy.socialplatformbase.a.b r15) {
        H().x(r9, r10, r11, r12, r13, r14, r15);
    }

    @Override // com.yy.socialplatformbase.a
    public void p(com.yy.socialplatformbase.callback.i r2) {
        F();
        if (this.d == false) goto L6;
        this.e.o(r2);
        return;
    }

    @Override // com.yy.socialplatformbase.a
    public void q() {
        F();
        if (this.d == false) goto L6;
        this.e.p();
        return;
    }

    @Override // com.yy.socialplatformbase.a
    public void s(int r3, int r4, Intent r5) {
        com.yy.socialplatform.platform.facebook.c r0 = this.e;
        if (r0 == null) goto L5;
        r0.r(r3, r4, r5);
    L5:
        e r1 = this.f;
        if (r1 != null) goto L8;
        return;
    L8:
        if (r3 != 1200) goto L12;
        r1.g(r3, r4, r5);
        return;
    }
}
