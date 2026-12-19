package com.duowan.hiyo.dress.innner.business.shopcart;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.view.ViewCompat;
import com.duowan.hiyo.dress.databinding.e1;
import com.duowan.hiyo.dress.innner.business.shopcart.data.CartItem;
import com.duowan.hiyo.dress.innner.business.shopcart.data.ShoppingCartData;
import com.duowan.hiyo.dress.innner.widget.DressPriceView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class ShoppingCartLayout extends YYFrameLayout {
    private final boolean a;

    @NotNull
    private final String b;

    @NotNull
    private final e1 c;
    private ShoppingCartData d;

    @NotNull
    private final me.drakeet.multitype.f f;
    public Function0<Unit> g;

    @SourceDebugExtension
    public static final class a extends AnimatorListenerAdapter {
        final /* synthetic */ ShoppingCartLayout a;

        a(ShoppingCartLayout r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(ShoppingCartLayout r0) {
            b(r0);
        }

        private static final void b(ShoppingCartLayout r2) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            if (r2.getParent() != null) goto L5;
            return;
        L5:
            if ((r2.getParent() instanceof ViewGroup) == false) goto L16;
            ViewParent r0 = r2.getParent();     // Catch: Exception -> L8
            Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L8
            ((ViewGroup) r0).removeView(r2);     // Catch: Exception -> L8
            return;
        L8:
            e = move-exception;
            com.yy.base.logger.m.e("removeSelfFromParent", e);
            if (com.yy.base.g.f == false) goto L18;
            throw e;
        L18:
            return;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            super.onAnimationEnd(r2);
            final ShoppingCartLayout r3 = this.a;
            r3.post(new l(r3));
            this.a.getOnHideClick().invoke();
        }
    }

    @JvmOverloads
    public ShoppingCartLayout(@NotNull Context r7, boolean r8, @NotNull String r9, @Nullable AttributeSet r10) {
        Intrinsics.checkNotNullParameter(r7, "context");
        Intrinsics.checkNotNullParameter(r9, "route");
        super(r7, r10);
        this.a = r8;
        this.b = r9;
        Context r11 = getContext();
        Intrinsics.checkNotNullExpressionValue(r11, "context");
        int r12 = 1;
        LayoutInflater r13 = LayoutInflater.from(r11);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r13, "from(context)");     // Catch: Exception -> L5
        e1 r14 = e1.c(r13, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r14, "bindingInflate(this, Lay…pingCartBinding::inflate)");
        this.c = r14;
        me.drakeet.multitype.f r15 = new me.drakeet.multitype.f();
        this.f = r15;
        com.yy.weight.extensions.k.J(this);
        com.yy.weight.extensions.k.k(this, 0, new AnonymousClass1(this), 1, null);
        r14.d.setOnClickListener(new k());
        r14.f.setSendToOtherOption(this.a);
        r14.f.setOnCurrencyClick(new AnonymousClass3(this));
        CommonExtensionsKt.s(r15, CartItem.class, new AnonymousClass4(this));
        r14.g.setAdapter(r15);
        YYTextView r16 = r14.i;
        Intrinsics.checkNotNullExpressionValue(r16, "vb.tvShoppingCartTitle");
        com.yy.weight.extensions.k.H(r16);
        DressPriceView r17 = r14.c;
        if (this.a == false) goto L10;
        r12 = 3;
    L10:
        r17.setSource(r12);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r11, e);
        LayoutInflater r18 = LayoutInflater.from(r11);
        Intrinsics.checkNotNullExpressionValue(r18, "from(context)");
        r14 = e1.c(r18, this, true);
        goto L7
    }

    public /* synthetic */ ShoppingCartLayout(Context r1, boolean r2, String r3, AttributeSet r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 8) == 0) goto L5;
        r4 = null;
    L5:
        this(r1, r2, r3, r4);
    }

    public static /* synthetic */ void gc(View r0) {
        jc(r0);
    }

    public static /* synthetic */ void hc(ShoppingCartLayout r0, ValueAnimator r1) {
        uc(r0, r1);
    }

    private static final void jc(View r0) {
    }

    public static final /* synthetic */ ShoppingCartData lc(ShoppingCartLayout r0) {
        return r0.d;
    }

    public static final /* synthetic */ String mc(ShoppingCartLayout r0) {
        return r0.b;
    }

    public static final /* synthetic */ boolean pc(ShoppingCartLayout r0) {
        return r0.a;
    }

    private final void qc() {
        DressPriceView r0 = this.c.c;
        ShoppingCartData r1 = this.d;
        if (r1 != null) goto L5;
        Intrinsics.x(RemoteMessageConst.DATA);
        r1 = null;
    L5:
        r0.setShoppingData(r1);
    }

    private final void setData(ShoppingCartData r1) {
        this.d = r1;
        qc();
    }

    private static final void uc(ShoppingCartLayout r2, ValueAnimator r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "it");
        Object r4 = r3.getAnimatedValue();
        Intrinsics.f(r4, "null cannot be cast to non-null type kotlin.Float");
        float r5 = ((Float) r4).floatValue();
        r2.c.d.setTranslationY(w0.d(455) * r5);
        r2.setBackgroundColor(((int) ((1.0f - r5) * 48)) << 24);
    }

    public final void Ac() {
        ShoppingCartData r0 = this.d;
        if (r0 != null) goto L5;
        Intrinsics.x(RemoteMessageConst.DATA);
        r0 = null;
    L5:
        com.yy.base.event.kvo.list.a<CartItem> r1 = r0.getSelectCartList();
        this.c.h.setEnabled(!r1.isEmpty());
        YYTextView r2 = this.c.h;
        if (r1.isEmpty() == false) goto L8;
        int r3 = -6710887;
    L9:
        r2.setTextColor(r3);
        YYTextView r4 = this.c.h;
        if (r1.isEmpty() == false) goto L12;
        int r5 = -789257;
    L13:
        r4.setBackgroundColor(r5);
        return;
    L12:
        r5 = -4330;
        goto L13
    L8:
        r3 = -16777216;
        goto L9
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void Bc() {
        Ac();
        StringBuilder r0 = new StringBuilder();
        r0.append("onCartChanged ");
        ShoppingCartData r1 = this.d;
        ShoppingCartData r2 = null;
        if (r1 != null) goto L5;
        Intrinsics.x(RemoteMessageConst.DATA);
        r1 = null;
    L5:
        r0.append(r1.getCartList());
        com.yy.base.logger.m.l("FTDress.ShoppingCartLayout", r0.toString(), new Object[0]);
        me.drakeet.multitype.f r3 = this.f;
        ShoppingCartData r4 = this.d;
        if (r4 != null) goto L8;
        Intrinsics.x(RemoteMessageConst.DATA);
    L9:
        r3.y(r2.getCartList());
        this.f.notifyDataSetChanged();
        return;
    L8:
        r2 = r4;
        goto L9
    }

    @NotNull
    public final Function0<Unit> getOnHideClick() {
        Function0<Unit> r0 = this.g;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("onHideClick");
        return null;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void hide() {
        com.yy.base.logger.m.l("FTDress.ShoppingCartLayout", "hide", new Object[0]);
        ValueAnimator r0 = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        r0.addUpdateListener(new j(this));
        r0.addListener(new a(this));
        r0.start();
    }

    public final void setOnHideClick(@NotNull Function0<Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.g = r2;
    }

    public final boolean wc() {
        com.yy.base.logger.m.l("FTDress.ShoppingCartLayout", "onBackPress", new Object[0]);
        hide();
        return true;
    }

    public final void xc(@NotNull ShoppingCartData r7, @NotNull final View.OnClickListener r8) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r8, "listener");
        com.yy.base.logger.m.l("FTDress.ShoppingCartLayout", "show", new Object[0]);
        setData(r7);
        ObjectAnimator.ofArgb(this, "backgroundColor", new int[]{0, 805306368}).start();
        this.c.d.setTranslationY(w0.d(455));
        ViewCompat.e(this.c.d).q(0.0f).o();
        com.yy.weight.extensions.k.k(this.c.h, 0, new ShoppingCartLayout$show$1(r8, this), 1, null);
        com.yy.weight.extensions.k.Y(this);
    }
}
