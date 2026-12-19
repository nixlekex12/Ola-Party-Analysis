package com.yy.hiyo.login.zalo;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import biz.UserInfo;
import com.live.party.R;
import com.yy.appbase.ui.dialog.m0;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.j1;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.hiyo.login.account.AccountInfo;
import com.yy.hiyo.login.account.n;
import com.yy.hiyo.login.base.j;
import com.yy.hiyo.login.bean.JLoginTypeInfo;
import com.yy.hiyo.login.s0;
import com.yy.hiyo.login.stat.metric.LoginMetricHelper;
import com.yy.hiyo.loginrequest.i;
import com.yy.socialplatformbase.callback.s;
import com.yy.socialplatformbase.data.LoginErrorResult;
import com.zing.zalo.zalosdk.oauth.ZaloOpenAPICallback;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public class ZaloLoginController extends com.yy.hiyo.login.a {
    private final com.yy.hiyo.login.e h;
    private com.yy.socialplatformbase.data.c i;
    private com.yy.hiyo.login.zalo.a j;

    @Keep
    private final ArrayList<ZaloOpenAPICallback> keepOpenApiCallback;

    class a extends j {
        final /* synthetic */ ZaloLoginController d;

        /* JADX INFO: renamed from: com.yy.hiyo.login.zalo.ZaloLoginController$a$a, reason: collision with other inner class name */
        class C2071a implements s {
            final /* synthetic */ com.yy.socialplatformbase.data.c a;
            final /* synthetic */ a b;

            C2071a(a r1, com.yy.socialplatformbase.data.c r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // com.yy.socialplatformbase.callback.s
            public void a(int r4, Exception r5) {
                m.e("ZaloLoginController", r5);
                ZaloLoginController.TO(this.b.d, "213", "getAccessToken， getUserInfo error " + r4 + ", " + r5);
            }

            @Override // com.yy.socialplatformbase.callback.s
            public void b(@NonNull com.yy.socialplatformbase.d r4) {
                m.l("ZaloLoginController", "getAccessTokenNew, getUserInfo " + r4, new Object[0]);
                this.a.a.a = r4.c();
                if (ZaloLoginController.PO(this.b.d) == null) goto L5;
                ZaloLoginController.RO(this.b.d, this.a);
                return;
            L5:
                ZaloLoginController.SO(this.b.d, this.a, null);
            }
        }

        a(ZaloLoginController r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.login.base.j
        public void a() {
            ZaloLoginController.TO(this.d, "116", "");
        }

        @Override // com.yy.hiyo.login.base.j
        public void b(int r2, Exception r3) {
            ZaloLoginController r4 = this.d;
            if (r3 == null) goto L5;
            String r5 = r3.getMessage();
        L6:
            ZaloLoginController.TO(r4, "213", r5);
            return;
        L5:
            r5 = "";
            goto L6
        }

        @Override // com.yy.hiyo.login.base.j
        public void c(com.yy.socialplatformbase.data.c r4) {
            m.l("ZaloLoginController", "startLogin success!", new Object[0]);
            if (r4 == null) goto L9;
            com.yy.socialplatformbase.data.b r0 = r4.a;
            if (r0 == null) goto L9;
            if (r.e(r0.b) == true) goto L9;
            ZaloLoginController.OO(this.d, r4);
            ZaloLoginController.UO(this.d).j(new C2071a(this, r4));
            return;
        L9:
            ZaloLoginController.TO(this.d, "114", "");
        }
    }

    class b implements i {
        final /* synthetic */ com.yy.appbase.login.a a;
        final /* synthetic */ long b;
        final /* synthetic */ ZaloLoginController c;

        class a implements com.yy.appbase.kvomodule.e.a {
            final /* synthetic */ b a;

            a(b r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.kvomodule.e.a
            public void a() {
                ((com.yy.appbase.kvomodule.module.b) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.b.class)).c0();
            }
        }

        b(ZaloLoginController r1, com.yy.appbase.login.a r2, long r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        public static /* synthetic */ void c(com.yy.appbase.login.a r0, String r1, String r2) {
            e(r0, r1, r2);
        }

        public static /* synthetic */ void d(b r0, AccountInfo r1, com.yy.appbase.login.a r2) {
            r0.f(r1, r2);
        }

        private static /* synthetic */ void e(com.yy.appbase.login.a r4, String r5, String r6) {
            if (r4 == null) goto L5;
            r4.a(p1.N(r5), new Exception("code: " + r5 + " des: " + r6));
            return;
        }

        private /* synthetic */ void f(AccountInfo r3, com.yy.appbase.login.a r4) {
            if (com.yy.appbase.kvomodule.e.o() == false) goto L5;
            ((com.yy.appbase.kvomodule.module.b) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.b.class)).c0();
        L7:
            if (ZaloLoginController.VO(this.c) == null) goto L9;
            ZaloLoginController.WO(this.c).mg(this.c, r3);
        L9:
            if (r4 == null) goto L12;
            r4.onSuccess();
            return;
        L12:
            return;
        L5:
            com.yy.appbase.kvomodule.e.a(new a(this));
            goto L7
        }

        @Override // com.yy.hiyo.loginrequest.i
        public void a(n r4) {
            m.l("ZaloLoginController", "handleLoginResult success! LoginData " + r4, new Object[0]);
            final AccountInfo r5 = AccountInfo.obtain(r4);
            r5.loginType = 7;
            final com.yy.appbase.login.a r0 = this.a;
            u.W(new e(this, r5, r0));
            com.yy.hiyo.login.zalo.b.c();
        }

        @Override // com.yy.hiyo.loginrequest.i
        public void b(final String r5, final String r6, String r7) {
            ZaloLoginController.TO(this.c, r5, r6);
            LoginMetricHelper.c(1, System.currentTimeMillis() - this.b, r5, "login/thirdpartyAuth");
            final com.yy.appbase.login.a r8 = this.a;
            u.W(new com.yy.hiyo.login.zalo.d(r8, r5, r6));
        }
    }

    class c implements com.yy.socialplatformbase.callback.i {
        final /* synthetic */ j a;
        final /* synthetic */ ZaloLoginController b;

        c(ZaloLoginController r1, j r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.socialplatformbase.callback.i
        public void a(@NotNull LoginErrorResult r3) {
            j r0 = this.a;
            if (r0 == null) goto L6;
            r0.b(r3.a, r3.b);
            return;
        }

        @Override // com.yy.socialplatformbase.callback.i
        public void b(@NotNull com.yy.socialplatformbase.data.c r4) {
            ZaloLoginController.OO(this.b, r4);
            if (r4.a == null) goto L7;
            j r0 = this.a;
            if (r0 == null) goto L11;
            r0.c(r4);
            return;
        L11:
            return;
        L7:
            j r5 = this.a;
            if (r5 == null) goto L13;
            r5.b(-1, new RuntimeException(""));
            return;
        }

        @Override // com.yy.socialplatformbase.callback.i
        public void onCancel() {
            j r0 = this.a;
            if (r0 == null) goto L6;
            r0.a();
            return;
        }
    }

    class d implements i {
        final /* synthetic */ long a;
        final /* synthetic */ String b;
        final /* synthetic */ ZaloLoginController c;

        d(ZaloLoginController r1, long r2, String r4) {
            this.c = r1;
            this.a = r2;
            this.b = r4;
        }

        public static /* synthetic */ void c(d r0, String r1, String r2) {
            r0.g(r1, r2);
        }

        public static /* synthetic */ void d(d r0, AccountInfo r1) {
            r0.h(r1);
        }

        public static /* synthetic */ void e(d r0) {
            r0.f();
        }

        private /* synthetic */ void f() {
            if (ZaloLoginController.PO(this.c) == null) goto L6;
            ZaloLoginController.PO(this.c).b(com.yy.hiyo.login.account.m.q().n());
            ZaloLoginController.QO(this.c, null);
            return;
        }

        private /* synthetic */ void g(String r3, String r4) {
            if (ZaloLoginController.PO(this.c) == null) goto L6;
            ZaloLoginController.PO(this.c).a(p1.N(r3), new RuntimeException(r4));
            ZaloLoginController.QO(this.c, null);
            return;
        }

        private /* synthetic */ void h(AccountInfo r2) {
            if (ZaloLoginController.PO(this.c) == null) goto L6;
            ZaloLoginController.PO(this.c).b(r2);
            ZaloLoginController.QO(this.c, null);
            return;
        }

        @Override // com.yy.hiyo.loginrequest.i
        public void a(n r7) {
            ZaloLoginController.XO(this.c).a();
            final AccountInfo r0 = com.yy.hiyo.login.account.m.q().n();
            if (r0 != null) goto L5;
        L7:
            com.yy.hiyo.login.zalo.b.g(this.a, this.b);
            if (ZaloLoginController.PO(this.c) == null) goto L10;
            u.W(new h(this, r0));
        L10:
            com.yy.hiyo.login.zalo.b.c();
            m.l("ZaloLoginController", "handleBindZalo bind success! ", new Object[0]);
            return;
        L5:
            if (r0.uuid != this.a) goto L7;
            r0 = AccountInfo.obtain(r7);
            goto L7
        }

        @Override // com.yy.hiyo.loginrequest.i
        public void b(final String r3, final String r4, String r5) {
            ZaloLoginController.YO(this.c).a();
            if (r3 == null) goto L12;
            if (r3.equals("20411") == false) goto L12;
            com.yy.hiyo.login.zalo.b.g(this.a, this.b);
            if (ZaloLoginController.PO(this.c) == null) goto L9;
            u.W(new f(this));
        L9:
            m.l("ZaloLoginController", "handleBindZalo bind success! ", new Object[0]);
            return;
        L12:
            if (ZaloLoginController.PO(this.c) == null) goto L14;
            u.W(new g(this, r3, r4));
        L14:
            m.d("ZaloLoginController", "handleBindZalo bind error:%s %s! ", new Object[]{r3, r4});
        }
    }

    public ZaloLoginController(com.yy.framework.core.m r2, com.yy.hiyo.login.e r3, JLoginTypeInfo r4) {
        super(r2, r3, r4, 7);
        this.keepOpenApiCallback = new ArrayList();
        this.h = r3;
    }

    public static /* synthetic */ void NO(ZaloLoginController r0, String r1, String r2) {
        r0.gP(r1, r2);
    }

    static /* synthetic */ com.yy.socialplatformbase.data.c OO(ZaloLoginController r0, com.yy.socialplatformbase.data.c r1) {
        r0.i = r1;
        return r1;
    }

    static /* synthetic */ com.yy.hiyo.login.zalo.a PO(ZaloLoginController r0) {
        return r0.j;
    }

    static /* synthetic */ com.yy.hiyo.login.zalo.a QO(ZaloLoginController r0, com.yy.hiyo.login.zalo.a r1) {
        r0.j = r1;
        return r1;
    }

    static /* synthetic */ void RO(ZaloLoginController r0, com.yy.socialplatformbase.data.c r1) {
        r0.bP(r1);
    }

    static /* synthetic */ void SO(ZaloLoginController r0, com.yy.socialplatformbase.data.c r1, com.yy.appbase.login.a r2) {
        r0.eP(r1, r2);
    }

    static /* synthetic */ void TO(ZaloLoginController r0, String r1, String r2) {
        r0.dP(r1, r2);
    }

    static /* synthetic */ com.yy.socialplatformbase.a UO(ZaloLoginController r0) {
        return r0.cP();
    }

    static /* synthetic */ com.yy.hiyo.login.e VO(ZaloLoginController r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.login.e WO(ZaloLoginController r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.framework.core.ui.dialog.frame.h XO(ZaloLoginController r0) {
        return r0.mDialogLinkManager;
    }

    static /* synthetic */ com.yy.framework.core.ui.dialog.frame.h YO(ZaloLoginController r0) {
        return r0.mDialogLinkManager;
    }

    private void bP(com.yy.socialplatformbase.data.c r14) {
        this.mDialogLinkManager.x(new m0(x0.k(R.string.logining), false, false, null));
        AccountInfo r6 = com.yy.hiyo.login.account.m.q().n();
        if (r14 == null) goto L8;
        if (r6 == null) goto L8;
        long r0 = r6.uuid;
        com.yy.socialplatformbase.data.b r15 = r14.a;
        String r10 = r15.a;
        String r9 = r15.b;
        String r8 = r15.c;
        String r11 = r15.d;
        this.h.IL().G(r6, 9, r8, r9, r10, r11, new d(this, r0, r10));
        return;
    L8:
        com.yy.hiyo.login.zalo.a r16 = this.j;
        if (r16 == null) goto L11;
        r16.a(-1, new RuntimeException("login result empty!"));
        this.j = null;
    L11:
        this.mDialogLinkManager.a();
        m.d("ZaloLoginController", "handleBindZalo accountInfo null! ", new Object[0]);
    }

    private com.yy.socialplatformbase.a cP() {
        return com.yy.socialplatformbase.c.c().d(9);
    }

    private void dP(final String r4, final String r5) {
        m.d("ZaloLoginController", "login error:%s %s", new Object[]{r4, r5});
        u.W(new com.yy.hiyo.login.zalo.c(this, r4, r5));
    }

    private void eP(com.yy.socialplatformbase.data.c r8, com.yy.appbase.login.a r9) {
        this.h.NA(this);
        com.yy.socialplatformbase.data.b r10 = r8.a;
        String r4 = r10.a;
        String r3 = r10.b;
        String r2 = r10.c;
        String r5 = r10.d;
        m.l("ZaloLoginController", "handleLoginResult! userId %s, appId %s, tokenStr %s", new Object[]{r4, r2, r3});
        this.h.IL().s(9, r2, r3, r4, r5, new b(this, r9, System.currentTimeMillis()));
    }

    private /* synthetic */ void gP(String r6, String r7) {
        com.yy.hiyo.login.zalo.a r0 = this.j;
        if (r0 == null) goto L5;
        r0.a(p1.N(r6), new Exception("code: " + r6 + " des: " + r7));
        this.j = null;
        return;
    L5:
        com.yy.hiyo.login.e r1 = this.a;
        if (r1 == null) goto L8;
        r1.al(this, r6, r7);
    L8:
        sendMessage(s0.h);
        sendMessage(s0.o);
    }

    public static boolean iP() {
        if (com.yy.hiyo.login.zalo.b.f() == false) goto L5;
    L8:
        return true;
    L5:
        if (com.yy.hiyo.login.zalo.b.e() == true) goto L8;
        return false;
    }

    private void jP() {
        m.l("ZaloLoginController", "startLogin!", new Object[0]);
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L6;
        sendMessage(s0.h);
        j1.e(this.mContext, x0.k(R.string.check_network_and_retry));
        return;
    L6:
        ZO(new a(this));
    }

    @Override // com.yy.hiyo.login.b
    public void AO(AccountInfo r3, com.yy.hiyo.login.g r4) {
        JO(false, 9, r3, r4);
    }

    @Override // com.yy.hiyo.login.b
    public void DO() {
        jP();
    }

    @Override // com.yy.hiyo.login.a
    protected String HO() {
        return "zalo";
    }

    @Override // com.yy.hiyo.login.a
    protected String IO() {
        return "213";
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
        LO(r1, "213", "get zalo userinfo error!");
    }

    protected void ZO(j r3) {
        com.yy.socialplatformbase.a r0 = com.yy.socialplatformbase.c.c().d(9);
        if (r0 == null) goto L6;
        r0.p(new c(this, r3));
        return;
    }

    public void aP(com.yy.hiyo.login.zalo.a r1) {
        this.j = r1;
        jP();
    }

    public void fP(com.yy.appbase.login.a r2) {
        eP(this.i, r2);
    }

    public void hP() {
        com.yy.socialplatformbase.a r0 = com.yy.socialplatformbase.c.c().d(9);
        if (r0 == null) goto L6;
        r0.q();
        return;
    }

    public void kP() {
        if (com.yy.base.g.f == false) goto L6;
        m.l("ZaloLoginController", "tryUpdateZaloFriendList isZaloLoginType = " + com.yy.hiyo.login.zalo.b.f(), new Object[0]);
    L6:
        if (com.yy.hiyo.login.zalo.b.f() == false) goto L8;
    L9:
        com.yy.hiyo.login.zalo.b.c();
        return;
    L8:
        if (com.yy.hiyo.login.zalo.b.e() == true) goto L9;
    }
}
