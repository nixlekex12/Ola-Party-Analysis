package com.duowan.hiyo.dress.innner.business.send.dialog.mall;

import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.duowan.hiyo.dress.databinding.f1;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.x0;
import com.yy.weight.extensions.k;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class b extends YYLinearLayout {

    @NotNull
    private final f1 a;

    @JvmOverloads
    public b(@NotNull Context r4, final int r5, final int r6, @NotNull String r7, @NotNull final Function2<? super Integer, ? super Integer, Unit> r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r7, "title");
        Intrinsics.checkNotNullParameter(r8, "onClick");
        super(r4, r9);
        Context r10 = getContext();
        Intrinsics.checkNotNullExpressionValue(r10, "context");
        LayoutInflater r11 = LayoutInflater.from(r10);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");     // Catch: Exception -> L5
        f1 r12 = f1.b(r11, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r12, "bindingInflate(this, Lay…ItemViewBinding::inflate)");
        this.a = r12;
        setOrientation(1);
        r12.b.setText(r7);
        setOnClickListener(new a(r8, r5, r6));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r10, e);
        LayoutInflater r13 = LayoutInflater.from(r10);
        Intrinsics.checkNotNullExpressionValue(r13, "from(context)");
        r12 = f1.b(r13, this);
        goto L7
    }

    public /* synthetic */ b(Context r8, int r9, int r10, String r11, Function2 r12, AttributeSet r13, int r14, DefaultConstructorMarker r15) {
        if ((r14 & 32) == 0) goto L5;
        r13 = null;
    L5:
        this(r8, r9, r10, r11, r12, r13);
    }

    public static /* synthetic */ void r(Function2 r0, int r1, int r2, View r3) {
        s(r0, r1, r2, r3);
    }

    private static final void s(Function2 r0, int r1, int r2, View r3) {
        Intrinsics.checkNotNullParameter(r0, "$onClick");
        r0.invoke(Integer.valueOf(r1), Integer.valueOf(r2));
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void setTabSelected(boolean r2) {
        if (r2 == false) goto L5;
        YYView r3 = this.a.c;
        Intrinsics.checkNotNullExpressionValue(r3, "viewBinding.vBottomLine");
        k.Y(r3);
        YYTextView r4 = this.a.b;
        r4.setTypeface(Typeface.defaultFromStyle(1));
        int r0 = R.color.black;
    L6:
        r4.setTextColor(x0.b(r0));
        return;
    L5:
        YYView r5 = this.a.c;
        Intrinsics.checkNotNullExpressionValue(r5, "viewBinding.vBottomLine");
        k.E(r5);
        r4 = this.a.b;
        r4.setTypeface(Typeface.defaultFromStyle(0));
        r0 = R.color.color_999999;
        goto L6
    }
}
