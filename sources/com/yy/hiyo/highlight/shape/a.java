package com.yy.hiyo.highlight.shape;

import android.graphics.BlurMaskFilter;
import android.graphics.Path;
import android.graphics.RectF;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends HighlightShape {
    private final float e;
    private final float f;

    public a(float r1, float r2) {
        super(r2);
        this.e = r1;
        this.f = r2;
    }

    public /* synthetic */ a(float r2, float r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 1) == 0) goto L6;
        r2 = 0.0f;
    L6:
        if ((r4 & 2) == 0) goto L8;
        r3 = 0.0f;
    L8:
        this(r2, r3);
    }

    @Override // com.yy.hiyo.highlight.shape.HighlightShape
    public void f(@NotNull RectF r5) {
        Intrinsics.checkNotNullParameter(r5, "rectF");
        super.f(r5);
        RectF r6 = e();
        if (r6 == null) goto L6;
        d().reset();
        float r1 = 2;
        d().addCircle((r6.left + r6.right) / r1, (r6.top + r6.bottom) / r1, (Math.max(r6.height(), r6.width()) / r1) + this.e, Path.Direction.CW);
        return;
    }

    @Override // com.yy.hiyo.highlight.shape.HighlightShape
    public void g() {
        if (b() <= 0.0f) goto L6;
        c().setMaskFilter(new BlurMaskFilter(b(), BlurMaskFilter.Blur.NORMAL));
        return;
    }
}
