package com.yy.hiyo.login.guest;

import com.google.android.gms.location.LocationRequest;
import com.live.party.R;
import com.yy.appbase.deeplink.DeepLinkService;
import com.yy.appbase.deeplink.DeeplinkSource;
import com.yy.appbase.deeplink.data.DeepLinkBundle;
import com.yy.appbase.ui.toast.h;
import com.yy.base.utils.network.g;
import com.yy.base.utils.x0;
import com.yy.framework.core.m;
import com.yy.hiyo.login.account.AccountInfo;
import com.yy.hiyo.login.account.n;
import com.yy.hiyo.login.bean.JLoginTypeInfo;
import com.yy.hiyo.login.e;
import com.yy.hiyo.login.s0;
import com.yy.hiyo.loginrequest.i;

/* JADX INFO: loaded from: classes8.dex */
public class a extends com.yy.hiyo.login.b {
    private static String k = "FTLoginGuest";
    private boolean h;
    private c i;
    com.yy.hiyo.login.base.d j;

    /* JADX INFO: renamed from: com.yy.hiyo.login.guest.a$a, reason: collision with other inner class name */
    class C2053a implements com.yy.hiyo.login.guest.b.d {
        final /* synthetic */ boolean a;
        final /* synthetic */ a b;

        C2053a(a r1, boolean r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.login.guest.b.d
        public void a(int r5) {
            com.yy.base.featurelog.c.c("onCloseClick type = " + r5);
            com.yy.base.featurelog.d.b(a.HO(), "onLoginClick %s", new Object[]{Integer.valueOf(r5)});
            if (g.N(com.yy.base.g.b) == false) goto L9;
            a.JO(this.b).a();
            e r0 = a.KO(this.b);
            if (this.a == false) goto L7;
            int r1 = 6;
        L8:
            r0.ew(r1, r5);
            return;
        L7:
            r1 = 5;
            goto L8
        L9:
            h.c(x0.k(R.string.str_network_not_capable), 0);
        }

        @Override // com.yy.hiyo.login.guest.b.d
        public void c() {
            com.yy.base.featurelog.c.c("onCloseClick");
            com.yy.base.featurelog.d.b(a.HO(), "onCloseClick", new Object[0]);
            a.IO(this.b).a();
            this.b.sendMessage(s0.h);
        }
    }

    class b extends c {
        final /* synthetic */ a c;

        b(a r1) {
            this.c = r1;
            super(null);
        }

        @Override // com.yy.hiyo.loginrequest.i
        public void a(n r6) {
            if (this.b == false) goto L10;
            a r7 = this.c;
            if (r7.j != null) goto L7;
            return;
        L7:
            if (a.LO(r7).a == false) goto L22;
            this.c.j.onCancel();
            return;
        L22:
            return;
        L10:
            boolean r0 = this.a;
            String r2 = String.format("guest login succeed data: %s", new Object[]{r6});
            com.yy.base.featurelog.c.d(r2, 1);
            com.yy.base.featurelog.d.b(a.HO(), r2, new Object[0]);
            if (r6 == null) goto L19;
            AccountInfo r8 = AccountInfo.obtain(r6);
            r8.loginType = 10;
            if (a.MO(this.c) == null) goto L15;
            a.NO(this.c).mg(this.c, r8);
        L15:
            com.yy.hiyo.login.base.d r9 = this.c.j;
            if (r9 == null) goto L23;
            if (r0 == false) goto L24;
            r9.onSuccess();
            return;
        L24:
            return;
        L23:
            return;
        L19:
            a.OO(this.c, "123", "get google user info fail");
        }

        @Override // com.yy.hiyo.loginrequest.i
        public void b(String r4, String r5, String r6) {
            if (this.b == false) goto L10;
            com.yy.hiyo.login.base.d r7 = this.c.j;
            if (r7 != null) goto L7;
            return;
        L7:
            if (this.a == false) goto L13;
            r7.onCancel();
            return;
        L13:
            return;
        L10:
            String r8 = String.format("guest login code: %s, des: %s", new Object[]{r4, r6});
            com.yy.base.featurelog.c.d(r8, 0);
            com.yy.base.featurelog.d.a(a.HO(), r8, new Object[0]);
            a.OO(this.c, r4, r5);
        }
    }

    private static abstract class c implements i {
        public boolean a;
        public boolean b;

        private c() {
        }

        /* synthetic */ c(C2053a r1) {
            this();
        }
    }

    static {
    }

    public a(m r2, e r3, JLoginTypeInfo r4) {
        super(r2, r3, r4, 10);
    }

    static /* synthetic */ String HO() {
        return k;
    }

    static /* synthetic */ com.yy.framework.core.ui.dialog.frame.h IO(a r0) {
        return r0.mDialogLinkManager;
    }

    static /* synthetic */ com.yy.framework.core.ui.dialog.frame.h JO(a r0) {
        return r0.mDialogLinkManager;
    }

    static /* synthetic */ e KO(a r0) {
        return r0.a;
    }

    static /* synthetic */ c LO(a r0) {
        return r0.i;
    }

    static /* synthetic */ e MO(a r0) {
        return r0.a;
    }

    static /* synthetic */ e NO(a r0) {
        return r0.a;
    }

    static /* synthetic */ void OO(a r0, String r1, String r2) {
        r0.RO(r1, r2);
    }

    private void QO(boolean r3) {
        if (g.N(com.yy.base.g.b) == false) goto L9;
        e r0 = this.a;
        if (r3 == false) goto L7;
        int r4 = 6;
    L8:
        r0.ew(r4, 10);
        return;
    L7:
        r4 = 5;
        goto L8
    L9:
        h.c(x0.k(R.string.str_network_not_capable), 0);
    }

    private void RO(String r5, String r6) {
        String r0 = String.format("login error:%s %s", new Object[]{r5, r6});
        com.yy.base.featurelog.c.d(r0, 0);
        com.yy.base.featurelog.d.a(k, r0, new Object[0]);
        e r1 = this.a;
        if (r1 == null) goto L5;
        r1.z7(this, !this.h, r5, r6);
    L5:
        com.yy.hiyo.login.base.d r2 = this.j;
        if (r2 == null) goto L9;
        r2.onError(r5, r6);
        return;
    }

    private void TO(int r5, boolean r6) {
        String r0 = "showLoginPage" + r5;
        com.yy.base.featurelog.c.c(r0);
        com.yy.base.featurelog.d.b(k, r0, new Object[0]);
        DeepLinkBundle r1 = DeepLinkService.a.p();
        if (r1 == null) goto L5;
        DeeplinkSource r2 = r1.getFrom();
    L7:
        if (r2 != DeeplinkSource.FACEBOOK) goto L9;
    L21:
        com.yy.base.logger.m.l(k, "buying user back press and guest login", new Object[0]);
        QO(r6);
        return;
    L9:
        if (r2 == DeeplinkSource.APP_FLYER) goto L21;
        if (r2 == DeeplinkSource.GOOGLE_S2S) goto L21;
        if (r2 == DeeplinkSource.GOOGLE_PLAY) goto L21;
        if (r2 == DeeplinkSource.APK_CHANNEL) goto L21;
        if (this.mDialogLinkManager.m() == true) goto L23;
        com.yy.hiyo.login.guest.b r3 = new com.yy.hiyo.login.guest.b(this.mContext, yO(), r5, r6);
        this.mDialogLinkManager.x(r3);
        r3.h(new C2053a(this, r6));
        return;
    L23:
        return;
    L5:
        r2 = null;
        goto L7
    }

    private void VO(boolean r3) {
        PO(false);
        if (this.h == false) goto L5;
        this.a.NA(this);
    L5:
        com.yy.base.featurelog.c.c("guest login!");
        c r0 = this.i;
        if (r0 == null) goto L8;
        r0.b = true;
    L8:
        b r1 = new b(this);
        r1.a = r3;
        this.i = r1;
        this.a.IL().W(r1);
    }

    @Override // com.yy.hiyo.login.b
    public void AO(AccountInfo r2, com.yy.hiyo.login.g r3) {
        if (r3 == null) goto L5;
        r3.onError(String.valueOf(LocationRequest.PRIORITY_NO_POWER), "");
        return;
    }

    @Override // com.yy.hiyo.login.b
    public void DO() {
        com.yy.base.logger.m.l(k, "openLoginWindow", new Object[0]);
        this.h = true;
        VO(false);
    }

    @Override // com.yy.hiyo.login.b
    public void EO() {
        super.EO();
        com.yy.base.logger.m.l(k, "popAllWindow", new Object[0]);
        com.yy.framework.core.ui.dialog.frame.h r0 = this.mDialogLinkManager;
        if (r0 == null) goto L6;
        r0.a();
        return;
    }

    public void PO(boolean r2) {
        com.yy.hiyo.login.base.d r0 = this.j;
        if (r0 == null) goto L12;
        if (r2 == true) goto L13;
        r0.onCancel();
        c r3 = this.i;
        if (r3 != null) goto L8;
    L10:
        this.j = null;
        return;
    L8:
        if (r3.a == false) goto L10;
        r3.b = true;
        goto L10
    L13:
        return;
    }

    public void SO(int r6, boolean r7) {
        com.yy.base.logger.m.l(k, "openLoginDialog loginType %s, isFromBackPress %b", new Object[]{Integer.valueOf(r6), Boolean.valueOf(r7)});
        this.h = false;
        TO(r6, r7);
        if (r7 == false) goto L5;
        com.yy.yylite.commonbase.hiido.a r8 = com.yy.yylite.commonbase.hiido.a.o().d("20023769");
        String r0 = "back_show";
    L6:
        com.yy.yylite.commonbase.hiido.i.O(r8.p("function_id", r0));
        return;
    L5:
        r8 = com.yy.yylite.commonbase.hiido.a.o().d("20023769");
        r0 = "failed_show";
        goto L6
    }

    public void UO(com.yy.hiyo.login.base.d r5) {
        com.yy.base.logger.m.l(k, "startAutoLogin", new Object[0]);
        this.h = false;
        VO(true);
        this.j = r5;
    }
}
