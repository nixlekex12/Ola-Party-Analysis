package com.yy.hiyo.login;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Message;
import android.os.SystemClock;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import biz.UserInfo;
import com.inmobi.commons.core.configs.CrashConfig;
import com.live.party.R;
import com.yy.appbase.account.LoginTypeData;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.risk.RiskSdk;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.apppolicy.AppPolicyModuleData;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.base.utils.j1;
import com.yy.base.utils.p1;
import com.yy.base.utils.q1;
import com.yy.base.utils.r;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.login.account.AccountInfo;
import com.yy.hiyo.login.basicprofile.SetPwdWindow;
import com.yy.hiyo.login.bean.JLoginTypeInfo;
import com.yy.hiyo.login.request.LoginRequestManager;
import com.yy.hiyo.login.security.service.LoginService;
import com.yy.hiyo.login.stat.metric.LoginMetricHelper;
import com.yy.hiyo.login.tiktok.TikTokController;
import com.yy.hiyo.login.zalo.ZaloLoginController;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public class g0 extends com.yy.framework.core.l implements com.yy.hiyo.login.f, com.yy.hiyo.login.e, com.yy.hiyo.login.base.f {
    private long A;
    private int B;
    private String C;
    private com.yy.hiyo.login.stat.b D;
    private com.yy.socialplatformbase.data.c E;
    private int F;
    private long G;
    private com.yy.hiyo.login.base.e H;
    private int I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private int f988J;
    private String K;
    private int L;

    @Nullable
    private com.yy.hiyo.login.nonlogin.c M;
    private com.yy.hiyo.login.bean.e N;
    private boolean O;
    private long P;
    private final com.yy.hiyo.login.exception.a Q;
    private long R;
    private final Runnable S;
    private com.yy.hiyo.login.relogin.q a;
    private com.yy.hiyo.login.relogin.c b;
    private com.yy.hiyo.login.phone.h c;
    private com.yy.hiyo.login.phone.h d;
    private com.yy.hiyo.login.facebook.a f;
    private com.yy.hiyo.login.google.a g;
    private com.yy.hiyo.login.guest.a h;
    private com.yy.hiyo.login.basicprofile.a i;
    private com.yy.hiyo.login.line.a j;
    private com.yy.hiyo.login.vk.a k;
    private ZaloLoginController l;
    private com.yy.hiyo.login.snapchat.f m;
    private com.yy.hiyo.login.module.b n;
    private com.yy.hiyo.login.hw.a o;
    private TikTokController p;
    private LoginTypeSelectWindow q;
    private com.yy.hiyo.login.base.h r;
    private boolean s;
    private boolean t;
    private final boolean u;
    private boolean v;
    private boolean w;
    private boolean x;
    private boolean y;
    private com.yy.hiyo.login.phone.windows.b z;

    class a implements Runnable {
        final /* synthetic */ g0 a;

        a(g0 r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            ((com.yy.appbase.service.o) this.a.getServiceManager().U(com.yy.appbase.service.o.class)).Oz();
        }
    }

    class b implements com.yy.hiyo.login.basicprofile.a.n {
        final /* synthetic */ AccountInfo a;
        final /* synthetic */ com.yy.hiyo.login.b b;
        final /* synthetic */ g0 c;

        b(g0 r1, AccountInfo r2, com.yy.hiyo.login.b r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.login.basicprofile.a.n
        public void a(long r5, boolean r7) {
            this.c.getDialogLinkManager().a();
            boolean r6 = true;
            Object[] r8 = new Object[1];
            if (r7 == false) goto L5;
            String r0 = "true";
        L6:
            r8[0] = r0;
            com.yy.base.logger.m.l("LoginController", "login success check profile : hasUpdated %s", r8);
            if (r7 == false) goto L13;
            g0.KO(this.c).bP(this.a.uuid);
            g0 r9 = this.c;
            if (this.b == g0.bP(r9)) goto L12;
            r6 = false;
        L12:
            g0.WO(r9, r6);
            ((com.yy.hiyo.login.security.route.a) this.c.getServiceManager().U(com.yy.hiyo.login.security.route.a.class)).ge();
            return;
        L13:
            g0.cP(this.c, this.b, this.a);
            return;
        L5:
            r0 = "false";
            goto L6
        }

        @Override // com.yy.hiyo.login.basicprofile.a.n
        public void onError(long r3, String r5, String r6) {
            this.c.getDialogLinkManager().a();
            boolean r4 = false;
            com.yy.base.logger.m.l("LoginController", "login success check profile erorr!", new Object[0]);
            g0 r7 = this.c;
            if (this.b != g0.bP(r7)) goto L5;
            r4 = true;
        L5:
            g0.WO(r7, r4);
            if (com.yy.base.g.f == false) goto L8;
            this.c.al(this.b, r5, r6);
        L8:
            ((com.yy.hiyo.login.security.route.a) this.c.getServiceManager().U(com.yy.hiyo.login.security.route.a.class)).ge();
        }
    }

    class c implements com.yy.hiyo.login.g {
        final /* synthetic */ com.yy.hiyo.login.b a;
        final /* synthetic */ AccountInfo b;
        final /* synthetic */ g0 c;

        c(g0 r1, com.yy.hiyo.login.b r2, AccountInfo r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.login.g
        public void a(UserInfo.Builder r8) {
            this.c.getDialogLinkManager().a();
            String r5 = r8.nick;
            String r6 = r8.avatar;
            com.yy.hiyo.login.internal.a.a((com.yy.hiyo.login.security.setting.h) this.c.getServiceManager().U(com.yy.hiyo.login.security.setting.h.class), this.a, com.yy.appbase.account.b.n(), r5, r6);
            if (this.a != g0.dP(this.c)) goto L6;
            g0.KO(this.c).bP(this.b.uuid);
            g0.bP(this.c);
            g0.WO(this.c, false);
        L9:
            v0.x(this.a, r8);
            return;
        L6:
            if (g0.eP(this.c) == null) goto L8;
            g0.eP(this.c).D();
        L8:
            g0.KO(this.c).VO(r8);
            goto L9
        }

        @Override // com.yy.hiyo.login.g
        public void onError(String r1, String r2) {
            this.c.getDialogLinkManager().a();
            if (g0.eP(this.c) == null) goto L5;
            g0.eP(this.c).D();
        L5:
            g0.KO(this.c).UO();
            v0.x(this.a, null);
        }
    }

    class d implements com.yy.hiyo.login.basicprofile.b {
        final /* synthetic */ g0 a;

        d(g0 r1) {
            this.a = r1;
        }

        public static /* synthetic */ Unit c(d r0) {
            return r0.e();
        }

        private void d() {
            g0.LO(this.a).closeWindow(true);
            g0.WO(this.a, false);
        }

        private /* synthetic */ Unit e() {
            d();
            return null;
        }

        @Override // com.yy.hiyo.login.basicprofile.b
        public com.yy.hiyo.login.stat.b a() {
            return g0.eP(this.a);
        }

        @Override // com.yy.hiyo.login.basicprofile.b
        public void b(long r5) {
            g0.KO(this.a).bP(r5);
            com.yy.hiyo.login.security.route.a r6 = (com.yy.hiyo.login.security.route.a) this.a.getServiceManager().U(com.yy.hiyo.login.security.route.a.class);
            AccountInfo r7 = com.yy.hiyo.login.account.m.q().n();
            com.yy.base.logger.m.l("LoginController", "onProfileInfoSaved isNewPasswordUi %s,hasPhonePwd %s, type %s", new Object[]{Boolean.valueOf(r6.Gh()), Boolean.valueOf(r7.hasPhonePwd), Integer.valueOf(r7.loginType)});
            if (r7.loginType == 2) goto L5;
        L9:
            d();
            return;
        L5:
            if (r7.hasPhonePwd == true) goto L9;
            if (r6.Gh() == false) goto L9;
            r6.p3(new f0(this));
        }
    }

    class e implements com.yy.hiyo.login.basicprofile.a.n {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ com.yy.hiyo.login.base.n d;
        final /* synthetic */ g0 e;

        e(g0 r1, String r2, String r3, String r4, com.yy.hiyo.login.base.n r5) {
            this.e = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // com.yy.hiyo.login.basicprofile.a.n
        public void a(long r3, boolean r5) {
            if (r5 == false) goto L5;
            this.e.IL().a0(this.a, this.b, this.c, this.d);
            return;
        }

        @Override // com.yy.hiyo.login.basicprofile.a.n
        public void onError(long r1, String r3, String r4) {
            com.yy.hiyo.login.base.n r2 = this.d;
            if (r2 == null) goto L6;
            r2.onError(-1, r4);
            return;
        }
    }

    class f implements com.yy.hiyo.loginrequest.i {
        final /* synthetic */ long a;
        final /* synthetic */ int b;
        final /* synthetic */ g0 c;

        class a implements Runnable {
            final /* synthetic */ f a;

            a(f r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.c.iQ(5);
            }
        }

        class b implements Runnable {
            final /* synthetic */ f a;

            b(f r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                g0.jP(this.a.c);
            }
        }

        f(g0 r1, long r2, int r4) {
            this.c = r1;
            this.a = r2;
            this.b = r4;
        }

        @Override // com.yy.hiyo.loginrequest.i
        public void a(com.yy.hiyo.login.account.n r9) {
            com.yy.base.logger.m.l("LoginController", "refresh account token success: %d", new Object[]{Long.valueOf(r9.b)});
            AccountInfo r1 = com.yy.hiyo.login.account.m.q().n();
            if (r1 != null) goto L5;
        L11:
            g0.gP(this.c, false);
            g0.hP(this.c, false);
            LoginMetricHelper.c(1, System.currentTimeMillis() - g0.iP(this.c), "0", "login/refreshAuth");
            return;
        L5:
            if (r1.uuid <= 0) goto L11;
            if (this.a != r1.uuid) goto L11;
            if (this.b != r1.loginType) goto L11;
            AccountInfo r10 = AccountInfo.obtain(r9);
            r10.loginType = r1.loginType;
            g0.fP(this.c, r10);
            goto L11
        }

        @Override // com.yy.hiyo.loginrequest.i
        public void b(String r5, String r6, String r7) {
            g0.hP(this.c, false);
            com.yy.base.logger.m.d("LoginController", "refreshAccountToken error: %s", new Object[]{r5});
            if (com.yy.hiyo.loginrequest.m.a(r5) == false) goto L9;
            Runnable r8 = new a(this);
            if (com.yy.base.g.o == false) goto L7;
            long r0 = 0;
        L11:
            com.yy.base.taskexecutor.u.X(r8, r0);
        L12:
            LoginMetricHelper.c(1, System.currentTimeMillis() - g0.iP(this.c), r5, "login/refreshAuth");
            return;
        L7:
            r0 = 2000;
            goto L11
        L9:
            if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == false) goto L12;
            r8 = new b(this);
            r0 = 600000;
            goto L11
        }
    }

    class g implements Runnable {
        final /* synthetic */ g0 a;

        g(g0 r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            g0.gP(this.a, true);
            g0.jP(this.a);
        }
    }

    class h extends com.yy.hiyo.login.base.j {
        final /* synthetic */ com.yy.hiyo.login.base.b d;
        final /* synthetic */ g0 e;

        class a implements com.yy.hiyo.loginrequest.i {
            final /* synthetic */ long a;
            final /* synthetic */ String b;
            final /* synthetic */ h c;

            a(h r1, long r2, String r4) {
                this.c = r1;
                this.a = r2;
                this.b = r4;
            }

            @Override // com.yy.hiyo.loginrequest.i
            public void a(com.yy.hiyo.login.account.n r6) {
                AccountInfo r0 = com.yy.hiyo.login.account.m.q().n();
                if (r0 != null) goto L5;
            L7:
                g0.MO(this.c.e, this.a, this.b);
                com.yy.hiyo.login.base.b r7 = this.c.d;
                if (r7 == null) goto L10;
                r7.onSuccess();
            L10:
                com.yy.base.logger.m.l("LoginController", "handleBindFacebook bind success! ", new Object[0]);
                return;
            L5:
                if (r0.uuid != this.a) goto L7;
                AccountInfo r8 = AccountInfo.obtain(r6);
                g0.fP(this.c.e, r8);
                goto L7
            }

            @Override // com.yy.hiyo.loginrequest.i
            public void b(String r5, String r6, String r7) {
                if (r5 != null) goto L5;
            L11:
                com.yy.hiyo.login.base.b r1 = this.c.d;
                if (r1 == null) goto L14;
                r1.a(p1.N(r5), new RuntimeException(r6));
            L14:
                com.yy.base.logger.m.d("LoginController", "handleBindFacebook bind error:%s %s! ", new Object[]{r5, r6});
                return;
            L5:
                if (r5.equals("20411") == false) goto L11;
                g0.MO(this.c.e, this.a, this.b);
                com.yy.hiyo.login.base.b r8 = this.c.d;
                if (r8 == null) goto L9;
                r8.onSuccess();
            L9:
                com.yy.base.logger.m.l("LoginController", "handleBindFacebook bind success! ", new Object[0]);
            }
        }

        h(g0 r1, com.yy.hiyo.login.base.b r2) {
            this.e = r1;
            this.d = r2;
        }

        @Override // com.yy.hiyo.login.base.j
        public void a() {
            com.yy.hiyo.login.base.b r0 = this.d;
            if (r0 == null) goto L6;
            r0.onCancel();
            return;
        }

        @Override // com.yy.hiyo.login.base.j
        public void b(int r3, Exception r4) {
            com.yy.hiyo.login.base.b r0 = this.d;
            if (r0 == null) goto L5;
            r0.a(r3, r4);
        L5:
            Object[] r1 = new Object[2];
            r1[0] = Integer.valueOf(r3);
            if (r4 == null) goto L8;
            String r5 = r4.toString();
        L9:
            r1[1] = r5;
            com.yy.base.logger.m.d("LoginController", "handleBindFacebook auth error:%d %s", r1);
            return;
        L8:
            r5 = "";
            goto L9
        }

        @Override // com.yy.hiyo.login.base.j
        public void c(com.yy.socialplatformbase.data.c r10) {
            AccountInfo r2 = com.yy.hiyo.login.account.m.q().n();
            if (r10 == null) goto L8;
            if (r2 == null) goto L8;
            g0.kP(this.e, r10);
            long r0 = r2.uuid;
            com.yy.socialplatformbase.data.b r11 = r10.a;
            String r6 = r11.a;
            String r5 = r11.b;
            String r4 = r11.c;
            String r7 = r11.d;
            this.e.IL().G(r2, 5, r4, r5, r6, r7, new a(this, r0, r6));
            return;
        L8:
            com.yy.hiyo.login.base.b r12 = this.d;
            if (r12 == null) goto L11;
            r12.a(-1, new RuntimeException("login result empty!"));
        L11:
            com.yy.base.logger.m.d("LoginController", "handleBindFacebook accountInfo null! ", new Object[0]);
        }
    }

    class i implements com.yy.hiyo.login.request.b {
        final /* synthetic */ AccountInfo a;
        final /* synthetic */ long b;
        final /* synthetic */ com.yy.hiyo.login.base.i c;
        final /* synthetic */ g0 d;

        i(g0 r1, AccountInfo r2, long r3, com.yy.hiyo.login.base.i r5) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r5;
        }

        @Override // com.yy.hiyo.login.request.b
        public void a(String r3, Throwable r4) {
            com.yy.hiyo.login.base.i r0 = this.c;
            if (r0 == null) goto L5;
            r0.a(p1.N(r3), r4);
        L5:
            Object[] r1 = new Object[2];
            r1[0] = r3;
            if (r4 == null) goto L8;
            String r5 = r4.toString();
        L9:
            r1[1] = r5;
            com.yy.base.logger.m.d("LoginController", "get bind statu errored:%s %s", r1);
            return;
        L8:
            r5 = "";
            goto L9
        }

        @Override // com.yy.hiyo.login.request.b
        public void b(SparseArray<String> r7) {
            com.yy.base.utils.d1.u("key_facebook_has_check_bind" + this.a.uuid, true);
            if (r7 == null) goto L14;
            String r8 = r7.get(5);
            if (p1.G(r8) == false) goto L10;
            g0.MO(this.d, this.b, r8);
            com.yy.hiyo.login.base.i r0 = this.c;
            if (r0 == null) goto L9;
            r0.b(true, r8);
        L9:
            com.yy.base.logger.m.l("LoginController", "has binded! ", new Object[0]);
            return;
        L10:
            com.yy.hiyo.login.base.i r9 = this.c;
            if (r9 == null) goto L13;
            r9.b(false, "");
        L13:
            com.yy.base.logger.m.l("LoginController", "has not binded! ", new Object[0]);
            return;
        L14:
            com.yy.hiyo.login.base.i r10 = this.c;
            if (r10 == null) goto L20;
            r10.a(-1, new RuntimeException(""));
            com.yy.base.logger.m.d("LoginController", "get bind statu errored empty!", new Object[0]);
            return;
        }
    }

    class j implements Runnable {
        final /* synthetic */ g0 a;

        j(g0 r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (g0.NO(this.a) == false) goto L5;
            return;
        L5:
            if (g0.OO(this.a) == false) goto L7;
            return;
        L7:
            if (g0.PO(this.a) == false) goto L9;
            return;
        L9:
            if (com.yy.appbase.account.b.n() <= 0) goto L11;
            return;
        L11:
            if (g0.QO(this.a).f() != g0.RO(this.a)) goto L14;
            return;
        L14:
            if (com.yy.base.utils.g.e() == true) goto L22;
            if (com.yy.base.env.l.F() == true) goto L22;
            if (com.yy.base.env.m.e == true) goto L22;
            if (com.yy.base.utils.g.d() == true) goto L22;
        L27:
            if (g0.UO(this.a).GP() == false) goto L29;
            return;
        L29:
            if (g0.VO(this.a).GP() == false) goto L31;
            return;
        L31:
            if (g0.KO(this.a).TO() == false) goto L33;
            return;
        L33:
            if ((g0.XO(this.a).f() instanceof com.yy.hiyo.login.security.route.b) == true) goto L43;
            com.yy.base.logger.m.l("LoginController", "onWindowHidden openLoginSelect", new Object[0]);
            g0.YO(this.a, true, null, "");
            return;
        L43:
            return;
        L22:
            if (g0.SO(this.a).f() == null) goto L27;
            if (g0.TO(this.a).f().getWindowType() != 104) goto L27;
        }
    }

    class k implements Runnable {
        final /* synthetic */ g0 a;

        k(g0 r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (g0.ZO(this.a) == null) goto L6;
            g0.aP(this.a).t(g0.ZO(this.a));
            return;
        }
    }

    class l implements com.yy.hiyo.login.zalo.a {
        final /* synthetic */ com.yy.hiyo.login.base.b a;
        final /* synthetic */ g0 b;

        l(g0 r1, com.yy.hiyo.login.base.b r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.login.zalo.a
        public void a(int r2, Exception r3) {
            com.yy.hiyo.login.base.b r0 = this.a;
            if (r0 == null) goto L6;
            r0.a(r2, r3);
            return;
        }

        @Override // com.yy.hiyo.login.zalo.a
        public void b(AccountInfo r2) {
            g0.fP(this.b, r2);
            com.yy.hiyo.login.base.b r3 = this.a;
            if (r3 == null) goto L6;
            r3.onSuccess();
            return;
        }
    }

    public g0(com.yy.framework.core.m r6) {
        super(r6);
        this.s = true;
        this.u = true;
        this.v = true;
        this.A = -1;
        this.B = -1;
        this.C = "";
        this.I = -1;
        this.f988J = -1;
        this.L = -1;
        this.Q = new com.yy.hiyo.login.exception.a();
        this.R = 0;
        this.S = new k(this);
        OP();
        registerMessage(s0.b);
        registerMessage(s0.d);
        registerMessage(s0.e);
        registerMessage(s0.g);
        registerMessage(s0.c);
        registerMessage(s0.a);
        registerMessage(s0.h);
        registerMessage(s0.k);
        registerMessage(com.yy.framework.core.d.MSG_FACEBOOK_SWITCH_BIND);
        registerMessage(com.yy.framework.core.d.MSG_GET_FACEBOOK_USER_ID);
        registerMessage(com.yy.framework.core.d.MSG_FACEBOOK_LOGOUT);
        registerMessage(s0.i);
        registerMessage(s0.j);
        registerMessage(com.yy.framework.core.d.MSG_ZALO_BIND_SWITCH_ACCOUNT);
        registerMessage(com.yy.hiyo.login.base.k.d);
        registerMessage(com.yy.hiyo.login.base.k.b);
        registerMessage(com.yy.hiyo.login.base.k.a);
        registerMessage(s0.o);
        registerMessage(s0.n);
        registerMessage(s0.t);
        registerMessage(s0.u);
        registerMessage(s0.v);
        registerMessage(s0.x);
        registerMessage(s0.r);
        registerMessage(com.yy.appbase.a.u);
        registerMessage(s0.l);
        registerMessage(s0.y);
        registerMessage(s0.z);
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.i, this);
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.k, this);
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.p, this);
        com.yy.framework.core.z.i().p(com.yy.framework.core.a0.j0, this);
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.q, this);
        if (com.yy.appbase.account.b.n() > 0) goto L5;
    L7:
        this.O = true;
        return;
    L5:
        if (UriProvider.C1() == true) goto L7;
        rQ();
    }

    public static /* synthetic */ Unit AO() {
        return UP();
    }

    private com.yy.hiyo.login.module.b AP() {
        if (this.n != null) goto L6;
        this.n = new com.yy.hiyo.login.module.b(getEnvironment());
    L6:
        return this.n;
    }

    private void AQ(long r3, String r5) {
        com.yy.base.utils.d1.u("key_facebook_accout_bind_" + r3, true);
        com.yy.base.utils.d1.y("key_facebook_accout_bind_id" + r3, r5);
    }

    public static /* synthetic */ void BO(g0 r0, AccountInfo r1) {
        r0.RP(r1);
    }

    private com.yy.hiyo.login.phone.h BP() {
        if (this.c != null) goto L6;
        this.c = new com.yy.hiyo.login.phone.h(getEnvironment(), this, zP());
    L6:
        return this.c;
    }

    private void BQ(AccountInfo r6, boolean r7) {
        if (r6 != null) goto L4;
    L6:
        com.yy.hiyo.login.account.m.q().Z(r6, r7);
        return;
    L4:
        if (r6.lifecycle <= 60) goto L6;
        r6.lifecycle -= 60;
        goto L6
    }

    public static /* synthetic */ void CO(g0 r0, com.yy.base.callback.a r1, List r2) {
        r0.eQ(r1, r2);
    }

    public static /* synthetic */ void DO(View r0, Boolean r1) {
        gQ(r0, r1);
    }

    private com.yy.hiyo.login.basicprofile.a DP() {
        com.yy.hiyo.login.basicprofile.a r0 = this.i;
        if (r0 == null) goto L5;
        return r0;
    L5:
        com.yy.hiyo.login.basicprofile.a r1 = new com.yy.hiyo.login.basicprofile.a(getEnvironment(), new d(this));
        this.i = r1;
        return r1;
    }

    public static /* synthetic */ void EO(View r0) {
        fQ(r0);
    }

    private com.yy.hiyo.login.relogin.q EP() {
        if (this.a != null) goto L6;
        this.a = new com.yy.hiyo.login.relogin.q(getEnvironment(), this, zP());
    L6:
        return this.a;
    }

    public static /* synthetic */ void FO(g0 r0, long r1, int r3) {
        r0.dQ(r1, r3);
    }

    private com.yy.hiyo.login.snapchat.f FP() {
        if (this.m != null) goto L6;
        this.m = new com.yy.hiyo.login.snapchat.f(getEnvironment(), this, zP());
    L6:
        return this.m;
    }

    public static /* synthetic */ void GO(g0 r0, com.yy.hiyo.login.b r1, View r2) {
        r0.ZP(r1, r2);
    }

    @NonNull
    private com.yy.hiyo.login.b GP() {
        if (this.p != null) goto L6;
        this.p = new TikTokController(getEnvironment(), this, zP());
    L6:
        return this.p;
    }

    public static /* synthetic */ void HO(g0 r0) {
        r0.hQ();
    }

    private com.yy.hiyo.login.vk.a HP() {
        if (this.k != null) goto L6;
        this.k = new com.yy.hiyo.login.vk.a(getEnvironment(), this, zP());
    L6:
        return this.k;
    }

    public static /* synthetic */ Unit IO(g0 r0, int r1) {
        return r0.TP(r1);
    }

    private com.yy.hiyo.login.phone.h IP() {
        if (this.d != null) goto L5;
        this.d = new com.yy.hiyo.login.phone.h(getEnvironment(), this, zP());
    L5:
        this.d.GO(8);
        return this.d;
    }

    public static /* synthetic */ void JO(g0 r0, AccountInfo r1, com.yy.hiyo.login.b r2) {
        r0.aQ(r1, r2);
    }

    private ZaloLoginController JP() {
        if (this.l != null) goto L6;
        this.l = new ZaloLoginController(getEnvironment(), this, zP());
    L6:
        return this.l;
    }

    static /* synthetic */ com.yy.hiyo.login.basicprofile.a KO(g0 r0) {
        return r0.DP();
    }

    private void KP(com.yy.hiyo.login.base.b r3) {
        sP().jP(new h(this, r3));
    }

    static /* synthetic */ com.yy.hiyo.login.basicprofile.a LO(g0 r0) {
        return r0.i;
    }

    private void LP(AccountInfo r2) {
        MP(r2, false);
    }

    static /* synthetic */ void MO(g0 r0, long r1, String r3) {
        r0.AQ(r1, r3);
    }

    private void MP(AccountInfo r5, boolean r6) {
        BQ(r5, r6);
        if (r5 == null) goto L5;
        RiskSdk.a.g(r5.uuid, r5.token);
    L5:
        if (r5 != null) goto L7;
        return;
    L7:
        if (r5.lifecycle <= 0) goto L11;
        com.yy.base.taskexecutor.u.X(new g(this), (r5.lifecycle * 60) * 1000);
        return;
    }

    static /* synthetic */ boolean NO(g0 r0) {
        return r0.x;
    }

    private void NP(com.yy.hiyo.login.b r5, AccountInfo r6) {
        if (r6.resultType != 1) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L8;
        DP().YO(r6.uuid, new b(this, r6, r5));
        return;
    L8:
        com.yy.base.logger.m.l("LoginController", "onLoginSuccess resultType=%d", new Object[]{Integer.valueOf(r6.resultType)});
        oQ(r5, r6);
        if (com.yy.hiyo.login.account.m.q().n().loginType == 2) goto L13;
        com.yy.yylite.commonbase.hiido.i.P(com.yy.yylite.commonbase.hiido.a.o().d("20025801").p("data_source_id", "2"));
        return;
    L13:
        return;
    L5:
        r0 = false;
        goto L6
    }

    static /* synthetic */ boolean OO(g0 r0) {
        return r0.v;
    }

    private void OP() {
        AccountInfo r0 = com.yy.hiyo.login.account.m.q().n();
        if (r0 != null) goto L5;
    L8:
        Object[] r1 = new Object[2];
        if (r0 != null) goto L11;
    L14:
        boolean r4 = true;
    L15:
        r1[0] = Boolean.valueOf(r4);
        if (r0 != null) goto L18;
        Long r2 = null;
    L19:
        r1[1] = r2;
        com.yy.base.logger.m.l("LoginController", "init not need refresh token, token is null: %b, uid: %d", r1);
        this.s = false;
        return;
    L18:
        r2 = Long.valueOf(r0.uuid);
        goto L19
    L11:
        if (p1.E(r0.token) == true) goto L14;
        r4 = false;
        goto L15
    L5:
        if (p1.E(r0.token) == true) goto L8;
        if (r0.uuid <= 0) goto L8;
    }

    static /* synthetic */ boolean PO(g0 r0) {
        return r0.w;
    }

    static /* synthetic */ com.yy.framework.core.ui.f QO(g0 r0) {
        return r0.mWindowMgr;
    }

    private boolean QP() {
        AccountInfo r0 = com.yy.hiyo.login.account.m.q().n();
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.loginType != 1) goto L7;
        return true;
    }

    static /* synthetic */ LoginTypeSelectWindow RO(g0 r0) {
        return r0.q;
    }

    private /* synthetic */ void RP(AccountInfo r4) {
        com.yy.appbase.service.g0 r0 = (com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class);
        if (r0 == null) goto L5;
        UserInfoKS r5 = r0.u3(r4.uuid);
        UserInfo.Builder r6 = new UserInfo.Builder().nick(r5.nick).birthday(r5.birthday).sex(Long.valueOf(r5.sex)).avatar(r5.avatar).uid(Long.valueOf(r5.uid));
    L6:
        if (r6 == null) goto L8;
        DP().VO(r6);
        return;
    L8:
        DP().UO();
        return;
    L5:
        r6 = null;
        goto L6
    }

    static /* synthetic */ com.yy.framework.core.ui.f SO(g0 r0) {
        return r0.mWindowMgr;
    }

    private /* synthetic */ Unit SP(Boolean r1) {
        this.v = r1.booleanValue();
        return Unit.a;
    }

    static /* synthetic */ com.yy.framework.core.ui.f TO(g0 r0) {
        return r0.mWindowMgr;
    }

    private /* synthetic */ Unit TP(int r3) {
        com.yy.framework.core.v.r().a(com.yy.appbase.growth.l.A);
        Rv(r3);
        return Unit.a;
    }

    static /* synthetic */ com.yy.hiyo.login.phone.h UO(g0 r0) {
        return r0.BP();
    }

    private static /* synthetic */ Unit UP() {
        com.yy.appbase.ui.toast.h.i(com.yy.base.utils.x0.l(R.string.login_user_not_checked_privacy, new Object[]{com.yy.base.utils.x0.k(R.string.short_tips_terms_of_service), com.yy.base.utils.x0.k(R.string.short_tips_privacy_policy)}), 1, com.yy.base.utils.x0.b(R.color.error_toast_bg), false);
        return Unit.a;
    }

    static /* synthetic */ com.yy.hiyo.login.phone.h VO(g0 r0) {
        return r0.IP();
    }

    private /* synthetic */ void VP(int r1, Function0 r2, GameInfo r3, com.yy.hiyo.game.service.bean.j r4) {
        qQ(r1);
        if (r2 == null) goto L6;
        r2.invoke();
        return;
    }

    static /* synthetic */ void WO(g0 r0, boolean r1) {
        r0.pQ(r1);
    }

    private /* synthetic */ void WP() {
        if (com.yy.appbase.account.b.n() > 0) goto L5;
        return;
    L5:
        if (this.P == com.yy.appbase.account.b.n()) goto L9;
        this.P = com.yy.appbase.account.b.n();
        v0.K(com.yy.appbase.account.b.o());
        this.I = -1;
        return;
    }

    static /* synthetic */ com.yy.framework.core.ui.f XO(g0 r0) {
        return r0.mWindowMgr;
    }

    private /* synthetic */ void XP(com.yy.hiyo.login.b r2, AccountInfo r3) {
        IL().b0(r2, r3);
    }

    static /* synthetic */ void YO(g0 r0, boolean r1, com.yy.hiyo.login.base.h r2, String r3) {
        r0.nQ(r1, r2, r3);
    }

    private /* synthetic */ void YP(final com.yy.hiyo.login.b r1, final AccountInfo r2, View r3) {
        oP(r1, r2);
        com.yy.base.taskexecutor.u.r(new v(this, r1, r2), 5000);
    }

    static /* synthetic */ com.yy.hiyo.login.phone.windows.b ZO(g0 r0) {
        return r0.z;
    }

    private /* synthetic */ void ZP(com.yy.hiyo.login.b r2, View r3) {
        al(r2, "-10086", "");
        vQ();
    }

    static /* synthetic */ com.yy.framework.core.ui.f aP(g0 r0) {
        return r0.mWindowMgr;
    }

    private /* synthetic */ void aQ(final AccountInfo r9, final com.yy.hiyo.login.b r10) {
        if (r9.authApp == false) goto L5;
        oP(r10, r9);
    L6:
        com.yy.hiyo.login.base.language.a.e(r9.realCountry);
        v0.f(r9);
        return;
    L5:
        new com.yy.hiyo.login.l(getEnvironment().getContext(), r9.isNewRegister(), new t(this, r10, r9), new u(this, r10), r9.uuid).show();
        goto L6
    }

    static /* synthetic */ com.yy.hiyo.login.relogin.q bP(g0 r0) {
        return r0.EP();
    }

    private /* synthetic */ void bQ(final AccountInfo r7, final com.yy.hiyo.login.b r8) {
        AP().f2();
        Runnable r0 = new s(this, r7, r8);
        int r9 = com.yy.base.utils.d1.l("homepagepreload_opt", -1);
        com.yy.base.logger.m.l("LoginController", "onLoginSuccess waitForHomePage %dms, needPreloadHomeWhenLogin %b", new Object[]{Integer.valueOf(r9), Boolean.valueOf(this.O)});
        if (r9 > 1000) goto L5;
    L10:
        r0.run();
        return;
    L5:
        if (this.O == false) goto L10;
        BQ(r7, true);
        com.yy.yylite.commonbase.a.b(com.yy.appbase.account.b.n());
        ((com.yy.appbase.service.o) getServiceManager().U(com.yy.appbase.service.o.class)).Oz();
        UnifyConfig.INSTANCE.onLoginSuccess();
        com.yy.hiyo.login.base.h r10 = this.r;
        if (r10 == null) goto L9;
        r10.c();
    L9:
        this.O = false;
        com.yy.base.logger.m.l("LoginController", "handle login success, wait for home preload!", new Object[0]);
        com.yy.base.taskexecutor.u.X(r0, r9);
    }

    static /* synthetic */ void cP(g0 r0, com.yy.hiyo.login.b r1, AccountInfo r2) {
        r0.oQ(r1, r2);
    }

    private static /* synthetic */ Object cQ(Runnable r0) {
        r0.run();
        return null;
    }

    static /* synthetic */ com.yy.hiyo.login.vk.a dP(g0 r0) {
        return r0.k;
    }

    private /* synthetic */ void dQ(long r6, int r8) {
        if (com.yy.appbase.account.b.n() <= 0) goto L12;
        if (com.yy.appbase.account.b.n() != r6) goto L12;
        if (r8 != 4004) goto L9;
        int r0 = 9;
    L10:
        iQ(r0);
        goto L12
    L9:
        r0 = 8;
    L12:
        if (r8 != 4010) goto L15;
        getDialogLinkManager().a();
        com.yy.hiyo.login.utils.c.a("" + r6, this.mContext);
        return;
    }

    static /* synthetic */ com.yy.hiyo.login.stat.b eP(g0 r0) {
        return r0.D;
    }

    private /* synthetic */ void eQ(com.yy.base.callback.a r8, List r9) {
        com.yy.base.logger.m.l("LoginController", "openFastLogin account size %s", new Object[]{Integer.valueOf(r.t(r9))});
        if (r.f(r9) == false) goto L5;
    L14:
        Boolean r10 = Boolean.FALSE;
    L15:
        r8.onResponse(r10);
        return;
    L5:
        if (((AccountInfo) r9.get(0)).uuid <= 0) goto L14;
        if (r.e(((AccountInfo) r9.get(0)).userName) == true) goto L14;
        com.yy.hiyo.login.security.route.a r1 = (com.yy.hiyo.login.security.route.a) ServiceManagerProxy.getService(com.yy.hiyo.login.security.route.a.class);
        r1.cM();
        if (this.L == 1) goto L11;
    L13:
        r10 = Boolean.TRUE;
        goto L15
    L11:
        if (r9.size() < 2) goto L13;
        r1.qk(15);
        goto L13
    }

    static /* synthetic */ void fP(g0 r0, AccountInfo r1) {
        r0.LP(r1);
    }

    private static /* synthetic */ void fQ(View r1) {
        r1.setVisibility(0);
    }

    static /* synthetic */ boolean gP(g0 r0, boolean r1) {
        r0.s = r1;
        return r1;
    }

    private static /* synthetic */ void gQ(final View r2, Boolean r3) {
        if (r3.booleanValue() == false) goto L5;
        com.yy.base.taskexecutor.u.X(new o(r2), 1000);
        return;
    L5:
        r2.setVisibility(0);
    }

    static /* synthetic */ boolean hP(g0 r0, boolean r1) {
        r0.t = r1;
        return r1;
    }

    private /* synthetic */ void hQ() {
        wQ();
    }

    static /* synthetic */ long iP(g0 r2) {
        return r2.R;
    }

    static /* synthetic */ void jP(g0 r0) {
        r0.rQ();
    }

    static /* synthetic */ com.yy.socialplatformbase.data.c kP(g0 r0, com.yy.socialplatformbase.data.c r1) {
        r0.E = r1;
        return r1;
    }

    private void kQ(int r3, int r4) {
        if (PP(r4) == false) goto L6;
        return;
    L6:
        if (this.Q.b(getDialogLinkManager(), r4) == false) goto L8;
        return;
    L8:
        this.S.run();
        com.yy.framework.core.z r0 = com.yy.framework.core.z.i();
        int r1 = com.yy.framework.core.e.e;
        r0.t(r1, this);
        com.yy.framework.core.z.i().p(r1, this);
        this.I = r4;
        this.f988J = r4;
        this.A = System.currentTimeMillis();
        this.G = -1;
        this.B = r3;
        com.yy.hiyo.login.b r5 = xP(r4);
        if (r5 == null) goto L11;
        r5.DO();
    L11:
        LoginTypeSelectWindow r6 = this.q;
        if (r6 == null) goto L15;
        r6.Vc();
    L15:
        if (this.m == null) goto L17;
        sendMessage(s0.p, r4, 0);
    L17:
        v0.z(r4, yP(null), this.N);
        com.yy.hiyo.login.stat.b r7 = this.D;
        if (r7 == null) goto L21;
        r7.z(r4);
        return;
    }

    private void lP(com.yy.hiyo.login.base.b r3) {
        com.yy.hiyo.login.zalo.b.b(JP(), new l(this, r3));
    }

    private void lQ(final com.yy.base.callback.a<Boolean> r3) {
        com.yy.hiyo.login.account.m.q().o(new d0(this, r3));
    }

    private boolean mP() {
        int r0 = this.I;
        if (r0 != 10) goto L5;
    L11:
        return false;
    L5:
        if (r0 == (-1)) goto L11;
        if (r0 == 2) goto L11;
        if (p1.k(this.K, "122") == true) goto L11;
        return true;
    }

    private void mQ(int r2, int r3, boolean r4, com.yy.hiyo.login.base.h r5, String r6) {
        this.N = new com.yy.hiyo.login.bean.e(r2, r3);
        nQ(r4, r5, r6);
    }

    private void nP() {
        sP().kP();
    }

    private void nQ(boolean r8, com.yy.hiyo.login.base.h r9, String r10) {
        boolean r0 = true;
        com.yy.base.logger.m.l("LoginController", "openLoginSelectWindow  mGuestReportInfo: %s", new Object[]{this.N});
        sendMessage(com.yy.framework.core.d.MSG_ENTER_LOGIN);
        com.yy.framework.core.v.r().e(s0.q, this);
        com.yy.yylite.commonbase.hiido.a r1 = com.yy.yylite.commonbase.hiido.a.o().d("20023769").p("function_id", "login_page_show").p("comsumetime", String.valueOf(SystemClock.uptimeMillis() - com.yy.base.g.k)).p("reward_coins", String.valueOf(((com.yy.hiyo.coins.base.g) ServiceManagerProxy.getService(com.yy.hiyo.coins.base.g.class)).Gx()));
        com.yy.hiyo.login.bean.e r2 = this.N;
        if (r2 == null) goto L5;
        r1.p("login_source", String.valueOf(r2.a));
    L5:
        com.yy.yylite.commonbase.hiido.i.P(r1);
        if (this.q == null) goto L8;
    L14:
        AccountInfo r11 = com.yy.hiyo.login.account.m.q().n();
        LoginTypeSelectWindow r3 = this.q;
        if (r11 != null) goto L17;
    L19:
        r0 = false;
    L20:
        r3.setCanPopByBackKey(r0);
        AbstractWindow r12 = this.mWindowMgr.f();
        LoginTypeSelectWindow r4 = this.q;
        if (r12 == r4) goto L23;
        final ViewGroup r13 = r4.getBaseLayer();
        r13.setVisibility(4);
        this.mWindowMgr.r(this.q, r8);
        AP().yO();
        com.yy.hiyo.login.stat.b r14 = new com.yy.hiyo.login.stat.b();
        this.D = r14;
        r14.y(SystemClock.uptimeMillis());
        com.yy.appbase.useractionstat.b.r();
        lQ(new x(r13));
    L23:
        if (r9 == null) goto L26;
        this.r = r9;
    L26:
        if (com.yy.base.g.q == true) goto L29;
        com.yy.base.taskexecutor.u.X(new y(), 5000);
        return;
    L29:
        return;
    L17:
        if (r11.loginType != 10) goto L19;
    L8:
        if (p1.k(r10, "guest") == false) goto L10;
        LoginTypeSelectWindow r15 = new GuestLoginTypeSelectWindow(this.mContext, zP(), CP(), this);
    L11:
        this.q = r15;
        com.yy.hiyo.login.guest.a r16 = this.h;
        if (r16 == null) goto L14;
        r16.PO(false);
        goto L14
    L10:
        r15 = new LoginTypeSelectWindow(this.mContext, zP(), CP(), this);
        goto L11
    }

    private void oP(com.yy.hiyo.login.b r11, AccountInfo r12) {
        this.L = -1;
        boolean r0 = false;
        this.F = 0;
        com.yy.hiyo.login.phone.windows.b r1 = this.z;
        if (r1 == null) goto L5;
        this.mWindowMgr.t(r1);
        this.z = null;
    L5:
        com.yy.base.logger.m.l("LoginController", "login success " + this.I, new Object[0]);
        long r5 = com.yy.hiyo.login.account.m.q().n().uuid;
        int r2 = com.yy.hiyo.login.account.m.q().n().loginType;
        MP(r12, true);
        com.yy.yylite.commonbase.a.b(com.yy.appbase.account.b.n());
        com.yy.base.taskexecutor.u.X(new a(this), 50);
        UnifyConfig.INSTANCE.onLoginSuccess();
        if (r11 == EP()) goto L14;
        com.yy.framework.core.z r7 = com.yy.framework.core.z.i();
        int r8 = com.yy.framework.core.e.q;
        if (r2 != 10) goto L10;
        boolean r3 = true;
    L11:
        r7.l(com.yy.framework.core.y.b(r8, Boolean.valueOf(r3)));
        if (r5 == com.yy.hiyo.login.account.m.q().n().uuid) goto L14;
        com.yy.base.logger.m.l("LoginController", "notify account changed", new Object[0]);
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.b(com.yy.framework.core.e.s, Long.valueOf(r5)));
        goto L14
    L10:
        r3 = false;
    L14:
        int r4 = r11.zO();
        v0.y(r4, System.currentTimeMillis() - this.A, yP(r11), this.N);
        com.yy.hiyo.login.stat.b r6 = this.D;
        if (r6 == null) goto L18;
        r6.A(r4, r11.tO(), r11.xO());
    L18:
        if (com.yy.appbase.account.b.r() == false) goto L24;
        getDialogLinkManager().a();
        if (r11 != EP()) goto L22;
        r0 = true;
    L22:
        pQ(r0);
        return;
    L24:
        com.yy.framework.core.v.r().e(com.yy.appbase.growth.l.e, r11);
        ((com.yy.hiyo.user.interest.a) getServiceManager().U(com.yy.hiyo.user.interest.a.class)).tf(null);
        com.yy.base.logger.m.l("LoginController", "onLoginSuccess resultType=%d, stateLoginType=%d", new Object[]{Integer.valueOf(r12.resultType), Integer.valueOf(r4)});
        NP(r11, r12);
        com.yy.hiyo.login.base.e r13 = this.H;
        if (r13 == null) goto L27;
        r13.onSuccess();
        this.H = null;
    L27:
        com.yy.hiyo.login.base.h r14 = this.r;
        if (r14 == null) goto L30;
        r14.f2();
    L30:
        com.yy.appbase.useractionstat.b.s(r4);
    }

    private void oQ(com.yy.hiyo.login.b r2, AccountInfo r3) {
        r2.AO(r3, new c(this, r2, r3));
    }

    private com.yy.hiyo.login.relogin.c pP() {
        if (this.b != null) goto L6;
        this.b = new com.yy.hiyo.login.relogin.c(getEnvironment(), this, zP());
    L6:
        return this.b.eP(this.L);
    }

    private void pQ(boolean r5) {
        com.yy.base.logger.m.l("LoginController", "popAllWindow loginOutBy: %d, loginCallFrom: %d", new Object[]{Integer.valueOf(this.L), Integer.valueOf(this.B)});
        com.yy.hiyo.login.base.h r0 = this.r;
        if (r0 == null) goto L5;
        r0.a();
        this.r = null;
    L5:
        com.yy.base.utils.a0.a((Activity) this.mContext);
        ((com.yy.hiyo.login.service.a) ServiceManagerProxy.getService(com.yy.hiyo.login.service.a.class)).M().setLoginWindowClosed(new Object());
        com.yy.hiyo.login.phone.h r1 = this.c;
        if (r1 == null) goto L8;
        r1.EO();
    L8:
        com.yy.hiyo.login.phone.h r2 = this.d;
        if (r2 == null) goto L11;
        r2.EO();
    L11:
        com.yy.hiyo.login.facebook.a r3 = this.f;
        if (r3 == null) goto L14;
        r3.EO();
    L14:
        com.yy.hiyo.login.guest.a r4 = this.h;
        if (r4 == null) goto L17;
        r4.EO();
    L17:
        this.mWindowMgr.p(false, this.q);
        AP().xO();
        if (r5 == true) goto L24;
        com.yy.hiyo.login.stat.b r6 = this.D;
        if (r6 == null) goto L22;
        r6.w();
        this.D = null;
    L22:
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.a(com.yy.framework.core.a0.z));
        return;
    }

    private String qP(com.yy.hiyo.login.b r9, String r10, String r11) {
        if (r9 == this.h) goto L5;
        boolean r0 = com.yy.base.utils.network.g.N(com.yy.base.g.b);
        int r3 = R.string.check_network_and_retry;
        if (r0 == true) goto L18;
    L99:
        return com.yy.base.utils.x0.k(r3);
    L18:
        if (p1.m(r10, "111") == true) goto L99;
        if (p1.m(r10, "114") == false) goto L23;
    L96:
        int r12 = R.string.login_params_parse_error_and_retry;
    L98:
        return com.yy.base.utils.x0.k(r12);
    L23:
        if (p1.m(r10, "113") == true) goto L96;
        if (p1.m(r10, "112") == true) goto L96;
        if (p1.m(r10, "115") == true) goto L96;
        boolean r1 = p1.m(r10, "117");
        r3 = R.string.tips_facebook_authorization_error_retry;
        if (r1 == false) goto L38;
        String r13 = com.yy.base.utils.x0.k(R.string.facebook_authorization_error);
        if (com.yy.base.utils.d1.l("logintipstype", 1) != 2) goto L100;
        if (r9.wO() <= 1) goto L99;
    L100:
        return r13;
    L38:
        if (p1.k(r10, "121") == false) goto L45;
        r13 = com.yy.base.utils.x0.k(R.string.google_authorization_error);
        if (com.yy.base.utils.d1.l("logintipstype", 1) != 2) goto L100;
        if (r9.wO() > 1) goto L100;
        r12 = R.string.tips_google_authorization_error_retry;
        goto L98
    L45:
        if (p1.k(r10, "122") == false) goto L48;
        r12 = R.string.google_service_error;
        goto L98
    L48:
        if (p1.m(r10, "119") == false) goto L51;
        r12 = R.string.login_code_invalid_check_tips;
        goto L98
    L51:
        if (p1.m(r10, "120") == false) goto L54;
        r12 = R.string.login_phone_code_invalid_tips;
        goto L98
    L54:
        if (p1.k(r10, "20004") == false) goto L57;
        r12 = R.string.login_phone_invalid_new_tips;
        goto L98
    L57:
        if (p1.m(r10, "211") == false) goto L60;
        r12 = R.string.line_authorization_error;
        goto L98
    L60:
        if (p1.k(r10, "216") == false) goto L62;
    L95:
        r12 = R.string.tiktok_authorization_error;
        goto L98
    L62:
        if ((r9 instanceof TikTokController) == true) goto L95;
        if (p1.m(r10, "66666") == false) goto L68;
        r12 = R.string.tip_login_server_overloaded;
        goto L98
    L68:
        if (p1.k("116", r10) == false) goto L77;
        if (r9.zO() != 1) goto L77;
        r13 = com.yy.base.utils.x0.k(R.string.facebook_authorization_error);
        if (com.yy.base.utils.d1.l("logintipstype", 1) != 2) goto L100;
        if (r9.wO() > 1) goto L100;
    L77:
        if (p1.k("20105", r10) == false) goto L80;
        r12 = R.string.login_phone_pwd_error_excess_warning_three;
        goto L98
    L80:
        if (p1.k("20106", r10) == false) goto L83;
        r12 = R.string.login_phone_pwd_error_excess_warning_ten;
        goto L98
    L83:
        if (p1.k("30001", r10) == false) goto L86;
        r12 = R.string.login_phone_pwd_error_risk_warning;
        goto L98
    L86:
        if (p1.k("20104", r10) == false) goto L89;
        r12 = R.string.login_phone_password_login_fail_wraning;
        goto L98
    L89:
        if (p1.k("20107", r10) == false) goto L92;
        r12 = R.string.login_phone_pwd_error_nonexist_warning;
        goto L98
    L92:
        if (p1.G(r11) == false) goto L101;
        StringBuilder r14 = new StringBuilder();
    L11:
        r14.append(com.yy.base.utils.x0.k(R.string.login_error));
        r14.append(" ");
        r14.append(r11);
        return r14.toString();
    L101:
        return com.yy.base.utils.x0.k(R.string.login_error);
    L5:
        if ("22222".equals(r10) == true) goto L9;
        if ("23334".equals(r10) == true) goto L9;
    L12:
        r12 = R.string.guest_login_error;
    L9:
        if (r.e(r11) == true) goto L12;
        r14 = new StringBuilder();
        goto L11
    }

    private void qQ(int r8) {
        com.yy.base.logger.m.l("LoginController", "loginOut", new Object[0]);
        int r1 = this.L;
        if (r1 != r8) goto L8;
        if (r1 != 9) goto L8;
        if (com.yy.appbase.account.b.n() > 0) goto L8;
        return;
    L8:
        this.L = r8;
        AccountInfo r9 = com.yy.hiyo.login.account.m.q().n();
        AccountInfo r2 = AccountInfo.obtain(r9);
        long r3 = r9.uuid;
        if (this.L == 9) goto L11;
    L13:
        boolean r4 = false;
    L15:
        if (r4 == true) goto L32;
        int r10 = r9.loginType;
        if (r10 != 3) goto L19;
        tP().bP();
    L31:
        sP().oP();
        goto L32
    L19:
        if (r10 != 4) goto L21;
        wP().SO();
        goto L31
    L21:
        if (r10 != 5) goto L23;
        HP().bP();
        goto L31
    L23:
        if (r10 == 7) goto L27;
        if (r10 != 12) goto L31;
        vP().HO();
        goto L31
    L27:
        JP().hP();
    L32:
        EP().VO(this.L);
        com.yy.hiyo.login.account.m.q().K();
        com.yy.hiyo.proto.r.o().g();
        q1.k(this.mContext).cancelAll();
        ((com.yy.appbase.service.o) getServiceManager().U(com.yy.appbase.service.o.class)).ty();
        if (r4 == true) goto L38;
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.b(com.yy.framework.core.e.r, Long.valueOf(r3)));
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.b(com.yy.framework.core.e.s, Long.valueOf(r3)));
        if (this.L == 12) goto L39;
        this.mWindowMgr.m(false);
        Q6(0, true, null);
        return;
    L39:
        return;
    L38:
        return;
    L11:
        if (EP().QO(r2) == false) goto L13;
        r4 = true;
        goto L15
    }

    private boolean rP(Message r11) {
        if (r11 == null) goto L6;
        Object r12 = r11.obj;
        if ((r12 instanceof com.yy.hiyo.login.base.i) == false) goto L6;
        com.yy.hiyo.login.base.i r13 = (com.yy.hiyo.login.base.i) r12;
    L7:
        com.yy.hiyo.login.base.i r5 = r13;
        if (QP() == false) goto L13;
        com.yy.base.logger.m.l("LoginController", "binded facebook Login!", new Object[0]);
        if (r5 == null) goto L12;
        r5.b(true, "");
    L12:
        return true;
    L13:
        AccountInfo r14 = com.yy.hiyo.login.account.m.q().n();
        if (r14 != null) goto L16;
    L18:
        boolean r6 = false;
    L19:
        if (r6 == true) goto L22;
        if (r14 == null) goto L22;
        IL().b(r14, new i(this, r14, r14.uuid, r5));
    L25:
        return r6;
    L22:
        com.yy.base.logger.m.l("LoginController", "has binded!", new Object[0]);
        if (r5 == null) goto L25;
        r5.b(true, "");
        goto L25
    L16:
        if (r14.uuid <= (-1)) goto L18;
        r6 = com.yy.base.utils.d1.g("key_facebook_accout_bind_" + r14.uuid, false);
    L6:
        r13 = null;
        goto L7
    }

    private void rQ() {
        boolean r0 = this.s;
        if (r0 == true) goto L5;
    L18:
        com.yy.base.logger.m.l("LoginController", "refresh account token ignore, needRefresh: %b, isRefreshing: %b", new Object[]{Boolean.valueOf(r0), Boolean.valueOf(this.t)});
        return;
    L5:
        if (this.t == true) goto L18;
        AccountInfo r1 = com.yy.hiyo.login.account.m.q().n();
        if (r1 != null) goto L9;
    L13:
        com.yy.base.logger.m.l("LoginController", "refresh account token ignore, account or network not correct", new Object[0]);
        Object[] r2 = new Object[1];
        if (r1 != null) goto L16;
        String r3 = null;
    L17:
        r2[0] = r3;
        com.yy.base.logger.m.b("LoginController", "refresh account token ignore, token: %s", r2);
        return;
    L16:
        r3 = r1.token;
        goto L17
    L9:
        if (p1.G(r1.token) == false) goto L13;
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == false) goto L13;
        this.t = true;
        this.R = System.currentTimeMillis();
        IL().v(true, r1.uuid, r1.token, r1.sessionKey, false, new f(this, r1.uuid, r1.loginType));
    }

    private com.yy.hiyo.login.facebook.a sP() {
        com.yy.hiyo.login.facebook.a r0 = this.f;
        if (r0 == null) goto L5;
        return r0;
    L5:
        com.yy.hiyo.login.facebook.a r1 = new com.yy.hiyo.login.facebook.a(getEnvironment(), this, zP());
        this.f = r1;
        return r1;
    }

    public static /* synthetic */ Unit tO(g0 r0, Boolean r1) {
        return r0.SP(r1);
    }

    private com.yy.hiyo.login.google.a tP() {
        if (this.g != null) goto L6;
        this.g = new com.yy.hiyo.login.google.a(getEnvironment(), this, zP());
    L6:
        return this.g;
    }

    public static /* synthetic */ void uO(g0 r0, com.yy.hiyo.login.b r1, AccountInfo r2, View r3) {
        r0.YP(r1, r2, r3);
    }

    private com.yy.hiyo.login.guest.a uP() {
        if (this.h != null) goto L6;
        this.h = new com.yy.hiyo.login.guest.a(getEnvironment(), this, zP());
    L6:
        return this.h;
    }

    public static /* synthetic */ void vO(g0 r0, AccountInfo r1, com.yy.hiyo.login.b r2) {
        r0.bQ(r1, r2);
    }

    private com.yy.hiyo.login.hw.a vP() {
        if (this.o != null) goto L6;
        this.o = new com.yy.hiyo.login.hw.a(getEnvironment(), this, zP());
    L6:
        return this.o;
    }

    private void vQ() {
        com.yy.appbase.ui.dialog.k0 r6 = new com.yy.appbase.ui.dialog.k0(com.yy.base.utils.x0.k(R.string.account_auth_cancel_explain), true, true, null, false);
        r6.f(false);
        getDialogLinkManager().x(r6);
    }

    public static /* synthetic */ void wO(g0 r0, com.yy.hiyo.login.b r1, AccountInfo r2) {
        r0.XP(r1, r2);
    }

    private com.yy.hiyo.login.line.a wP() {
        if (this.j != null) goto L6;
        this.j = new com.yy.hiyo.login.line.a(getEnvironment(), this, zP());
    L6:
        return this.j;
    }

    public static /* synthetic */ Object xO(Runnable r0) {
        return cQ(r0);
    }

    @Nullable
    private com.yy.hiyo.login.b xP(int r1) {
        switch(r1) {
            case 1: goto L26;
            case 2: goto L24;
            case 3: goto L22;
            case 4: goto L20;
            case 5: goto L18;
            case 6: goto L3;
            case 7: goto L16;
            case 8: goto L14;
            case 9: goto L12;
            case 10: goto L10;
            case 11: goto L3;
            case 12: goto L8;
            case 13: goto L6;
            default: goto L3;
        };
    L3:
        return null;
    L6:
        return GP();
    L8:
        return vP();
    L10:
        return uP();
    L12:
        return FP();
    L14:
        return IP();
    L16:
        return JP();
    L18:
        return HP();
    L20:
        return wP();
    L22:
        return tP();
    L24:
        return BP();
    L26:
        return sP();
    }

    private void xQ() {
        this.y = true;
        uP().SO(this.f988J, true);
    }

    public static /* synthetic */ void yO(g0 r0, int r1, Function0 r2, GameInfo r3, com.yy.hiyo.game.service.bean.j r4) {
        r0.VP(r1, r2, r3, r4);
    }

    private Map<String, String> yP(com.yy.hiyo.login.b r4) {
        HashMap r0 = new HashMap();
        r0.put("gid", this.C);
        if (r4 != null) goto L5;
    L15:
        r0.put("click_source", String.valueOf(this.B));
        return r0;
    L5:
        if ((r4 instanceof com.yy.hiyo.login.phone.h) == false) goto L12;
        if (((com.yy.hiyo.login.phone.h) r4).DP() == false) goto L9;
        String r5 = "1";
    L10:
        String r1 = "autofillsms";
    L14:
        r0.put(r1, r5);
        goto L15
    L9:
        r5 = "0";
        goto L10
    L12:
        if (r4.zO() != 6) goto L15;
        this.B = pP().RO();
        r5 = pP().tO();
        r1 = "history_id";
        goto L14
    }

    private void yQ(boolean r9) {
        if (this.G <= 0) goto L5;
    L7:
        boolean r2 = true;
        if (com.yy.hiyo.login.account.m.w() < 0) goto L10;
        if (r9 == false) goto L19;
    L18:
        boolean r0 = false;
        r2 = false;
    L21:
        if (com.yy.appbase.account.b.r() == false) goto L25;
        r0 = false;
        if (r9 == false) goto L25;
        r2 = false;
    L25:
        boolean r10 = mP() & r0;
        if (r10 == false) goto L28;
        uP().SO(this.I, false);
    L36:
        if (r10 == false) goto L38;
        tQ(2);
    L38:
        this.I = -1;
        return;
    L28:
        if (r2 == false) goto L36;
        if (this.z != null) goto L32;
        this.z = new com.yy.hiyo.login.phone.windows.b(this.mContext);
    L32:
        this.z.setOnFeedbackClick(new m(this));
        this.z.lc();
        com.yy.hiyo.login.phone.windows.b r1 = this.z;
        if (r1 == null) goto L35;
        this.mWindowMgr.a(r1);
    L35:
        com.yy.base.taskexecutor.u.Y(this.S);
        com.yy.base.taskexecutor.u.X(this.S, 5000);
    L19:
        r0 = false;
        goto L21
    L10:
        if (this.G <= CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL) goto L12;
    L16:
        r0 = true;
        goto L21
    L12:
        if (this.F >= 2) goto L16;
        if (r9 == false) goto L19;
    L5:
        if (this.A <= 0) goto L7;
        this.G = System.currentTimeMillis() - this.A;
        goto L7
    }

    public static /* synthetic */ void zO(g0 r0) {
        r0.WP();
    }

    private void zQ(boolean r5) {
        if (r5 == true) goto L5;
        getDialogLinkManager().a();
        com.yy.base.logger.m.l("LoginController", "login start!", new Object[0]);
        getDialogLinkManager().x(new com.yy.appbase.ui.dialog.m0(com.yy.base.utils.x0.k(R.string.logining), false, false, null));
        return;
    }

    public AppPolicyModuleData CP() {
        return ((com.yy.appbase.service.apppolicy.a) getServiceManager().U(com.yy.appbase.service.apppolicy.a.class)).M();
    }

    @Override // com.yy.hiyo.login.base.f
    public void Gg(com.yy.hiyo.login.base.a r2) {
        EP().PO(r2);
    }

    @Override // com.yy.hiyo.login.e
    public LoginRequestManager IL() {
        return LoginRequestManager.P();
    }

    @Override // com.yy.hiyo.login.f
    public void L4() {
        this.v = true;
        ((com.yy.appbase.service.h0) getServiceManager().U(com.yy.appbase.service.h0.class)).sw(UriProvider.T1(), "");
    }

    @Override // com.yy.hiyo.login.base.f
    public void N4(boolean r1) {
        com.yy.hiyo.login.auto.a.a(this, r1);
    }

    @Override // com.yy.hiyo.login.e
    public void NA(com.yy.hiyo.login.b r2) {
        lL(r2, false);
    }

    @Override // com.yy.hiyo.login.base.f
    public void Nk() {
        com.yy.hiyo.login.account.m.q().X(new e0(this));
    }

    public boolean PP(final int r10) {
        if (r10 != 10) goto L5;
        return false;
    L5:
        com.yy.appbase.service.apppolicy.a r2 = (com.yy.appbase.service.apppolicy.a) getServiceManager().U(com.yy.appbase.service.apppolicy.a.class);
        if (r2.M().getPolicyCheckStatus() == true) goto L9;
        r2.ei(true, "LoginTypeSelect", new a0(this), new b0(this, r10), null, new c0());
        return true;
    L9:
        return false;
    }

    @Override // com.yy.hiyo.login.base.f
    public void Q6(int r7, boolean r8, com.yy.hiyo.login.base.h r9) {
        mQ(r7, Integer.MIN_VALUE, r8, r9, "");
    }

    @Override // com.yy.hiyo.login.f
    public void Rv(int r2) {
        kQ(1, r2);
    }

    @Override // com.yy.hiyo.login.base.f
    public boolean Te() {
        if (this.y == false) goto L6;
        return false;
    L6:
        if (com.yy.hiyo.login.account.m.w() <= 0) goto L8;
    L16:
        return false;
    L8:
        if (com.yy.appbase.account.b.n() > 0) goto L16;
        if ((getCurrentWindow() instanceof LoginTypeSelectWindow) == false) goto L16;
        if (this.F > 1) goto L16;
        xQ();
        return true;
    }

    @Override // com.yy.hiyo.login.f
    public void Wz(boolean r3) {
        ((com.yy.appbase.service.apppolicy.a) getServiceManager().U(com.yy.appbase.service.apppolicy.a.class)).WG(r3);
    }

    @Override // com.yy.hiyo.login.base.f
    public void XJ() {
        final AccountInfo r0 = com.yy.hiyo.login.account.m.q().n();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isValid() == false) goto L13;
        boolean r1 = com.yy.base.utils.d1.g("key_is_register_window_show", false);
        com.yy.base.logger.m.l("LoginController", "checkProfileUpdatedAfterStartupFinished isShowedRegisterPage: %s", new Object[]{Boolean.valueOf(r1)});
        if (r1 == false) goto L12;
        com.yy.base.taskexecutor.u.X(new n(this, r0), 1000);
        return;
    L12:
        return;
    }

    @Override // com.yy.hiyo.login.e
    public void al(com.yy.hiyo.login.b r2, String r3, String r4) {
        z7(r2, false, r3, r4);
    }

    @Override // com.yy.hiyo.login.f
    public void d3() {
        this.v = true;
        ((com.yy.appbase.service.h0) getServiceManager().U(com.yy.appbase.service.h0.class)).sw(UriProvider.U1(), "");
    }

    @Override // com.yy.hiyo.login.e
    public void dk(int r3, int r4, long r5) {
        com.yy.hiyo.login.b r0 = xP(r4);
        if ((r0 instanceof com.yy.hiyo.login.phone.h) == false) goto L5;
        ((com.yy.hiyo.login.phone.h) r0).ZP(r5);
    L5:
        kQ(r3, r4);
    }

    @Override // com.yy.hiyo.login.e
    public void ew(int r4, int r5) {
        com.yy.hiyo.login.b r0 = xP(r5);
        if ((r0 instanceof com.yy.hiyo.login.phone.h) == false) goto L5;
        ((com.yy.hiyo.login.phone.h) r0).ZP(-1);
    L5:
        kQ(r4, r5);
    }

    @Override // com.yy.hiyo.login.f
    public void fs() {
        sendMessage(com.yy.framework.core.d.SHOW_ENV_SETTINGS_WINDOW);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r14) {
        int r0 = r14.what;
        if (r0 != s0.b) goto L6;
        iQ(r14.arg1);
        return;
    L6:
        if (r0 != s0.n) goto L8;
        pP().dP(r14.arg1).DO();
        return;
    L8:
        com.yy.hiyo.login.base.c r2 = null;
        com.yy.hiyo.login.base.b r3 = null;
        com.yy.hiyo.login.base.b r4 = null;
        com.yy.hiyo.login.base.j r5 = null;
        com.yy.hiyo.login.base.h r6 = null;
        if (r0 != s0.d) goto L19;
        Object r15 = r14.obj;
        if ((r15 instanceof com.yy.hiyo.login.base.b) == false) goto L14;
        r3 = (com.yy.hiyo.login.base.b) r15;
    L14:
        if (QP() == false) goto L17;
        if (r3 == null) goto L141;
        r3.onSuccess();
        return;
    L141:
        return;
    L17:
        KP(r3);
        return;
    L19:
        if (r0 != s0.e) goto L25;
        Object r16 = r14.obj;
        if ((r16 instanceof com.yy.hiyo.login.base.b) == false) goto L23;
        r4 = (com.yy.hiyo.login.base.b) r16;
    L23:
        lP(r4);
        return;
    L25:
        if (r0 != com.yy.framework.core.d.MSG_ZALO_BIND_SWITCH_ACCOUNT) goto L30;
        Object r17 = r14.obj;
        if ((r17 instanceof com.yy.appbase.login.a) == false) goto L145;
        JP().fP((com.yy.appbase.login.a) r17);
        return;
    L145:
        return;
    L30:
        if (r0 != s0.c) goto L35;
        Object r18 = r14.obj;
        if ((r18 instanceof com.yy.hiyo.login.base.j) == false) goto L34;
        r5 = (com.yy.hiyo.login.base.j) r18;
    L34:
        sP().jP(r5);
        return;
    L35:
        int r7 = 0;
        if (r0 != s0.a) goto L49;
        com.yy.base.logger.m.l("LoginController", "handle MSG_LOGIN_OPEN_WINDOW", new Object[0]);
        Object r1 = r14.obj;
        if ((r1 instanceof com.yy.hiyo.login.base.h) == false) goto L40;
        r6 = (com.yy.hiyo.login.base.h) r1;
    L40:
        com.yy.hiyo.login.base.h r11 = r6;
        if ((r1 instanceof com.yy.hiyo.login.base.e) == false) goto L44;
        this.H = (com.yy.hiyo.login.base.e) r1;
    L44:
        if (r14.getData() == null) goto L46;
        int r8 = r14.getData().getInt("key_login_source", 0);
        int r9 = r14.getData().getInt("key_guest_window_type", Integer.MIN_VALUE);
        String r10 = r14.getData().getString("key_guest_page_type", "");
        AP().zO(r14.getData().getString("key_guest_gameID", ""));
        int r12 = r9;
        String r13 = r10;
        int r19 = r8;
    L47:
        mQ(r19, r12, true, r11, r13);
        return;
    L46:
        r13 = "";
        r19 = 0;
        r12 = Integer.MIN_VALUE;
        goto L47
    L49:
        if (r0 != s0.h) goto L52;
        yQ(false);
        return;
    L52:
        if (r0 != s0.k) goto L70;
        Object r20 = r14.obj;
        if ((r20 instanceof com.yy.hiyo.login.base.e) == false) goto L56;
        this.H = (com.yy.hiyo.login.base.e) r20;
    L56:
        Bundle r21 = r14.getData();
        if (zP().mainType != null) goto L59;
        LoginTypeData r22 = LoginTypeData.INVALID;
    L60:
        int r23 = r22.getType();
        if (r21 == null) goto L63;
        r23 = r21.getInt("key_login_type", r23);
        this.C = r21.getString("gid", "");
        int r24 = r21.getInt("key_login_source", 1);
        int r25 = r21.getInt("key_guest_window_type", -1);
        this.N = new com.yy.hiyo.login.bean.e(r24, r25);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023769").p("function_id", com.yy.appbase.account.c.a(r23) + "_click").p("click_source", "4").p("login_source", String.valueOf(r24)).p("last_login_type", "1").p("guest_window_type", String.valueOf(r25)));
    L63:
        int r110 = r14.arg1;
        if (r110 <= 0) goto L66;
        this.B = r110;
    L66:
        com.yy.hiyo.login.b r111 = xP(r23);
        if (r111 == null) goto L150;
        r111.DO();
        return;
    L150:
        return;
    L59:
        r22 = zP().mainType;
        goto L60
    L70:
        if (r0 != com.yy.framework.core.d.MSG_FACEBOOK_SWITCH_BIND) goto L78;
        if (this.E == null) goto L152;
        Object r112 = r14.obj;
        if ((r112 instanceof com.yy.hiyo.login.base.c) == false) goto L76;
        r2 = (com.yy.hiyo.login.base.c) r112;
    L76:
        sP().pP(r2);
        sP().nP(this.E);
        return;
    L152:
        return;
    L78:
        if (r0 != com.yy.framework.core.d.MSG_FACEBOOK_LOGOUT) goto L81;
        sP().oP();
        return;
    L81:
        if (r0 != com.yy.hiyo.login.base.k.a) goto L84;
        HashMap r113 = (HashMap) r14.obj;
        sQ((String) r113.get("city"), (String) r113.get("longitude"), (String) r113.get("latitude"), (com.yy.hiyo.login.base.n) r113.get("callBack"));
        return;
    L84:
        if (r0 != com.yy.framework.core.d.MSG_ACCOUNT_FEED_BACK_COMPLAIN) goto L87;
        uQ();
        Message r114 = Message.obtain();
        r114.what = com.yy.framework.core.d.SHOW_WINDOW_FEEDBACK;
        r114.arg1 = 1;
        r114.arg2 = 4;
        Bundle r26 = new Bundle();
        r26.putInt("fromBanned", 1);
        r114.setData(r26);
        sendMessage(r114);
        return;
    L87:
        if (r0 != s0.j) goto L90;
        uP().DO();
        return;
    L90:
        if (r0 != com.yy.hiyo.login.base.k.d) goto L95;
        if ((r14.obj instanceof List) == false) goto L158;
        com.yy.hiyo.login.account.m.q().a0((List) r14.obj);
        return;
    L158:
        return;
    L95:
        if (r0 != s0.o) goto L100;
        LoginTypeSelectWindow r115 = this.q;
        if (r115 == null) goto L160;
        r115.zd();
        return;
    L160:
        return;
    L100:
        if (r0 != s0.t) goto L104;
        com.yy.hiyo.login.phone.h r116 = BP();
        int r27 = 5;
    L102:
        r116.wH(r27);
        return;
    L104:
        if (r0 != s0.u) goto L107;
        r116 = BP();
        r27 = 6;
        goto L102
    L107:
        if (r0 != s0.v) goto L119;
        com.yy.hiyo.login.b r28 = xP(this.I);
        Intent r117 = (Intent) r14.obj;
        if (r28 == null) goto L111;
        r28.CO(r117);
    L111:
        int[] r29 = {13};
    L112:
        if (r7 >= 1) goto L117;
        com.yy.hiyo.login.b r30 = xP(r29[r7]);
        if (r30 == null) goto L116;
        r30.CO(r117);
    L116:
        r7 = r7 + 1;
        goto L112
    L117:
        com.yy.framework.core.y r31 = com.yy.framework.core.y.a(com.yy.appbase.notify.a.f1);
        r31.b = r117;
        com.yy.framework.core.z.i().l(r31);
        return;
    L119:
        if (r0 != s0.x) goto L122;
        RiskSdk.a.f(com.yy.hiyo.login.account.m.q().n().uuid, com.yy.hiyo.login.account.m.q().n().token);
        return;
    L122:
        if (r0 != s0.l) goto L130;
        int r118 = r14.arg1;
        if (r118 != 1) goto L127;
        zQ(false);
        return;
    L127:
        if (r118 != 2) goto L166;
        getDialogLinkManager().a();
        return;
    L166:
        return;
    L130:
        if (r0 != s0.y) goto L133;
        Map r119 = (Map) r14.obj;
        pP().UO((AccountInfo) r119.get("account_info"), ((Integer) r119.get("stat_index")).intValue(), (com.yy.hiyo.loginrequest.i) r119.get("callback"));
        return;
    L133:
        if (r0 != s0.z) goto L169;
        kQ(r14.arg2, r14.arg1);
        return;
    }

    @Override // com.yy.framework.core.b
    public Object handleMessageSync(Message r9) {
        int r0 = r9.what;
        if (r0 == s0.g) goto L5;
        com.yy.hiyo.login.base.i r2 = null;
        boolean r3 = false;
        if (r0 != com.yy.framework.core.d.MSG_GET_FACEBOOK_USER_ID) goto L22;
        AccountInfo r1 = com.yy.hiyo.login.account.m.q().n();
        if (r1 == null) goto L43;
        if (r1.uuid <= (-1)) goto L43;
        if (com.yy.base.utils.d1.g("key_facebook_accout_bind_" + r1.uuid, false) == false) goto L17;
        return com.yy.base.utils.d1.o("key_facebook_accout_bind_id" + r1.uuid);
    L17:
        if (com.yy.base.utils.d1.g("key_facebook_has_check_bind" + r1.uuid, false) == true) goto L44;
        com.yy.base.logger.m.l("LoginController", "用户未检查绑定状态，检查一次", new Object[0]);
        rP(null);
        return "";
    L44:
        return "";
    L43:
        return super.handleMessageSync(r9);
    L22:
        if (s0.f != r0) goto L29;
        Object r10 = r9.obj;
        if ((r10 instanceof com.yy.hiyo.login.base.i) == false) goto L27;
        r2 = (com.yy.hiyo.login.base.i) r10;
    L27:
        return Boolean.valueOf(com.yy.hiyo.login.zalo.b.d(r2));
    L29:
        if (com.yy.hiyo.login.base.k.b != r0) goto L33;
        return Integer.valueOf(com.yy.hiyo.login.account.m.q().n().sex);
    L33:
        if (s0.r != r0) goto L37;
        com.yy.framework.core.v.r().e(s0.q, this);
        return zP();
    L37:
        if (com.yy.appbase.a.u != r0) goto L43;
        if (r9.arg1 != 1) goto L41;
        r3 = true;
    L41:
        this.w = r3;
        goto L43
    L5:
        return Boolean.valueOf(rP(r9));
    }

    @Override // com.yy.hiyo.login.base.f
    public void iK(com.yy.hiyo.login.base.d r2) {
        uP().UO(r2);
    }

    public synchronized void iQ(int r5) {
        monitor-enter(this);
        AbstractWindow r0 = getCurrentWindow();     // Catch: Throwable -> L14
        if ((r0 instanceof LoginTypeSelectWindow) == false) goto L6;
    L11:
        com.yy.base.logger.m.l("LoginController", "loginOut from %s, 已在登录页，不再重复退出", new Object[]{Integer.valueOf(r5)});     // Catch: Throwable -> L14
    L12:
        monitor-exit(this);
        return;
    L6:
        if ((r0 instanceof com.yy.hiyo.login.security.route.b) == true) goto L8;
    L10:
        jQ(r5, null);     // Catch: Throwable -> L14
        goto L12
    L8:
        if ((r0 instanceof SetPwdWindow) == true) goto L10;
    L14:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.login.e
    public com.yy.hiyo.login.stat.b jL() {
        return this.D;
    }

    public synchronized void jQ(final int r7, final Function0 r8) {
        monitor-enter(this);
    L22:
        th = move-exception;
        throw th;
    L5:
        if (com.yy.base.g.f == true) goto L7;
    L10:
        com.yy.base.logger.m.l("LoginController", "loginOut from: %d", new Object[]{Integer.valueOf(r7)});     // Catch: Throwable -> L22
        com.yy.hiyo.login.stat.b.J(r7);     // Catch: Throwable -> L22
        if (getServiceManager() != null) goto L13;
    L17:
        qQ(r7);     // Catch: Throwable -> L22
        if (r8 == null) goto L20;
        r8.invoke();     // Catch: Throwable -> L22
    L20:
        monitor-exit(this);
        return;
    L13:
        if (getServiceManager().U(com.yy.hiyo.game.service.f.class) == null) goto L17;
        if (((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).isPlaying() == false) goto L17;
        ((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).eM(new z(this, r7, r8));     // Catch: Throwable -> L22
        goto L20
    L7:
        if (com.yy.base.env.l.T == false) goto L10;
        monitor-exit(this);
    }

    @Override // com.yy.hiyo.login.e
    public void lL(com.yy.hiyo.login.b r1, boolean r2) {
        zQ(r2);
    }

    @Override // com.yy.hiyo.login.e
    public void mg(final com.yy.hiyo.login.b r7, final AccountInfo r8) {
        if (r8 != null) goto L4;
    L16:
        al(r7, "114", "");
        return;
    L4:
        if (r8.isValid() == false) goto L16;
        final Runnable r0 = new p(this, r8, r7);
        if (com.yy.appbase.account.b.n() > 0) goto L9;
    L11:
        r0.run();
    L13:
        if (r8.loginType == 10) goto L18;
        ((com.yy.appbase.service.apppolicy.a) ServiceManagerProxy.getService(com.yy.appbase.service.apppolicy.a.class)).M().setPolicyVersionUpgraded(false);
        return;
    L18:
        return;
    L9:
        if (com.yy.appbase.account.b.n() == r8.uuid) goto L11;
        com.yy.base.logger.m.l("LoginController", "切换账号登录成功，先登出之前的账号", new Object[0]);
        jQ(12, new q(r0));
        goto L13
    }

    @Override // com.yy.hiyo.login.f
    public void n2() {
        this.v = true;
        ((com.yy.appbase.service.h0) getServiceManager().U(com.yy.appbase.service.h0.class)).sw(UriProvider.R1(), "");
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(com.yy.framework.core.y r7) {
        super.notify(r7);
        int r0 = r7.a;
        if (r0 != com.yy.framework.core.e.k) goto L13;
        com.yy.base.logger.m.l("LoginController", "startup after 5s, begin refresh token", new Object[0]);
        rQ();
        if (ZaloLoginController.iP() == false) goto L8;
        JP().kP();
    L8:
        if (com.yy.appbase.account.b.n() > 0) goto L10;
        return;
    L10:
        if (this.P == com.yy.appbase.account.b.n()) goto L44;
        this.P = com.yy.appbase.account.b.n();
        v0.K(com.yy.appbase.account.b.o());
        this.I = -1;
        return;
    L44:
        return;
    L13:
        if (r0 != com.yy.framework.core.e.p) goto L20;
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L17;
        return;
    L17:
        if (com.yy.base.g.o == false) goto L47;
        com.yy.base.logger.m.l("LoginController", "network change, begin refresh token", new Object[0]);
        rQ();
        return;
    L47:
        return;
    L20:
        if (r0 != com.yy.framework.core.e.i) goto L23;
        nP();
        return;
    L23:
        if (r0 != com.yy.framework.core.e.e) goto L30;
        Object r8 = r7.b;
        if ((r8 instanceof Boolean) == false) goto L50;
        com.yy.hiyo.login.stat.b r1 = this.D;
        if (r1 == null) goto L51;
        r1.u(((Boolean) r8).booleanValue());
        return;
    L51:
        return;
    L50:
        return;
    L30:
        if (r0 != com.yy.framework.core.a0.j0) goto L37;
        Object r9 = r7.b;
        if ((r9 instanceof Object[]) == false) goto L53;
        Object[] r10 = (Object[]) r9;
        if (((Integer) r10[0]).intValue() != 20000) goto L54;
        vP().IO(((Integer) r10[0]).intValue(), ((Integer) r10[1]).intValue(), (Intent) r10[2]);
        return;
    L54:
        return;
    L53:
        return;
    L37:
        if (r0 != com.yy.framework.core.e.q) goto L40;
        com.yy.base.taskexecutor.u.X(new w(this), 5000);
        return;
    L40:
        if (r0 != com.yy.framework.core.e.r) goto L57;
        this.P = 0;
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r2) {
        super.onWindowDetach(r2);
        if (this.q != r2) goto L6;
        this.C = "";
        this.q = null;
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowHidden(AbstractWindow r1) {
        super.onWindowHidden(r1);
        com.yy.base.taskexecutor.u.W(new j(this));
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public boolean onWindowKeyEvent(int r3, KeyEvent r4) {
        if (r3 == 4) goto L5;
    L9:
        return false;
    L5:
        if (r4.getAction() != 1) goto L9;
        if (AbstractWindow.isHaveKeyDownEvent() == true) goto L12;
        return true;
    L12:
        return onWindowBackKeyEvent();
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowShown(AbstractWindow r3) {
        super.onWindowShown(r3);
        this.v = false;
        this.w = false;
        if (this.x == true) goto L5;
    L9:
        this.x = false;
        if (com.yy.hiyo.login.account.m.w() == (-1)) goto L12;
        return;
    L12:
        if (this.M != null) goto L16;
        this.M = new com.yy.hiyo.login.nonlogin.c();
        return;
    L16:
        return;
    L5:
        if (this.z == null) goto L9;
        if ((r3 instanceof LoginTypeSelectWindow) == false) goto L9;
        yQ(true);
        goto L9
    }

    public void sQ(String r11, String r12, String r13, com.yy.hiyo.login.base.n r14) {
        long r0 = com.yy.appbase.account.b.n();
        if (r0 <= 0) goto L5;
        DP().YO(r0, new e(this, r11, r12, r13, r14));
        return;
    L5:
        if (r14 == null) goto L9;
        r14.onError(-1, "");
        return;
    }

    @Override // com.yy.hiyo.login.e
    public void showDialog(com.yy.framework.core.ui.dialog.frame.f r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        com.yy.base.logger.m.l("LoginController", "login showDialog!", new Object[0]);
        getDialogLinkManager().a();
        getDialogLinkManager().x(r4);
    }

    public void tQ(int r4) {
        com.yy.yylite.commonbase.hiido.a r5 = com.yy.yylite.commonbase.hiido.a.o().d("20023769").p("function_id", "guest_login_show").p("click_source", "1").p("position", String.valueOf(r4));
        com.yy.hiyo.login.bean.e r0 = this.N;
        if (r0 == null) goto L5;
        r5 = r0.a(r5);
    L5:
        com.yy.yylite.commonbase.hiido.i.P(r5);
    }

    @Override // com.yy.hiyo.login.f
    public void u1() {
        this.mWindowMgr.p(false, this.q);
        com.yy.hiyo.login.base.h r0 = this.r;
        if (r0 == null) goto L6;
        r0.b();
        return;
    }

    public void uQ() {
        this.x = true;
    }

    @Override // com.yy.hiyo.login.f
    public void ux() {
        this.v = true;
        ((com.yy.appbase.service.h0) getServiceManager().U(com.yy.appbase.service.h0.class)).sw(UriProvider.S1(), "");
    }

    public void wQ() {
        com.yy.hiyo.login.phone.windows.b r0 = this.z;
        if (r0 == null) goto L5;
        this.mWindowMgr.t(r0);
    L5:
        uQ();
        ((com.yy.hiyo.login.security.route.a) getServiceManager().U(com.yy.hiyo.login.security.route.a.class)).Qb();
    }

    @Override // com.yy.hiyo.login.e
    public void z7(com.yy.hiyo.login.b r12, boolean r13, String r14, String r15) {
        getDialogLinkManager().a();
        this.K = r14;
        this.F++;
        if (r12 != this.c) goto L5;
    L6:
        this.G = System.currentTimeMillis() - this.A;
    L7:
        int r5 = r12.zO();
        r12.BO();
        HashMap r0 = new HashMap();
        r0.put("gid", this.C);
        if ((r12 instanceof com.yy.hiyo.login.phone.h) == false) goto L15;
        if (((com.yy.hiyo.login.phone.h) r12).DP() == false) goto L12;
        String r2 = "1";
    L13:
        String r3 = "autofillsms";
    L17:
        r0.put(r3, r2);
    L18:
        r0.put("click_source", String.valueOf(this.B));
        v0.v(r5, System.currentTimeMillis() - this.A, r0, this.N);
        String r1 = qP(r12, r14, r15);
        if (p1.E(r15) == false) goto L21;
        String r8 = r1;
    L22:
        if (r13 == false) goto L24;
    L41:
        com.yy.hiyo.login.stat.b r4 = this.D;
        if (r4 == null) goto L45;
        r4.x(r5, r12.tO(), r14, r8, r12.xO(), r12.vO());
        return;
    L45:
        return;
    L24:
        if (p1.k(r14, "122") == false) goto L27;
        com.yy.appbase.ui.dialog.k0 r16 = new com.yy.appbase.ui.dialog.k0(r1, true, null);
        r16.f(false);
        getDialogLinkManager().x(r16);
        goto L41
    L27:
        if (p1.m(r14, "120") == false) goto L29;
    L40:
        com.yy.appbase.ui.toast.h.i(r1, 1, com.yy.base.utils.x0.b(R.color.error_toast_bg), false);
        goto L41
    L29:
        if (p1.m(r14, "119") == true) goto L40;
        if (p1.k(r14, "20004") == true) goto L40;
        if (p1.k(r14, "20105") == true) goto L40;
        if (p1.k(r14, "20106") == true) goto L40;
        if (p1.k(r14, "30001") == true) goto L40;
        j1.e(this.mContext, r1);
        goto L41
    L21:
        r8 = r15;
        goto L22
    L12:
        r2 = "0";
        goto L13
    L15:
        if (r5 != 6) goto L18;
        this.B = pP().RO();
        r2 = pP().tO();
        r3 = "history_id";
        goto L17
    L5:
        if (r12 != this.d) goto L7;
        goto L6
    }

    @NotNull
    public JLoginTypeInfo zP() {
        return LoginService.b.a().getLoginTypeInfo();
    }
}
