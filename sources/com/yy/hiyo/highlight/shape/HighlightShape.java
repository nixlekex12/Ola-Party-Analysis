package com.yy.hiyo.highlight.shape;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public class HighlightShape {
    private final float a;

    @NotNull
    private Paint b;

    @NotNull
    private final j c;

    @Nullable
    private RectF d;

    public HighlightShape(float r2) {
        this.a = r2;
        this.c = k.b(HighlightShape$path$2.INSTANCE);
        Paint r3 = new Paint(1);
        r3.setDither(true);
        r3.setColor(-1);
        this.b = r3;
        g();
    }

    public void a(@NotNull Canvas r3) {
        Intrinsics.checkNotNullParameter(r3, "canvas");
        RectF r0 = this.d;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isEmpty() == true) goto L9;
        r3.drawPath(d(), this.b);
        return;
    }

    public final float b() {
        return this.a;
    }

    @NotNull
    public final Paint c() {
        return this.b;
    }

    @NotNull
    public final Path d() {
        return (Path) this.c.getValue();
    }

    @Nullable
    protected final RectF e() {
        return this.d;
    }

    public void f(@NotNull RectF r2) {
        Intrinsics.checkNotNullParameter(r2, "rectF");
        this.d = r2;
    }

    public void g() {
        if (this.a <= 0.0f) goto L6;
        this.b.setMaskFilter(new BlurMaskFilter(this.a, BlurMaskFilter.Blur.SOLID));
        return;
    }
}
