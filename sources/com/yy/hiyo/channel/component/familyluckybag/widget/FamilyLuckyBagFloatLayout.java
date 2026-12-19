package com.yy.hiyo.channel.component.familyluckybag.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.DrawableRes;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.FontUtils;
import com.yy.framework.extension.c;
import com.yy.hiyo.channel.databinding.i;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class FamilyLuckyBagFloatLayout extends YYConstraintLayout {

    @NotNull
    private final i d;

    public FamilyLuckyBagFloatLayout(@Nullable Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, 0);
    }

    public FamilyLuckyBagFloatLayout(@Nullable Context r7, @Nullable AttributeSet r8, int r9) {
        super(r7, r8, r9);
        Context r10 = getContext();
        Intrinsics.checkNotNullExpressionValue(r10, "context");
        LayoutInflater r1 = LayoutInflater.from(r10);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        i r11 = i.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r11, "bindingInflate(\n        …inding::inflate\n        )");
        this.d = r11;
        if (r7 == null) goto L10;
        TypedArray r12 = r7.obtainStyledAttributes(r8, new int[]{R.attr.luckyBagBackground, R.attr.luckyBagIconHeight, R.attr.luckyBagIconWidth, R.attr.luckyBagPaddingEnd, R.attr.luckyBagPaddingStart, R.attr.luckyBagTextSize});
    L11:
        if (r12 == null) goto L16;
        float r13 = r12.getDimension(2, CommonExtensionsKt.d(24).floatValue());
        float r0 = r12.getDimension(1, CommonExtensionsKt.d(24).floatValue());
        float r2 = r12.getDimension(5, CommonExtensionsKt.x(13).floatValue());
        float r3 = r12.getDimension(4, CommonExtensionsKt.d(5).floatValue());
        float r4 = r12.getDimension(3, CommonExtensionsKt.d(5).floatValue());
        int r5 = r12.getResourceId(0, 0);
        int r14 = (int) r13;
        r11.c.getLayoutParams().width = r14;
        int r6 = (int) r0;
        r11.c.getLayoutParams().height = r6;
        r11.d.getPaint().setTextSize(r2);
        if (r5 == 0) goto L15;
        r11.b.setBackgroundResource(r5);
    L15:
        r3((int) r3, (int) r4);
        r12.recycle();
    L16:
        FontUtils.d(r11.d, FontUtils.b(FontUtils.FontType.HagoNumber));
        return;
    L10:
        r12 = null;
    L5:
        e = move-exception;
        c.b.a(r10, e);
        LayoutInflater r15 = LayoutInflater.from(r10);
        Intrinsics.checkNotNullExpressionValue(r15, "from(context)");
        r11 = i.b(r15, this);
        goto L7
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void r3(int r3, int r4) {
        ViewGroup.LayoutParams r0 = this.d.c.getLayoutParams();
        Intrinsics.f(r0, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ((ConstraintLayout.LayoutParams) r0).setMarginStart(r3);
        ViewGroup.LayoutParams r5 = this.d.d.getLayoutParams();
        Intrinsics.f(r5, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ((ConstraintLayout.LayoutParams) r5).setMarginEnd(r4);
    }

    public final void setCurrentLuckyBagNum(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "num");
        this.d.d.setText(r2);
    }

    public final void setLuckyBagBackground(@DrawableRes int r2) {
        this.d.b.setBackgroundResource(r2);
    }

    public final void setTextSize(float r2) {
        this.d.d.getPaint().setTextSize(r2);
    }
}
