package com.yy.hiyo.login.line;

import android.os.Message;
import biz.UserInfo;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.j1;
import com.yy.base.utils.network.g;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.hiyo.login.account.AccountInfo;
import com.yy.hiyo.login.account.n;
import com.yy.hiyo.login.base.j;
import com.yy.hiyo.login.bean.JLoginTypeInfo;
import com.yy.hiyo.login.e;
import com.yy.hiyo.login.s0;
import com.yy.hiyo.login.stat.metric.LoginMetricHelper;
import com.yy.hiyo.loginrequest.i;
import com.yy.socialplatformbase.data.LoginErrorResult;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public class a extends com.yy.hiyo.login.b {
    private e h;

    /* JADX INFO: renamed from: com.yy.hiyo.login.line.a$a, reason: collision with other inner class name */
    class C2057a extends j {
        final /* synthetic */ a d;

        C2057a(a r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.login.base.j
        public void a() {
            a.IO(this.d, "116", "");
        }

        @Override // com.yy.hiyo.login.base.j
        public void b(int r2, Exception r3) {
            a r4 = this.d;
            if (r3 == null) goto L5;
            String r5 = r3.getMessage();
        L6:
            a.IO(r4, "211", r5);
            return;
        L5:
            r5 = "";
            goto L6
        }

        @Override // com.yy.hiyo.login.base.j
        public void c(com.yy.socialplatformbase.data.c r4) {
            m.l("LineLoginController", "startLogin success!", new Object[0]);
            if (r4 != null) goto L5;
        L7:
            a.IO(this.d, "114", "");
            return;
        L5:
            if (r4.a == null) goto L7;
            LoginMetricHelper.d(4, "0");
            a.HO(this.d, r4);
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
            m.l("LineLoginController", "handleLoginResult success!", new Object[0]);
            if (r6 != null) goto L6;
            a.IO(this.b, "211", "get line userinfo error!");
            return;
        L6:
            LoginMetricHelper.c(1, System.currentTimeMillis() - this.a, "0", "login/thirdpartyAuth");
            AccountInfo r7 = AccountInfo.obtain(r6);
            r7.loginType = 4;
            if (a.JO(this.b) == null) goto L10;
            a.KO(this.b).mg(this.b, r7);
            return;
        }

        @Override // com.yy.hiyo.loginrequest.i
        public void b(String r3, String r4, String r5) {
            a.IO(this.b, r3, r4);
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
            if (a.LO(this.c) == null) goto L5;
            a.MO(this.c).al(this.c, this.a, this.b);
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
            LoginMetricHelper.d(4, r4.d);
            return;
        }

        @Override // com.yy.socialplatformbase.callback.i
        public void b(@NotNull com.yy.socialplatformbase.data.c r4) {
            a.NO(this.b, r4);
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
            LoginMetricHelper.d(4, com.yy.socialplatformbase.data.d.a("300"));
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

    public a(com.yy.framework.core.m r2, e r3, JLoginTypeInfo r4) {
        super(r2, r3, r4, 4);
        this.h = r3;
        com.yy.socialplatformbase.c.c().d(7);
    }

    static /* synthetic */ void HO(a r0, com.yy.socialplatformbase.data.c r1) {
        r0.QO(r1);
    }

    static /* synthetic */ void IO(a r0, String r1, String r2) {
        r0.PO(r1, r2);
    }

    static /* synthetic */ e JO(a r0) {
        return r0.a;
    }

    static /* synthetic */ e KO(a r0) {
        return r0.a;
    }

    static /* synthetic */ e LO(a r0) {
        return r0.a;
    }

    static /* synthetic */ e MO(a r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.socialplatformbase.data.c NO(a r0, com.yy.socialplatformbase.data.c r1) {
        r0.f = r1;
        return r1;
    }

    private void PO(String r4, String r5) {
        m.d("LineLoginController", "login error:%s %s", new Object[]{r4, r5});
        u.W(new c(this, r4, r5));
    }

    private void QO(com.yy.socialplatformbase.data.c r8) {
        this.h.NA(this);
        com.yy.socialplatformbase.data.b r9 = r8.a;
        String r4 = r9.a;
        String r3 = r9.b;
        String r2 = r9.c;
        String r5 = r9.d;
        m.l("LineLoginController", "handleLoginResult!", new Object[0]);
        long r0 = System.currentTimeMillis();
        this.h.IL().s(7, r2, r3, r4, r5, new b(this, r0));
    }

    private boolean RO() {
        return !SystemUtils.s("jp.naver.line.android");
    }

    private void TO() {
        m.l("LineLoginController", "startLogin!", new Object[0]);
        if (g.N(com.yy.base.g.b) == true) goto L6;
        sendMessage(s0.h);
        j1.e(this.mContext, x0.k(R.string.check_network_and_retry));
        return;
    L6:
        OO(new C2057a(this));
    }

    @Override // com.yy.hiyo.login.b
    public void AO(AccountInfo r5, com.yy.hiyo.login.g r6) {
        UserInfo.Builder r7 = new UserInfo.Builder();
        r7.sex(-1L).flag_bit(3L);
        com.yy.socialplatformbase.a r0 = com.yy.socialplatformbase.c.c().d(7);
        Message r1 = Message.obtain();
        r1.what = com.yy.socialplatformbase.b.b;
        Object r2 = r0.k(r1);
        Message r3 = Message.obtain();
        r3.what = com.yy.socialplatformbase.b.c;
        Object r4 = r0.k(r3);
        if ((r2 instanceof String) == false) goto L6;
        r7.nick = (String) r2;
    L6:
        if ((r4 instanceof String) == false) goto L8;
        r7.avatar = (String) r4;
    L8:
        if (r6 == null) goto L11;
        r6.a(r7);
        return;
    }

    @Override // com.yy.hiyo.login.b
    public void DO() {
        if (RO() == false) goto L6;
        ToastUtils.q(com.yy.base.g.b, p1.p(x0.k(R.string.app_uninstall_ips), new Object[]{"LINE"}), 0);
        return;
    L6:
        TO();
    }

    protected void OO(j r3) {
        com.yy.socialplatformbase.a r0 = com.yy.socialplatformbase.c.c().d(7);
        if (r0 == null) goto L6;
        r0.p(new d(this, r3));
        return;
    }

    public void SO() {
        com.yy.socialplatformbase.a r0 = com.yy.socialplatformbase.c.c().d(7);
        if (r0 == null) goto L6;
        r0.q();
        return;
    }

    @Override // com.yy.hiyo.login.b
    public int zO() {
        return 4;
    }
}
