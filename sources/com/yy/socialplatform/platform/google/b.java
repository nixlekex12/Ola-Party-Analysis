package com.yy.socialplatform.platform.google;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Message;
import android.view.ViewGroup;
import com.google.android.gms.common.GoogleApiAvailability;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.socialplatform.platform.google.ad.w;
import com.yy.socialplatform.platform.google.login.e;
import com.yy.socialplatformbase.callback.i;
import com.yy.socialplatformbase.callback.j;
import com.yy.socialplatformbase.callback.k;
import com.yy.socialplatformbase.callback.s;
import com.yy.socialplatformbase.d;
import com.yy.socialplatformbase.data.ShareData;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public class b extends com.yy.socialplatformbase.a {
    private w d;
    private com.yy.socialplatform.platform.google.login.a e;
    private com.yy.socialplatform.platform.google.phonenum.b f;

    class a implements Runnable {
        final /* synthetic */ com.yy.socialplatformbase.platform.a a;
        final /* synthetic */ b b;

        a(b r1, com.yy.socialplatformbase.platform.a r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean r1 = false;
            int r2 = -1;
            PackageInfo r3 = g.b.getPackageManager().getPackageInfo(this.b.g(), 0);     // Catch: PackageManager.NameNotFoundException -> L5
            r2 = r3.versionCode;     // Catch: PackageManager.NameNotFoundException -> L5
            String r4 = r3.versionName;     // Catch: PackageManager.NameNotFoundException -> L5
        L7:
            int r5 = GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(g.b);
            m.l("GooglePlatformAdapter", "getPlatformVersion resultCode: %d version:%d vername:%s", new Object[]{Integer.valueOf(r5), Integer.valueOf(r2), r4});
            com.yy.socialplatformbase.platform.a r0 = this.a;
            if (r0 == null) goto L15;
            if (r5 != 0) goto L11;
            r1 = true;
        L11:
            r0.a(r1, r2, r4, this.b.g());
            return;
        L15:
            return;
        L5:
            e = move-exception;
            m.c("GooglePlatformAdapter", "[logGooglePlayServiceVersion]", e, new Object[0]);
            r4 = "";
            goto L7
        }
    }

    public b(Context r1, int r2) {
        super(r1, r2);
        J();
    }

    public static /* synthetic */ void B(s r0, d r1) {
        I(r0, r1);
    }

    private w C() {
        if (this.d != null) goto L6;
        this.d = new w(this.b);
    L6:
        return this.d;
    }

    private int E() {
        return 7;
    }

    private com.yy.socialplatform.platform.google.login.a G() {
        com.yy.socialplatform.platform.google.login.a r0 = this.e;
        if (r0 == null) goto L5;
        return r0;
    L5:
        int r1 = d1.l("googlelogintype", E());
        if (r1 != 10) goto L9;
        com.yy.socialplatform.platform.google.login.a r2 = new com.yy.socialplatform.platform.google.login.c((Activity) this.b);
    L8:
        this.e = r2;
        m.l("GooglePlatformAdapter", "logintype:%d", new Object[]{Integer.valueOf(r1)});
        return this.e;
    L9:
        if (r1 != 1) goto L11;
    L32:
        r2 = new com.yy.socialplatform.platform.google.login.b(new com.yy.socialplatform.platform.google.login.d((Activity) this.b), new e((Activity) this.b));
        goto L8
    L11:
        if (r1 == 7) goto L32;
        if (r1 != 2) goto L16;
    L31:
        r2 = new com.yy.socialplatform.platform.google.login.b(new e((Activity) this.b), new com.yy.socialplatform.platform.google.login.d((Activity) this.b));
        goto L8
    L16:
        if (r1 == 8) goto L31;
        if (r1 != 5) goto L22;
        r2 = new com.yy.socialplatform.platform.google.login.b(new com.yy.socialplatform.platform.google.login.d((Activity) this.b), new com.yy.socialplatform.platform.google.login.d((Activity) this.b));
        goto L8
    L22:
        if (r1 != 6) goto L25;
        r2 = new com.yy.socialplatform.platform.google.login.b(new e((Activity) this.b), new e((Activity) this.b));
        goto L8
    L25:
        if (r1 != 3) goto L28;
        r2 = new com.yy.socialplatform.platform.google.login.d((Activity) this.b);
        goto L8
    L28:
        if (r1 != 4) goto L30;
        r2 = new e((Activity) this.b);
        goto L8
    L30:
        r2 = new com.yy.socialplatform.platform.google.login.b(new com.yy.socialplatform.platform.google.login.d((Activity) this.b), new e((Activity) this.b));
        goto L8
    }

    private static /* synthetic */ void I(s r0, d r1) {
        if (r0 == null) goto L5;
        r0.b(r1);
        return;
    }

    private void J() {
        i(null);
    }

    @Override // com.yy.socialplatformbase.a
    public void A(ShareData r1, k r2) {
        super.A(r1, r2);
    }

    public String D() {
        com.yy.socialplatform.platform.google.login.a r0 = this.e;
        if (r0 != null) goto L6;
        return "";
    L6:
        return r0.b();
    }

    public Map<String, String> F(String r2) {
        return G().d(r2);
    }

    public String H() {
        com.yy.socialplatform.platform.google.login.a r0 = this.e;
        if (r0 != null) goto L6;
        return "";
    L6:
        return r0.e();
    }

    public void K(int r4) {
        com.yy.socialplatform.platform.google.login.a r0 = this.e;
        if (r0 != null) goto L5;
        return;
    L5:
        if ((r0 instanceof com.yy.socialplatform.platform.google.login.b) == false) goto L20;
        int r1 = d1.l("googlelogintype", 7);
        if (r1 == 7) goto L11;
        if (r1 == 8) goto L11;
        return;
    L11:
        if (r4 == 7) goto L14;
        if (r4 == 8) goto L14;
        return;
    L14:
        if (r4 != 7) goto L16;
        com.yy.socialplatform.platform.google.login.b r5 = new com.yy.socialplatform.platform.google.login.b(new com.yy.socialplatform.platform.google.login.d((Activity) this.b), new e((Activity) this.b));
    L17:
        this.e = r5;
        return;
    L16:
        r5 = new com.yy.socialplatform.platform.google.login.b(new e((Activity) this.b), new com.yy.socialplatform.platform.google.login.d((Activity) this.b));
        goto L17
    }

    @Override // com.yy.socialplatformbase.a
    public void a(String r2, int r3, com.yy.socialplatformbase.a.b r4, com.yy.socialplatformbase.callback.a r5) {
        C().p(r2, r3, r4, r5);
    }

    @Override // com.yy.socialplatformbase.a
    public void c(String r2) {
        C().u(r2);
    }

    @Override // com.yy.socialplatformbase.a
    public String g() {
        return "com.google.android.gms";
    }

    @Override // com.yy.socialplatformbase.a
    public void i(com.yy.socialplatformbase.platform.a r2) {
        u.q(new a(this, r2));
    }

    @Override // com.yy.socialplatformbase.a
    public void j(final s r10) {
        com.yy.socialplatform.platform.google.login.a r0 = this.e;
        if (r0 == null) goto L5;
        com.yy.socialplatformbase.data.b r1 = r0.a();
    L7:
        if (r1 == null) goto L9;
        String r2 = r1.a;
    L10:
        String r3 = H();
        String r4 = D();
        if (r1 == null) goto L13;
        String r7 = r1.d;
    L14:
        final d r8 = new d(r2, r3, r4, "", "", r7);
        u.W(new com.yy.socialplatform.platform.google.a(r10, r8));
        return;
    L13:
        r7 = "";
        goto L14
    L9:
        r2 = "";
        goto L10
    L5:
        r1 = null;
        goto L7
    }

    @Override // com.yy.socialplatformbase.a
    public Object k(Message r4) {
        int r0 = r4.what;
        if (r0 != com.yy.socialplatformbase.b.a) goto L9;
        Object r1 = r4.obj;
        if ((r1 instanceof Integer) == false) goto L9;
        K(((Integer) r1).intValue());
        return null;
    L9:
        if (r0 != com.yy.socialplatformbase.b.b) goto L13;
        return H();
    L13:
        if (r0 != com.yy.socialplatformbase.b.c) goto L17;
        return D();
    L17:
        if (r0 != com.yy.socialplatformbase.b.d) goto L23;
        Object r2 = r4.obj;
        if ((r2 instanceof String) == false) goto L23;
        return F((String) r2);
    L23:
        if (r0 != com.yy.socialplatformbase.b.e) goto L27;
        return new c();
    L27:
        if (r0 != com.yy.socialplatformbase.b.f) goto L33;
        if ((r4.obj instanceof j) == false) goto L33;
        com.yy.socialplatform.platform.google.phonenum.b r3 = new com.yy.socialplatform.platform.google.phonenum.b();
        this.f = r3;
        r3.e((j) r4.obj);
        return this.f;
    L33:
        if (r0 != com.yy.socialplatformbase.b.g) goto L40;
        com.yy.socialplatform.platform.google.phonenum.b r5 = this.f;
        if (r5 == null) goto L41;
        r5.i();
        return "";
    L41:
        return "";
    L40:
        return super.k(r4);
    }

    @Override // com.yy.socialplatformbase.a
    public boolean n(com.yy.socialplatformbase.data.a r2) {
        return C().x(r2);
    }

    @Override // com.yy.socialplatformbase.a
    public void o(String r9, com.yy.socialplatformbase.data.a r10, int r11, ViewGroup r12, com.yy.socialplatformbase.callback.c r13, int r14, com.yy.socialplatformbase.a.b r15) {
        C().L(r9, r10, r11, r12, r13, r14, r15);
    }

    @Override // com.yy.socialplatformbase.a
    public void p(i r2) {
        G().h(r2);
    }

    @Override // com.yy.socialplatformbase.a
    public void q() {
        G().i();
    }

    @Override // com.yy.socialplatformbase.a
    public void s(int r2, int r3, Intent r4) {
        com.yy.socialplatform.platform.google.login.a r0 = this.e;
        if (r0 == null) goto L6;
        r0.j(r2, r3, r4);
        return;
    }

    @Override // com.yy.socialplatformbase.a
    public void v() {
        super.v();
        if (com.yy.base.utils.g.e() == false) goto L6;
        C().N();
        return;
    }

    @Override // com.yy.socialplatformbase.a
    public void w() {
        super.v();
        C().O();
    }

    @Override // com.yy.socialplatformbase.a
    public void x(String r2) {
        C().P(r2);
    }

    @Override // com.yy.socialplatformbase.a
    public void y(String r2) {
        C().Q(r2);
    }
}
