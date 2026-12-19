package com.yy.game.gamemodule.pkgame.gameresult.pkevent;

import android.content.Context;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import com.yy.base.utils.w0;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class PkEventResultProgressBar extends View {

    @NotNull
    private final Paint a;

    @NotNull
    private final Paint b;

    @NotNull
    private final Paint c;
    private final float d;
    private float f;

    @JvmOverloads
    public PkEventResultProgressBar(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public PkEventResultProgressBar(@NotNull Context r4, @Nullable AttributeSet r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4, r5, r6);
        Paint r7 = new Paint();
        this.a = r7;
        Paint r8 = new Paint();
        this.b = r8;
        Paint r9 = new Paint();
        this.c = r9;
        float r0 = w0.d(4);
        this.d = r0;
        r7.setColor(-4330);
        r7.setMaskFilter(new BlurMaskFilter(r0, BlurMaskFilter.Blur.SOLID));
        r8.setColor(-16777216);
        r9.setStyle(Paint.Style.STROKE);
        r9.setStrokeCap(Paint.Cap.ROUND);
        r9.setStrokeWidth(w0.d(18));
    }

    public /* synthetic */ PkEventResultProgressBar(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public final float getProgress() {
        return this.f;
    }

    @Override // android.view.View
    protected void onDraw(@NotNull Canvas r11) {
        Intrinsics.checkNotNullParameter(r11, "canvas");
        super.onDraw(r11);
        float r3 = this.d;
        r11.drawRoundRect(r3, r3, getMeasuredWidth() - this.d, getMeasuredHeight() - this.d, getMeasuredHeight() / 2.0f, getMeasuredHeight() / 2.0f, this.a);
        float r4 = this.d;
        r11.drawRoundRect(r4, r4, getMeasuredWidth() - this.d, getMeasuredHeight() - this.d, getMeasuredHeight() / 2.0f, getMeasuredHeight() / 2.0f, this.b);
        if (this.f <= 0.0f) goto L6;
        float r1 = 2;
        float r2 = (this.c.getStrokeWidth() / r1) + (this.d + w0.d(r1));
        r11.drawLine(r2, getMeasuredHeight() / 2.0f, r2 + ((getMeasuredWidth() - (r1 * r2)) * this.f), getMeasuredHeight() / 2.0f, this.c);
        return;
    }

    @Override // android.view.View
    protected void onMeasure(int r9, int r10) {
        int r0 = getMeasuredWidth();
        super.onMeasure(r9, r10);
        if (r0 == getMeasuredWidth()) goto L5;
    L6:
        this.c.setShader(new LinearGradient(0.0f, 0.0f, getMeasuredWidth(), 0.0f, -4330, -21482, Shader.TileMode.CLAMP));
        return;
    L5:
        if (this.c.getShader() == null) goto L6;
    }

    public final void setProgress(float r1) {
        this.f = r1;
        invalidate();
    }
}
