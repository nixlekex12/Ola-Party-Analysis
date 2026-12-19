package com.yy.hiyo.login.relogin;

import android.content.DialogInterface;
import android.os.SystemClock;
import com.live.party.R;
import com.yy.appbase.ui.dialog.h0;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.hiyo.login.account.AccountInfo;
import com.yy.hiyo.login.bean.JLoginTypeInfo;
import com.yy.hiyo.login.s0;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class q extends com.yy.hiyo.login.b {
    private static int k = -1;
    private static int l = 1;
    private int h;
    private int i;
    private AccountInfo j;

    class a implements com.yy.hiyo.login.account.a.h {
        final /* synthetic */ com.yy.hiyo.login.base.a a;
        final /* synthetic */ long b;
        final /* synthetic */ q c;

        /* JADX INFO: renamed from: com.yy.hiyo.login.relogin.q$a$a, reason: collision with other inner class name */
        class RunnableC2063a implements Runnable {
            final /* synthetic */ f a;
            final /* synthetic */ a b;

            RunnableC2063a(a r1, f r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.base.logger.m.l("AccountSlientRelogin", "relogin timeout!", new Object[0]);
                f r0 = this.a;
                r0.b = true;
                r0.e();
            }
        }

        a(q r1, com.yy.hiyo.login.base.a r2, long r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.login.account.a.h
        public void a(List<AccountInfo> r12) {
            if (r12 != null) goto L5;
        L20:
            this.a.c();
            com.yy.base.logger.m.l("AccountSlientRelogin", "AccountsHasLogined is empty!", new Object[0]);
            return;
        L5:
            if (r12.size() <= 0) goto L20;
            f r2 = new f(this.c, this.a);
            Iterator<AccountInfo> r3 = r12.iterator();
        L9:
            if (r3.hasNext() == false) goto L18;
            AccountInfo r4 = r3.next();
            if (r4 == null) goto L9;
            if (r4.uuid != this.b) goto L9;
            if (q.HO(this.c, r4) == false) goto L9;
            this.a.b();
            com.yy.base.taskexecutor.u.X(new RunnableC2063a(this, r2), 15000);
            q.IO(this.c, r4, true, r2);
            return;
        L18:
            this.a.c();
            com.yy.base.logger.m.l("AccountSlientRelogin", "needreloginuid in accountsHasLogined:%d not find!", new Object[]{Integer.valueOf(r12.size())});
        }
    }

    class b implements h0 {
        final /* synthetic */ AccountInfo a;
        final /* synthetic */ q b;

        b(q r1, AccountInfo r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            com.yy.base.logger.m.l("AccountSlientRelogin", "LoginOutByOurOtherApp dialog onCancel!", new Object[0]);
            com.yy.framework.core.v.r().d(s0.b, 10, -1, null);
            com.yy.yylite.commonbase.hiido.i.P(com.yy.yylite.commonbase.hiido.a.o().d("20023769").p("function_id", "temporary_cancel"));
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onClose() {
            com.yy.framework.core.v.r().d(s0.b, 10, -1, null);
            com.yy.yylite.commonbase.hiido.i.P(com.yy.yylite.commonbase.hiido.a.o().d("20023769").p("function_id", "temporary_cancel"));
            com.yy.base.logger.m.l("AccountSlientRelogin", "LoginOutByOurOtherApp dialog onClose!", new Object[0]);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            com.yy.appbase.ui.dialog.g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            com.yy.base.logger.m.l("AccountSlientRelogin", "LoginOutByOurOtherApp dialog onOk!", new Object[0]);
            q.IO(this.b, this.a, false, null);
            com.yy.yylite.commonbase.hiido.i.P(com.yy.yylite.commonbase.hiido.a.o().d("20023769").p("function_id", "temporary_login"));
        }
    }

    class c implements DialogInterface.OnCancelListener {
        final /* synthetic */ q a;

        c(q r1) {
            this.a = r1;
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface r5) {
            com.yy.framework.core.v.r().d(s0.b, 10, -1, null);
            com.yy.base.logger.m.l("AccountSlientRelogin", "LoginOutByOurOtherApp dialog onCancel!", new Object[0]);
        }
    }

    class d implements com.yy.hiyo.login.base.a {
        final /* synthetic */ long a;
        final /* synthetic */ q b;

        d(q r1, long r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.login.base.a
        public void a() {
            if (q.JO(this.b) != null) goto L5;
        L9:
            com.yy.base.logger.m.l("AccountSlientRelogin", "change to foreGround, relogin error and lastuid invalid:%s!", new Object[]{String.valueOf(this.a)});
            return;
        L5:
            if (this.a != q.JO(this.b).uuid) goto L9;
            com.yy.base.logger.m.l("AccountSlientRelogin", "change to foreGround, relogin error:%s!", new Object[]{String.valueOf(this.a)});
            com.yy.framework.core.v.r().d(s0.b, 11, -1, null);
        }

        @Override // com.yy.hiyo.login.base.a
        public void b() {
        }

        @Override // com.yy.hiyo.login.base.a
        public void c() {
        }

        @Override // com.yy.hiyo.login.base.a
        public void d() {
        }

        @Override // com.yy.hiyo.login.base.a
        public void e() {
        }
    }

    class e implements com.yy.hiyo.loginrequest.i {
        final /* synthetic */ int a;
        final /* synthetic */ AccountInfo b;
        final /* synthetic */ long c;
        final /* synthetic */ com.yy.hiyo.login.base.a d;
        final /* synthetic */ boolean e;
        final /* synthetic */ q f;

        e(q r1, int r2, AccountInfo r3, long r4, com.yy.hiyo.login.base.a r6, boolean r7) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r6;
            this.e = r7;
        }

        @Override // com.yy.hiyo.loginrequest.i
        public void a(com.yy.hiyo.login.account.n r9) {
            Object[] r1 = new Object[1];
            if (r9 == null) goto L5;
            Object r3 = r9;
        L6:
            r1[0] = r3;
            com.yy.base.logger.m.l("AccountSlientRelogin", "slient login success %s!", r1);
            if (r9 == null) goto L14;
            if (this.a != q.KO(this.f)) goto L14;
            AccountInfo r10 = AccountInfo.obtain(r9);
            r10.loginType = this.b.loginType;
            r10.resultType = 1;
            q.MO(this.f).mg(this.f, r10);
            com.yy.yylite.commonbase.hiido.i.I("hylogin/accouttoken_slient", SystemClock.uptimeMillis() - this.c, "0");
            com.yy.hiyo.login.base.a r11 = this.d;
            if (r11 == null) goto L22;
            r11.d();
        L22:
            q.LO(this.f, -1);
            return;
        L14:
            if (this.a == q.KO(this.f)) goto L16;
            com.yy.base.logger.m.d("AccountSlientRelogin", "slient login success, but this login isinvalid %s!", new Object[]{String.valueOf(com.yy.appbase.account.b.n())});
        L16:
            q.NO(this.f).z7(this.f, true, "loginData null", "");
            if (this.e == true) goto L19;
            com.yy.framework.core.v.r().d(s0.b, 11, -1, null);
        L19:
            com.yy.yylite.commonbase.hiido.i.I("hylogin/accouttoken_slient", SystemClock.uptimeMillis() - this.c, "10000");
            com.yy.hiyo.login.base.a r12 = this.d;
            if (r12 == null) goto L22;
            r12.a();
            goto L22
        L5:
            r3 = "";
            goto L6
        }

        @Override // com.yy.hiyo.loginrequest.i
        public void b(String r7, String r8, String r9) {
            if (this.a == q.KO(this.f)) goto L5;
            com.yy.base.logger.m.d("AccountSlientRelogin", "onError but this login invalid", new Object[0]);
        L5:
            com.yy.yylite.commonbase.hiido.i.I("hylogin/accouttoken_slient", SystemClock.uptimeMillis() - this.c, r7);
            com.yy.base.logger.m.l("AccountSlientRelogin", "slient login error:errorCode %s errorDescription:%s exceptionDue：%s!", new Object[]{r7, r8, r9});
            q.OO(this.f).z7(this.f, true, r7, r8 + r9);
            if (this.e == true) goto L8;
            com.yy.framework.core.v.r().d(s0.b, 11, -1, null);
        L8:
            q.LO(this.f, -1);
            com.yy.hiyo.login.base.a r10 = this.d;
            if (r10 == null) goto L12;
            r10.a();
            return;
        }
    }

    private class f implements com.yy.hiyo.login.base.a {
        private com.yy.hiyo.login.base.a a;
        boolean b;
        final /* synthetic */ q c;

        f(q r1, com.yy.hiyo.login.base.a r2) {
            this.c = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.login.base.a
        public void a() {
            if (this.b == false) goto L5;
            return;
        L5:
            this.a.a();
        }

        @Override // com.yy.hiyo.login.base.a
        public void b() {
        }

        @Override // com.yy.hiyo.login.base.a
        public void c() {
            if (this.b == false) goto L5;
            return;
        L5:
            this.a.c();
        }

        @Override // com.yy.hiyo.login.base.a
        public void d() {
            if (this.b == false) goto L5;
            return;
        L5:
            this.a.d();
        }

        @Override // com.yy.hiyo.login.base.a
        public void e() {
            this.a.e();
        }
    }

    static {
    }

    public q(com.yy.framework.core.m r2, com.yy.hiyo.login.e r3, JLoginTypeInfo r4) {
        super(r2, r3, r4, 11);
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.e, this);
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.q, this);
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.r, this);
    }

    static /* synthetic */ boolean HO(q r0, AccountInfo r1) {
        return r0.RO(r1);
    }

    static /* synthetic */ void IO(q r0, AccountInfo r1, boolean r2, com.yy.hiyo.login.base.a r3) {
        r0.SO(r1, r2, r3);
    }

    static /* synthetic */ AccountInfo JO(q r0) {
        return r0.j;
    }

    static /* synthetic */ int KO(q r0) {
        return r0.h;
    }

    static /* synthetic */ int LO(q r0, int r1) {
        r0.h = r1;
        return r1;
    }

    static /* synthetic */ com.yy.hiyo.login.e MO(q r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.login.e NO(q r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.login.e OO(q r0) {
        return r0.a;
    }

    private boolean RO(AccountInfo r2) {
        if (com.yy.hiyo.login.account.m.q().z(r2) == true) goto L5;
    L7:
        return false;
    L5:
        if (p1.G(r2.sessionKey) == false) goto L7;
        return true;
    }

    private void SO(AccountInfo r18, boolean r19, com.yy.hiyo.login.base.a r20) {
        int r2 = l;
        this.h = r2;
        l = r2 + 1;
        this.a.lL(this, r19);
        com.yy.yylite.commonbase.hiido.i.P(com.yy.yylite.commonbase.hiido.a.o().d("20023769").p("function_id", "silent_relogin"));
        com.yy.base.logger.m.l("AccountSlientRelogin", "relogin start!", new Object[0]);
        long r4 = SystemClock.uptimeMillis();
        this.a.IL().v(false, r18.uuid, r18.token, r18.sessionKey, false, new e(this, r2, r18, r4, r20, r19));
    }

    private static boolean TO() {
        if (k != (-1)) goto L6;
        k = d1.g("key_multi_app_account_auto_relogin", true) ? 1 : 0;
    L6:
        if (k == 1) goto L10;
        return false;
    L10:
        return true;
    }

    private boolean UO(AccountInfo r5) {
        com.yy.yylite.commonbase.hiido.i.P(com.yy.yylite.commonbase.hiido.a.o().d("20023769").p("function_id", "temporary_offline"));
        com.yy.appbase.ui.dialog.f0 r0 = new com.yy.appbase.ui.dialog.f0(new com.yy.appbase.ui.dialog.f0.e().e(x0.k(R.string.login_out_tips_by_ourapp_kick)).f(x0.k(R.string.login_again_with_this_account)).h(x0.k(R.string.btn_cancel)).c(true).g(false).i(true).d(new b(this, r5)));
        r0.c(new c(this));
        getDialogLinkManager().x(r0);
        return true;
    }

    @Override // com.yy.hiyo.login.b
    public void AO(AccountInfo r1, com.yy.hiyo.login.g r2) {
        if (r2 == null) goto L5;
        r2.onError("", "");
        return;
    }

    @Override // com.yy.hiyo.login.b
    public void DO() {
    }

    public void PO(com.yy.hiyo.login.base.a r8) {
        if (TO() == true) goto L6;
        r8.c();
        return;
    L6:
        long r0 = com.yy.hiyo.login.account.m.q().p();
        if (r0 > 0) goto L10;
        com.yy.base.logger.m.l("AccountSlientRelogin", "needReloginUid invalid", new Object[0]);
        r8.c();
        return;
    L10:
        com.yy.base.logger.m.l("AccountSlientRelogin", "needReloginUid:%s", new Object[]{String.valueOf(r0)});
        com.yy.hiyo.login.account.m.q().o(new a(this, r8, r0));
    }

    public boolean QO(AccountInfo r8) {
        if (TO() == true) goto L6;
        return false;
    L6:
        if (RO(r8) == true) goto L8;
    L15:
        com.yy.base.logger.m.l("AccountSlientRelogin", "handleKickOffByOurApp not handled", new Object[0]);
        this.j = null;
        return false;
    L8:
        if (com.yy.base.g.o == false) goto L15;
        if (com.yy.base.g.t == false) goto L13;
        this.j = null;
        com.yy.base.logger.m.l("AccountSlientRelogin", "showLoginOutByOurOtherApp dialog:%s!", new Object[]{String.valueOf(r8.uuid)});
        UO(r8);
    L14:
        return true;
    L13:
        com.yy.base.logger.m.l("AccountSlientRelogin", "handleKickOffByOurApp is background:%s!", new Object[]{String.valueOf(r8.uuid)});
        com.yy.yylite.commonbase.hiido.i.P(com.yy.yylite.commonbase.hiido.a.o().d("20023769").p("function_id", "preempt_login").p("foreground", "2"));
        this.j = r8;
        com.yy.hiyo.login.account.m.q().U(this.j.uuid);
        goto L14
    }

    public void VO(int r4) {
        this.i = r4;
        if (r4 != 9) goto L5;
    L7:
        com.yy.base.logger.m.l("AccountSlientRelogin", "updateLoginOutBy:%d!", new Object[]{Integer.valueOf(r4)});
        return;
    L5:
        if (r4 == 10) goto L7;
        this.j = null;
        com.yy.hiyo.login.account.m.q().U(-1);
        this.h = -1;
        goto L7
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(com.yy.framework.core.y r7) {
        if (r7 != null) goto L5;
        return;
    L5:
        if (TO() == true) goto L7;
        return;
    L7:
        int r0 = com.yy.framework.core.e.q;
        int r1 = r7.a;
        if (r0 != r1) goto L10;
    L19:
        com.yy.base.logger.m.l("AccountSlientRelogin", "receive loginOut or loginSuccess!", new Object[0]);
        return;
    L10:
        if (com.yy.framework.core.e.r == r1) goto L19;
        if (com.yy.framework.core.e.e == r1) goto L15;
        return;
    L15:
        if (((Boolean) r7.b).booleanValue() == false) goto L22;
        AccountInfo r8 = this.j;
        if (r8 == null) goto L23;
        long r2 = r8.uuid;
        com.yy.base.logger.m.l("AccountSlientRelogin", "change to foreGround:%s!", new Object[]{String.valueOf(r2)});
        SO(this.j, true, new d(this, r2));
        return;
    L23:
        return;
    }
}
