package com.duowan.hiyo.dress.innner.business.mall.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.duowan.hiyo.dress.databinding.o;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.e0;
import com.yy.framework.extension.c;
import com.yy.weight.extensions.k;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DressDiscountView extends YYFrameLayout {

    @NotNull
    private final o a;
    private int b;

    @JvmOverloads
    public DressDiscountView(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        o r7 = o.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Dre…untLabelBinding::inflate)");
        this.a = r7;
        k.E(this);
        if (isInEditMode() == false) goto L13;
        k.Y(this);
        return;
    L13:
        return;
    L5:
        e = move-exception;
        c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = o.b(r8, this);
        goto L7
    }

    private final void gc(String r5) {
        boolean r1 = true;
        int r2 = 0;
        if (r5.length() <= 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L9;
        YYTextView r3 = this.a.b;
        Intrinsics.checkNotNullExpressionValue(r3, "vb.discount");
        k.H(r3);
    L9:
        if (r5.length() == 0) goto L12;
        r1 = false;
    L12:
        if (r1 == false) goto L14;
        r2 = 8;
    L14:
        setVisibility(r2);
        this.a.b.setText(r5);
        YYTextView r6 = this.a.b;
        if (e0.f() == false) goto L17;
        float r4 = 45.0f;
    L18:
        r6.setRotation(r4);
        return;
    L17:
        r4 = -45.0f;
        goto L18
    L5:
        r0 = false;
        goto L6
    }

    public final int getDiscount() {
        return this.b;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void setDiscount(int r4) {
        this.b = r4;
        boolean r1 = false;
        if (1 > r4) goto L6;
        if (r4 >= 100) goto L6;
        r1 = true;
    L6:
        if (r1 == false) goto L8;
        StringBuilder r2 = new StringBuilder();
        r2.append('-');
        r2.append(100 - r4);
        r2.append('%');
        String r5 = r2.toString();
    L9:
        gc(r5);
        return;
    L8:
        r5 = "";
        goto L9
    }
}
