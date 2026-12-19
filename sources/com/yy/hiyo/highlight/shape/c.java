package com.yy.hiyo.highlight.shape;

import android.graphics.Path;
import android.graphics.RectF;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends HighlightShape {
    private final float e;
    private final float f;
    private final float g;

    public c(float r1, float r2, float r3) {
        super(r3);
        this.e = r1;
        this.f = r2;
        this.g = r3;
    }

    public /* synthetic */ c(float r2, float r3, float r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 1) == 0) goto L6;
        r2 = 0.0f;
    L6:
        if ((r5 & 2) == 0) goto L9;
        r3 = 0.0f;
    L9:
        if ((r5 & 4) == 0) goto L11;
        r4 = 0.0f;
    L11:
        this(r2, r3, r4);
    }

    @Override // com.yy.hiyo.highlight.shape.HighlightShape
    public void f(@NotNull RectF r5) {
        Intrinsics.checkNotNullParameter(r5, "rectF");
        super.f(r5);
        RectF r6 = e();
        if (r6 == null) goto L6;
        d().reset();
        d().addRoundRect(r6, this.e, this.f, Path.Direction.CW);
        return;
    }
}
