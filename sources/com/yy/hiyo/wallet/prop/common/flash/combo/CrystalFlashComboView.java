package com.yy.hiyo.wallet.prop.common.flash.combo;

import android.content.Context;
import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.w0;
import com.yy.hiyo.wallet.databinding.k;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class CrystalFlashComboView extends YYConstraintLayout implements d {
    private boolean d;

    @NotNull
    private final k f;

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public CrystalFlashComboView(@NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r3, "context");
        this(r3, null, 2, 0 == true ? 1 : 0);
    }

    @JvmOverloads
    public CrystalFlashComboView(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        k r5 = k.b(LayoutInflater.from(r3), this);
        Intrinsics.checkNotNullExpressionValue(r5, "inflate(LayoutInflater.from(context), this)");
        this.f = r5;
        r5.b.setTypeface(Typeface.defaultFromStyle(3));
        r5.c.setTypeface(Typeface.defaultFromStyle(3));
    }

    public /* synthetic */ CrystalFlashComboView(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    @Override // com.yy.hiyo.wallet.prop.common.flash.combo.d
    public void Y1(@NotNull YYFrameLayout r4) {
        Intrinsics.checkNotNullParameter(r4, "llComboContainer");
        if (Intrinsics.c(getParent(), r4) == false) goto L5;
    L16:
        boolean r1 = true;
        if (r4.getVisibility() != 0) goto L19;
        boolean r0 = true;
    L20:
        if (r0 == true) goto L23;
        com.yy.weight.extensions.k.Y(r4);
    L23:
        if (getVisibility() == 0) goto L26;
        r1 = false;
    L26:
        if (r1 == true) goto L31;
        com.yy.weight.extensions.k.Y(this);
        return;
    L31:
        return;
    L19:
        r0 = false;
        goto L20
    L5:
        if (getParent() != null) goto L7;
    L15:
        FrameLayout.LayoutParams r2 = new FrameLayout.LayoutParams(-2, -2);
        r2.gravity = 17;
        r4.addView(this, r2);
        goto L16
    L7:
        if ((getParent() instanceof ViewGroup) == false) goto L15;
        ViewParent r3 = getParent();     // Catch: Exception -> L10
        Intrinsics.f(r3, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L10
        ((ViewGroup) r3).removeView(this);     // Catch: Exception -> L10
    L10:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (g.f == false) goto L15;
        throw e;
    }

    @Override // com.yy.hiyo.wallet.prop.common.flash.combo.d
    public void e0() {
        if (getVisibility() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == true) goto L8;
        return;
    L8:
        com.yy.weight.extensions.k.J(this);
        return;
    L5:
        r0 = false;
        goto L6
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.hiyo.wallet.prop.common.flash.combo.d
    public void setRippleUrl(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "comboEffectBgUrl");
    }

    @Override // com.yy.hiyo.wallet.prop.common.flash.combo.d
    public void y2(@Nullable SpannableStringBuilder r3, @Nullable SpannableStringBuilder r4, @Nullable SpannableStringBuilder r5, boolean r6, boolean r7) {
        this.d = r6;
        if (r5 != null) goto L5;
    L8:
        boolean r0 = true;
    L10:
        if (r0 == true) goto L12;
        YYTextView r1 = this.f.c;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.giftNumTv");
        com.yy.weight.extensions.k.Y(r1);
        this.f.c.setText(r5);
    L13:
        YYTextView r8 = this.f.b;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.comboTv");
        ViewGroup.LayoutParams r2 = r8.getLayoutParams();
        if (r2 == null) goto L27;
        ConstraintLayout.LayoutParams r9 = (ConstraintLayout.LayoutParams) r2;
        if (r7 == false) goto L18;
        r9.setMargins(0, 0, 0, 0);
    L19:
        r8.setLayoutParams(r9);
        SpannableStringBuilder r10 = new SpannableStringBuilder();
        if (r4 == null) goto L22;
        r10.append(r4);
    L22:
        if (r3 == null) goto L24;
        r10.append(r3);
    L24:
        r10.append(" ");
        this.f.b.setText(r10);
        return;
    L18:
        r9.setMargins(0, w0.d(10), 0, 0);
        goto L19
    L27:
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    L12:
        YYTextView r11 = this.f.c;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.giftNumTv");
        com.yy.weight.extensions.k.E(r11);
        goto L13
    L5:
        if (r5.length() == 0) goto L8;
        r0 = false;
        goto L10
    }
}
