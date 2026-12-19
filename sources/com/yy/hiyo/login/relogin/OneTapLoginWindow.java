package com.yy.hiyo.login.relogin;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.text.style.TextAppearanceSpan;
import android.view.LayoutInflater;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.account.LoginTypeData;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.apppolicy.AppPolicyModuleData;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYImageButton;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.login.account.AccountInfo;
import com.yy.hiyo.login.bean.JLoginTypeInfo;
import com.yy.hiyo.login.security.route.BaseLoginWindow;
import com.yy.hiyo.login.service.LoginModuleData;
import com.yy.hiyo.login.v0;
import com.yy.hiyo.login.view.LoginSmallBtn;
import com.yy.weight.span.ChainSpan;
import com.yy.weight.span.IChainSpan;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.j0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public final class OneTapLoginWindow extends BaseLoginWindow {

    @NotNull
    private final com.yy.hiyo.login.databinding.w b;

    @NotNull
    private final com.yy.base.event.kvo.helper.a c;
    private final int d;
    private long f;

    public OneTapLoginWindow() {
        super("OneTapLogin", null, null, null, 14, null);
        ViewGroup r2 = getBaseLayer();
        Context r3 = getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "context");
        boolean r4 = true;
        LayoutInflater r6 = LayoutInflater.from(r3);     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L9
        if (r2 == null) goto L6;
        boolean r7 = true;
    L7:
        com.yy.hiyo.login.databinding.w r1 = com.yy.hiyo.login.databinding.w.c(r6, r2, r7);     // Catch: Exception -> L9
    L15:
        Intrinsics.checkNotNullExpressionValue(r1, "bindingInflate(baseLayer…inOneTapBinding::inflate)");
        this.b = r1;
        com.yy.base.event.kvo.helper.a r5 = new com.yy.base.event.kvo.helper.a(this);
        this.c = r5;
        this.d = 2;
        com.yy.hiyo.login.account.m.q().o(new z(this));
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.q, this);
        r5.d(((com.yy.hiyo.login.service.a) ServiceManagerProxy.getService(com.yy.hiyo.login.service.a.class)).M().getLoginTypeInfo());
        r5.d(((com.yy.hiyo.login.service.a) ServiceManagerProxy.getService(com.yy.hiyo.login.service.a.class)).M());
        r5.d(((com.yy.appbase.service.apppolicy.a) ServiceManagerProxy.getService(com.yy.appbase.service.apppolicy.a.class)).M());
        od(false);
        r1.k.setNavOnClickListener(new a0(this));
        return;
    L6:
        r7 = false;
    L9:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r3, e);
        LayoutInflater r8 = LayoutInflater.from(r3);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        if (r2 != null) goto L14;
        r4 = false;
    L14:
        r1 = com.yy.hiyo.login.databinding.w.c(r8, r2, r4);
        goto L15
    }

    public static /* synthetic */ void Cc(LoginTypeData r0, View r1) {
        yd(r0, r1);
    }

    public static /* synthetic */ void Ec(YYImageButton r0, View r1) {
        id(r0, r1);
    }

    public static /* synthetic */ void Fc(OneTapLoginWindow r0, View r1) {
        dd(r0, r1);
    }

    public static /* synthetic */ void Ic(OneTapLoginWindow r0, View r1) {
        Yc(r0, r1);
    }

    public static /* synthetic */ void Jc(OneTapLoginWindow r0, List r1) {
        Vc(r0, r1);
    }

    public static /* synthetic */ void Kc(OneTapLoginWindow r0, AccountInfo r1, View r2) {
        wd(r0, r1, r2);
    }

    public static /* synthetic */ void Mc(YYTextView r0, Spannable r1) {
        pd(r0, r1);
    }

    public static /* synthetic */ void Nc(OneTapLoginWindow r0, YYImageButton r1) {
        kd(r0, r1);
    }

    public static /* synthetic */ void Oc(OneTapLoginWindow r0, View r1) {
        vd(r0, r1);
    }

    public static /* synthetic */ void Sc(OneTapLoginWindow r0) {
        sd(r0);
    }

    public static /* synthetic */ void Tc(OneTapLoginWindow r0, AccountInfo r1, View r2) {
        xd(r0, r1, r2);
    }

    public static /* synthetic */ void Uc(YYTextView r0) {
        qd(r0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void Vc(OneTapLoginWindow r1, List r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2 != null) goto L5;
        r2 = kotlin.collections.r.m();
    L5:
        r1.setData(r2);
    }

    private static final void Yc(OneTapLoginWindow r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        v0.l("quick_login_pg_back_click", j0.e(kotlin.o.a("uid", String.valueOf(r2.f))));
        Context r4 = r2.getContext();
        Intrinsics.f(r4, "null cannot be cast to non-null type android.app.Activity");
        ((Activity) r4).onBackPressed();
    }

    public static final /* synthetic */ void ad(AccountInfo r0, OneTapLoginWindow r1) {
        gd(r0, r1);
    }

    public static final /* synthetic */ long bd(OneTapLoginWindow r2) {
        return r2.f;
    }

    private final void cd() {
        AppCompatImageView r0 = new AppCompatImageView(getContext());
        LinearLayout.LayoutParams r1 = new LinearLayout.LayoutParams(LoginSmallBtn.f());
        r0.setImageResource(R.drawable.login_others);
        r0.setOnClickListener(new d0(this));
        this.b.h.b.addView(r0, r1);
    }

    private static final void dd(OneTapLoginWindow r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Context r3 = r1.getContext();
        if ((r3 instanceof Activity) == false) goto L5;
        Activity r4 = (Activity) r3;
    L6:
        if (r4 == null) goto L8;
        r4.onBackPressed();
    L8:
        v0.l("quick_login_pg_more_login_click", j0.e(kotlin.o.a("uid", String.valueOf(r1.f))));
        return;
    L5:
        r4 = null;
        goto L6
    }

    private final void ed(AccountInfo r11) {
        if (((com.yy.appbase.service.apppolicy.a) ServiceManagerProxy.getService(com.yy.appbase.service.apppolicy.a.class)).M().getPolicyCheckStatus() == false) goto L5;
        gd(r11, this);
    L6:
        v0.l("quick_login_pg_login_click", j0.e(kotlin.o.a("uid", String.valueOf(this.f))));
        return;
    L5:
        com.yy.appbase.service.apppolicy.a r1 = (com.yy.appbase.service.apppolicy.a) ServiceManagerProxy.getService(com.yy.appbase.service.apppolicy.a.class);
        String r3 = getWindowName();
        Intrinsics.checkNotNullExpressionValue(r3, "windowName");
        com.yy.appbase.service.apppolicy.a.C0766a.a(r1, true, r3, null, new OneTapLoginWindow$fastLoginClick$1(r11, this), null, null, 52, null);
        goto L6
    }

    private static final void gd(AccountInfo r3, final OneTapLoginWindow r4) {
        ((com.yy.hiyo.login.service.a) ServiceManagerProxy.getService(com.yy.hiyo.login.service.a.class)).gj(r3, 0, new OneTapLoginWindow$fastLoginClick$startLogin$1(r4), new OneTapLoginWindow$fastLoginClick$startLogin$2(r4));
    }

    private final void hd() {
        final YYImageButton r0 = this.b.c;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.checkPrivacyBtn");
        r0.setOnClickListener(new t(r0));
        r0.postDelayed(new u(this, r0), 10);
    }

    private static final void id(YYImageButton r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$mCheckPrivacyBtn");
        ((com.yy.appbase.service.apppolicy.a) ServiceManagerProxy.getService(com.yy.appbase.service.apppolicy.a.class)).WG(!r0.isSelected());
    }

    private static final void kd(OneTapLoginWindow r2, YYImageButton r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$mCheckPrivacyBtn");
        YYTextView r4 = r2.b.i;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.privacy");
        if (r4.getLineCount() > 1) goto L5;
        return;
    L5:
        int r5 = w0.d(16.0f);
        ViewGroup.LayoutParams r0 = r3.getLayoutParams();
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams r1 = (ViewGroup.MarginLayoutParams) r0;
        r1.setMarginStart(r5);
        r3.setLayoutParams(r1);
    }

    private final void od(boolean r14) {
        String r0 = x0.k(R.string.login_user_check_pivacy_hint);
        final YYTextView r1 = this.b.i;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.privacy");
        r1.setMovementMethod(LinkMovementMethod.getInstance());
        String r2 = x0.k(R.string.short_tips_terms_of_service);
        String r3 = x0.k(R.string.short_tips_privacy_policy);
        String r4 = x0.k(R.string.short_tips_platform_rule);
        IChainSpan r5 = ChainSpan.b.c(ChainSpan.h, null, 1, null).append(r0).d().e();
        TextAppearanceSpan r6 = com.yy.weight.span.f.d().e(11).c(x0.b(R.color.color_333333)).b();
        Intrinsics.checkNotNullExpressionValue(r6, "of().size(11)\n          …or.color_333333)).build()");
        IChainSpan r7 = r5.w(r2, new Object[]{r6}).u(true, x0.b(R.color.color_333333), OneTapLoginWindow$initBottomPolicyView$1.INSTANCE).g().d().append(ContainerUtils.FIELD_DELIMITER).d().e();
        TextAppearanceSpan r8 = com.yy.weight.span.f.d().e(11).c(x0.b(R.color.color_333333)).b();
        Intrinsics.checkNotNullExpressionValue(r8, "of().size(11)\n          …or.color_333333)).build()");
        IChainSpan r9 = r7.w(r3, new Object[]{r8}).u(true, x0.b(R.color.color_333333), OneTapLoginWindow$initBottomPolicyView$2.INSTANCE).g().d().append(ContainerUtils.FIELD_DELIMITER).d().e();
        TextAppearanceSpan r10 = com.yy.weight.span.f.d().e(11).c(x0.b(R.color.color_333333)).b();
        Intrinsics.checkNotNullExpressionValue(r10, "of().size(11)\n          …or.color_333333)).build()");
        r9.w(r4, new Object[]{r10}).u(true, x0.b(R.color.color_333333), OneTapLoginWindow$initBottomPolicyView$3.INSTANCE).g().j(new OneTapLoginWindow$initBottomPolicyView$4(r14)).y(new x(r1)).build();
        r1.postDelayed(new y(r1), 10);
        hd();
    }

    @KvoMethodAnnotation(name = "loginWindowClosed", sourceClass = LoginModuleData.class)
    private final void onLoginWindowClosed(final com.yy.base.event.kvo.b r2) {
        com.yy.weight.extensions.k.w(this, new AnonymousClass1(r2, this));
    }

    @KvoMethodAnnotation(name = "policy_version_upgraded", sourceClass = AppPolicyModuleData.class, thread = 1)
    private final void onPolicyUpgrade(com.yy.base.event.kvo.b r4) {
        com.yy.base.logger.m.l("OneTapLoginWindow", "onPolicyUpgrade: " + r4.o(), new Object[0]);
        Object r5 = r4.n(Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(r5, "intent.caseNewValue<Boolean>(false)");
        if (((Boolean) r5).booleanValue() == false) goto L6;
        od(true);
        return;
    }

    private static final void pd(YYTextView r1, Spannable r2) {
        Intrinsics.checkNotNullParameter(r1, "$mPrivacyView");
        r1.setText(r2);
    }

    private static final void qd(YYTextView r3) {
        Intrinsics.checkNotNullParameter(r3, "$mPrivacyView");
        if (r3.getLineCount() > 1) goto L5;
        return;
    L5:
        int r0 = w0.d(16.0f);
        ViewGroup.LayoutParams r1 = r3.getLayoutParams();
        Intrinsics.f(r1, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams r2 = (ViewGroup.MarginLayoutParams) r1;
        r2.setMarginEnd(r0);
        r3.setLayoutParams(r2);
    }

    private final void rd(List<? extends AccountInfo> r4) {
        RecycleImageView r0 = this.b.f;
        if (r4.size() < 2) goto L5;
        v0.l("quick_login_pg_more_show", j0.e(kotlin.o.a("uid", String.valueOf(this.f))));
        int r5 = 0;
    L6:
        r0.setVisibility(r5);
        this.b.f.postDelayed(new b0(this), 2000);
        this.b.f.setOnClickListener(new c0(this));
        return;
    L5:
        r5 = 8;
        goto L6
    }

    private static final void sd(OneTapLoginWindow r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r3.isDetached() == false) goto L5;
        return;
    L5:
        Rect r0 = new Rect();
        r3.b.f.getHitRect(r0);
        float r1 = -16;
        r0.inset(w0.d(r1), w0.d(r1));
        Object r2 = r3.b.f.getParent();
        Intrinsics.f(r2, "null cannot be cast to non-null type android.view.View");
        ((View) r2).setTouchDelegate(new TouchDelegate(r0, r3.b.f));
    }

    private final void setData(List<? extends AccountInfo> r5) {
        if (r5.isEmpty() == false) goto L5;
        return;
    L5:
        final AccountInfo r0 = r5.get(0);
        this.f = r0.uuid;
        float r2 = 75;
        com.yy.base.imageloader.g.s0(this.b.b, r0.iconUrl).y(w0.d(r2), w0.d(r2)).h(R.drawable.icon_avatar_default_female).m();
        RecycleImageView r1 = this.b.l;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.typeIcon");
        com.yy.weight.extensions.k.r(r1, com.yy.hiyo.login.view.f.b(LoginTypeData.of(r0.loginType)).a);
        YYTextView r3 = this.b.g;
        String r4 = r0.userName;
        if (r4 != null) goto L8;
        r4 = "";
    L8:
        r3.setText(r4);
        rd(r5);
        this.b.b.setOnClickListener(new s(this, r0));
        this.b.d.setOnClickListener(new v(this, r0));
        v0.l("quick_login_pg_show", j0.e(kotlin.o.a("uid", String.valueOf(r0.uuid))));
    }

    @KvoMethodAnnotation(name = "totalTypeList", sourceClass = JLoginTypeInfo.class, thread = 1)
    private final void updateBottom(com.yy.base.event.kvo.b r7) {
        this.b.h.b.removeAllViews();
        List r0 = (List) r7.o();
        if (r0 != null) goto L5;
        r0 = kotlin.collections.r.m();
    L5:
        ArrayList r1 = new ArrayList();
        Iterator r2 = r0.iterator();
    L6:
        boolean r3 = false;
        if (r2.hasNext() == false) goto L13;
        Object r4 = r2.next();
        if (((LoginTypeData) r4).getType() == 10) goto L11;
        r3 = true;
    L11:
        if (r3 == false) goto L6;
        r1.add(r4);
        goto L6
    L13:
        List r5 = kotlin.collections.r.X0(r1);
        com.yy.base.logger.m.l("OneTapLoginWindow", "updateBottom " + r5.size(), new Object[0]);
        final LoginTypeData r8 = ((JLoginTypeInfo) r7.t()).mainType;
        if (r8 == null) goto L16;
        kotlin.collections.r.H(r5, new OneTapLoginWindow$updateBottom$1$1(r8));
        r5.add(0, r8);
    L16:
        int r9 = r5.size();
        int r6 = this.d;
        if (r9 <= r6) goto L19;
        r5 = r5.subList(0, r6);
    L19:
        Iterator r10 = r5.iterator();
    L21:
        if (r10.hasNext() == false) goto L23;
        final LoginTypeData r11 = (LoginTypeData) r10.next();
        LoginSmallBtn r12 = LoginSmallBtn.e(getContext(), r11);
        r12.setLayoutParams(new LinearLayout.LayoutParams(LoginSmallBtn.f()));
        r12.setOnClickListener(new w(r11));
        this.b.h.b.addView(r12);
        goto L21
    L23:
        cd();
    }

    private static final void vd(OneTapLoginWindow r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        ((com.yy.hiyo.login.security.route.a) ServiceManagerProxy.getService(com.yy.hiyo.login.security.route.a.class)).qk(15);
        v0.l("quick_login_pg_more_click", j0.e(kotlin.o.a("uid", String.valueOf(r1.f))));
    }

    private static final void wd(OneTapLoginWindow r0, AccountInfo r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$first");
        r0.ed(r1);
    }

    private static final void xd(OneTapLoginWindow r0, AccountInfo r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$first");
        r0.ed(r1);
    }

    private static final void yd(LoginTypeData r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "$type");
        ((com.yy.hiyo.login.security.route.a) ServiceManagerProxy.getService(com.yy.hiyo.login.security.route.a.class)).oE(r1.getType(), 15);
    }

    @Override // com.yy.framework.core.ui.AbstractWindow, com.yy.framework.core.t
    public void notify(@NotNull com.yy.framework.core.y r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.NOTIFICATION);
        super.notify(r2);
        if (r2.a != com.yy.framework.core.e.q) goto L6;
        xc(false);
        return;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.yy.framework.core.z.i().t(com.yy.framework.core.e.q, this);
    }

    @KvoMethodAnnotation(name = "policy_check_status", sourceClass = AppPolicyModuleData.class, thread = 1)
    public final void onPrivacyCheckStatusChanged(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        Object r3 = r2.n(Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(r3, "event.caseNewValue(false)");
        boolean r4 = ((Boolean) r3).booleanValue();
        this.b.c.setSelected(r4);
    }

    @Override // com.yy.appbase.service.EmptyWindow
    public boolean wc() {
        v0.l("quick_login_pg_back_click", j0.e(kotlin.o.a("uid", String.valueOf(this.f))));
        return super.wc();
    }
}
