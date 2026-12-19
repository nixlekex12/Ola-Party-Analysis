package com.yy.hiyo.login.snapchat;

import android.os.Message;
import biz.UserInfo;
import com.live.party.R;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.j1;
import com.yy.base.utils.x0;
import com.yy.framework.core.m;
import com.yy.hiyo.login.account.AccountInfo;
import com.yy.hiyo.login.account.n;
import com.yy.hiyo.login.base.j;
import com.yy.hiyo.login.bean.JLoginTypeInfo;
import com.yy.hiyo.login.g;
import com.yy.hiyo.login.request.LoginRequestManager;
import com.yy.hiyo.login.s0;
import com.yy.hiyo.login.stat.metric.LoginMetricHelper;
import com.yy.socialplatformbase.callback.i;
import com.yy.socialplatformbase.data.LoginErrorResult;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class f extends com.yy.hiyo.login.a {

    @NotNull
    public static final a o = null;
    private boolean h;

    @Nullable
    private Runnable i;

    @Nullable
    private Runnable j;
    private int k;
    private long l;
    private boolean m;
    private boolean n;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements i {
        final /* synthetic */ f a;
        final /* synthetic */ j b;

        b(f r1, j r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.socialplatformbase.callback.i
        public void a(@NotNull LoginErrorResult r5) {
            Intrinsics.checkNotNullParameter(r5, "result");
            j r0 = this.b;
            if (r0 == null) goto L8;
            int r1 = r5.a;
            Exception r2 = r5.b;
            if (r2 != null) goto L7;
            r2 = new RuntimeException("login error, null result");
        L7:
            r0.b(r1, r2);
        L8:
            LoginMetricHelper.d(6, r5.d);
        }

        @Override // com.yy.socialplatformbase.callback.i
        public void b(@NotNull com.yy.socialplatformbase.data.c r2) {
            Intrinsics.checkNotNullParameter(r2, "result");
            f.WO(this.a, r2);
            j r0 = this.b;
            if (r0 == null) goto L6;
            r0.c(r2);
            return;
        }

        @Override // com.yy.socialplatformbase.callback.i
        public void onCancel() {
            j r0 = this.b;
            if (r0 == null) goto L6;
            r0.a();
            return;
        }
    }

    public static final class c implements com.yy.hiyo.loginrequest.i {
        final /* synthetic */ f a;
        final /* synthetic */ long b;

        c(f r1, long r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.loginrequest.i
        public void a(@Nullable n r5) {
            if (r5 != null) goto L5;
            f.SO(this.a, "215", "get snapchat loginData error!");
            return;
        L5:
            f r0 = this.a;
            AccountInfo r6 = AccountInfo.obtain(r5);
            r6.loginType = 9;
            Intrinsics.checkNotNullExpressionValue(r6, "obtain(data).apply {\n   …NAPCHAT\n                }");
            f.TO(r0, r6);
            LoginMetricHelper.c(1, System.currentTimeMillis() - this.b, "0", "login/thirdpartyAuth");
        }

        @Override // com.yy.hiyo.loginrequest.i
        public void b(@Nullable String r3, @Nullable String r4, @Nullable String r5) {
            f r6 = this.a;
            if (r3 != null) goto L5;
            String r1 = "";
        L6:
            if (r4 != null) goto L8;
            r4 = "";
        L8:
            f.SO(r6, r1, r4);
            LoginMetricHelper.c(1, System.currentTimeMillis() - this.b, r3, "login/thirdpartyAuth");
            return;
        L5:
            r1 = r3;
            goto L6
        }
    }

    public static final class d extends j {
        final /* synthetic */ f d;

        d(f r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.login.base.j
        public void a() {
            f.UO(this.d, "116", "");
        }

        @Override // com.yy.hiyo.login.base.j
        public void b(int r2, @Nullable Exception r3) {
            f r4 = this.d;
            if (r3 == null) goto L6;
            String r5 = r3.getMessage();
            if (r5 == null) goto L6;
        L7:
            f.UO(r4, "215", r5);
            return;
        L6:
            r5 = "";
            goto L7
        }

        @Override // com.yy.hiyo.login.base.j
        public void c(@Nullable com.yy.socialplatformbase.data.c r3) {
            if (r3 != null) goto L4;
            f.UO(this.d, "114", "");
            return;
        L4:
            f.VO(this.d, r3);
        }
    }

    static {
        o = new a(null);
    }

    public f(@NotNull m r2, @NotNull com.yy.hiyo.login.e r3, @NotNull JLoginTypeInfo r4) {
        Intrinsics.checkNotNullParameter(r2, "environment");
        Intrinsics.checkNotNullParameter(r3, "callback");
        Intrinsics.checkNotNullParameter(r4, "loginTypeInfo");
        super(r2, r3, r4, 9);
        this.h = true;
        registerMessage(s0.p);
    }

    public static /* synthetic */ void NO(g r0, UserInfo.Builder r1) {
        eP(r0, r1);
    }

    public static /* synthetic */ void OO(f r0) {
        iP(r0);
    }

    public static /* synthetic */ void PO(f r0, String r1, String r2) {
        bP(r0, r1, r2);
    }

    public static /* synthetic */ void QO(f r0) {
        ZO(r0);
    }

    public static /* synthetic */ void RO(f r0, AccountInfo r1) {
        dP(r0, r1);
    }

    public static final /* synthetic */ void SO(f r0, String r1, String r2) {
        r0.aP(r1, r2);
    }

    public static final /* synthetic */ void TO(f r0, AccountInfo r1) {
        r0.cP(r1);
    }

    public static final /* synthetic */ void UO(f r0, String r1, String r2) {
        r0.jP(r1, r2);
    }

    public static final /* synthetic */ void VO(f r0, com.yy.socialplatformbase.data.c r1) {
        r0.kP(r1);
    }

    public static final /* synthetic */ void WO(f r0, com.yy.socialplatformbase.data.c r1) {
        r0.f = r1;
    }

    private final void YO() {
        if (this.i != null) goto L6;
        Runnable r0 = new com.yy.hiyo.login.snapchat.b(this);
        this.i = r0;
        u.X(r0, 2000);
        return;
    }

    private static final void ZO(f r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.h = true;
        r1.i = null;
    }

    private final void aP(final String r4, final String r5) {
        com.yy.base.logger.m.d("SnapChatLoginController", "handleLoginFailed errorCode: " + r4 + ", description: " + r5, new Object[0]);
        u.W(new com.yy.hiyo.login.snapchat.c(this, r4, r5));
    }

    private static final void bP(f r1, String r2, String r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$errorCode");
        Intrinsics.checkNotNullParameter(r3, "$description");
        r1.gP(false);
        r1.a.al(r1, r2, r3);
        r1.sendMessage(s0.h);
        r1.sendMessage(s0.o);
    }

    private final void cP(final AccountInfo r2) {
        u.W(new com.yy.hiyo.login.snapchat.d(this, r2));
    }

    private static final void dP(f r1, AccountInfo r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$accountInfo");
        r1.gP(true);
        r1.a.mg(r1, r2);
    }

    private static final void eP(g r1, UserInfo.Builder r2) {
        Intrinsics.checkNotNullParameter(r1, "$callBack");
        r1.a(r2);
    }

    private final void fP(int r5) {
        if (this.m == true) goto L6;
        com.yy.base.logger.m.w("SnapChatLoginController", "handleOtherLoginTypeSelect ignore, type: " + r5 + ", is not login handling", new Object[0]);
        return;
    L6:
        Runnable r0 = this.j;
        if (r0 == null) goto L10;
        u.Y(r0);
        this.j = null;
        this.k = 0;
    L10:
        if (this.n == false) goto L12;
        return;
    L12:
        this.n = true;
        if (r5 != 1) goto L15;
        String r6 = "facebook";
    L40:
        com.yy.yylite.commonbase.hiido.i.P(com.yy.yylite.commonbase.hiido.a.o().d("20023769").p("function_id", "snapchat_next_click").p("next_login_type", r6).p("delay_time", String.valueOf(System.currentTimeMillis() - this.l)));
        return;
    L15:
        if (r5 != 2) goto L17;
        r6 = "phone";
        goto L40
    L17:
        if (r5 != 3) goto L19;
        r6 = "google";
        goto L40
    L19:
        if (r5 != 4) goto L21;
        r6 = "line";
        goto L40
    L21:
        if (r5 != 5) goto L23;
        r6 = "vk";
        goto L40
    L23:
        if (r5 != 7) goto L25;
        r6 = "zalo";
        goto L40
    L25:
        if (r5 != 13) goto L27;
        r6 = "tiktok";
        goto L40
    L27:
        if (r5 != 9) goto L29;
        r6 = "snapchat";
        goto L40
    L29:
        if (r5 == 10) goto L31;
        r6 = "";
        goto L40
    L31:
        r6 = "guest";
        goto L40
    }

    private final void gP(boolean r3) {
        this.h = true;
        this.m = false;
        this.l = 0;
        Runnable r0 = this.i;
        if (r0 == null) goto L5;
        u.Y(r0);
        this.i = null;
    L5:
        Runnable r1 = this.j;
        if (r1 == null) goto L9;
        u.Y(r1);
        this.j = null;
        this.k = 0;
        return;
    }

    private final void hP() {
        if (this.j != null) goto L6;
        Runnable r0 = new com.yy.hiyo.login.snapchat.a(this);
        this.j = r0;
        u.X(r0, 15000);
        return;
    }

    private static final void iP(f r7) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        int r0 = r7.k + 1;
        r7.k = r0;
        com.yy.yylite.commonbase.hiido.i.P(com.yy.yylite.commonbase.hiido.a.o().d("20023769").p("function_id", "snapchat_login_interval").p("delay_time", String.valueOf(((long) r0) * 15000)));
        if (r7.k >= 4) goto L7;
        Runnable r8 = r7.j;
        if (r8 == null) goto L9;
        u.X(r8, 15000);
        return;
    L9:
        return;
    L7:
        r7.j = null;
        r7.k = 0;
    }

    private final void jP(String r4, String r5) {
        com.yy.base.logger.m.d("SnapChatLoginController", "handleThirdPartyFailed errorCode: " + r4 + ", description: " + r5, new Object[0]);
        aP(r4, r5);
    }

    private final void kP(com.yy.socialplatformbase.data.c r11) {
        this.a.NA(this);
        long r0 = System.currentTimeMillis();
        LoginRequestManager r3 = this.a.IL();
        com.yy.socialplatformbase.data.b r12 = r11.a;
        r3.s(14, r12.c, r12.b, r12.a, r12.d, new c(this, r0));
    }

    private final void lP() {
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L7;
        sendMessage(s0.h);
        j1.e(this.mContext, x0.k(R.string.check_network_and_retry));
        return;
    L7:
        if (this.h == true) goto L9;
        return;
    L9:
        this.h = false;
        if (this.m == false) goto L12;
        fP(9);
    L13:
        YO();
        hP();
        XO(new d(this));
        this.n = false;
        this.l = System.currentTimeMillis();
        return;
    L12:
        this.m = true;
        goto L13
    }

    @Override // com.yy.hiyo.login.b
    public void AO(@Nullable AccountInfo r3, @Nullable g r4) {
        JO(false, 14, r3, r4);
    }

    @Override // com.yy.hiyo.login.b
    public void DO() {
        lP();
    }

    @Override // com.yy.hiyo.login.a
    @NotNull
    protected String HO() {
        return "snapchat";
    }

    @Override // com.yy.hiyo.login.a
    @NotNull
    protected String IO() {
        return "215";
    }

    @Override // com.yy.hiyo.login.a
    protected void KO(@NotNull final g r1, @Nullable String r2, @Nullable AccountInfo r3, @Nullable com.yy.socialplatformbase.d r4) {
        Intrinsics.checkNotNullParameter(r1, "callBack");
        if (r4 == null) goto L10;
        if (r3 == null) goto L10;
        if (r3.isValid() == false) goto L10;
        final UserInfo.Builder r5 = FO(r4);
        r5.uid = r3.uuid;
        u.W(new e(r1, r5));
        return;
    L10:
        LO(r1, "215", "get snapchat userinfo error!");
    }

    protected void XO(@Nullable j r3) {
        com.yy.socialplatformbase.a r0 = com.yy.socialplatformbase.c.c().d(14);
        if (r0 == null) goto L6;
        r0.p(new b(this, r3));
        return;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r4) {
        super.handleMessage(r4);
        boolean r0 = false;
        if (r4 != null) goto L5;
    L7:
        if (r0 == false) goto L12;
        int r5 = r4.arg1;
        if (r5 == 9) goto L13;
        fP(r5);
        return;
    L13:
        return;
    L12:
        return;
    L5:
        if (r4.what != s0.p) goto L7;
        r0 = true;
        goto L7
    }
}
