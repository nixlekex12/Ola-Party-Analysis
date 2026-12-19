package com.yy.hiyo.login.google;

import android.content.Context;
import android.content.Intent;
import android.os.Message;
import android.text.TextUtils;
import biz.UserInfo;
import com.hiyo.grace.v1;
import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.http.BaseResponseBean;
import com.yy.appbase.http.HttpUtil;
import com.yy.appbase.http.INetRespCallback;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.j1;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.core.x;
import com.yy.hiyo.login.account.AccountInfo;
import com.yy.hiyo.login.account.n;
import com.yy.hiyo.login.base.j;
import com.yy.hiyo.login.bean.JLoginTypeInfo;
import com.yy.hiyo.login.s0;
import com.yy.hiyo.login.stat.metric.LoginMetricHelper;
import com.yy.socialplatformbase.callback.i;
import com.yy.socialplatformbase.data.LoginErrorResult;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public class a extends com.yy.hiyo.login.b {
    private com.yy.hiyo.login.e h;
    private volatile int i;
    private final com.yy.hiyo.login.google.b j;

    /* JADX INFO: renamed from: com.yy.hiyo.login.google.a$a, reason: collision with other inner class name */
    class C2046a extends j {
        final /* synthetic */ long d;
        final /* synthetic */ a e;

        /* JADX INFO: renamed from: com.yy.hiyo.login.google.a$a$a, reason: collision with other inner class name */
        class C2047a implements com.yy.socialplatformbase.platform.a {
            final /* synthetic */ C2046a a;

            /* JADX INFO: renamed from: com.yy.hiyo.login.google.a$a$a$a, reason: collision with other inner class name */
            class RunnableC2048a implements Runnable {
                final /* synthetic */ boolean a;
                final /* synthetic */ String b;
                final /* synthetic */ C2047a c;

                /* JADX INFO: renamed from: com.yy.hiyo.login.google.a$a$a$a$a, reason: collision with other inner class name */
                class C2049a implements h0 {
                    final /* synthetic */ RunnableC2048a a;

                    C2049a(RunnableC2048a r1) {
                        this.a = r1;
                    }

                    @Override // com.yy.appbase.ui.dialog.h0
                    public void onCancel() {
                        m.l("GoogleLoginController", "push dialog onCancel", new Object[0]);
                        com.yy.hiyo.login.stat.b.I(3, false);
                        this.a.c.a.e.sendMessage(s0.o);
                    }

                    @Override // com.yy.appbase.ui.dialog.h0
                    public /* synthetic */ void onClose() {
                        g0.a(this);
                    }

                    @Override // com.yy.appbase.ui.dialog.h0
                    public /* synthetic */ void onDismiss() {
                        g0.b(this);
                    }

                    @Override // com.yy.appbase.ui.dialog.h0
                    public void onOk() {
                        com.yy.hiyo.login.stat.b.I(3, true);
                        x.d(a.QO(this.a.c.a.e), UriProvider.a1);     // Catch: Exception -> L5
                        return;
                    L5:
                        e = move-exception;
                        m.w("GoogleLoginController", "open google play error %s", new Object[]{e});
                    }
                }

                RunnableC2048a(C2047a r1, boolean r2, String r3) {
                    this.c = r1;
                    this.a = r2;
                    this.b = r3;
                }

                @Override // java.lang.Runnable
                public void run() {
                    boolean r1 = false;
                    if (this.a == false) goto L14;
                    if (p1.G(this.b) == false) goto L14;
                    String[] r0 = this.b.split("\\.");
                    if (r0.length <= 0) goto L14;
                    int r2 = p1.O(r0[0], -1);
                    if (r2 <= 0) goto L14;
                    if (r2 > 10) goto L14;
                    r1 = true;
                L14:
                    if (a.PO(this.c.a.e) != null) goto L16;
                    return;
                L16:
                    if (this.a == false) goto L18;
                    if (r1 == true) goto L18;
                    return;
                L18:
                    f0 r3 = new f0(com.yy.base.g.b.getString(R.string.login_google_service_upgrade_tips), com.yy.base.g.b.getString(R.string.dialog_btn_yes), com.yy.base.g.b.getString(R.string.dialog_btn_no), true, false, new C2049a(this));
                    a.RO(this.c.a.e).showDialog(r3);
                }
            }

            C2047a(C2046a r1) {
                this.a = r1;
            }

            @Override // com.yy.socialplatformbase.platform.a
            public void a(boolean r1, int r2, String r3, String r4) {
                u.W(new RunnableC2048a(this, r1, r3));
            }
        }

        C2046a(a r1, long r2) {
            this.e = r1;
            this.d = r2;
        }

        @Override // com.yy.hiyo.login.base.j
        public void a() {
            String r0 = "google login authorization cancel, time interval = " + (System.currentTimeMillis() - this.d);
            com.yy.base.featurelog.c.b(r0, 0);
            com.yy.base.featurelog.d.b("FTLoginGoogle", r0, new Object[0]);
            a.NO(this.e, "116", "");
        }

        @Override // com.yy.hiyo.login.base.j
        public void b(int r4, Exception r5) {
            String r0 = "google login authorization error, errorCode = " + r4 + " e = " + r5;
            com.yy.base.featurelog.c.b(r0, 0);
            com.yy.base.featurelog.d.b("FTLoginGoogle", r0, new Object[0]);
            a.JO(this.e);
            a r1 = this.e;
            if (r4 != 1) goto L5;
            String r2 = "122";
        L6:
            if (r5 != null) goto L8;
            String r6 = "";
        L9:
            a.NO(r1, r2, r6);
            if (d1.g("googleloginprotect", true) == true) goto L12;
            return;
        L12:
            com.yy.socialplatformbase.a r7 = a.OO(this.e).a();
            if (a.HO(this.e) < 1) goto L18;
            if (r7 == null) goto L19;
            if (r4 == 1) goto L20;
            r7.i(new C2047a(this));
            return;
        L20:
            return;
        L19:
            return;
        L18:
            return;
        L8:
            r6 = r5.getMessage();
            goto L9
        L5:
            r2 = "121";
            goto L6
        }

        @Override // com.yy.hiyo.login.base.j
        public void c(com.yy.socialplatformbase.data.c r5) {
            m.l("GoogleLoginController", "login success!", new Object[0]);
            a.IO(this.e, 0);
            if (r5 != null) goto L5;
        L7:
            com.yy.base.featurelog.c.b("google login authorization sucess, but LoginSuccessResult inval error", 0);
            com.yy.base.featurelog.d.b("FTLoginGoogle", "google login authorization sucess, but LoginSuccessResult inval error", new Object[0]);
            a.NO(this.e, "114", "");
            return;
        L5:
            if (r5.a == null) goto L7;
            com.yy.base.featurelog.c.b("google login authorization sucess", 1);
            com.yy.base.featurelog.d.b("FTLoginGoogle", "google login authorization sucess", new Object[0]);
            a.KO(this.e, r5);
        }
    }

    class b implements i {
        final /* synthetic */ j a;
        final /* synthetic */ a b;

        b(a r1, j r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.socialplatformbase.callback.i
        public void a(@NotNull LoginErrorResult r4) {
            m.l("GoogleLoginController", "[login] onError", new Object[0]);
            j r0 = this.a;
            if (r0 == null) goto L6;
            r0.b(r4.a, r4.b);
            LoginMetricHelper.d(3, r4.d);
            return;
        }

        @Override // com.yy.socialplatformbase.callback.i
        public void b(@NotNull com.yy.socialplatformbase.data.c r4) {
            m.l("GoogleLoginController", "authorization success!", new Object[0]);
            a.SO(this.b, r4);
            if (r4.a == null) goto L7;
            j r0 = this.a;
            if (r0 == null) goto L12;
            r0.c(r4);
            return;
        L12:
            return;
        L7:
            j r5 = this.a;
            if (r5 == null) goto L10;
            r5.b(-1, new RuntimeException("null login suc data"));
        L10:
            LoginMetricHelper.d(3, com.yy.socialplatformbase.data.d.a("203"));
        }

        @Override // com.yy.socialplatformbase.callback.i
        public void onCancel() {
            m.l("GoogleLoginController", "[login] cancel", new Object[0]);
            j r0 = this.a;
            if (r0 == null) goto L6;
            r0.a();
            return;
        }
    }

    class c implements g {
        final /* synthetic */ com.yy.socialplatformbase.data.c a;
        final /* synthetic */ a b;

        /* JADX INFO: renamed from: com.yy.hiyo.login.google.a$c$a, reason: collision with other inner class name */
        class RunnableC2050a implements Runnable {
            final /* synthetic */ c a;

            RunnableC2050a(c r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                Message r0 = Message.obtain();
                r0.what = com.yy.socialplatformbase.b.a;
                r0.obj = 7;
                a.OO(this.a.b).a().k(r0);
            }
        }

        c(a r1, com.yy.socialplatformbase.data.c r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.login.google.a.g
        public void a(String r4) {
            m.l("GoogleLoginController", "[handleAuthSuc] onExchangeTokenSuc", new Object[0]);
            LoginMetricHelper.d(3, "0");
            com.yy.socialplatformbase.data.b r0 = this.a.a;
            r0.b = r4;
            a.TO(this.b, r0);
        }

        @Override // com.yy.hiyo.login.google.a.g
        public void b() {
            u.W(new RunnableC2050a(this));
            a.NO(this.b, "121", "can not exchange token");
            LoginMetricHelper.d(3, com.yy.socialplatformbase.data.d.a("204"));
        }
    }

    class d implements com.yy.hiyo.loginrequest.i {
        final /* synthetic */ long a;
        final /* synthetic */ boolean b;
        final /* synthetic */ a c;

        d(a r1, long r2, boolean r4) {
            this.c = r1;
            this.a = r2;
            this.b = r4;
        }

        @Override // com.yy.hiyo.loginrequest.i
        public void a(n r6) {
            m.l("GoogleLoginController", "[handleAuthSuc] data: %s", new Object[]{r6});
            if (r6 == null) goto L8;
            AccountInfo r7 = AccountInfo.obtain(r6);
            r7.loginType = 3;
            if (a.UO(this.c) == null) goto L7;
            a.UO(this.c).mg(this.c, r7);
        L7:
            LoginMetricHelper.c(1, System.currentTimeMillis() - this.a, "0", "login/thirdpartyAuth");
            return;
        L8:
            a.NO(this.c, "121", "get google user info fail");
        }

        @Override // com.yy.hiyo.loginrequest.i
        public void b(String r6, String r7, String r8) {
            m.d("GoogleLoginController", "[handleAuthSuc] code: %s, des: %s", new Object[]{r6, r7});
            if ("20453".equals(r6) == true) goto L5;
        L12:
            a.NO(this.c, r6, r7);
            LoginMetricHelper.c(1, System.currentTimeMillis() - this.a, r6, "login/thirdpartyAuth");
            return;
        L5:
            if (com.yy.appbase.account.b.n() > 0) goto L8;
            a.OO(this.c).a().q();
        L8:
            if (this.b == false) goto L10;
            Message r9 = Message.obtain();
            r9.what = com.yy.socialplatformbase.b.a;
            int r1 = 8;
        L11:
            r9.obj = Integer.valueOf(r1);
            a.OO(this.c).a().k(r9);
            goto L12
        L10:
            r9 = Message.obtain();
            r9.what = com.yy.socialplatformbase.b.a;
            r1 = 7;
            goto L11
        }
    }

    class e implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ a c;

        e(a r1, String r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.LO(this.c) == null) goto L5;
            a.MO(this.c).al(this.c, this.a, this.b);
        L5:
            this.c.sendMessage(s0.h);
            this.c.sendMessage(s0.o);
        }
    }

    class f implements INetRespCallback<Object> {
        final /* synthetic */ g a;
        final /* synthetic */ a b;

        /* JADX INFO: renamed from: com.yy.hiyo.login.google.a$f$a, reason: collision with other inner class name */
        class RunnableC2051a implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ f b;

            /* JADX INFO: renamed from: com.yy.hiyo.login.google.a$f$a$a, reason: collision with other inner class name */
            class RunnableC2052a implements Runnable {
                final /* synthetic */ String a;
                final /* synthetic */ RunnableC2051a b;

                RunnableC2052a(RunnableC2051a r1, String r2) {
                    this.b = r1;
                    this.a = r2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (this.b.b.a != null) goto L5;
                    return;
                L5:
                    if (TextUtils.isEmpty(this.a) == false) goto L7;
                    this.b.b.a.b();
                    return;
                L7:
                    this.b.b.a.a(this.a);
                }
            }

            RunnableC2051a(f r1, String r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                String r0 = com.yy.base.utils.json.a.f(this.a).getString("access_token");     // Catch: Exception -> L4
            L6:
                u.W(new RunnableC2052a(this, r0));
                return;
            L4:
                e = move-exception;
                m.c("GoogleLoginController", "[exchangeAccessToken]", e, new Object[0]);
                r0 = "";
                goto L6
            }
        }

        f(a r1, g r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ long getCacheEffectiveTime() {
            return com.yy.appbase.http.f.a(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ v1 getRetryStrategy() {
            return com.yy.appbase.http.f.b(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public boolean needToken() {
            return false;
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onError(com.hiyo.grace.g r2, Exception r3, int r4) {
            m.c("GoogleLoginController", "[exchangeAccessToken]", r3, new Object[0]);
            g r5 = this.a;
            if (r5 == null) goto L6;
            r5.b();
            return;
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(String r1, BaseResponseBean<Object> r2, int r3) {
            m.o();
            if (TextUtils.isEmpty(r1) == true) goto L5;
            u.q(new RunnableC2051a(this, r1));
            return;
        L5:
            m.d("GoogleLoginController", "[exchangeAccessToken] empty response", new Object[0]);
            g r4 = this.a;
            if (r4 == null) goto L10;
            r4.b();
            return;
        }
    }

    private interface g {
        void a(String r1);

        void b();
    }

    public a(com.yy.framework.core.m r2, com.yy.hiyo.login.e r3, JLoginTypeInfo r4) {
        super(r2, r3, r4, 3);
        this.h = r3;
        com.yy.hiyo.login.google.b r5 = new com.yy.hiyo.login.google.b();
        this.j = r5;
        r5.a();
    }

    static /* synthetic */ int HO(a r0) {
        return r0.i;
    }

    static /* synthetic */ int IO(a r0, int r1) {
        r0.i = r1;
        return r1;
    }

    static /* synthetic */ int JO(a r2) {
        int r0 = r2.i;
        r2.i = r0 + 1;
        return r0;
    }

    static /* synthetic */ void KO(a r0, com.yy.socialplatformbase.data.c r1) {
        r0.XO(r1);
    }

    static /* synthetic */ com.yy.hiyo.login.e LO(a r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.login.e MO(a r0) {
        return r0.a;
    }

    static /* synthetic */ void NO(a r0, String r1, String r2) {
        r0.YO(r1, r2);
    }

    static /* synthetic */ com.yy.hiyo.login.google.b OO(a r0) {
        return r0.j;
    }

    static /* synthetic */ com.yy.hiyo.login.e PO(a r0) {
        return r0.a;
    }

    static /* synthetic */ Context QO(a r0) {
        return r0.mContext;
    }

    static /* synthetic */ com.yy.hiyo.login.e RO(a r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.socialplatformbase.data.c SO(a r0, com.yy.socialplatformbase.data.c r1) {
        r0.f = r1;
        return r1;
    }

    static /* synthetic */ void TO(a r0, com.yy.socialplatformbase.data.b r1) {
        r0.aP(r1);
    }

    static /* synthetic */ com.yy.hiyo.login.e UO(a r0) {
        return r0.h;
    }

    private void WO(String r4, g r5) {
        com.yy.socialplatformbase.a r0 = this.j.a();
        Message r1 = Message.obtain();
        r1.what = com.yy.socialplatformbase.b.d;
        r1.obj = r4;
        Object r6 = r0.k(r1);
        if ((r6 instanceof Map) == false) goto L5;
        Map r7 = (Map) r6;
    L7:
        HttpUtil.httpReq("https://accounts.google.com/o/oauth2/token", r7, 2, new f(this, r5));
        return;
    L5:
        r7 = null;
        if (com.yy.base.utils.g.e() == false) goto L7;
        throw new RuntimeException("Why params is null!");
    }

    private void XO(com.yy.socialplatformbase.data.c r5) {
        this.h.NA(this);
        m.l("GoogleLoginController", "[handleAuthSuc] start!", new Object[0]);
        if (r5 == null) goto L18;
        com.yy.socialplatformbase.data.b r1 = r5.a;
        if (r1 != null) goto L8;
        return;
    L8:
        if (p1.E(r1.b) == false) goto L12;
        if (p1.G(r5.a.e) == false) goto L12;
    L15:
        aP(r5.a);
        return;
    L12:
        if (p1.G(r5.a.b) == true) goto L14;
    L16:
        m.l("GoogleLoginController", "[handleAuthSuc] exchangeAccessToken!", new Object[0]);
        WO(r5.a.b, new c(this, r5));
        return;
    L14:
        if (p1.G(r5.a.f) == false) goto L16;
    }

    private void YO(String r4, String r5) {
        m.d("GoogleLoginController", "login error:%s %s", new Object[]{r4, r5});
        this.j.a().q();
        u.W(new e(this, r4, r5));
    }

    private void ZO() {
        long r0 = System.currentTimeMillis();
        com.yy.base.featurelog.c.a("start google login");
        com.yy.base.featurelog.d.b("FTLoginGoogle", "start google login", new Object[0]);
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L6;
        sendMessage(s0.h);
        j1.e(this.mContext, x0.k(R.string.check_network_and_retry));
        com.yy.base.featurelog.c.b("start google login network unavailable", 0);
        com.yy.base.featurelog.d.b("FTLoginGoogle", "start google login network unavailable", new Object[0]);
        return;
    L6:
        m.l("GoogleLoginController", "login!", new Object[0]);
        VO(new C2046a(this, r0));
    }

    private void aP(com.yy.socialplatformbase.data.b r10) {
        String r5 = r10.a;
        String r3 = r10.b;
        String r6 = r10.d;
        String r2 = r10.c;
        String r4 = r10.e;
        boolean r11 = p1.G(r4);
        long r0 = System.currentTimeMillis();
        this.h.IL().t(6, r2, r3, r4, r5, r6, new d(this, r0, r11));
    }

    @Override // com.yy.hiyo.login.b
    public void AO(AccountInfo r5, com.yy.hiyo.login.g r6) {
        UserInfo.Builder r7 = new UserInfo.Builder();
        r7.sex(-1L).flag_bit(3L);
        com.yy.socialplatformbase.a r0 = this.j.a();
        if (r0 == null) goto L13;
        Message r1 = Message.obtain();
        r1.what = com.yy.socialplatformbase.b.b;
        Object r2 = r0.k(r1);
        Message r3 = Message.obtain();
        r3.what = com.yy.socialplatformbase.b.c;
        Object r4 = r0.k(r3);
        if ((r2 instanceof String) == false) goto L7;
        r7.nick = (String) r2;
    L9:
        if ((r4 instanceof String) == false) goto L11;
        r7.avatar = (String) r4;
    L12:
        m.l("GoogleLoginController", "get google nick:" + r2 + " avatar:" + r4, new Object[0]);
        goto L13
    L11:
        r4 = "";
        goto L12
    L7:
        r2 = "";
    L13:
        if (r6 == null) goto L16;
        r6.a(r7);
        return;
    }

    @Override // com.yy.hiyo.login.b
    public void CO(Intent r2) {
        this.j.a().u(r2);
    }

    @Override // com.yy.hiyo.login.b
    public void DO() {
        ZO();
    }

    protected void VO(j r4) {
        m.l("GoogleLoginController", "authorization!", new Object[0]);
        this.j.a().p(new b(this, r4));
    }

    public void bP() {
        com.yy.socialplatformbase.a r0 = this.j.a();
        if (r0 == null) goto L6;
        r0.q();
        return;
    }
}
