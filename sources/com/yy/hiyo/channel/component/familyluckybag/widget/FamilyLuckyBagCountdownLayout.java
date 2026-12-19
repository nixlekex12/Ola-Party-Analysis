package com.yy.hiyo.channel.component.familyluckybag.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.ColorInt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.opensource.svgaplayer.z;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.framework.extension.c;
import com.yy.hiyo.channel.databinding.h;
import com.yy.hiyo.channel.x2;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.dyres.inner.d;
import com.yy.weight.extensions.k;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class FamilyLuckyBagCountdownLayout extends ConstraintLayout {

    @NotNull
    private static final a i = null;

    @NotNull
    private final h a;

    @Nullable
    private Function0<Unit> b;
    private long c;
    private int d;
    private boolean f;
    private boolean g;

    @NotNull
    private final Runnable h;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ FamilyLuckyBagCountdownLayout a;

        b(FamilyLuckyBagCountdownLayout r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r2) {
            YYImageView r3 = FamilyLuckyBagCountdownLayout.r3(this.a).c;
            Intrinsics.checkNotNullExpressionValue(r3, "binding.mIvIcon");
            k.E(r3);
            if (this.a.t3() == false) goto L6;
            FamilyLuckyBagCountdownLayout.r3(this.a).b.A();
            return;
        }
    }

    static {
        i = new a(null);
    }

    public FamilyLuckyBagCountdownLayout(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this(r2, r3, 0);
    }

    public FamilyLuckyBagCountdownLayout(@NotNull Context r9, @Nullable AttributeSet r10, int r11) {
        Intrinsics.checkNotNullParameter(r9, "context");
        super(r9, r10, r11);
        Context r12 = getContext();
        Intrinsics.checkNotNullExpressionValue(r12, "context");
        LayoutInflater r1 = LayoutInflater.from(r12);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        h r13 = h.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r13, "bindingInflate(\n        …inding::inflate\n        )");
        this.a = r13;
        this.g = true;
        this.h = new com.yy.hiyo.channel.component.familyluckybag.widget.a(this);
        TypedArray r14 = r9.obtainStyledAttributes(r10, new int[]{R.attr.luckyBagCountdownBackground, R.attr.luckyBagCountdownIconHeight, R.attr.luckyBagCountdownIconWidth, R.attr.luckyBagCountdownPaddingEnd, R.attr.luckyBagCountdownPaddingStart, R.attr.luckyBagCountdownTextMarginStart, R.attr.luckyBagCountdownTextSize});
        if (r14 == null) goto L13;
        float r15 = r14.getDimension(2, CommonExtensionsKt.d(20).floatValue());
        float r0 = r14.getDimension(1, CommonExtensionsKt.d(20).floatValue());
        float r2 = r14.getDimension(6, CommonExtensionsKt.x(13).floatValue());
        float r3 = r14.getDimension(4, CommonExtensionsKt.d(5).floatValue());
        float r4 = r14.getDimension(3, CommonExtensionsKt.d(5).floatValue());
        int r6 = r14.getResourceId(0, 0);
        float r5 = r14.getDimension(5, CommonExtensionsKt.d(10).floatValue());
        int r16 = (int) r15;
        r13.b.getLayoutParams().width = r16;
        int r7 = (int) r0;
        r13.b.getLayoutParams().height = r7;
        r13.c.getLayoutParams().width = r16;
        r13.c.getLayoutParams().height = r7;
        r13.d.getPaint().setTextSize(r2);
        ViewGroup.LayoutParams r17 = r13.d.getLayoutParams();
        Intrinsics.f(r17, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) r17).setMarginStart((int) r5);
        if (r6 == 0) goto L12;
        setBackgroundResource(r6);
    L12:
        setPadding((int) r3, 0, (int) r4, 0);
        r14.recycle();
    L13:
        FontUtils.d(r13.d, FontUtils.b(FontUtils.FontType.HagoNumber));
        return;
    L5:
        e = move-exception;
        c.b.a(r12, e);
        LayoutInflater r18 = LayoutInflater.from(r12);
        Intrinsics.checkNotNullExpressionValue(r18, "from(context)");
        r13 = h.b(r18, this);
        goto L7
    }

    private final void C3(boolean r7) {
        if (this.f == true) goto L5;
        return;
    L5:
        long r0 = System.currentTimeMillis() - this.c;
        long r2 = ((long) this.d) - (r0 / ((long) 1000));
        if (r2 <= 0) goto L11;
        YYTextView r1 = this.a.d;
        StringBuilder r3 = new StringBuilder();
        r3.append(r2);
        r3.append('s');
        r1.setText(r3.toString());
        if (r7 == false) goto L10;
        this.a.b.A();
    L10:
        postDelayed(this.h, 1000);
        return;
    L11:
        this.f = false;
        Function0<Unit> r8 = this.b;
        if (r8 == null) goto L16;
        r8.invoke();
        return;
    }

    public static /* synthetic */ void p3(FamilyLuckyBagCountdownLayout r0) {
        u3(r0);
    }

    public static final /* synthetic */ h r3(FamilyLuckyBagCountdownLayout r0) {
        return r0.a;
    }

    private static final void u3(FamilyLuckyBagCountdownLayout r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.C3(false);
    }

    private final void w3() {
        DyResLoader r0 = DyResLoader.a;
        YYSvgaImageView r1 = this.a.b;
        d r2 = x2.e;
        Intrinsics.checkNotNullExpressionValue(r2, "channel_family_lucky_bag_countdown_shake_anim");
        r0.k(r1, r2, new b(this));
    }

    public final void B3() {
        this.f = false;
        removeCallbacks(this.h);
        this.a.b.I();
    }

    @Nullable
    public final Function0<Unit> getMCountdownCompleteCallback() {
        return this.b;
    }

    public final boolean getMIsCountdown() {
        return this.f;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        B3();
        super.onDetachedFromWindow();
    }

    public final void s3(boolean r2) {
        this.g = r2;
        if (r2 == true) goto L5;
    L12:
        v3();
        return;
    L5:
        if (getVisibility() != 0) goto L7;
        boolean r3 = true;
    L8:
        if (r3 == false) goto L12;
        if (this.f == false) goto L12;
        C3(true);
        return;
    L7:
        r3 = false;
        goto L8
    }

    public final void setFrom(@NotNull String r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.FROM);
        if (Intrinsics.c(r7, "2") == false) goto L7;
        setTextColor(-1);
        ViewGroup.LayoutParams r8 = this.a.b.getLayoutParams();
        r8.width = CommonExtensionsKt.d(20).intValue();
        ViewGroup.LayoutParams r9 = this.a.b.getLayoutParams();
        r9.height = CommonExtensionsKt.d(20).intValue();
        ViewGroup.LayoutParams r10 = this.a.c.getLayoutParams();
        r10.width = CommonExtensionsKt.d(20).intValue();
        ViewGroup.LayoutParams r11 = this.a.c.getLayoutParams();
        r11.height = CommonExtensionsKt.d(20).intValue();
        this.a.d.getPaint().setTextSize(CommonExtensionsKt.x(13).floatValue());
        ViewGroup.LayoutParams r12 = this.a.d.getLayoutParams();
        Intrinsics.f(r12, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) r12).setMarginStart(CommonExtensionsKt.d(13).intValue());
        int r13 = CommonExtensionsKt.d(2).intValue();
        Number r0 = CommonExtensionsKt.d(16);
    L5:
        setPadding(r13, 0, r0.intValue(), 0);
        return;
    L7:
        if (Intrinsics.c(r7, "1") == false) goto L10;
        setTextColor(-13421773);
        ViewGroup.LayoutParams r14 = this.a.b.getLayoutParams();
        r14.width = CommonExtensionsKt.d(24).intValue();
        ViewGroup.LayoutParams r15 = this.a.b.getLayoutParams();
        r15.height = CommonExtensionsKt.d(24).intValue();
        ViewGroup.LayoutParams r16 = this.a.c.getLayoutParams();
        r16.width = CommonExtensionsKt.d(24).intValue();
        ViewGroup.LayoutParams r17 = this.a.c.getLayoutParams();
        r17.height = CommonExtensionsKt.d(24).intValue();
        this.a.d.getPaint().setTextSize(CommonExtensionsKt.x(14).floatValue());
        ViewGroup.LayoutParams r18 = this.a.d.getLayoutParams();
        Intrinsics.f(r18, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) r18).setMarginStart(CommonExtensionsKt.d(7).intValue());
        r13 = CommonExtensionsKt.d(2).intValue();
        r0 = CommonExtensionsKt.d(20);
        goto L5
    }

    public final void setMCountdownCompleteCallback(@Nullable Function0<Unit> r1) {
        this.b = r1;
    }

    public final void setMIsCountdown(boolean r1) {
        this.f = r1;
    }

    public final void setTextColor(@ColorInt int r2) {
        this.a.d.setTextColor(r2);
    }

    public final boolean t3() {
        if (this.g == true) goto L5;
    L7:
        return false;
    L5:
        if (getVisibility() != 0) goto L7;
        return true;
    }

    public final void v3() {
        removeCallbacks(this.h);
        this.a.b.v();
    }

    public final void y3() {
        if (this.f == true) goto L5;
        return;
    L5:
        C3(true);
    }

    public final void z3(int r3) {
        if (r3 > 0) goto L4;
        return;
    L4:
        this.f = true;
        this.c = System.currentTimeMillis();
        this.d = r3;
        YYTextView r0 = this.a.d;
        StringBuilder r1 = new StringBuilder();
        r1.append(r3);
        r1.append('s');
        r0.setText(r1.toString());
        w3();
        if (t3() == false) goto L8;
        postDelayed(this.h, 1000);
        return;
    }
}
