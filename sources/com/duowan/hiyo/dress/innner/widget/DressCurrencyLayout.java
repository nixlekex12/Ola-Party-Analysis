package com.duowan.hiyo.dress.innner.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.duowan.hiyo.dress.databinding.v0;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.event.kvo.b;
import com.yy.base.event.kvo.helper.a;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.s0;
import com.yy.base.utils.w0;
import com.yy.framework.extension.c;
import com.yy.hiyo.wallet.base.m;
import com.yy.hiyo.wallet.base.pay.bean.BalanceKvoInfo;
import com.yy.weight.extensions.k;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DressCurrencyLayout extends YYConstraintLayout {

    @NotNull
    private final a d;
    private boolean f;

    @NotNull
    private final v0 g;

    @Nullable
    private Function0<Unit> h;

    @JvmOverloads
    public DressCurrencyLayout(@NotNull Context r7, @Nullable AttributeSet r8) {
        Intrinsics.checkNotNullParameter(r7, "context");
        super(r7, r8);
        this.d = new a(this);
        Context r9 = getContext();
        Intrinsics.checkNotNullExpressionValue(r9, "context");
        LayoutInflater r10 = LayoutInflater.from(r9);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");     // Catch: Exception -> L5
        v0 r11 = v0.b(r10, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r11, "bindingInflate(this, Lay…CurrencyBinding::inflate)");
        this.g = r11;
        setMinWidth(w0.d(80));
        FontUtils.d(r11.b, FontUtils.b(FontUtils.FontType.HagoNumber));
        k.k(this, 0, new AnonymousClass1(this), 1, null);
        return;
    L5:
        e = move-exception;
        c.b.a(r9, e);
        LayoutInflater r12 = LayoutInflater.from(r9);
        Intrinsics.checkNotNullExpressionValue(r12, "from(context)");
        r11 = v0.b(r12, this);
        goto L7
    }

    private final void s3(long r4) {
        if (r4 >= 0) goto L5;
        this.g.b.setText("--");
        return;
    L5:
        this.g.b.setText(s0.a.c(r4));
    }

    @Nullable
    public final Function0<Unit> getOnCurrencyClick() {
        return this.h;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isInEditMode() == false) goto L5;
        return;
    L5:
        BalanceKvoInfo r0 = ((m) ServiceManagerProxy.getService(m.class)).Sf();
        Intrinsics.checkNotNullExpressionValue(r0, "serviceOf<IPayService>().balance");
        setData(r0);
    }

    @KvoMethodAnnotation(name = "kvo_crystal_amount", sourceClass = BalanceKvoInfo.class, thread = 1)
    public final void onBalanceChanged(@NotNull b r3) {
        Intrinsics.checkNotNullParameter(r3, "event");
        s3(((BalanceKvoInfo) r3.t()).getCrystalAmount());
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (isInEditMode() == false) goto L5;
        return;
    L5:
        w0.d(23);
        this.d.a();
    }

    public final boolean r3() {
        return this.f;
    }

    public final void setData(@NotNull BalanceKvoInfo r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        this.d.d(r2);
    }

    public final void setOnCurrencyClick(@Nullable Function0<Unit> r1) {
        this.h = r1;
    }

    public final void setSendToOtherOption(boolean r1) {
        this.f = r1;
    }
}
