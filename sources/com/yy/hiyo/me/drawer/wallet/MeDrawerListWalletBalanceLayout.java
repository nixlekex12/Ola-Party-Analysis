package com.yy.hiyo.me.drawer.wallet;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.s0;
import com.yy.base.utils.x0;
import com.yy.hiyo.wallet.base.pay.bean.CouponBean;
import com.yy.weight.extensions.k;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class MeDrawerListWalletBalanceLayout extends YYLinearLayout {

    @NotNull
    public static final a d = null;

    @NotNull
    private final com.yy.hiyo.me.databinding.a a;
    private boolean b;

    @Nullable
    private Function2<? super View, ? super Integer, Unit> c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        d = new a(null);
    }

    public MeDrawerListWalletBalanceLayout(@Nullable Context r4) {
        super(r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r1 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.me.databinding.a r6 = com.yy.hiyo.me.databinding.a.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r6, "bindingInflate(this, MeL…ceLayoutBinding::inflate)");
        this.a = r6;
        setGravity(8388629);
        setOrientation(0);
        YYTextView r0 = r6.f;
        Intrinsics.checkNotNullExpressionValue(r0, "vb.tvCoupon");
        k.D(r0, FontUtils.FontType.ROBOTO_BOLD);
        r6.d.setOnClickListener(new com.yy.hiyo.me.drawer.wallet.a(this));
        r6.g.setOnClickListener(new b(this));
        r6.b.setOnClickListener(new c(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r7 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");
        r6 = com.yy.hiyo.me.databinding.a.b(r7, this);
        goto L7
    }

    public MeDrawerListWalletBalanceLayout(@Nullable Context r3, @Nullable AttributeSet r4) {
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.me.databinding.a r7 = com.yy.hiyo.me.databinding.a.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, MeL…ceLayoutBinding::inflate)");
        this.a = r7;
        setGravity(8388629);
        setOrientation(0);
        YYTextView r8 = r7.f;
        Intrinsics.checkNotNullExpressionValue(r8, "vb.tvCoupon");
        k.D(r8, FontUtils.FontType.ROBOTO_BOLD);
        r7.d.setOnClickListener(new com.yy.hiyo.me.drawer.wallet.a(this));
        r7.g.setOnClickListener(new b(this));
        r7.b.setOnClickListener(new c(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r9 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r7 = com.yy.hiyo.me.databinding.a.b(r9, this);
        goto L7
    }

    public MeDrawerListWalletBalanceLayout(@Nullable Context r2, @Nullable AttributeSet r3, int r4) {
        super(r2, r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.me.databinding.a r7 = com.yy.hiyo.me.databinding.a.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, MeL…ceLayoutBinding::inflate)");
        this.a = r7;
        setGravity(8388629);
        setOrientation(0);
        YYTextView r8 = r7.f;
        Intrinsics.checkNotNullExpressionValue(r8, "vb.tvCoupon");
        k.D(r8, FontUtils.FontType.ROBOTO_BOLD);
        r7.d.setOnClickListener(new com.yy.hiyo.me.drawer.wallet.a(this));
        r7.g.setOnClickListener(new b(this));
        r7.b.setOnClickListener(new c(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r9 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r7 = com.yy.hiyo.me.databinding.a.b(r9, this);
        goto L7
    }

    private static final void A(MeDrawerListWalletBalanceLayout r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Function2<? super View, ? super Integer, Unit> r3 = r1.c;
        if (r3 == null) goto L6;
        YYTextView r4 = r1.a.g;
        Intrinsics.checkNotNullExpressionValue(r4, "vb.tvDiamondNum");
        r3.invoke(r4, 0);
        return;
    }

    private static final void B(MeDrawerListWalletBalanceLayout r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Function2<? super View, ? super Integer, Unit> r3 = r1.c;
        if (r3 == null) goto L6;
        YYLinearLayout r4 = r1.a.b;
        Intrinsics.checkNotNullExpressionValue(r4, "vb.couponContainer");
        r3.invoke(r4, 0);
        return;
    }

    public static /* synthetic */ void r(MeDrawerListWalletBalanceLayout r0, View r1) {
        z(r0, r1);
    }

    public static /* synthetic */ void s(MeDrawerListWalletBalanceLayout r0, View r1) {
        B(r0, r1);
    }

    public static /* synthetic */ void u(MeDrawerListWalletBalanceLayout r0, View r1) {
        A(r0, r1);
    }

    private static final void z(MeDrawerListWalletBalanceLayout r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Function2<? super View, ? super Integer, Unit> r3 = r1.c;
        if (r3 == null) goto L6;
        YYTextView r4 = r1.a.g;
        Intrinsics.checkNotNullExpressionValue(r4, "vb.tvDiamondNum");
        r3.invoke(r4, 0);
        return;
    }

    public final void C(@NotNull d r9, boolean r10) {
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.DATA);
        this.b = r10;
        YYLinearLayout r1 = this.a.b;
        Intrinsics.checkNotNullExpressionValue(r1, "vb.couponContainer");
        if (r10 == false) goto L9;
        k.Y(r1);
        CouponBean r0 = r9.a();
        if (r0 == null) goto L7;
        double r2 = r0.couponAmount;
    L8:
        double r6 = 100;
        this.a.f.setText(x0.l(R.string.short_tips_x_off, new Object[]{Integer.valueOf((int) (r6 - (r2 * r6)))}));
    L11:
        if (r9.c() < 0) goto L15;
        if (r10 == true) goto L15;
        RecycleImageView r11 = this.a.d;
        Intrinsics.checkNotNullExpressionValue(r11, "vb.rivDiamondIcon");
        k.Y(r11);
        YYTextView r12 = this.a.g;
        Intrinsics.checkNotNullExpressionValue(r12, "vb.tvDiamondNum");
        k.Y(r12);
        this.a.g.setText(s0.a.c(r9.c()));
        return;
    L15:
        RecycleImageView r13 = this.a.d;
        Intrinsics.checkNotNullExpressionValue(r13, "vb.rivDiamondIcon");
        k.E(r13);
        YYTextView r14 = this.a.g;
        Intrinsics.checkNotNullExpressionValue(r14, "vb.tvDiamondNum");
        k.E(r14);
        return;
    L7:
        r2 = 0.0d;
        goto L8
    L9:
        k.E(r1);
        goto L11
    }

    @Nullable
    public final Function2<View, Integer, Unit> getMBtnClickCallback() {
        return this.c;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setCoupon(boolean r1) {
        this.b = r1;
    }

    public final void setMBtnClickCallback(@Nullable Function2<? super View, ? super Integer, Unit> r1) {
        this.c = r1;
    }
}
