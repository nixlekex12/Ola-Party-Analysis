package com.yy.hiyo.login.vk;

import biz.UserInfo;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.callback.v;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.j1;
import com.yy.base.utils.p1;
import com.yy.base.utils.s;
import com.yy.base.utils.x0;
import com.yy.framework.core.a0;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.login.account.AccountInfo;
import com.yy.hiyo.login.account.n;
import com.yy.hiyo.login.base.j;
import com.yy.hiyo.login.bean.JLoginTypeInfo;
import com.yy.hiyo.login.g;
import com.yy.hiyo.login.s0;
import com.yy.hiyo.login.stat.metric.LoginMetricHelper;
import com.yy.hiyo.loginrequest.i;
import com.yy.socialplatformbase.data.LoginErrorResult;
import java.io.File;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public class a extends com.yy.hiyo.login.a {
    private com.yy.hiyo.login.e h;

    /* JADX INFO: renamed from: com.yy.hiyo.login.vk.a$a, reason: collision with other inner class name */
    class C2069a extends j {
        final /* synthetic */ a d;

        C2069a(a r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.login.base.j
        public void a() {
            a.OO(this.d, "116", "");
        }

        @Override // com.yy.hiyo.login.base.j
        public void b(int r2, Exception r3) {
            a r4 = this.d;
            if (r3 == null) goto L5;
            String r5 = r3.getMessage();
        L6:
            a.OO(r4, "212", r5);
            return;
        L5:
            r5 = "";
            goto L6
        }

        @Override // com.yy.hiyo.login.base.j
        public void c(com.yy.socialplatformbase.data.c r4) {
            m.l("VkLoginController", "startLogin success!", new Object[0]);
            if (r4 != null) goto L5;
        L7:
            a.OO(this.d, "114", "");
            return;
        L5:
            if (r4.a == null) goto L7;
            a.NO(this.d, r4);
        }
    }

    class b implements i {
        final /* synthetic */ long a;
        final /* synthetic */ a b;

        b(a r1, long r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.loginrequest.i
        public void a(n r6) {
            m.l("VkLoginController", "handleLoginResult success!", new Object[0]);
            if (r6 != null) goto L6;
            a.OO(this.b, "212", "get vk userinfo error!");
            return;
        L6:
            LoginMetricHelper.c(1, System.currentTimeMillis() - this.a, "0", "login/thirdpartyAuth");
            AccountInfo r7 = AccountInfo.obtain(r6);
            r7.loginType = 5;
            if (a.PO(this.b) == null) goto L10;
            a.QO(this.b).mg(this.b, r7);
            return;
        }

        @Override // com.yy.hiyo.loginrequest.i
        public void b(String r3, String r4, String r5) {
            a.OO(this.b, r3, r4);
            LoginMetricHelper.c(1, System.currentTimeMillis() - this.a, r3, "login/thirdpartyAuth");
        }
    }

    class c implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ a c;

        c(a r1, String r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.RO(this.c) == null) goto L5;
            a.SO(this.c).al(this.c, this.a, this.b);
        L5:
            this.c.sendMessage(s0.h);
            this.c.sendMessage(s0.o);
        }
    }

    class d implements com.yy.socialplatformbase.callback.i {
        final /* synthetic */ j a;
        final /* synthetic */ a b;

        d(a r1, j r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.socialplatformbase.callback.i
        public void a(@NotNull LoginErrorResult r4) {
            j r0 = this.a;
            if (r0 == null) goto L6;
            r0.b(r4.a, r4.b);
            LoginMetricHelper.d(5, r4.d);
            return;
        }

        @Override // com.yy.socialplatformbase.callback.i
        public void b(@NotNull com.yy.socialplatformbase.data.c r5) {
            a.TO(this.b, r5);
            if (r5.a == null) goto L7;
            LoginMetricHelper.d(5, "0");
            j r0 = this.a;
            if (r0 == null) goto L12;
            r0.c(r5);
            return;
        L12:
            return;
        L7:
            j r6 = this.a;
            if (r6 == null) goto L10;
            r6.b(-1, new RuntimeException(""));
        L10:
            LoginMetricHelper.d(5, com.yy.socialplatformbase.data.d.a("400"));
        }

        @Override // com.yy.socialplatformbase.callback.i
        public void onCancel() {
            j r0 = this.a;
            if (r0 == null) goto L6;
            r0.a();
            return;
        }
    }

    class e implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ a b;

        e(a r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            s.f(new File(this.a));
        }
    }

    class f implements v {
        final /* synthetic */ String a;
        final /* synthetic */ g b;
        final /* synthetic */ a c;

        /* JADX INFO: renamed from: com.yy.hiyo.login.vk.a$f$a, reason: collision with other inner class name */
        class RunnableC2070a implements Runnable {
            final /* synthetic */ UserInfoKS a;
            final /* synthetic */ f b;

            RunnableC2070a(f r1, UserInfoKS r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                f r0 = this.b;
                g r1 = r0.b;
                if (r1 == null) goto L6;
                r1.a(a.WO(r0.c, this.a));
            L6:
                if (this.a == null) goto L9;
                z.i().l(y.b(a0.A, Long.valueOf(this.a.uid)));
                return;
            }
        }

        f(a r1, String r2, g r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.appbase.service.callback.v
        public void a(String r5, long r6) {
            a.UO(this.c, this.a);
            a.VO(this.c, this.b, "" + r6, r5);
        }

        @Override // com.yy.appbase.service.callback.v
        public void b(UserInfoKS r3) {
            a.UO(this.c, this.a);
            u.W(new RunnableC2070a(this, r3));
        }
    }

    public a(com.yy.framework.core.m r2, com.yy.hiyo.login.e r3, JLoginTypeInfo r4) {
        super(r2, r3, r4, 5);
        this.h = r3;
        com.yy.socialplatformbase.c.c().d(8);
    }

    static /* synthetic */ void NO(a r0, com.yy.socialplatformbase.data.c r1) {
        r0.aP(r1);
    }

    static /* synthetic */ void OO(a r0, String r1, String r2) {
        r0.ZO(r1, r2);
    }

    static /* synthetic */ com.yy.hiyo.login.e PO(a r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.login.e QO(a r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.login.e RO(a r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.login.e SO(a r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.socialplatformbase.data.c TO(a r0, com.yy.socialplatformbase.data.c r1) {
        r0.f = r1;
        return r1;
    }

    static /* synthetic */ void UO(a r0, String r1) {
        r0.YO(r1);
    }

    static /* synthetic */ void VO(a r0, g r1, String r2, String r3) {
        r0.LO(r1, r2, r3);
    }

    static /* synthetic */ UserInfo.Builder WO(a r0, UserInfoKS r1) {
        return r0.dP(r1);
    }

    private void YO(String r2) {
        if (p1.E(r2) == false) goto L5;
        return;
    L5:
        u.q(new e(this, r2));
    }

    private void ZO(String r4, String r5) {
        m.d("VkLoginController", "login error:%s %s", new Object[]{r4, r5});
        u.W(new c(this, r4, r5));
    }

    private void aP(com.yy.socialplatformbase.data.c r8) {
        this.h.NA(this);
        com.yy.socialplatformbase.data.b r9 = r8.a;
        String r4 = r9.a;
        String r3 = r9.b;
        String r2 = r9.c;
        String r5 = r9.d;
        m.l("VkLoginController", "handleLoginResult!", new Object[0]);
        long r0 = System.currentTimeMillis();
        this.h.IL().s(8, r2, r3, r4, r5, new b(this, r0));
    }

    private void cP() {
        m.l("VkLoginController", "startLogin!", new Object[0]);
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L6;
        sendMessage(s0.h);
        j1.e(this.mContext, x0.k(R.string.check_network_and_retry));
        return;
    L6:
        XO(new C2069a(this));
    }

    private UserInfo.Builder dP(UserInfoKS r4) {
        UserInfo.Builder r0 = new UserInfo.Builder().uid(Long.valueOf(com.yy.appbase.account.b.n()));
        if (r4 == null) goto L5;
        r0.sex(Long.valueOf(r4.sex)).birthday(r4.birthday).nick(r4.nick).sign(r4.sign).avatar(r4.avatar);
    L5:
        return r0;
    }

    @Override // com.yy.hiyo.login.b
    public void AO(AccountInfo r3, g r4) {
        JO(true, 8, r3, r4);
    }

    @Override // com.yy.hiyo.login.b
    public void DO() {
        cP();
    }

    @Override // com.yy.hiyo.login.a
    public String HO() {
        return "vk";
    }

    @Override // com.yy.hiyo.login.a
    public String IO() {
        return "212";
    }

    @Override // com.yy.hiyo.login.a
    public void KO(g r5, String r6, AccountInfo r7, com.yy.socialplatformbase.d r8) {
        if (r8 == null) goto L14;
        if (r7 == null) goto L14;
        if (r7.isValid() == false) goto L14;
        if (p1.E(r6) == false) goto L12;
        LO(r5, "212", "get icon error!");
        return;
    L12:
        UserInfo.Builder r0 = new UserInfo.Builder().sex(1L).avatar("1").flag_bit(1L).nick("1").birthday("1");
        UserInfo.Builder r9 = FO(r8);
        r9.uid(Long.valueOf(r7.uuid));
        com.yy.hiyo.login.basicprofile.a.dP(getServiceManager(), r6, r0, r9, new f(this, r6, r5));
        return;
    L14:
        LO(r5, "212", "get vk userinfo error!");
    }

    protected void XO(j r3) {
        com.yy.socialplatformbase.a r0 = com.yy.socialplatformbase.c.c().d(8);
        if (r0 == null) goto L6;
        r0.p(new d(this, r3));
        return;
    }

    public void bP() {
        com.yy.socialplatformbase.a r0 = com.yy.socialplatformbase.c.c().d(8);
        if (r0 == null) goto L6;
        r0.q();
        return;
    }
}
