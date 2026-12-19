package com.yy.hiyo.channel.plugins.radio.forecast;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.framework.extension.c;
import com.yy.hiyo.channel.pk.b;
import com.yy.hiyo.channel.plugins.radio.databinding.i;
import kotlin.j;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class ForeCastTipView extends YYConstraintLayout {

    @NotNull
    private final i d;

    @NotNull
    private final j f;

    @JvmOverloads
    public ForeCastTipView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public ForeCastTipView(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        i r8 = i.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…eTipViewBinding::inflate)");
        this.d = r8;
        this.f = k.b(new ForeCastTipView$timer$2(this));
        setBackgroundColor(com.yy.base.utils.i.e("#18C659"));
        return;
    L5:
        e = move-exception;
        c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = i.b(r9, this);
        goto L7
    }

    public /* synthetic */ ForeCastTipView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    private final b getTimer() {
        return (b) this.f.getValue();
    }

    public static final /* synthetic */ i r3(ForeCastTipView r0) {
        return r0.d;
    }

    public final void destroy() {
        getTimer().i();
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void s3(@NotNull String r4, long r5) {
        Intrinsics.checkNotNullParameter(r4, "text");
        if (r5 <= 0) goto L5;
        com.yy.weight.extensions.k.Y(this);
    L5:
        this.d.c.setText(r4);
        getTimer().g(r5);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.View
    public void setVisibility(int r1) {
        super.setVisibility(r1);
        if (r1 != 0) goto L5;
        getTimer().f();
        return;
    L5:
        getTimer().e();
    }
}
