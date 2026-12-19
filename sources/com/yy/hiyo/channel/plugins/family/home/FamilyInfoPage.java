package com.yy.hiyo.channel.plugins.family.home;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.appbase.util.u;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYToolBar;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.component.familyupgrade.FamilyUpgradePanel;
import com.yy.hiyo.channel.plugins.family.base.GuideFeature;
import com.yy.hiyo.channel.plugins.family.base.n;
import com.yy.hiyo.channel.plugins.family.base.o;
import com.yy.hiyo.channel.plugins.family.base.p;
import com.yy.hiyo.channel.plugins.family.base.s;
import com.yy.hiyo.mvp.base.PageMvpContext;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class FamilyInfoPage extends CoordinatorLayout implements com.yy.hiyo.channel.plugins.family.base.component.b {

    @NotNull
    private final s a;

    @NotNull
    private final com.yy.hiyo.channel.plugins.family.base.component.c b;

    @NotNull
    private final DefaultWindow c;

    @NotNull
    private final com.yy.hiyo.channel.plugins.family.databinding.f d;

    @NotNull
    private final n f;

    @Nullable
    private FamilyUpgradePanel g;

    @NotNull
    private final kotlin.j h;

    @NotNull
    private final kotlin.j i;

    @NotNull
    private final kotlin.j j;

    @NotNull
    private final kotlin.j k;

    @NotNull
    private final kotlin.j l;

    @NotNull
    private final kotlin.j m;

    @NotNull
    private final kotlin.j n;

    @NotNull
    private final kotlin.j o;
    private boolean p;

    @NotNull
    private final Runnable q;

    public static final class a implements com.yy.appbase.callback.b<com.yy.hiyo.channel.plugins.family.base.h> {
        final /* synthetic */ FamilyInfoPage a;

        a(FamilyInfoPage r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(com.yy.hiyo.channel.plugins.family.base.h r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@NotNull com.yy.hiyo.channel.plugins.family.base.h r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
            Intrinsics.checkNotNullParameter(r5, "ext");
            if (u.j(this.a) == false) goto L6;
            return;
        L6:
            if (FamilyInfoPage.k(this.a) != null) goto L8;
            FamilyInfoPage r6 = this.a;
            Context r1 = this.a.getContext();
            Intrinsics.checkNotNullExpressionValue(r1, "context");
            FamilyInfoPage.n(r6, new FamilyUpgradePanel(r1));
        L8:
            FamilyUpgradePanel r7 = FamilyInfoPage.k(this.a);
            if (r7 == null) goto L12;
            r7.z(r4, FamilyInfoPage.m(this.a));
            return;
        }
    }

    public static final class b implements d1.f {
        final /* synthetic */ Function1<Integer, Unit> a;

        /* JADX WARN: Multi-variable type inference failed */
        b(Function1<? super Integer, Unit> r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.f
        public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
        }

        @Override // com.yy.hiyo.channel.base.service.d1.f
        public void onSuccess(@Nullable String r1, int r2) {
            this.a.invoke(Integer.valueOf(r2));
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ FamilyInfoPage a;

        public c(FamilyInfoPage r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            FamilyInfoPage.i(this.a).Zs();
        }
    }

    @SourceDebugExtension
    public static final class d implements Runnable {
        final /* synthetic */ FamilyInfoPage a;
        final /* synthetic */ boolean b;

        public d(FamilyInfoPage r1, boolean r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean r1 = com.yy.hiyo.channel.plugins.family.a.a().e().getBoolean("family_level_guide", true);
            m.l("FamilyInfoPage", "showGuide needShow=" + r1, new Object[0]);
            if (r1 == false) goto L11;
            o r2 = ((n) ServiceManagerProxy.getService(n.class)).eq();
            Context r4 = this.a.getContext();
            Intrinsics.checkNotNullExpressionValue(r4, "context");
            com.yy.hiyo.channel.plugins.family.base.m r3 = r2.a(r4);
            if (this.b == false) goto L8;
            DefaultWindow r5 = FamilyInfoPage.m(this.a);
            FamilyInfoPage r14 = this.a;
            Integer r13 = Integer.valueOf(R.id.levelFeatureGuide);
            String r12 = x0.k(R.string.family_label_level_guide_title);
            Intrinsics.checkNotNullExpressionValue(r12, "getString(R.string.family_label_level_guide_title)");
            String r10 = x0.k(R.string.family_label_level_guide_content);
            Intrinsics.checkNotNullExpressionValue(r10, "getString(R.string.famil…abel_level_guide_content)");
            String r11 = x0.k(R.string.login_phone_window_next_btn);
            Intrinsics.checkNotNullExpressionValue(r11, "getString(R.string.login_phone_window_next_btn)");
            float r7 = 10;
            float r8 = 30;
            Integer r6 = Integer.valueOf(R.id.memberViewFeatureGuide);
            String r15 = x0.k(R.string.family_member_guide_title);
            Intrinsics.checkNotNullExpressionValue(r15, "getString(R.string.family_member_guide_title)");
            String r16 = x0.k(R.string.family_member_guide_content);
            Intrinsics.checkNotNullExpressionValue(r16, "getString(R.string.family_member_guide_content)");
            String r17 = x0.k(R.string.login_phone_window_next_btn);
            Intrinsics.checkNotNullExpressionValue(r17, "getString(R.string.login_phone_window_next_btn)");
            com.yy.hiyo.channel.plugins.family.base.j r18 = new com.yy.hiyo.channel.plugins.family.base.j(r15, r16, r17, false);
            p r19 = new p(0, w0.d(r7), w0.d(r7), w0.d(r8), null, 16, null);
            final FamilyInfoPage r9 = this.a;
            r3.a(r5, r14, r.p(new Pair[]{kotlin.o.a(r13, new GuideFeature(new com.yy.hiyo.channel.plugins.family.base.j(r12, r10, r11, false), new p(w0.d(15), w0.d(r7), w0.d(r7), w0.d(r8), null, 16, null), null, null, 12, null)), kotlin.o.a(r6, new GuideFeature(r18, r19, null, new FamilyInfoPage$showGuide$1$1(r9), 4, null))}));
        L9:
            com.yy.hiyo.channel.plugins.family.a.a().e().putBoolean("family_level_guide", false);
            return;
        L8:
            DefaultWindow r20 = FamilyInfoPage.m(this.a);
            FamilyInfoPage r21 = this.a;
            Integer r22 = Integer.valueOf(R.id.levelFeatureGuide);
            String r110 = x0.k(R.string.family_label_level_guide_title);
            Intrinsics.checkNotNullExpressionValue(r110, "getString(R.string.family_label_level_guide_title)");
            String r111 = x0.k(R.string.family_label_level_guide_content);
            Intrinsics.checkNotNullExpressionValue(r111, "getString(R.string.famil…abel_level_guide_content)");
            String r23 = x0.k(R.string.hg_done);
            Intrinsics.checkNotNullExpressionValue(r23, "getString(R.string.hg_done)");
            float r24 = 10;
            r3.a(r20, r21, r.e(kotlin.o.a(r22, new GuideFeature(new com.yy.hiyo.channel.plugins.family.base.j(r110, r111, r23, true), new p(w0.d(15), w0.d(r24), w0.d(r24), w0.d(30), null, 16, null), null, null, 12, null))));
            goto L9
        }
    }

    public FamilyInfoPage(@NotNull Context r4, @NotNull s r5, @NotNull com.yy.hiyo.channel.plugins.family.base.component.c r6, @NotNull DefaultWindow r7) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r6, "callBacks");
        Intrinsics.checkNotNullParameter(r7, "window");
        super(r4);
        this.a = r5;
        this.b = r6;
        this.c = r7;
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r9 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.plugins.family.databinding.f r10 = com.yy.hiyo.channel.plugins.family.databinding.f.b(r9, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r10, "bindingInflate(this, Lay…geWindowBinding::inflate)");
        this.d = r10;
        this.f = (n) ServiceManagerProxy.getService(n.class);
        LazyThreadSafetyMode r11 = LazyThreadSafetyMode.NONE;
        this.h = k.a(r11, FamilyInfoPage$blackBackDrawable$2.INSTANCE);
        this.i = k.a(r11, FamilyInfoPage$whiteBackDrawable$2.INSTANCE);
        this.j = k.a(r11, FamilyInfoPage$blackShareDrawable$2.INSTANCE);
        this.k = k.a(r11, FamilyInfoPage$whiteShareDrawable$2.INSTANCE);
        this.l = k.a(r11, FamilyInfoPage$blackSettingDrawable$2.INSTANCE);
        this.m = k.a(r11, FamilyInfoPage$whiteSettingDrawable$2.INSTANCE);
        this.n = k.a(r11, FamilyInfoPage$blackMallDrawable$2.INSTANCE);
        this.o = k.a(r11, FamilyInfoPage$whiteMallDrawable$2.INSTANCE);
        this.p = true;
        setBackgroundColor(-1);
        B();
        v();
        r10.p.D3(this.a.a());
        View r12 = r10.o;
        Intrinsics.checkNotNullExpressionValue(r12, "binding.mallRedDot");
        if (com.yy.hiyo.channel.plugins.family.a.a().e().getBoolean("key_family_mall_red_dot", true) == false) goto L10;
        int r13 = 0;
    L11:
        r12.setVisibility(r13);
        this.q = new com.yy.hiyo.channel.plugins.family.home.b(this);
        return;
    L10:
        r13 = 8;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r14 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r14, "from(context)");
        r10 = com.yy.hiyo.channel.plugins.family.databinding.f.b(r14, this);
        goto L7
    }

    private static final void A(FamilyInfoPage r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        ((i0) ServiceManagerProxy.getService(i0.class)).nO(UriProvider.R());
        com.yy.hiyo.channel.plugins.family.a.a().e().putBoolean("key_family_mall_red_dot", false);
        View r4 = r2.d.o;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.mallRedDot");
        com.yy.weight.extensions.k.E(r4);
    }

    private final void B() {
        this.d.h.setContentScrimColor(x0.b(R.color.white));
        this.d.c.addOnOffsetChangedListener(new com.yy.hiyo.channel.plugins.family.home.c(this));
    }

    private static final void C(FamilyInfoPage r5, AppBarLayout r6, int r7) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        if (r6 != null) goto L5;
        return;
    L5:
        if (r5.D() == false) goto L24;
        float r8 = Math.abs(r7 * 1.0f) / r6.getTotalScrollRange();
        r5.d.x.setAlpha(r8);
        double r9 = r8;
        Activity r2 = null;
        RecycleImageView r10 = r5.d.d;
        if (r9 <= 0.5d) goto L14;
        r10.setImageDrawable(r5.getBlackBackDrawable());
        r5.d.u.setImageDrawable(r5.getBlackShareDrawable());
        r5.d.t.setImageDrawable(r5.getBlackSettingDrawable());
        r5.d.m.setImageDrawable(r5.getBlackMallDrawable());
        Context r11 = r5.getContext();
        if ((r11 instanceof Activity) == false) goto L12;
        r2 = (Activity) r11;
    L12:
        if (r2 == null) goto L21;
        StatusBarManager r12 = StatusBarManager.INSTANCE;
        r12.translucentStatusBar(r2, 0);
        r12.setStatusBarMode(r2, true);
        return;
    L21:
        return;
    L14:
        r10.setImageDrawable(r5.getWhiteBackDrawable());
        r5.d.u.setImageDrawable(r5.getWhiteShareDrawable());
        r5.d.t.setImageDrawable(r5.getWhiteSettingDrawable());
        r5.d.m.setImageDrawable(r5.getWhiteMallDrawable());
        Context r13 = r5.getContext();
        if ((r13 instanceof Activity) == false) goto L17;
        r2 = (Activity) r13;
    L17:
        if (r2 == null) goto L23;
        StatusBarManager r14 = StatusBarManager.INSTANCE;
        r14.translucentStatusBar(r2, 0);
        r14.setStatusBarMode(r2, false);
        return;
    L23:
        return;
    }

    private final boolean D() {
        return Intrinsics.c(this.c, ((com.yy.appbase.service.h) ServiceManagerProxy.getService(com.yy.appbase.service.h.class)).mN().k2().f());
    }

    private final void E() {
        this.f.H0(this.a.a(), new FamilyInfoPage$requestData$1(this));
        u();
        this.d.p.H3();
        this.d.b.y3(this.a.a());
        this.d.y.lc(this.a.a());
        t();
    }

    private final void F(boolean r4) {
        com.yy.base.taskexecutor.u.X(new d(this, r4), 2000);
    }

    public static /* synthetic */ void a(FamilyInfoPage r0, View r1) {
        A(r0, r1);
    }

    public static /* synthetic */ void b(FamilyInfoPage r0, View r1) {
        x(r0, r1);
    }

    public static /* synthetic */ void c(FamilyInfoPage r0) {
        q(r0);
    }

    public static /* synthetic */ void d(FamilyInfoPage r0, AppBarLayout r1, int r2) {
        C(r0, r1, r2);
    }

    public static /* synthetic */ void e(FamilyInfoPage r0, View r1) {
        w(r0, r1);
    }

    public static /* synthetic */ void f(FamilyInfoPage r0, View r1) {
        y(r0, r1);
    }

    public static /* synthetic */ void g(FamilyInfoPage r0, int r1) {
        z(r0, r1);
    }

    private final Drawable getBlackBackDrawable() {
        return (Drawable) this.h.getValue();
    }

    private final Drawable getBlackMallDrawable() {
        return (Drawable) this.n.getValue();
    }

    private final Drawable getBlackSettingDrawable() {
        return (Drawable) this.l.getValue();
    }

    private final Drawable getBlackShareDrawable() {
        return (Drawable) this.j.getValue();
    }

    private final Drawable getWhiteBackDrawable() {
        return (Drawable) this.i.getValue();
    }

    private final Drawable getWhiteMallDrawable() {
        return (Drawable) this.o.getValue();
    }

    private final Drawable getWhiteSettingDrawable() {
        return (Drawable) this.m.getValue();
    }

    private final Drawable getWhiteShareDrawable() {
        return (Drawable) this.k.getValue();
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.family.databinding.f h(FamilyInfoPage r0) {
        return r0.d;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.family.base.component.c i(FamilyInfoPage r0) {
        return r0.b;
    }

    public static final /* synthetic */ void j(FamilyInfoPage r0, Function1 r1) {
        r0.r(r1);
    }

    public static final /* synthetic */ FamilyUpgradePanel k(FamilyInfoPage r0) {
        return r0.g;
    }

    public static final /* synthetic */ s l(FamilyInfoPage r0) {
        return r0.a;
    }

    public static final /* synthetic */ DefaultWindow m(FamilyInfoPage r0) {
        return r0.c;
    }

    public static final /* synthetic */ void n(FamilyInfoPage r0, FamilyUpgradePanel r1) {
        r0.g = r1;
    }

    public static final /* synthetic */ void o(FamilyInfoPage r0, boolean r1) {
        r0.F(r1);
    }

    private final void p() {
        ((n) ServiceManagerProxy.getService(n.class)).pH(this.a.a(), new a(this));
    }

    private static final void q(FamilyInfoPage r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.p();
    }

    private final void r(Function1<? super Integer, Unit> r3) {
        ((l) ServiceManagerProxy.getService(l.class)).tm(this.a.a()).t3().wd(new b(r3));
    }

    private final void s() {
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.d.m;
        Bundle r1 = new Bundle();
        r1.putString("currentGroupId", this.a.a());
        r1.putInt("channelCurMode", 1);
        r0.setData(r1);
        v.r().v(r0);
        com.yy.base.taskexecutor.u.X(new c(this), 1000);
    }

    private final void t() {
        final PageMvpContext r0 = PageMvpContext.k.c(this);
        ((l) ServiceManagerProxy.getService(l.class)).tm(this.a.a()).x().zb(new FamilyInfoPage$inflatePostView$1(this, r0));
    }

    private final void u() {
        if (this.a.b() == false) goto L6;
        YYConstraintLayout r0 = this.d.i;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.contentLayout");
        r0.setPadding(0, 0, 0, 0);
        YYConstraintLayout r1 = this.d.f;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.bottomLayout");
        com.yy.weight.extensions.k.E(r1);
        return;
    L6:
        this.f.YD(false, new FamilyInfoPage$initJoinBtn$1(this));
    }

    private final void v() {
        this.d.d.setOnClickListener(new com.yy.hiyo.channel.plugins.family.home.d(this));
        this.d.u.setOnClickListener(new e(this));
        this.d.t.setOnClickListener(new f(this));
        this.d.v.setRequestCallback(new g(this));
        this.d.n.setOnClickListener(new h(this));
    }

    private static final void w(FamilyInfoPage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.b.onBack();
    }

    private static final void x(FamilyInfoPage r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        ((l) ServiceManagerProxy.getService(l.class)).tm(r1.a.a()).P2().n9();
        r1.r(FamilyInfoPage$initListener$2$1.INSTANCE);
    }

    private static final void y(FamilyInfoPage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.s();
        com.yy.hiyo.channel.plugins.family.base.g.a.C();
    }

    private static final void z(FamilyInfoPage r0, int r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.E();
    }

    @Override // com.yy.hiyo.channel.plugins.family.base.component.b
    @NotNull
    public View getToolBar() {
        YYToolBar r0 = this.d.w;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.toolBar");
        return r0;
    }

    @Override // com.yy.hiyo.channel.plugins.family.base.component.b
    public /* bridge */ /* synthetic */ View getView() {
        return getView();
    }

    @Override // com.yy.hiyo.channel.plugins.family.base.component.b
    @NotNull
    public FamilyInfoPage getView() {
        return this;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.p == false) goto L5;
        E();
        com.yy.base.taskexecutor.u.V(5000, this.q);
        r(new AnonymousClass1(this));
    L5:
        this.p = false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        FamilyUpgradePanel r0 = this.g;
        if (r0 == null) goto L5;
        r0.t(this.c);
    L5:
        com.yy.base.taskexecutor.u.Z(this.q);
    }
}
