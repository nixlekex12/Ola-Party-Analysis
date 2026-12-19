package com.yy.hiyo.login.facebook;

import android.content.Context;
import android.os.Message;
import biz.UserInfo;
import com.live.party.R;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.appbase.ui.dialog.k0;
import com.yy.appbase.ui.dialog.l0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.LoginTypeConfigData;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.j1;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.login.account.AccountInfo;
import com.yy.hiyo.login.account.n;
import com.yy.hiyo.login.base.j;
import com.yy.hiyo.login.bean.JLoginTypeInfo;
import com.yy.hiyo.login.s0;
import com.yy.hiyo.login.stat.metric.LoginMetricHelper;
import com.yy.socialplatformbase.callback.i;
import com.yy.socialplatformbase.data.LoginErrorResult;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public class a extends com.yy.hiyo.login.a {
    private volatile int h;
    private volatile boolean i;
    private com.yy.hiyo.login.e j;
    private com.yy.hiyo.login.base.c k;
    private long l;
    private boolean m;

    /* JADX INFO: renamed from: com.yy.hiyo.login.facebook.a$a, reason: collision with other inner class name */
    class C2035a extends j {
        final /* synthetic */ a d;

        /* JADX INFO: renamed from: com.yy.hiyo.login.facebook.a$a$a, reason: collision with other inner class name */
        class C2036a implements com.yy.socialplatformbase.platform.a {
            final /* synthetic */ C2035a a;

            /* JADX INFO: renamed from: com.yy.hiyo.login.facebook.a$a$a$a, reason: collision with other inner class name */
            class RunnableC2037a implements Runnable {
                final /* synthetic */ boolean a;
                final /* synthetic */ String b;
                final /* synthetic */ String c;
                final /* synthetic */ C2036a d;

                /* JADX INFO: renamed from: com.yy.hiyo.login.facebook.a$a$a$a$a, reason: collision with other inner class name */
                class C2038a implements h0 {
                    final /* synthetic */ RunnableC2037a a;

                    C2038a(RunnableC2037a r1) {
                        this.a = r1;
                    }

                    @Override // com.yy.appbase.ui.dialog.h0
                    public void onCancel() {
                        com.yy.hiyo.login.stat.b.I(1, false);
                        m.l("FaceBookLoginController", "push dialog onCancel", new Object[0]);
                        this.a.d.a.d.sendMessage(s0.o);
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
                        com.yy.hiyo.login.stat.b.I(1, true);
                        this.a.d.a.d.sendMessage(s0.o);
                    }
                }

                RunnableC2037a(C2036a r1, boolean r2, String r3, String r4) {
                    this.d = r1;
                    this.a = r2;
                    this.b = r3;
                    this.c = r4;
                }

                @Override // java.lang.Runnable
                public void run() {
                    boolean r1 = false;
                    a.NO(this.d.a.d, false);
                    if (this.a == false) goto L16;
                    if (p1.k(this.b, "com.facebook.katana") == false) goto L16;
                    if (p1.G(this.c) == false) goto L16;
                    String[] r0 = this.c.split("\\.");
                    if (r0.length <= 0) goto L16;
                    int r2 = p1.O(r0[0], -1);
                    if (r2 <= 0) goto L16;
                    if (r2 > 81) goto L16;
                    r1 = true;
                L16:
                    if (a.cP(this.d.a.d) != null) goto L18;
                    return;
                L18:
                    if (this.a == false) goto L20;
                    if (r1 == true) goto L20;
                    return;
                L20:
                    f0 r3 = new f0(g.b.getString(R.string.login_facebook_service_upgrade_tips), g.b.getString(R.string.dialog_ok), g.b.getString(R.string.dialog_btn_no), true, false, new C2038a(this));
                    a.cP(this.d.a.d).showDialog(r3);
                }
            }

            C2036a(C2035a r1) {
                this.a = r1;
            }

            @Override // com.yy.socialplatformbase.platform.a
            public void a(boolean r1, int r2, String r3, String r4) {
                u.W(new RunnableC2037a(this, r1, r4, r3));
            }
        }

        C2035a(a r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.login.base.j
        public void a() {
            a.NO(this.d, false);
            a.bP(this.d, "116", "user cancel");
        }

        @Override // com.yy.hiyo.login.base.j
        public void b(int r4, Exception r5) {
            String r0 = "error empty!";
            if (d1.g("facebookloginprotect", true) == false) goto L11;
            a.RO(this.d);
            a r6 = this.d;
            if (r5 == null) goto L7;
            r0 = r5.toString();
        L7:
            a.bP(r6, "117", r0);
            a.NO(this.d, false);
            com.yy.socialplatformbase.a r7 = com.yy.socialplatformbase.c.c().d(5);
            if (a.OO(this.d) < 2) goto L16;
            if (r7 == null) goto L17;
            r7.i(new C2036a(this));
            return;
        L17:
            return;
        L16:
            return;
        L11:
            a.NO(this.d, false);
            a r8 = this.d;
            if (r5 == null) goto L14;
            r0 = r5.toString();
        L14:
            a.bP(r8, "117", r0);
        }

        @Override // com.yy.hiyo.login.base.j
        public void c(com.yy.socialplatformbase.data.c r3) {
            a.NO(this.d, false);
            a.QO(this.d, 0);
            if (r3 != null) goto L5;
        L7:
            a.bP(this.d, "114", "login data invalid");
            return;
        L5:
            if (r3.a == null) goto L7;
            this.d.nP(r3);
        }
    }

    class b implements Runnable {
        final /* synthetic */ a a;

        b(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.oP();
        }
    }

    class c implements Runnable {
        final /* synthetic */ j a;
        final /* synthetic */ long b;
        final /* synthetic */ a c;

        /* JADX INFO: renamed from: com.yy.hiyo.login.facebook.a$c$a, reason: collision with other inner class name */
        class C2039a implements i {
            final /* synthetic */ c a;

            C2039a(c r1) {
                this.a = r1;
            }

            @Override // com.yy.socialplatformbase.callback.i
            public void a(LoginErrorResult r5) {
                a.iP(this.a.c, r5);
                m.l("FaceBookLoginController", "authorization onError!", new Object[0]);
                a.fP(this.a.c, true);
                StringBuilder r1 = new StringBuilder();
                r1.append("authorization onError, due = ");
                if (r5 == null) goto L5;
                String r2 = r5.toString();
            L6:
                r1.append(r2);
                String r3 = r1.toString();
                com.yy.base.featurelog.c.g(r3, 0);
                com.yy.base.featurelog.d.b("FTLoginFacebook", r3, new Object[0]);
                if (r5 == null) goto L12;
                j r0 = this.a.a;
                if (r0 == null) goto L13;
                r0.a = r5.e;
                r0.b = r5.f;
                r0.b(r5.a, r5.b);
                LoginMetricHelper.d(2, r5.d);
                return;
            L13:
                return;
            L12:
                return;
            L5:
                r2 = "";
                goto L6
            }

            @Override // com.yy.socialplatformbase.callback.i
            public void b(@NotNull com.yy.socialplatformbase.data.c r10) {
                a.gP(this.a.c, r10);
                m.l("FaceBookLoginController", "authorization success!", new Object[0]);
                a.fP(this.a.c, true);
                if (r10.a != null) goto L5;
                com.yy.base.featurelog.c.g("facebook authorization sucess, but result authorizedData is null", 0);
                com.yy.base.featurelog.d.b("FTLoginFacebook", "facebook authorization sucess, but result authorizedData is null", new Object[0]);
                j r0 = this.a.a;
                if (r0 == null) goto L16;
                com.yy.socialplatformbase.data.b r11 = r10.a;
                r0.a = r11.g;
                r0.b = r11.h;
                r0.b(-1, new RuntimeException(""));
                String r12 = com.yy.socialplatformbase.data.d.a("100");
            L13:
                LoginMetricHelper.d(2, r12);
                return;
            L16:
                return;
            L5:
                if (this.a.a == null) goto L15;
                long r5 = System.currentTimeMillis() - a.hP(this.a.c);
                String r1 = "facebook authorization sucess time = " + r5;
                com.yy.base.featurelog.c.g(r1, 1);
                com.yy.base.featurelog.d.b("FTLoginFacebook", r1, new Object[0]);
                if (g.f == false) goto L9;
                ToastUtils.q(g.b, "Facebook login time = " + r5, 1);
            L9:
                j r2 = this.a.a;
                com.yy.socialplatformbase.data.b r3 = r10.a;
                r2.a = r3.g;
                r2.b = r3.h;
                r2.c(r10);
                r12 = "0";
                goto L13
            }

            @Override // com.yy.socialplatformbase.callback.i
            public void onCancel() {
                m.l("FaceBookLoginController", "authorization cancel!", new Object[0]);
                a.fP(this.a.c, true);
                String r1 = "authorization cancel, time interval = " + (System.currentTimeMillis() - this.a.b);
                com.yy.base.featurelog.c.g(r1, 0);
                com.yy.base.featurelog.d.b("FTLoginFacebook", r1, new Object[0]);
                j r0 = this.a.a;
                if (r0 == null) goto L6;
                r0.a();
                return;
            }
        }

        c(a r1, j r2, long r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            m.l("FaceBookLoginController", "authorization start2!", new Object[0]);
            a.dP(this.c, null);
            a.eP(this.c, null);
            a.fP(this.c, false);
            com.yy.socialplatformbase.a r0 = com.yy.socialplatformbase.c.c().d(5);
            if (r0 == null) goto L6;
            r0.p(new C2039a(this));
            return;
        }
    }

    class d implements com.yy.hiyo.loginrequest.i {
        final /* synthetic */ long a;
        final /* synthetic */ a b;

        d(a r1, long r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.loginrequest.i
        public void a(n r9) {
            m.l("FaceBookLoginController", "loginWithThirdParty onSuccess!", new Object[0]);
            if (r9 != null) goto L6;
            com.yy.base.featurelog.c.g("login LoginData is null", 0);
            com.yy.base.featurelog.d.b("FTLoginFacebook", "login LoginData is null", new Object[0]);
            a.bP(this.b, "117", "get facebook userinfo error!");
            return;
        L6:
            LoginMetricHelper.c(1, System.currentTimeMillis() - this.a, "0", "login/thirdpartyAuth");
            AccountInfo r10 = AccountInfo.obtain(r9);
            r10.loginType = 1;
            m.l("FaceBookLoginController", "loginWithThirdParty onSuccess2!", new Object[0]);
            com.yy.base.featurelog.c.g("login authorization info to service sucess", 1);
            com.yy.base.featurelog.d.b("FTLoginFacebook", "login authorization info to service sucess", new Object[0]);
            if (a.PO(this.b) == null) goto L10;
            a.SO(this.b).mg(this.b, r10);
        L10:
            if (a.TO(this.b) == null) goto L12;
            a.TO(this.b).onSuccess();
            a.UO(this.b, null);
        L12:
            com.yy.hiyo.login.i.e().g();
        }

        @Override // com.yy.hiyo.loginrequest.i
        public void b(String r3, String r4, String r5) {
            String r6 = "login authorization info to service fail, errorCode = " + r3 + "  exceptionDue = " + r5;
            com.yy.base.featurelog.c.g(r6, 0);
            com.yy.base.featurelog.d.b("FTLoginFacebook", r6, new Object[0]);
            a.bP(this.b, r3, r4);
            LoginMetricHelper.c(1, System.currentTimeMillis() - this.a, r3, "login/thirdpartyAuth");
        }
    }

    class e implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ a c;

        /* JADX INFO: renamed from: com.yy.hiyo.login.facebook.a$e$a, reason: collision with other inner class name */
        class C2040a implements l0 {
            final /* synthetic */ e a;

            C2040a(e r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.ui.dialog.l0
            public void onOk() {
                com.yy.yylite.commonbase.hiido.i.P(com.yy.yylite.commonbase.hiido.a.o().d("20023769").p("function_id", "facebook_lite_fail_message_click"));
                m.d("FaceBookLoginController", "facebook_lite_fail_message_click!", new Object[0]);
            }
        }

        e(a r1, String r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.LOGIN_TYPE_CONFIG);
            String r1 = g.b.getString(R.string.facebook_lite_logint_error_tips);
            if ((r0 instanceof LoginTypeConfigData) == false) goto L12;
            LoginTypeConfigData r2 = (LoginTypeConfigData) r0;
            if (r2.facebookLiteErrorTipSwitch != 1) goto L7;
            boolean r3 = true;
        L9:
            if (p1.G(r2.facebookLiteErrorTips) == false) goto L11;
            r1 = r2.facebookLiteErrorTips;
        L11:
            m.d("FaceBookLoginController", "config facebookLiteErrorTipSwitch:%b,facebookLiteErrorTips:%s, errorType:%s", new Object[]{Boolean.valueOf(r3), r1, this.a});
        L13:
            if (r3 == true) goto L15;
        L23:
            boolean r4 = false;
        L24:
            if (r4 == false) goto L30;
            if (a.XO(this.c) == null) goto L28;
            a.YO(this.c).z7(this.c, true, this.a, this.b);
        L28:
            m.d("FaceBookLoginController", "facebook lite app Installed, show dialog!", new Object[0]);
            com.yy.yylite.commonbase.hiido.i.P(com.yy.yylite.commonbase.hiido.a.o().d("20023769").p("function_id", "facebook_lite_fail_message_show"));
            k0 r5 = new k0(r1, true, new C2040a(this));
            r5.f(false);
            a.cP(this.c).showDialog(r5);
        L33:
            if (a.TO(this.c) == null) goto L35;
            a.TO(this.c).onError(this.a, this.b);
            a.UO(this.c, null);
        L35:
            this.c.sendMessage(s0.h);
            this.c.sendMessage(s0.o);
            return;
        L30:
            if (a.ZO(this.c) == null) goto L33;
            a.aP(this.c).al(this.c, this.a, this.b);
            goto L33
        L15:
            if (p1.m(this.a, "114") == true) goto L23;
            if (com.yy.socialplatformbase.c.a(a.VO(this.c), "com.facebook.katana") == true) goto L22;
            m.d("FaceBookLoginController", "facebook app not Installed!", new Object[0]);
            if (com.yy.socialplatformbase.c.a(a.WO(this.c), "com.facebook.lite") == false) goto L21;
            r4 = true;
            goto L24
        L21:
            m.d("FaceBookLoginController", "facebook lite app not Installed!", new Object[0]);
            goto L23
        L22:
            m.d("FaceBookLoginController", "facebook app Installed!", new Object[0]);
            goto L23
        L7:
            r3 = false;
            goto L9
        L12:
            m.d("FaceBookLoginController", "facebookLiteErrorTipSwitch:%b,facebookLiteErrorTips:%s, errorType:%s", new Object[]{Boolean.FALSE, r1, this.a});
            r3 = false;
            goto L13
        }
    }

    public a(com.yy.framework.core.m r3, com.yy.hiyo.login.e r4, JLoginTypeInfo r5) {
        super(r3, r4, r5, 1);
        this.l = System.currentTimeMillis();
        this.m = g.t;
        this.j = r4;
        com.yy.socialplatformbase.c.c().d(5);
        z.i().p(com.yy.framework.core.e.e, this);
    }

    static /* synthetic */ boolean NO(a r0, boolean r1) {
        r0.i = r1;
        return r1;
    }

    static /* synthetic */ int OO(a r0) {
        return r0.h;
    }

    static /* synthetic */ com.yy.hiyo.login.e PO(a r0) {
        return r0.a;
    }

    static /* synthetic */ int QO(a r0, int r1) {
        r0.h = r1;
        return r1;
    }

    static /* synthetic */ int RO(a r2) {
        int r0 = r2.h;
        r2.h = r0 + 1;
        return r0;
    }

    static /* synthetic */ com.yy.hiyo.login.e SO(a r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.login.base.c TO(a r0) {
        return r0.k;
    }

    static /* synthetic */ com.yy.hiyo.login.base.c UO(a r0, com.yy.hiyo.login.base.c r1) {
        r0.k = r1;
        return r1;
    }

    static /* synthetic */ Context VO(a r0) {
        return r0.mContext;
    }

    static /* synthetic */ Context WO(a r0) {
        return r0.mContext;
    }

    static /* synthetic */ com.yy.hiyo.login.e XO(a r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.login.e YO(a r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.login.e ZO(a r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.login.e aP(a r0) {
        return r0.a;
    }

    static /* synthetic */ void bP(a r0, String r1, String r2) {
        r0.mP(r1, r2);
    }

    static /* synthetic */ com.yy.hiyo.login.e cP(a r0) {
        return r0.j;
    }

    static /* synthetic */ LoginErrorResult dP(a r0, LoginErrorResult r1) {
        r0.g = r1;
        return r1;
    }

    static /* synthetic */ com.yy.socialplatformbase.data.c eP(a r0, com.yy.socialplatformbase.data.c r1) {
        r0.f = r1;
        return r1;
    }

    static /* synthetic */ void fP(a r0, boolean r1) {
        r0.lP(r1);
    }

    static /* synthetic */ com.yy.socialplatformbase.data.c gP(a r0, com.yy.socialplatformbase.data.c r1) {
        r0.f = r1;
        return r1;
    }

    static /* synthetic */ long hP(a r2) {
        return r2.l;
    }

    static /* synthetic */ LoginErrorResult iP(a r0, LoginErrorResult r1) {
        r0.g = r1;
        return r1;
    }

    private void lP(boolean r4) {
        if (d1.g("fb_login_disable_event_close", false) == true) goto L6;
        com.yy.socialplatformbase.a r0 = com.yy.socialplatformbase.c.c().d(5);
        Message r1 = Message.obtain();
        r1.what = com.yy.socialplatformbase.b.h;
        r1.obj = Boolean.valueOf(r4);
        r0.k(r1);
        return;
    }

    private void mP(String r4, String r5) {
        m.d("FaceBookLoginController", "login error:%s %s", new Object[]{r4, r5});
        u.W(new e(this, r4, r5));
    }

    private void qP() {
        if (com.yy.base.utils.network.g.N(g.b) == true) goto L7;
        sendMessage(s0.h);
        j1.e(this.mContext, x0.k(R.string.check_network_and_retry));
        com.yy.base.featurelog.c.g("network unavailable", 0);
        com.yy.base.featurelog.d.b("FTLoginFacebook", "network unavailable", new Object[0]);
        return;
    L7:
        if (this.i == false) goto L10;
        com.yy.base.featurelog.c.f("logining");
        com.yy.base.featurelog.d.b("FTLoginFacebook", "logining", new Object[0]);
        return;
    L10:
        this.i = true;
        jP(new C2035a(this));
    }

    @Override // com.yy.hiyo.login.b
    public void AO(AccountInfo r3, com.yy.hiyo.login.g r4) {
        JO(false, 5, r3, r4);
    }

    @Override // com.yy.hiyo.login.b
    public void DO() {
        com.yy.base.featurelog.c.f("start login");
        com.yy.base.featurelog.d.b("FTLoginFacebook", "start login", new Object[0]);
        this.l = System.currentTimeMillis();
        qP();
    }

    @Override // com.yy.hiyo.login.a
    public String HO() {
        return "facebook";
    }

    @Override // com.yy.hiyo.login.a
    public String IO() {
        return "117";
    }

    @Override // com.yy.hiyo.login.a
    public void KO(com.yy.hiyo.login.g r1, String r2, AccountInfo r3, com.yy.socialplatformbase.d r4) {
        if (r4 == null) goto L11;
        if (r3 == null) goto L11;
        if (r3.isValid() == false) goto L11;
        UserInfo.Builder r5 = FO(r4);
        r5.uid(Long.valueOf(r3.uuid));
        if (r1 == null) goto L13;
        r1.a(r5);
        return;
    L13:
        return;
    L11:
        LO(r1, "117", "get facebook userinfo error!");
    }

    public void jP(j r6) {
        long r0 = System.currentTimeMillis();
        m.l("FaceBookLoginController", "authorization start!", new Object[0]);
        u.t(new b(this), new c(this, r6, r0));
    }

    public void kP() {
        com.yy.socialplatformbase.a r0 = com.yy.socialplatformbase.c.c().d(5);
        if (r0 == null) goto L6;
        r0.b();
        return;
    }

    public void nP(com.yy.socialplatformbase.data.c r8) {
        m.l("FaceBookLoginController", "handleLoginResult!", new Object[0]);
        this.j.NA(this);
        com.yy.socialplatformbase.data.b r9 = r8.a;
        String r4 = r9.a;
        String r3 = r9.b;
        String r2 = r9.c;
        String r5 = r9.d;
        long r0 = System.currentTimeMillis();
        this.j.IL().s(5, r2, r3, r4, r5, new d(this, r0));
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(y r2) {
        super.notify(r2);
        if (r2.a == com.yy.framework.core.e.e) goto L5;
        return;
    L5:
        if (this.m == false) goto L7;
    L9:
        this.m = g.t;
        return;
    L7:
        if (g.t == false) goto L9;
        lP(true);
        goto L9
    }

    public void oP() {
        com.yy.socialplatformbase.a r0 = com.yy.socialplatformbase.c.c().d(5);
        if (r0 == null) goto L6;
        r0.q();
        return;
    }

    public void pP(com.yy.hiyo.login.base.c r1) {
        this.k = r1;
    }
}
