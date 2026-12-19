package com.yy.hiyo.plugintools.throwthunder.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.plugintools.databinding.t;
import com.yy.weight.extensions.k;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class d extends com.yy.hiyo.plugintools.budredhead.callback.d {

    @NotNull
    private final View.OnClickListener d;

    @NotNull
    private final t f;

    @JvmOverloads
    public d(@NotNull Context r4, @NotNull View.OnClickListener r5, @Nullable AttributeSet r6) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "clickListener");
        super(r4);
        this.d = r5;
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r0 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r0, "from(context)");     // Catch: Exception -> L5
        t r8 = t.c(r0, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…ressViewBinding::inflate)");
        this.f = r8;
        r8.b.setOnClickListener(new c(this));
        RecycleImageView r9 = r8.b;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.bgImg");
        ViewGroup.LayoutParams r1 = r9.getLayoutParams();
        if (r1 == null) goto L16;
        ConstraintLayout.LayoutParams r2 = (ConstraintLayout.LayoutParams) r1;
        ((ViewGroup.MarginLayoutParams) r2).bottomMargin = w0.d(5);
        r2.setMarginStart(w0.d(7));
        r9.setLayoutParams(r2);
        YYSvgaImageView r10 = r8.d;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.leftSvga");
        ViewGroup.LayoutParams r3 = r10.getLayoutParams();
        if (r3 == null) goto L14;
        ConstraintLayout.LayoutParams r11 = (ConstraintLayout.LayoutParams) r3;
        ((ViewGroup.MarginLayoutParams) r11).height = w0.d(40);
        r10.setLayoutParams(r11);
        r8.b.setBackgroundResource(R.drawable.icon_throw_thunder_bar_bg);
        DyResLoader r12 = DyResLoader.a;
        YYSvgaImageView r13 = r8.d;
        com.yy.hiyo.dyres.inner.d r14 = com.yy.hiyo.plugintools.a.r;
        Intrinsics.checkNotNullExpressionValue(r14, "throw_thunder_anim_normal");
        r12.m(r13, r14, true);
        return;
    L14:
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    L16:
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r15 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r15, "from(context)");
        r8 = t.c(r15, this, true);
        goto L7
    }

    public /* synthetic */ d(Context r1, View.OnClickListener r2, AttributeSet r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = null;
    L5:
        this(r1, r2, r3);
    }

    public static /* synthetic */ void t3(d r0, View r1) {
        u3(r0, r1);
    }

    private static final void u3(d r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.d.onClick(r2);
    }

    @Override // com.yy.hiyo.plugintools.budredhead.callback.d, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        YYSvgaImageView r0 = this.f.d;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.leftSvga");
        if (r0.getVisibility() != 0) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == true) goto L9;
        YYSvgaImageView r2 = this.f.d;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.leftSvga");
        k.Y(r2);
    L9:
        if (this.f.d.m() == true) goto L12;
        this.f.d.A();
        return;
    L12:
        return;
    L5:
        r1 = false;
        goto L6
    }

    @Override // com.yy.hiyo.plugintools.budredhead.callback.d
    public void setData(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CONTENT);
        this.f.c.setText(r2);
    }
}
