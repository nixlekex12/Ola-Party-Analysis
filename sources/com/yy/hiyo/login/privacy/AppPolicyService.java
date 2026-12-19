package com.yy.hiyo.login.privacy;

import android.content.Context;
import android.widget.RelativeLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.apppolicy.AppPolicyModuleData;
import com.yy.appbase.service.c0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.s;
import com.yy.appbase.unifyconfig.config.t;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.d1;
import com.yy.framework.core.e;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.newhome.v5.HomeData;
import com.yy.hiyo.newhome.v5.HomeNaviType;
import com.yy.hiyo.newhome.v5.d;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class AppPolicyService extends k implements com.yy.appbase.service.apppolicy.a {

    @NotNull
    private final String a;

    @NotNull
    private final com.yy.base.event.kvo.helper.a b;
    private boolean c;
    private int d;

    @Nullable
    private AppPolicyView f;

    @Nullable
    private s g;
    private boolean h;
    private int i;

    @NotNull
    private final AppPolicyModuleData j;

    @SourceDebugExtension
    public static final class a<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        /* JADX INFO: renamed from: com.yy.hiyo.login.privacy.AppPolicyService$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C2062a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public C2062a(Function1 r1) {
                this.a = r1;
            }

            /* JADX WARN: Incorrect types in method signature: (TT;)V */
            public final void a(com.hgrouter.service.b r3) {
                Function1 r0 = this.a;
                Intrinsics.checkNotNullExpressionValue(r3, "it");
                r0.invoke(r3);
            }

            @Override // com.yy.base.callback.a
            public /* bridge */ /* synthetic */ void onResponse(Object r1) {
                a((com.hgrouter.service.b) r1);
            }
        }

        public a(Function1 r1) {
            this.a = r1;
        }

        public final void a(c0 r4) {
            r4.d(d.class, new C2062a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((c0) r1);
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ AppPolicyService a;

        public b(AppPolicyService r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            z.i().p(e.q, this.a);
        }
    }

    public AppPolicyService(@NotNull m r3) {
        Intrinsics.checkNotNullParameter(r3, "env");
        super(r3);
        this.a = "AppPolicyService";
        this.b = new com.yy.base.event.kvo.helper.a(this);
        u.X(new b(this), 0);
        this.j = new AppPolicyModuleData();
    }

    public static final /* synthetic */ void AO(AppPolicyService r0, int r1) {
        r0.JO(r1);
    }

    private final boolean BO() {
        return d1.g("key_login_user_select_privacy_policy", false);
    }

    private final void DO(s r9) {
        String r0 = this.a;
        StringBuilder r1 = new StringBuilder();
        r1.append("handleAppPolicyConfig app policy config: ");
        if (r9 == null) goto L5;
        t r2 = r9.a();
    L6:
        r1.append(r2);
        com.yy.base.logger.m.b(r0, r1.toString(), new Object[0]);
        if (r9 == null) goto L9;
        int r3 = r9.a().c();
        com.yy.base.logger.m.l(this.a, "handleAppPolicyConfig lastPolicyCheckStatus " + BO() + ", hasPolicyVersionRecord " + EO() + ", newVersion " + r3, new Object[0]);
        if (BO() == true) goto L17;
    L21:
        JO(r3);
        CO().setPolicyVersionUpgraded(false);
    L22:
        KO(r9);
        return;
    L17:
        if (EO() == false) goto L21;
        int r4 = d1.l("key_app_policy_version", 0);
        com.yy.base.logger.m.l(this.a, "handleAppPolicyConfig oldVersion " + r4 + ", newVersion " + r3, new Object[0]);
        if (r3 <= r4) goto L22;
        CO().setPolicyVersionUpgraded(true);
        this.i = r3;
        goto L22
    L9:
        if (FO() == false) goto L11;
        CO().setPolicyCheckStatus(BO());
    L12:
        CO().setShowPolicyPopup(true);
        return;
    L11:
        WG(true);
        goto L12
    L5:
        r2 = null;
        goto L6
    }

    private final boolean EO() {
        return d1.e("key_app_policy_version");
    }

    private final boolean FO() {
        return d1.e("key_login_user_select_privacy_policy");
    }

    private final void GO() {
        if (this.f != null) goto L5;
        return;
    L5:
        AbstractWindow r0 = getCurrentWindow();
        if (r0 == null) goto L10;
        RelativeLayout r1 = r0.getBarLayer();
        if (r1 == null) goto L10;
        r1.removeView(this.f);
    L10:
        this.f = null;
    }

    private final void HO(boolean r3) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20023769");
        if (r3 == false) goto L5;
        String r4 = "update_policy_click";
    L6:
        i.O(r0.e(r4));
        return;
    L5:
        r4 = "register_popup_click";
        goto L6
    }

    private static final void IO(final AppPolicyService r3, s r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        String r0 = r3.a;
        StringBuilder r1 = new StringBuilder();
        r1.append("requestAppPolicyConfig response: ");
        if (r4 == null) goto L5;
        t r2 = r4.a();
    L6:
        r1.append(r2);
        com.yy.base.logger.m.l(r0, r1.toString(), new Object[0]);
        r3.g = r4;
        AppPolicyService_NewInstallKt.f(r3, new AppPolicyService$requestAppPolicyConfig$1$1(r3));
        return;
    L5:
        r2 = null;
        goto L6
    }

    private final void JO(int r4) {
        com.yy.base.logger.m.l(this.a, "savePolicyVersion: " + r4, new Object[0]);
        d1.w("key_app_policy_version", r4);
    }

    private final void KO(s r10) {
        String r0 = SystemUtils.e();
        com.yy.appbase.unifyconfig.config.u r11 = t.b(r10.a(), null, 1, null);
        if (r11 != null) goto L5;
        r11 = new com.yy.appbase.unifyconfig.config.u(null, false, false, 7, null);
    L5:
        String r1 = this.a;
        StringBuilder r3 = new StringBuilder();
        r3.append("user country: ");
        r3.append(r0);
        r3.append(", use default: ");
        r3.append(!Intrinsics.c(r0, r11.a()));
        r3.append(", config country: ");
        r3.append(r11);
        com.yy.base.logger.m.l(r1, r3.toString(), new Object[0]);
        if (FO() == false) goto L13;
        if (CO().getPolicyVersionUpgraded() == false) goto L10;
        AppPolicyModuleData r2 = CO();
        boolean r4 = !r11.b();
    L11:
        r2.setPolicyCheckStatus(r4);
    L20:
        CO().setShowPolicyPopup(!r11.c());
        return;
    L10:
        r2 = CO();
        r4 = BO();
        goto L11
    L13:
        if ((!r11.b()) == true) goto L15;
        CO().setPolicyCheckStatus(false);
        goto L20
    L15:
        if (com.yy.appbase.account.b.n() > 0) goto L17;
    L18:
        WG(true);
        goto L20
    L17:
        if (com.yy.appbase.account.b.r() == true) goto L20;
        goto L18
    }

    public static /* synthetic */ void tO(AppPolicyService r0, s r1) {
        IO(r0, r1);
    }

    public static final /* synthetic */ s uO(AppPolicyService r0) {
        return r0.g;
    }

    public static final /* synthetic */ com.yy.base.event.kvo.helper.a vO(AppPolicyService r0) {
        return r0.b;
    }

    public static final /* synthetic */ int wO(AppPolicyService r0) {
        return r0.i;
    }

    public static final /* synthetic */ void xO(AppPolicyService r0, s r1) {
        r0.DO(r1);
    }

    public static final /* synthetic */ void yO(AppPolicyService r0) {
        r0.GO();
    }

    public static final /* synthetic */ void zO(AppPolicyService r0, boolean r1) {
        r0.HO(r1);
    }

    @Override // com.yy.appbase.service.apppolicy.a
    public void A9() {
        com.yy.base.logger.m.l(this.a, "requestAppPolicyConfig", new Object[0]);
        UnifyConfig.INSTANCE.getConfigData(BssCode.APP_POLICY_CONFIG, new com.yy.hiyo.login.privacy.b(this));
    }

    @NotNull
    public AppPolicyModuleData CO() {
        return this.j;
    }

    @Override // com.yy.appbase.service.x
    public /* bridge */ /* synthetic */ com.yy.base.event.kvo.e M() {
        return CO();
    }

    @Override // com.yy.appbase.service.apppolicy.a
    public void WG(boolean r2) {
        CO().setPolicyCheckStatus(r2);
        d1.u("key_login_user_select_privacy_policy", r2);
    }

    @Override // com.yy.appbase.service.apppolicy.a
    public void ei(final boolean r5, @NotNull String r6, @Nullable final Function1<? super Boolean, Unit> r7, @Nullable final Function0<Unit> r8, @Nullable final Function0<Unit> r9, @Nullable Function0<Unit> r10) {
        Intrinsics.checkNotNullParameter(r6, "windowName");
        com.yy.base.logger.m.l(this.a, "showAppPolicyView: showDisagree=" + r5 + ", windowName=" + r6, new Object[0]);
        AbstractWindow r0 = getCurrentWindow();
        RelativeLayout r1 = null;
        if (r0 == null) goto L5;
        String r2 = r0.getName();
    L7:
        if (Intrinsics.c(r2, r6) == true) goto L12;
        com.yy.base.logger.m.d(this.a, "showAppPolicyView: currentWindow?.name != windowName", new Object[0]);
        if (r10 == null) goto L22;
        r10.invoke();
        return;
    L22:
        return;
    L12:
        AbstractWindow r11 = getCurrentWindow();
        if (r11 == null) goto L15;
        r1 = r11.getBarLayer();
    L15:
        if (r1 != null) goto L20;
        com.yy.base.logger.m.d(this.a, "showAppPolicyView: barLayer == null", new Object[0]);
        if (r10 == null) goto L23;
        r10.invoke();
        return;
    L23:
        return;
    L20:
        final boolean r12 = CO().getPolicyVersionUpgraded();
        Context r3 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r3, "mContext");
        AppPolicyView r13 = new AppPolicyView(r3, r5, r12);
        r13.setOnTermsOfServiceClicked(new AppPolicyService$showAppPolicyView$1$1(r7, this));
        r13.setOnPrivacyPolicyClicked(new AppPolicyService$showAppPolicyView$1$2(r7, this));
        r13.setOnPlatformRuleClicked(new AppPolicyService$showAppPolicyView$1$3(r7, this));
        r13.setOnPrivacyShowMoreClick(new AppPolicyService$showAppPolicyView$1$4(r7, this));
        r13.setOnAgreeClicked(new AppPolicyService$showAppPolicyView$1$5(this, r5, r8, r12));
        r13.setOnDisagreeClicked(new AppPolicyService$showAppPolicyView$1$6(this, r9));
        this.f = r13;
        RelativeLayout.LayoutParams r14 = new RelativeLayout.LayoutParams(-1, -1);
        r14.addRule(13);
        r1.addView(this.f, r14);
        return;
    L5:
        r2 = null;
        goto L7
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(@NotNull y r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.NOTIFICATION);
        super.notify(r3);
        if (r3.a != e.q) goto L10;
        ServiceManagerProxy.b(new a(new AnonymousClass1(this)));
        if (com.yy.appbase.account.b.r() == false) goto L7;
        return;
    L7:
        if (this.i <= 0) goto L12;
        com.yy.base.logger.m.l(this.a, "login success, savePolicyVersion: " + this.i, new Object[0]);
        JO(this.i);
        return;
    L12:
        return;
    }

    @KvoMethodAnnotation(name = "realShowingNaviType", sourceClass = HomeData.class, thread = 1)
    public final void onHomePageRealShowing(@NotNull com.yy.base.event.kvo.b r14) {
        Intrinsics.checkNotNullParameter(r14, "eventIntent");
        HomeNaviType r15 = (HomeNaviType) r14.o();
        if (r15 != null) goto L6;
        return;
    L6:
        if (r15 == HomeNaviType.CHANNEL) goto L9;
        return;
    L9:
        if (this.c == false) goto L12;
        return;
    L12:
        if (this.h == true) goto L17;
        s r16 = this.g;
        if (r16 == null) goto L17;
        KO(r16);
        this.h = true;
    L17:
        if (com.yy.appbase.account.b.r() == true) goto L19;
    L24:
        this.d++;
        com.yy.base.logger.m.l(this.a, "onHomePageRealShowing, homePageShownTimes: " + this.d + ", hasShownPolicyDialogInHomePage " + this.c, new Object[0]);
        if (this.d >= 2) goto L27;
        return;
    L27:
        if (CO().getPolicyVersionUpgraded() == true) goto L29;
        return;
    L29:
        if (this.c == true) goto L36;
        com.yy.appbase.abtest.newab.d r17 = com.yy.appbase.abtest.newab.d.l;
        boolean r2 = r17.A().matchB();
        com.yy.base.logger.m.l(this.a, "onHomePageRealShowing policy version upgraded , show policy dialog." + r17.A().getTest() + ", noDialog: " + r2, new Object[0]);
        if (r2 == true) goto L37;
        com.yy.appbase.service.apppolicy.a.C0766a.a(this, false, "HomePageNew", null, null, null, null, 60, null);
        this.c = true;
        return;
    L37:
        return;
    L36:
        return;
    L19:
        if (BO() == true) goto L24;
        if (CO().getShowPolicyPopup() == false) goto L24;
        com.yy.base.logger.m.l(this.a, "login by guest , show policy dialog.", new Object[0]);
        com.yy.appbase.service.apppolicy.a.C0766a.a(this, false, "HomePageNew", null, null, null, null, 60, null);
        this.c = true;
    }
}
