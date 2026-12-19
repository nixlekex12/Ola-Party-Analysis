package com.yy.hiyo.module.homeplan;

import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.f0;
import com.yy.appbase.service.s;
import com.yy.appbase.ui.toast.GlobalLayoutToastUtils;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.r5;
import com.yy.base.utils.d1;
import com.yy.base.utils.x0;
import com.yy.framework.core.m;
import com.yy.framework.core.t;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements s, t {

    @NotNull
    private final m a;

    @NotNull
    private final String b;
    private final int c;

    @Nullable
    private h d;

    @Nullable
    private e f;

    @NotNull
    private final f0 g;

    @NotNull
    private final com.yy.appbase.unifyconfig.e<r5> h;
    private boolean i;

    public c(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "mEnv");
        this.a = r2;
        this.b = "HomePlanService";
        this.c = 86400000;
        c0 r3 = ServiceManagerProxy.d();
        Intrinsics.e(r3);
        com.hgrouter.service.b r4 = r3.U(f0.class);
        Intrinsics.checkNotNullExpressionValue(r4, "getServiceManager()!!.ge…LevelService::class.java)");
        this.g = (f0) r4;
        this.h = new a(this);
        z.i().p(com.yy.appbase.notify.a.W0, this);
    }

    public static /* synthetic */ void b(c r0, long r1, int r3) {
        h(r0, r1, r3);
    }

    public static /* synthetic */ void c(c r0, r5 r1) {
        i(r0, r1);
    }

    private final boolean d() {
        if (Intrinsics.c(com.yy.appbase.abtest.newab.a.d, com.yy.appbase.abtest.newab.d.r.getTest()) == false) goto L14;
        long r2 = com.yy.appbase.account.a.a().getLong("key_home_plan_show_num", 0);
        r5 r0 = f();
        if (r0 == null) goto L7;
        long r4 = r0.h();
    L9:
        if ((System.currentTimeMillis() - r2) <= (((long) this.c) * r4)) goto L11;
        return false;
    L11:
        return true;
    L7:
        r4 = 3;
        goto L9
    L14:
        return d1.g("key_minor_dialog_" + com.yy.appbase.account.b.n(), false);
    }

    private final void e() {
        if (d() == false) goto L5;
        return;
    L5:
        if (Wx() == true) goto L7;
        return;
    L7:
        if (l() == true) goto L10;
        return;
    L10:
        if (this.a.k2().f().getWindowType() != 112) goto L13;
        com.yy.base.logger.m.l(this.b, "checkShowMinorProtectDialog, current is profile break tip", new Object[0]);
        return;
    L13:
        UnifyConfig.INSTANCE.unregisterListener(BssCode.HOME_PLAN, this.h);
        f0 r0 = this.g;
        if (r0 == null) goto L16;
        r0.GJ(null);
    L16:
        boolean r1 = ((com.yy.appbase.service.userguide.a) ServiceManagerProxy.getService(com.yy.appbase.service.userguide.a.class)).Ff();
        com.yy.base.logger.m.l(this.b, "isUserGuideShowing: " + r1, new Object[0]);
        if (r1 == false) goto L19;
        this.i = true;
        return;
    L19:
        n();
    }

    private static final void h(c r5, long r6, int r8) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        long r0 = com.yy.appbase.account.b.n();
        com.yy.base.logger.m.l(r5.b, "on get age level, uid: " + r6 + ", agelevel: " + r8 + ", curUid: " + r0, new Object[0]);
        if (r6 != r0) goto L6;
        r5.e();
        return;
    }

    private static final void i(c r3, r5 r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        String r0 = r3.b;
        StringBuilder r1 = new StringBuilder();
        r1.append("on config change: ");
        if (r4 == null) goto L5;
        String r5 = r4.mConfigContent;
    L6:
        r1.append(r5);
        com.yy.base.logger.m.l(r0, r1.toString(), new Object[0]);
        r3.e();
        return;
    L5:
        r5 = null;
        goto L6
    }

    private final void n() {
        if (Intrinsics.c(com.yy.appbase.abtest.newab.a.d, com.yy.appbase.abtest.newab.d.r.getTest()) == false) goto L11;
        GlobalLayoutToastUtils r0 = GlobalLayoutToastUtils.a;
        String r1 = x0.k(R.string.tips_minor_guide);
        r5 r2 = f();
        if (r2 == null) goto L7;
        long r3 = r2.i();
    L8:
        r0.c(r1, r3, R.layout.layout_home_plan_toast);
        com.yy.appbase.account.a.a().putLong("key_home_plan_show_num", System.currentTimeMillis());
        return;
    L7:
        r3 = 5000;
        goto L8
    L11:
        if (this.f != null) goto L18;
        e r4 = new e();
        this.f = r4;
        Intrinsics.e(r4);
        r5 r5 = f();
        if (r5 == null) goto L15;
        long r6 = r5.i();
    L16:
        r4.d(r6);
        goto L18
    L15:
        r6 = 0;
    L18:
        if (this.d != null) goto L20;
        this.d = new h(this.a.getContext());
    L20:
        h r7 = this.d;
        if (r7 == null) goto L23;
        r7.x(this.f);
    L23:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20026441").p("function_id", "act_pop_show").p("activity_id", "minors"));
        d1.u("key_minor_dialog_" + com.yy.appbase.account.b.n(), true);
    }

    @Override // com.yy.appbase.service.s
    public boolean Cg(@Nullable String r2) {
        r5 r0 = f();
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.a(r2);
    }

    @Override // com.yy.appbase.service.s
    public boolean Wx() {
        if (Intrinsics.c("googlead", com.yy.appbase.account.b.k()) == false) goto L6;
        return false;
    L6:
        if (cc() == true) goto L8;
        return false;
    L8:
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L13;
        f0 r1 = (f0) r0.U(f0.class);
        if (r1 == null) goto L13;
        Integer r2 = Integer.valueOf(r1.aC(com.yy.appbase.account.b.n()));
    L15:
        if (r2 != null) goto L18;
    L19:
        if (r2 != null) goto L22;
        return false;
    L22:
        if (r2.intValue() != 0) goto L25;
    L23:
        return true;
    L25:
        return false;
    L18:
        if (10 == r2.intValue()) goto L23;
    L13:
        r2 = null;
        goto L15
    }

    @Override // com.yy.appbase.service.s
    public boolean YJ(@Nullable String r2) {
        r5 r0 = f();
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.e(r2);
    }

    @Override // com.yy.appbase.service.s
    public boolean cc() {
        r5 r0 = f();
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.d();
    }

    @Nullable
    public final r5 f() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.HOME_PLAN);
        if ((r0 instanceof r5) == true) goto L5;
        return null;
    L5:
        return (r5) r0;
    }

    public final boolean l() {
        r5 r0 = f();
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.f();
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (r4.a != com.yy.appbase.notify.a.W0) goto L10;
        com.yy.base.logger.m.l(this.b, "notify ON_USER_GUIDE_PAGE_CLOSED, mHasMinorProjectDialogToShow: " + this.i, new Object[0]);
        if (this.i == false) goto L11;
        this.i = false;
        n();
        return;
    L11:
        return;
    }

    @Override // com.yy.appbase.service.s
    public boolean oI(@Nullable String r2) {
        r5 r0 = f();
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.b(r2);
    }

    @Override // com.yy.appbase.service.s
    public boolean tN(@Nullable String r2) {
        r5 r0 = f();
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.c(r2);
    }

    @Override // com.yy.appbase.service.s
    public void xo() {
        UnifyConfig.INSTANCE.registerListener(BssCode.HOME_PLAN, this.h);
        f0 r0 = this.g;
        if (r0 == null) goto L5;
        r0.GJ(new b(this));
    L5:
        e();
    }
}
