package com.yy.socialplatform.platform.zalo;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.socialplatformbase.callback.i;
import com.yy.socialplatformbase.callback.k;
import com.yy.socialplatformbase.callback.s;
import com.yy.socialplatformbase.data.ShareData;
import com.zing.zalo.zalosdk.oauth.ZaloSDKApplication;

/* JADX INFO: loaded from: classes10.dex */
public class e extends com.yy.socialplatformbase.a {
    private final Context d;
    private final ZaloLoginManager e;
    private final ZaloUserInfoManager f;
    private f g;
    private final ZaloFriendListManager h;
    private final c i;

    class a implements c {
        final /* synthetic */ e a;

        a(e r1) {
            this.a = r1;
        }

        @Override // com.yy.socialplatform.platform.zalo.c
        public void a(i r2) {
            this.a.p(r2);
        }

        @Override // com.yy.socialplatform.platform.zalo.c
        public boolean b() {
            return e.B(this.a).k();
        }
    }

    public e(Context r3, int r4) {
        super(r3, r4);
        a r5 = new a(this);
        this.i = r5;
        this.d = r3;
        ZaloSDKApplication.wrap((Application) g.b);
        ZaloLoginManager r0 = new ZaloLoginManager((Activity) r3);
        this.e = r0;
        this.f = new ZaloUserInfoManager(r3, r5);
        this.h = new ZaloFriendListManager(r3, r5);
        r0.g();
    }

    static /* synthetic */ ZaloLoginManager B(e r0) {
        return r0.e;
    }

    private f C() {
        if (this.g != null) goto L6;
        this.g = new f(this.d, this.i);
    L6:
        return this.g;
    }

    @Override // com.yy.socialplatformbase.a
    public void A(ShareData r2, k r3) {
        super.A(r2, r3);
        r2.systemSharePkgName = g();
        C().d(r2, r3);
    }

    @Override // com.yy.socialplatformbase.a
    public void d(com.yy.socialplatformbase.callback.g r2) {
        this.h.h(r2);
    }

    @Override // com.yy.socialplatformbase.a
    public String f() {
        return "ZALO";
    }

    @Override // com.yy.socialplatformbase.a
    public String g() {
        return "com.zing.zalo";
    }

    @Override // com.yy.socialplatformbase.a
    public void j(s r4) {
        m.l("ZaloPlatformAdapter", "getUserInfo", new Object[0]);
        this.f.g(r4);
    }

    @Override // com.yy.socialplatformbase.a
    public void p(i r2) {
        this.e.m(r2);
    }

    @Override // com.yy.socialplatformbase.a
    public void q() {
        this.e.n();
    }

    @Override // com.yy.socialplatformbase.a
    public void s(int r2, int r3, Intent r4) {
        super.s(r2, r3, r4);
        this.e.o(r2, r3, r4);
    }
}
