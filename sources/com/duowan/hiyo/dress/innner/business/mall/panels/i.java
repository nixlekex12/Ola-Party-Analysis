package com.duowan.hiyo.dress.innner.business.mall.panels;

import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.duowan.hiyo.dress.databinding.c1;
import com.duowan.hiyo.dress.innner.business.mall.IMallLayoutBehavior;
import com.duowan.hiyo.dress.innner.service.SelectState;
import com.duowan.hiyo.dress.innner.service.SubMallTab;
import com.duowan.hiyo.dress.innner.service.TabUiState;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYView;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class i extends YYFrameLayout {

    @NotNull
    private final IMallLayoutBehavior a;

    @NotNull
    private final c1 b;

    @NotNull
    private final com.yy.base.event.kvo.helper.a c;

    @Nullable
    private SubMallTab d;

    @JvmOverloads
    public i(@NotNull Context r4, @Nullable AttributeSet r5, @NotNull IMallLayoutBehavior r6) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r6, "behavior");
        super(r4, r5);
        this.a = r6;
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r8 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");     // Catch: Exception -> L5
        c1 r9 = c1.c(r8, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(this, Lay…ItemViewBinding::inflate)");
        this.b = r9;
        this.c = new com.yy.base.event.kvo.helper.a(this);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r10 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r9 = c1.c(r10, this, true);
        goto L7
    }

    public /* synthetic */ i(Context r1, AttributeSet r2, IMallLayoutBehavior r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2, r3);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @KvoMethodAnnotation(name = "redPoint", sourceClass = TabUiState.class, thread = 1)
    public final void onRedPointChange(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "event");
        YYView r0 = this.b.c;
        Intrinsics.checkNotNullExpressionValue(r0, "vb.vRedPoint");
        Object r4 = r3.n(Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(r4, "event.caseNewValue(false)");
        if (((Boolean) r4).booleanValue() == false) goto L8;
        if (r0.getVisibility() == 0) goto L11;
        r0.setVisibility(0);
        return;
    L11:
        return;
    L8:
        if (r0.getVisibility() == 8) goto L13;
        r0.setVisibility(8);
        return;
    }

    @KvoMethodAnnotation(name = "selected", sourceClass = SelectState.class, thread = 1)
    public final void onSelectedChange(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "event");
        Object r4 = r3.n(Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(r4, "event.caseNewValue(false)");
        if (((Boolean) r4).booleanValue() == false) goto L5;
        this.b.b.setTypeface(Typeface.defaultFromStyle(1));
        this.b.b.setTextColor(-16777216);
        YYView r5 = this.b.d;
        Intrinsics.checkNotNullExpressionValue(r5, "vb.vTabUnderLine");
        com.yy.weight.extensions.k.Y(r5);
        return;
    L5:
        this.b.b.setTypeface(Typeface.defaultFromStyle(0));
        this.b.b.setTextColor(-6710887);
        YYView r6 = this.b.d;
        Intrinsics.checkNotNullExpressionValue(r6, "vb.vTabUnderLine");
        com.yy.weight.extensions.k.J(r6);
    }

    public final void setData(@Nullable SubMallTab r3) {
        if (Intrinsics.c(this.d, r3) == false) goto L6;
        return;
    L6:
        if (Intrinsics.c(this.d, r3) == true) goto L8;
        this.c.a();
    L8:
        this.d = r3;
        if (r3 != null) goto L11;
        this.b.b.setText("");
        return;
    L11:
        TabUiState r0 = this.a.a().b(r3);
        this.c.d(r0);
        this.c.d(r0.getSelect());
        this.b.b.setText(r3.getName());
    }
}
