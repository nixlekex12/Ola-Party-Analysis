package com.yy.socialplatformbase;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Message;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.annotation.CallSuper;
import com.google.android.gms.location.LocationRequest;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.socialplatformbase.callback.i;
import com.yy.socialplatformbase.callback.k;
import com.yy.socialplatformbase.callback.s;
import com.yy.socialplatformbase.data.ShareData;
import java.util.List;
import net.matrix.advert.api.mgr.WatchAdReportReq;

/* JADX INFO: loaded from: classes10.dex */
public abstract class a {
    protected int a;
    protected Context b;
    private com.yy.socialplatformbase.platform.b c;

    /* JADX INFO: renamed from: com.yy.socialplatformbase.a$a, reason: collision with other inner class name */
    class RunnableC2709a implements Runnable {
        final /* synthetic */ com.yy.socialplatformbase.platform.a a;
        final /* synthetic */ a b;

        RunnableC2709a(a r1, com.yy.socialplatformbase.platform.a r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean r0 = false;
            int r1 = -1;
            PackageInfo r2 = g.b.getPackageManager().getPackageInfo(this.b.g(), 0);     // Catch: PackageManager.NameNotFoundException -> L5
            r1 = r2.versionCode;     // Catch: PackageManager.NameNotFoundException -> L5
            String r3 = r2.versionName;     // Catch: PackageManager.NameNotFoundException -> L5
            r0 = true;
        L7:
            com.yy.socialplatformbase.platform.a r4 = this.a;
            if (r4 == null) goto L13;
            r4.a(r0, r1, r3, this.b.g());
            return;
        L13:
            return;
        L5:
            e = move-exception;
            m.c("AbsPlatformAdapter", "[logGooglePlayServiceVersion]", e, new Object[0]);
            r3 = "";
            goto L7
        }
    }

    public class b {
        public String a;
        public List<String> b;
        public String c;
        public WatchAdReportReq d;
        public String e;
        final /* synthetic */ a f;

        public b(a r1) {
            this.f = r1;
        }
    }

    public a(Context r1, int r2) {
        this.a = r2;
        this.b = r1;
    }

    @CallSuper
    public void A(ShareData r1, k r2) {
        com.yy.socialplatformbase.platform.b r3 = this.c;
        if (r3 == null) goto L6;
        r3.a(r1);
        return;
    }

    public void a(String r1, int r2, b r3, com.yy.socialplatformbase.callback.a r4) {
    }

    public void b() {
    }

    public void c(String r1) {
    }

    public void d(com.yy.socialplatformbase.callback.g r4) {
        if (r4 == null) goto L5;
        r4.a(LocationRequest.PRIORITY_NO_POWER, new RuntimeException(""));
        return;
    }

    public int e() {
        return this.a;
    }

    public String f() {
        return null;
    }

    public abstract String g();

    public String h() {
        m.d("AbsPlatformAdapter", p1.o("platform not implement this method or do not invoke super!! mId=%d", new Object[]{Integer.valueOf(this.a)}), new Object[0]);
        return "";
    }

    public void i(com.yy.socialplatformbase.platform.a r2) {
        u.q(new RunnableC2709a(this, r2));
    }

    public void j(s r4) {
        if (r4 == null) goto L5;
        r4.a(LocationRequest.PRIORITY_NO_POWER, new RuntimeException(""));
        return;
    }

    public Object k(Message r1) {
        return null;
    }

    public void l() {
    }

    public boolean m() {
        String r0 = g();
        if (TextUtils.isEmpty(r0) == false) goto L5;
        return false;
    L5:
        return c.a(this.b, r0);
    }

    public boolean n(com.yy.socialplatformbase.data.a r1) {
        return false;
    }

    public void o(String r1, com.yy.socialplatformbase.data.a r2, int r3, ViewGroup r4, com.yy.socialplatformbase.callback.c r5, int r6, b r7) {
    }

    public abstract void p(i r1);

    public abstract void q();

    public void r() {
    }

    public void s(int r1, int r2, Intent r3) {
    }

    public void t() {
    }

    public void u(Intent r1) {
    }

    public void v() {
    }

    public void w() {
    }

    public void x(String r1) {
    }

    public void y(String r1) {
    }

    public void z(com.yy.socialplatformbase.platform.b r1) {
        this.c = r1;
    }
}
