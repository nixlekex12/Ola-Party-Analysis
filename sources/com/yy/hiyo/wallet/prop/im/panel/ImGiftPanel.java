package com.yy.hiyo.wallet.prop.im.panel;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Animation;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.yy.appbase.callback.e;
import com.yy.appbase.data.o;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.widget.tablayout.SlidingTabLayout;
import com.yy.base.ani.f;
import com.yy.base.ani.g;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.a1;
import com.yy.base.utils.p1;
import com.yy.base.utils.s0;
import com.yy.base.utils.w0;
import com.yy.hiyo.wallet.base.m;
import com.yy.hiyo.wallet.base.pay.bean.BalanceKvoInfo;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftExpandInfo;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.base.revenue.gift.param.ShowGiftPanelParam;
import com.yy.hiyo.wallet.databinding.e0;
import com.yy.weight.viewpager.YYViewPager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class ImGiftPanel extends YYConstraintLayout {

    @NotNull
    private final ViewGroup d;

    @NotNull
    private final ImGiftPanelData f;

    @NotNull
    private final com.yy.hiyo.wallet.prop.im.panel.a g;

    @NotNull
    private final e0 h;
    private final int i;
    private AnimatorSet j;
    private AnimatorSet k;
    private boolean l;
    private boolean m;
    private boolean n;

    @NotNull
    private com.yy.appbase.ui.adapter.c o;

    @NotNull
    private final com.yy.base.event.kvo.helper.a p;
    private boolean q;

    @NotNull
    private final j r;

    @NotNull
    private final j s;

    @NotNull
    private final j t;

    public static final class a extends AnimatorListenerAdapter {
        final /* synthetic */ ImGiftPanel a;

        a(ImGiftPanel r1) {
            this.a = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            ImGiftPanel.J3(this.a, false);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            ImGiftPanel.B3(this.a);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            ImGiftPanel.C3(this.a);
        }
    }

    public static final class b extends AnimatorListenerAdapter {
        final /* synthetic */ ImGiftPanel a;

        b(ImGiftPanel r1) {
            this.a = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            ImGiftPanel.J3(this.a, false);
            ImGiftPanel.K3(this.a, false);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            ImGiftPanel.D3(this.a);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            ImGiftPanel.H3(this.a);
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ ImGiftPanel a;

        public c(ImGiftPanel r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ImGiftPanel.v3(this.a).removeView(this.a);
        }
    }

    public static final class d implements e {
        final /* synthetic */ ImGiftPanel a;
        final /* synthetic */ List<GiftItemInfo> b;

        /* JADX WARN: Multi-variable type inference failed */
        d(ImGiftPanel r1, List<? extends GiftItemInfo> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.e
        @Nullable
        public View a(@NotNull ViewGroup r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "container");
            Context r4 = this.a.getContext();
            Intrinsics.checkNotNullExpressionValue(r4, "context");
            ImGiftTabPage r5 = new ImGiftTabPage(r4, ImGiftPanel.w3(this.a));
            r5.setGiftList(this.b);
            return r5;
        }
    }

    public ImGiftPanel(@NotNull ViewGroup r13, @NotNull ImGiftPanelData r14, @NotNull com.yy.hiyo.wallet.prop.im.panel.a r15) {
        Intrinsics.checkNotNullParameter(r13, "container");
        Intrinsics.checkNotNullParameter(r14, "giftData");
        Intrinsics.checkNotNullParameter(r15, "panelCallback");
        super(r13.getContext());
        this.d = r13;
        this.f = r14;
        this.g = r15;
        Context r16 = getContext();
        Intrinsics.checkNotNullExpressionValue(r16, "context");
        LayoutInflater r17 = LayoutInflater.from(r16);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r17, "from(context)");     // Catch: Exception -> L5
        e0 r18 = e0.b(r17, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r18, "bindingInflate(this, Lay…tPanelImBinding::inflate)");
        this.h = r18;
        this.i = 300;
        this.o = new com.yy.appbase.ui.adapter.c();
        com.yy.base.event.kvo.helper.a r19 = new com.yy.base.event.kvo.helper.a(this);
        this.p = r19;
        this.r = k.b(new ImGiftPanel$giftAmountView$2(this));
        this.s = k.b(new ImGiftPanel$mAnimRotateUp$2(this));
        this.t = k.b(new ImGiftPanel$mAnimRotateDown$2(this));
        YYTextView r110 = r18.b;
        Intrinsics.checkNotNullExpressionValue(r110, "vb.balance");
        com.yy.weight.extensions.k.H(r110);
        YYTextView r111 = r18.o;
        Intrinsics.checkNotNullExpressionValue(r111, "vb.tvAmount");
        com.yy.weight.extensions.k.H(r111);
        setOnClickListener(new com.yy.hiyo.wallet.prop.im.panel.b());
        com.yy.weight.extensions.k.k(r18.c, 0, new AnonymousClass2(this), 1, null);
        com.yy.weight.extensions.k.k(r18.h, 0, new AnonymousClass3(this), 1, null);
        com.yy.weight.extensions.k.k(r18.f, 0, new AnonymousClass4(this), 1, null);
        r18.g.setOnClickListener(new com.yy.hiyo.wallet.prop.im.panel.c(this));
        L3();
        M3();
        r19.d(((m) ServiceManagerProxy.getService(m.class)).Sf());
        r19.d(this.f);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r16, e);
        LayoutInflater r112 = LayoutInflater.from(r16);
        Intrinsics.checkNotNullExpressionValue(r112, "from(context)");
        r18 = e0.b(r112, this);
        goto L7
    }

    public static final /* synthetic */ void B3(ImGiftPanel r0) {
        r0.N3();
    }

    public static final /* synthetic */ void C3(ImGiftPanel r0) {
        r0.O3();
    }

    public static final /* synthetic */ void D3(ImGiftPanel r0) {
        r0.P3();
    }

    public static final /* synthetic */ void H3(ImGiftPanel r0) {
        r0.Q3();
    }

    public static final /* synthetic */ void J3(ImGiftPanel r0, boolean r1) {
        r0.l = r1;
    }

    public static final /* synthetic */ void K3(ImGiftPanel r0, boolean r1) {
        r0.m = r1;
    }

    private final void L3() {
        AnimatorSet r0 = f.a();
        Intrinsics.checkNotNullExpressionValue(r0, "obtainAnimatorSet()");
        this.j = r0;
        AnimatorSet r3 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("mPanelInSet");
        r0 = null;
    L5:
        com.yy.base.ani.a.c(r0, this, "");
        AnimatorSet r1 = f.a();
        Intrinsics.checkNotNullExpressionValue(r1, "obtainAnimatorSet()");
        this.k = r1;
        if (r1 != null) goto L8;
        Intrinsics.x("mPanelOutSet");
        r1 = null;
    L8:
        com.yy.base.ani.a.c(r1, this, "");
        AnimatorSet r2 = this.j;
        if (r2 != null) goto L11;
        Intrinsics.x("mPanelInSet");
        r2 = null;
    L11:
        r2.setDuration(this.i);
        AnimatorSet r4 = this.k;
        if (r4 != null) goto L14;
        Intrinsics.x("mPanelOutSet");
        r4 = null;
    L14:
        r4.setDuration(this.i);
        AnimatorSet r5 = this.j;
        if (r5 != null) goto L17;
        Intrinsics.x("mPanelInSet");
        r5 = null;
    L17:
        r5.setInterpolator(new AccelerateDecelerateInterpolator());
        AnimatorSet r6 = this.k;
        if (r6 != null) goto L20;
        Intrinsics.x("mPanelOutSet");
        r6 = null;
    L20:
        r6.setInterpolator(new AccelerateDecelerateInterpolator());
        ObjectAnimator r7 = ObjectAnimator.ofFloat(this, "translationY", new float[]{0.0f});
        ObjectAnimator r8 = ObjectAnimator.ofFloat(this, "translationY", new float[]{a1.f().e()});
        ObjectAnimator r9 = g.b(this, "alpha", new float[]{0.0f, 1.0f});
        ObjectAnimator r10 = g.b(this, "alpha", new float[]{1.0f, 0.0f});
        AnimatorSet r11 = this.j;
        if (r11 != null) goto L23;
        Intrinsics.x("mPanelInSet");
        r11 = null;
    L23:
        r11.play(r7).with(r9);
        AnimatorSet r12 = this.k;
        if (r12 != null) goto L26;
        Intrinsics.x("mPanelOutSet");
        r12 = null;
    L26:
        r12.play(r8).with(r10);
        AnimatorSet r13 = this.j;
        if (r13 != null) goto L29;
        Intrinsics.x("mPanelInSet");
        r13 = null;
    L29:
        r13.addListener(new a(this));
        AnimatorSet r14 = this.k;
        if (r14 != null) goto L32;
        Intrinsics.x("mPanelOutSet");
    L33:
        r3.addListener(new b(this));
        return;
    L32:
        r3 = r14;
        goto L33
    }

    private final void M3() {
        this.h.i.setAdapter(this.o);
        e0 r0 = this.h;
        r0.j.setViewPager(r0.i);
    }

    private final void N3() {
        com.yy.base.logger.m.l("ImGiftPanel", "mPanelInSet, onAnimationEnd mIsShowWithoutAnim=%s", new Object[]{Boolean.valueOf(this.n)});
        this.l = false;
        this.n = true;
        if (this.o.getCount() > 0) goto L6;
        this.h.m.showLoading();
        return;
    }

    private final void O3() {
        com.yy.base.logger.m.l("ImGiftPanel", "mPanelInSet, onAnimationStart mIsAnimating=%s", new Object[]{Boolean.valueOf(this.l)});
        this.l = true;
    }

    private final void P3() {
        this.l = false;
        this.m = false;
        com.yy.base.logger.m.l("ImGiftPanel", "mPanelOutSet, onAnimationEnd mIsShowWithAnim=%s", new Object[]{false});
        u.X(new c(this), 0);
    }

    private final void Q3() {
        this.l = true;
        com.yy.base.logger.m.l("ImGiftPanel", "mPanelOutSet, onAnimationStart mIsAnimating=%s", new Object[]{true});
    }

    private final void R3(Map<String, ? extends List<? extends GiftItemInfo>> r7, List<GiftExpandInfo.GiftPanelTabInfo> r8) {
        ArrayList r0 = new ArrayList();
        if (r8 == null) goto L16;
        Iterator<T> r9 = r8.iterator();
    L6:
        if (r9.hasNext() == false) goto L16;
        GiftExpandInfo.GiftPanelTabInfo r2 = (GiftExpandInfo.GiftPanelTabInfo) r9.next();
        List<? extends GiftItemInfo> r3 = r7.get(r2.getTabId());
        if (r3 == null) goto L6;
        o.a r4 = new o.a();
        String r5 = r2.getTabName();
        if (r5 != null) goto L12;
        r5 = "";
    L12:
        o.a r6 = r4.c(r5);
        String r10 = r2.getTabId();
        if (r10 != null) goto L15;
        r10 = "";
    L15:
        r0.add(r6.b(r10).d(new d(this, r3)).a());
    L16:
        this.o.d(r0);
        if (r7.isEmpty() == false) goto L19;
    L24:
        SlidingTabLayout r11 = this.h.j;
        Intrinsics.checkNotNullExpressionValue(r11, "vb.giftTabs");
        com.yy.weight.extensions.k.E(r11);
        YYView r12 = this.h.n;
        Intrinsics.checkNotNullExpressionValue(r12, "vb.tabDivide");
        com.yy.weight.extensions.k.E(r12);
    L25:
        this.h.m.hideAllStatus();
        int r13 = w0.d(232);
        Iterator<T> r14 = r7.values().iterator();
    L27:
        if (r14.hasNext() == false) goto L31;
        if (((List) r14.next()).size() <= 8) goto L27;
        r13 = w0.d(262);
        goto L27
    L31:
        YYViewPager r15 = this.h.i;
        Intrinsics.checkNotNullExpressionValue(r15, "vb.giftPager");
        ViewGroup.LayoutParams r1 = r15.getLayoutParams();
        if (r1 == null) goto L36;
        ConstraintLayout.LayoutParams r16 = (ConstraintLayout.LayoutParams) r1;
        ((ViewGroup.MarginLayoutParams) r16).height = r13;
        r15.setLayoutParams(r16);
        this.o.notifyDataSetChanged();
        this.h.j.r();
        T3();
        return;
    L36:
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    L19:
        if (r7.size() == 1) goto L21;
    L23:
        SlidingTabLayout r17 = this.h.j;
        Intrinsics.checkNotNullExpressionValue(r17, "vb.giftTabs");
        com.yy.weight.extensions.k.Y(r17);
        YYView r18 = this.h.n;
        Intrinsics.checkNotNullExpressionValue(r18, "vb.tabDivide");
        com.yy.weight.extensions.k.Y(r18);
        goto L25
    L21:
        if (r7.containsKey("") == false) goto L23;
        goto L23
    }

    private final void T3() {
        GiftItemInfo r0 = this.f.getSelectItem();
        Object r2 = null;
        if (r0 == null) goto L16;
        ArrayList<GiftItemInfo.Number> r1 = r0.getNumberLists();
        if (r1 == null) goto L16;
        Iterator<T> r3 = r1.iterator();
    L8:
        if (r3.hasNext() == false) goto L15;
        Object r4 = r3.next();
        if (((GiftItemInfo.Number) r4).getNumber() != this.f.getSelectCount()) goto L12;
        boolean r5 = true;
    L13:
        if (r5 == false) goto L8;
        r2 = r4;
        goto L15
    L12:
        r5 = false;
    L15:
        r2 = (GiftItemInfo.Number) r2;
    L16:
        if (r2 != null) goto L18;
        this.f.setSelectCount(1);
    L18:
        this.h.o.setText(String.valueOf(this.f.getSelectCount()));
    }

    private final void V3(String r2, GiftItemInfo r3) {
        getGiftAmountView().setDate(r3);
        getGiftAmountView().setSelectedItem(r2);
        if ((getGiftAmountView().getParent() instanceof ViewGroup) == false) goto L5;
        ViewParent r4 = getGiftAmountView().getParent();
        Intrinsics.f(r4, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) r4).removeView(getGiftAmountView());
    L5:
        addView(getGiftAmountView(), new ViewGroup.LayoutParams(-1, -1));
        this.q = true;
        this.h.k.startAnimation(getMAnimRotateUp());
    }

    private final com.yy.hiyo.wallet.prop.common.pannel.ui.c getGiftAmountView() {
        return (com.yy.hiyo.wallet.prop.common.pannel.ui.c) this.r.getValue();
    }

    private final Animation getMAnimRotateDown() {
        return (Animation) this.t.getValue();
    }

    private final Animation getMAnimRotateUp() {
        return (Animation) this.s.getValue();
    }

    public static /* synthetic */ void r3(ImGiftPanel r0, View r1) {
        u3(r0, r1);
    }

    public static /* synthetic */ void s3(View r0) {
        t3(r0);
    }

    private static final void t3(View r0) {
    }

    private static final void u3(ImGiftPanel r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        GiftItemInfo r3 = r1.f.getSelectItem();
        if (r3 == null) goto L5;
        r1.V3(r1.h.o.getText().toString(), r3);
    L5:
        com.yy.hiyo.wallet.prop.gift.statis.a.N();
    }

    public static final /* synthetic */ ViewGroup v3(ImGiftPanel r0) {
        return r0.d;
    }

    public static final /* synthetic */ ImGiftPanelData w3(ImGiftPanel r0) {
        return r0.f;
    }

    public static final /* synthetic */ com.yy.hiyo.wallet.prop.im.panel.a y3(ImGiftPanel r0) {
        return r0.g;
    }

    public static final /* synthetic */ boolean z3(ImGiftPanel r0) {
        return r0.q;
    }

    public final void S3(@Nullable ShowGiftPanelParam r3) {
        com.yy.base.logger.m.l("ImGiftPanel", "show gid %s, roomId %s, mIsAnimating: " + this.l, new Object[0]);
        if (this.l == false) goto L5;
        return;
    L5:
        if (getParent() != null) goto L13;
        this.f.setSelectCount(1);
        this.m = true;
        this.d.addView(this);
        AnimatorSet r4 = this.j;
        if (r4 != null) goto L10;
        Intrinsics.x("mPanelInSet");
        r4 = null;
    L10:
        r4.start();
        ((m) ServiceManagerProxy.getService(m.class)).Sf().forceReq();
        com.yy.hiyo.wallet.hiidoreport.a.a.b();
        return;
    }

    public final boolean V0() {
        return this.m;
    }

    public final void W3(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "amount");
        i8();
        this.h.o.setText(r3);
        this.f.setSelectCount(p1.W(r3, 1));
    }

    public final void e9() {
        this.h.m.showNoData();
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void hide() {
        com.yy.base.logger.m.l("ImGiftPanel", "hide", new Object[0]);
        if (this.l == false) goto L5;
        return;
    L5:
        this.n = false;
        AnimatorSet r0 = this.k;
        if (r0 != null) goto L8;
        Intrinsics.x("mPanelOutSet");
        r0 = null;
    L8:
        r0.start();
        i8();
    }

    public final void i8() {
        if (this.q == false) goto L19;
        this.q = false;
        com.yy.hiyo.wallet.prop.common.pannel.ui.c r0 = getGiftAmountView();
        if (r0.getParent() != null) goto L7;
    L15:
        this.h.k.startAnimation(getMAnimRotateDown());
        return;
    L7:
        if ((r0.getParent() instanceof ViewGroup) == false) goto L15;
        ViewParent r1 = r0.getParent();     // Catch: Exception -> L10
        Intrinsics.f(r1, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L10
        ((ViewGroup) r1).removeView(r0);     // Catch: Exception -> L10
    L10:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L15;
        throw e;
    }

    public final void showError() {
        this.h.m.showError();
    }

    @KvoMethodAnnotation(name = "kvo_diamond_amount", sourceClass = BalanceKvoInfo.class, thread = 1)
    public final void updateDiamondBalance(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "datas");
        com.yy.base.event.kvo.e r5 = r4.t();
        Intrinsics.f(r5, "null cannot be cast to non-null type com.yy.hiyo.wallet.base.pay.bean.BalanceKvoInfo");
        long r0 = ((BalanceKvoInfo) r5).getDiamondAmount();
        this.h.b.setText(s0.a.c(r0));
    }

    @KvoMethodAnnotation(name = "gifts", sourceClass = ImGiftPanelData.class, thread = 1)
    public final void updateGiftList(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "datas");
        R3(this.f.getGifts(), this.f.getGiftTab());
    }

    @KvoMethodAnnotation(name = "selectItem", sourceClass = ImGiftPanelData.class, thread = 1)
    public final void updateSelected(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        T3();
    }
}
