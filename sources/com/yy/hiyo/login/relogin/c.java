package com.yy.hiyo.login.relogin;

import android.content.Context;
import android.content.DialogInterface;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.google.android.gms.location.LocationRequest;
import com.live.party.R;
import com.yy.appbase.ui.dialog.m0;
import com.yy.appbase.unifyconfig.config.k7;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.hiyo.login.account.AccountInfo;
import com.yy.hiyo.login.bean.JLoginTypeInfo;
import com.yy.hiyo.login.v0;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class c extends com.yy.hiyo.login.b {
    private boolean h;

    @Nullable
    private l i;
    private int j;
    private int k;
    private int l;

    class a implements r {
        final /* synthetic */ List a;
        final /* synthetic */ c b;

        a(c r1, List r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.login.relogin.r
        public void a() {
            com.yy.base.featurelog.d.b("FTLoginAccount", "AccountsSelectDialog onNoneAboveClicked!", new Object[0]);
            v0.s(this.a.size(), c.LO(this.b), 1);
        }

        @Override // com.yy.hiyo.login.relogin.r
        public void b(AccountInfo r4) {
            int r0 = this.a.indexOf(r4);
            this.b.UO(r4, r0, null);
            v0.r(r0, c.KO(this.b, r4), c.LO(this.b));
        }

        @Override // com.yy.hiyo.login.relogin.r
        public void c(AccountInfo r5) {
            Object[] r0 = new Object[1];
            if (r5 == null) goto L5;
            long r1 = r5.uuid;
        L6:
            r0[0] = Long.valueOf(r1);
            com.yy.base.featurelog.d.b("FTLoginAccount", "AccountsSelectDialog onClearClicked %d!", r0);
            int r2 = this.a.indexOf(r5);
            if (r5 == null) goto L10;
            com.yy.hiyo.login.account.m.q().m(r5.uuid);
            v0.t(r2, c.KO(this.b, r5), c.LO(this.b));
            return;
        L10:
            return;
        L5:
            r1 = -1;
            goto L6
        }

        @Override // com.yy.hiyo.login.relogin.r
        public void onCancel() {
            com.yy.base.featurelog.d.b("FTLoginAccount", "AccountsSelectDialog onCancelClicked!", new Object[0]);
            v0.s(this.a.size(), c.LO(this.b), 3);
        }

        @Override // com.yy.hiyo.login.relogin.r
        public void onClose() {
            com.yy.base.featurelog.d.b("FTLoginAccount", "AccountsSelectDialog onCloseClicked!", new Object[0]);
            v0.s(this.a.size(), c.LO(this.b), 2);
        }

        @Override // com.yy.hiyo.login.relogin.r
        public void onDismiss(DialogInterface r3) {
            c.JO(this.b, null);
            com.yy.base.featurelog.d.b("FTLoginAccount", "AccountsSelectDialog dismissed!", new Object[0]);
        }
    }

    class b implements com.yy.hiyo.loginrequest.i {
        final /* synthetic */ AccountInfo a;
        final /* synthetic */ long b;
        final /* synthetic */ com.yy.hiyo.loginrequest.i c;
        final /* synthetic */ c d;

        b(c r1, AccountInfo r2, long r3, com.yy.hiyo.loginrequest.i r5) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r5;
        }

        public static /* synthetic */ void c(b r0, AccountInfo r1, Boolean r2) {
            r0.d(r1, r2);
        }

        private /* synthetic */ void d(AccountInfo r1, Boolean r2) {
            c.OO(this.d, r1);
        }

        @Override // com.yy.hiyo.loginrequest.i
        public void a(com.yy.hiyo.login.account.n r8) {
            Object[] r1 = new Object[1];
            if (r8 == null) goto L5;
            Object r3 = r8;
        L6:
            r1[0] = r3;
            com.yy.base.featurelog.d.b("FTLoginAccount", "AccountsSelectDialog login success %s!", r1);
            if (r8 == null) goto L9;
            AccountInfo r2 = AccountInfo.obtain(r8);
            r2.loginType = this.a.loginType;
            r2.resultType = 1;
            this.d.GO(6);
            c.MO(this.d).mg(this.d, r2);
            com.yy.yylite.commonbase.hiido.i.I("hylogin/accouttoken", SystemClock.uptimeMillis() - this.b, "0");
        L10:
            com.yy.hiyo.loginrequest.i r0 = this.c;
            if (r0 == null) goto L14;
            r0.a(r8);
            return;
        L14:
            return;
        L9:
            com.yy.yylite.commonbase.hiido.i.I("hylogin/accouttoken", SystemClock.uptimeMillis() - this.b, "10000");
            c.NO(this.d).z7(this.d, true, "loginData null", "");
            c.OO(this.d, this.a);
            goto L10
        L5:
            r3 = "";
            goto L6
        }

        @Override // com.yy.hiyo.loginrequest.i
        public void b(String r5, String r6, String r7) {
            com.yy.yylite.commonbase.hiido.i.I("hylogin/accouttoken", SystemClock.uptimeMillis() - this.b, r5);
            com.yy.base.featurelog.d.b("FTLoginAccount", "AccountsSelectDialog login error:errorCode %s errorDescription:%s exceptionDue：%s!", new Object[]{r5, r6, r7});
            c.PO(this.d).z7(this.d, true, r5, r6 + r7);
            if ("20479".equals(r5) == false) goto L5;
            g0 r0 = new g0();
            final AccountInfo r1 = this.a;
            r0.b(new d(this, r1));
        L7:
            if ("20401".equals(r5) == false) goto L9;
            ToastUtils.l(c.QO(this.d), R.string.login_token_is_expired);
        L9:
            com.yy.hiyo.loginrequest.i r2 = this.c;
            if (r2 == null) goto L13;
            r2.b(r5, r6, r7);
            return;
        L13:
            return;
        L5:
            c.OO(this.d, this.a);
            goto L7
        }
    }

    public c(com.yy.framework.core.m r2, com.yy.hiyo.login.e r3, JLoginTypeInfo r4) {
        super(r2, r3, r4, 6);
        this.j = 10;
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.q, this);
        com.yy.framework.core.z.i().p(com.yy.framework.core.a0.w0, this);
    }

    public static /* synthetic */ void HO(c r0, List r1) {
        r0.YO(r1);
    }

    public static /* synthetic */ void IO(c r0) {
        r0.XO();
    }

    static /* synthetic */ l JO(c r0, l r1) {
        r0.i = r1;
        return r1;
    }

    static /* synthetic */ String KO(c r0, AccountInfo r1) {
        return r0.SO(r1);
    }

    static /* synthetic */ int LO(c r0) {
        return r0.j;
    }

    static /* synthetic */ com.yy.hiyo.login.e MO(c r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.login.e NO(c r0) {
        return r0.a;
    }

    static /* synthetic */ void OO(c r0, AccountInfo r1) {
        r0.ZO(r1);
    }

    static /* synthetic */ com.yy.hiyo.login.e PO(c r0) {
        return r0.a;
    }

    static /* synthetic */ Context QO(c r0) {
        return r0.mContext;
    }

    private String SO(AccountInfo r3) {
        if (r3 != null) goto L4;
        return "";
    L4:
        return String.valueOf(r3.uuid);
    }

    private String TO(List<AccountInfo> r6) {
        StringBuilder r0 = new StringBuilder();
        if (r6 == null) goto L15;
        int r1 = 0;
        int r2 = r6.size();
    L5:
        if (r1 >= r2) goto L15;
        AccountInfo r3 = r6.get(r1);
        if (r3 == null) goto L9;
        r0.append(r3.uuid);
    L11:
        if (r1 >= (r2 - 1)) goto L13;
        r0.append(",");
    L13:
        r1 = r1 + 1;
        goto L5
    L9:
        r0.append("");
    L15:
        return r0.toString();
    }

    private void VO() {
        this.h = false;
        getDialogLinkManager().a();
        com.yy.base.featurelog.d.b("FTLoginAccount", "hide loading dialog", new Object[0]);
    }

    private boolean WO() {
        return true;
    }

    private /* synthetic */ void XO() {
        com.yy.base.logger.m.l("FTLoginAccount", "showAccountHistoryLoadingDialog %s", new Object[]{Boolean.valueOf(this.h)});
        if (this.h == true) goto L5;
        return;
    L5:
        getDialogLinkManager().x(new m0("", false, false, null));
        com.yy.base.featurelog.d.b("FTLoginAccount", "showloading dialog", new Object[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void YO(List r5) {
        com.yy.base.featurelog.d.b("FTLoginAccount", "to show accounts size: %d", new Object[]{Integer.valueOf(r5.size())});
        if (r5.isEmpty() == false) goto L6;
        VO();
        return;
    L6:
        int r0 = k7.e(3);
        if (r5.size() <= r0) goto L9;
        r5 = r5.subList(0, r0);
    L9:
        l r1 = this.i;
        if (r1 == 0) goto L12;
        r1.w(r5);
        return;
    L12:
        bP(r5);
    }

    private void ZO(AccountInfo r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        GO(r6.loginType);
        com.yy.hiyo.login.e r0 = this.a;
        if (r0 == null) goto L8;
        r0.dk(this.j, r6.loginType, r6.uuid);
        return;
    }

    private void aP() {
        this.h = true;
        com.yy.base.taskexecutor.u.X(new com.yy.hiyo.login.relogin.b(this), 300);
    }

    private void bP(List<AccountInfo> r10) {
        if (r10 != null) goto L4;
        return;
    L4:
        if (r10.isEmpty() == true) goto L9;
        VO();
        com.yy.base.featurelog.d.b("FTLoginAccount", "showAccountsSelectDialog", new Object[0]);
        boolean r7 = WO();
        l r0 = new l(this.j, r10, r7, r7, new a(this, r10));
        this.i = r0;
        getDialogLinkManager().x(r0);
        v0.u(r10.size(), TO(r10), this.j);
        return;
    }

    private void cP() {
        if (this.i == null) goto L5;
        return;
    L5:
        com.yy.base.logger.m.l("FTLoginAccount", "showLoginedAccountListDialogIfNeed", new Object[0]);
        getDialogLinkManager().a();
        aP();
        com.yy.hiyo.login.account.m.q().o(new com.yy.hiyo.login.relogin.a(this));
    }

    @Override // com.yy.hiyo.login.b
    public void AO(AccountInfo r2, com.yy.hiyo.login.g r3) {
        if (r3 == null) goto L5;
        r3.onError(String.valueOf(LocationRequest.PRIORITY_NO_POWER), "");
        return;
    }

    @Override // com.yy.hiyo.login.b
    public void DO() {
        if (this.k != 4) goto L6;
        return;
    L6:
        if (d1.g("accountlogin", true) == true) goto L9;
        com.yy.base.logger.m.l("FTLoginAccount", "open account switch dialog ignore, switch not open", new Object[0]);
        return;
    L9:
        cP();
    }

    public int RO() {
        return this.j;
    }

    public void UO(AccountInfo r16, int r17, @Nullable com.yy.hiyo.loginrequest.i r18) {
        Object[] r0 = new Object[1];
        if (r16 == null) goto L5;
        long r3 = r16.uuid;
    L6:
        r0[0] = Long.valueOf(r3);
        com.yy.base.featurelog.d.b("FTLoginAccount", "AccountsSelectDialog onSelectClicked %d!", r0);
        if (r16 != null) goto L9;
        return;
    L9:
        if (r16.uuid != com.yy.appbase.account.b.n()) goto L13;
        com.yy.base.logger.m.l("FTLoginAccount", "AccountsSelectDialog select Click ignore, click account is current logined", new Object[0]);
        return;
    L13:
        if (com.yy.hiyo.login.account.m.q().z(r16) == true) goto L15;
    L17:
        ZO(r16);
        return;
    L15:
        if (p1.G(r16.sessionKey) == false) goto L17;
        this.a.NA(this);
        this.l = r17;
        long r4 = SystemClock.uptimeMillis();
        this.a.IL().v(false, r16.uuid, r16.token, r16.sessionKey, true, new b(this, r16, r4, r18));
        return;
    L5:
        r3 = -1;
        goto L6
    }

    public c dP(int r1) {
        this.j = r1;
        return this;
    }

    public c eP(int r1) {
        this.k = r1;
        return this;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(com.yy.framework.core.y r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        int r4 = r3.a;
        if (com.yy.framework.core.e.q != r4) goto L8;
        this.h = false;
        this.k = -1;
        return;
    L8:
        if (r4 != com.yy.framework.core.a0.w0) goto L12;
        com.yy.base.logger.m.l("FTLoginAccount", "app hot open, show fast login", new Object[0]);
        cP();
        return;
    }

    @Override // com.yy.hiyo.login.b
    public String tO() {
        return String.valueOf(this.l);
    }
}
