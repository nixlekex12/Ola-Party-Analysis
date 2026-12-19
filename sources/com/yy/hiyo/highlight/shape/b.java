package com.yy.hiyo.highlight.shape;

import android.graphics.Path;
import android.graphics.RectF;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends HighlightShape {
    private final float e;

    public b(float r1) {
        super(r1);
        this.e = r1;
    }

    public /* synthetic */ b(float r1, int r2, DefaultConstructorMarker r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = 0.0f;
    L5:
        this(r1);
    }

    @Override // com.yy.hiyo.highlight.shape.HighlightShape
    public void f(@NotNull RectF r3) {
        Intrinsics.checkNotNullParameter(r3, "rectF");
        super.f(r3);
        RectF r4 = e();
        if (r4 == null) goto L6;
        d().reset();
        d().addOval(r4, Path.Direction.CW);
        return;
    }
}
