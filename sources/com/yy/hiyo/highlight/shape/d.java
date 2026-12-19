package com.yy.hiyo.highlight.shape;

import android.graphics.Path;
import android.graphics.RectF;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends HighlightShape {
    private final float e;
    private final float f;
    private final float g;
    private final float h;
    private final float i;

    public d(float r1, float r2, float r3, float r4, float r5) {
        super(r5);
        this.e = r1;
        this.f = r2;
        this.g = r3;
        this.h = r4;
        this.i = r5;
    }

    public /* synthetic */ d(float r5, float r6, float r7, float r8, float r9, int r10, DefaultConstructorMarker r11) {
        if ((r10 & 1) == 0) goto L5;
        float r12 = 0.0f;
    L7:
        if ((r10 & 2) == 0) goto L9;
        float r1 = 0.0f;
    L11:
        if ((r10 & 4) == 0) goto L13;
        float r2 = 0.0f;
    L15:
        if ((r10 & 8) == 0) goto L17;
        float r3 = 0.0f;
    L19:
        if ((r10 & 16) == 0) goto L21;
        float r13 = 0.0f;
    L22:
        this(r12, r1, r2, r3, r13);
        return;
    L21:
        r13 = r9;
        goto L22
    L17:
        r3 = r8;
        goto L19
    L13:
        r2 = r7;
        goto L15
    L9:
        r1 = r6;
        goto L11
    L5:
        r12 = r5;
        goto L7
    }

    @Override // com.yy.hiyo.highlight.shape.HighlightShape
    public void f(@NotNull RectF r5) {
        Intrinsics.checkNotNullParameter(r5, "rectF");
        super.f(r5);
        RectF r6 = e();
        if (r6 == null) goto L6;
        d().reset();
        Path r0 = d();
        float r3 = this.e;
        float r4 = this.f;
        float r7 = this.g;
        float r8 = this.h;
        r0.addRoundRect(r6, new float[]{r3, r3, r4, r4, r7, r7, r8, r8}, Path.Direction.CW);
        return;
    }
}
