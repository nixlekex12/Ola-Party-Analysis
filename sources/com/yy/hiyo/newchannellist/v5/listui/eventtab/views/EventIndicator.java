package com.yy.hiyo.newchannellist.v5.listui.eventtab.views;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.yy.base.utils.w0;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class EventIndicator extends View {
    private float a;
    private int b;
    private int c;
    private int d;

    @NotNull
    private final Paint f;

    @NotNull
    private final Paint g;

    @JvmOverloads
    public EventIndicator(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public EventIndicator(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        this.a = w0.d(4);
        this.b = 3;
        this.c = w0.d(14);
        Paint r5 = new Paint();
        this.f = r5;
        Paint r6 = new Paint();
        this.g = r6;
        r5.setStyle(Paint.Style.STROKE);
        float r7 = 3;
        r5.setStrokeWidth(w0.d(r7));
        r5.setStrokeCap(Paint.Cap.ROUND);
        r5.setColor(-1907221);
        r6.setStyle(Paint.Style.STROKE);
        r6.setStrokeWidth(w0.d(r7));
        r6.setStrokeCap(Paint.Cap.ROUND);
        r6.setColor(-3617583);
    }

    public /* synthetic */ EventIndicator(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public final int getCurrentIndex() {
        return this.d;
    }

    public final int getItemCount() {
        return this.b;
    }

    public final float getItemHeight() {
        return this.a;
    }

    public final int getItemWidth() {
        return this.c;
    }

    @Override // android.view.View
    protected void onDraw(@NotNull Canvas r10) {
        Intrinsics.checkNotNullParameter(r10, "canvas");
        super.onDraw(r10);
        float r0 = this.a / 2.0f;
        float r1 = getMeasuredHeight() / 2.0f;
        r10.drawLine(r0, r1, (this.c * this.b) - r0, r1, this.f);
        int r2 = this.d;
        int r3 = this.c;
        r10.drawLine((r2 * r3) + r0, r1, ((r2 * r3) + r3) - r0, r1, this.g);
    }

    @Override // android.view.View
    protected void onMeasure(int r2, int r3) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.c * this.b, 1073741824), r3);
    }

    public final void setCurrentIndex(int r1) {
        this.d = r1;
        invalidate();
    }

    public final void setItemCount(int r1) {
        this.b = r1;
        invalidate();
    }

    public final void setItemHeight(float r1) {
        this.a = r1;
    }

    public final void setItemWidth(int r1) {
        this.c = r1;
    }
}
