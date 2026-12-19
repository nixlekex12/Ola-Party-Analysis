package com.yy.hiyo.videoeffect.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Region;
import android.os.Build;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.SeekBar;
import com.live.party.R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public class InheritedSeekBar extends SeekBar {

    @NotNull
    private final Paint a;
    private boolean b;
    private float c;
    private int d;
    private int f;
    private boolean g;
    private int h;
    private int i;
    private int j;
    private int k;

    @NotNull
    private final Rect l;

    public InheritedSeekBar(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this(r2, r3, 0);
    }

    public InheritedSeekBar(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        this.a = new Paint();
        this.d = -16777216;
        this.h = -16777216;
        this.l = new Rect();
        c(r2, r3);
    }

    private final void a(Canvas r7) {
        if (Build.VERSION.SDK_INT <= 22) goto L5;
        return;
    L5:
        if (this.b == false) goto L9;
        r7.getClipBounds(this.l);
        this.l.inset(0, -((int) (((double) this.c) + 0.5d)));
        r7.clipRect(this.l, Region.Op.REPLACE);
        return;
    }

    private final void b(Canvas r7) {
        int r0 = r7.save();
        int r1 = getThumb().getBounds().top;
        r7.drawText(getDrawText(), getPaddingStart() + ((getProgress() / getMax()) * ((getWidth() - getPaddingStart()) - getPaddingEnd())), r1 - this.f, this.a);
        r7.restoreToCount(r0);
    }

    private final void c(Context r6, AttributeSet r7) {
        TypedArray r8 = r6.obtainStyledAttributes(r7, new int[]{R.attr.textColor, R.attr.textMarginBottom, R.attr.textShadowColor, R.attr.textShadowOffsetX, R.attr.textShadowOffsetY, R.attr.textShadowRadius, R.attr.textSize, R.attr.withText, R.attr.withTextShadow});
        Intrinsics.checkNotNullExpressionValue(r8, "context.obtainStyledAttr…yleable.InheritedSeekBar)");
        boolean r0 = r8.getBoolean(7, false);
        this.b = r0;
        if (r0 == false) goto L5;
        this.c = r8.getDimensionPixelSize(6, (int) TypedValue.applyDimension(2, 12.0f, r6.getResources().getDisplayMetrics()));
        this.d = r8.getColor(0, this.d);
        this.f = r8.getDimensionPixelSize(1, 0);
    L5:
        boolean r9 = r8.getBoolean(8, false);
        this.g = r9;
        if (r9 == false) goto L8;
        this.h = r8.getColor(2, this.h);
        this.i = r8.getDimensionPixelSize(5, 0);
        this.j = r8.getDimensionPixelOffset(3, 0);
        this.k = r8.getDimensionPixelOffset(4, 0);
    L8:
        r8.recycle();
        if (this.b == false) goto L12;
        this.a.setTextSize(this.c);
        this.a.setColor(this.d);
        this.a.setTextAlign(Paint.Align.CENTER);
        this.a.setAntiAlias(true);
    L12:
        if (this.g == false) goto L15;
        this.a.setShadowLayer(this.i, this.j, this.k, this.h);
        return;
    }

    @NotNull
    public final Rect getDrawAreaRect() {
        return this.l;
    }

    @NotNull
    public String getDrawText() {
        return String.valueOf(getProgress());
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    protected void onDraw(@NotNull Canvas r3) {
        Intrinsics.checkNotNullParameter(r3, "canvas");
        a(r3);
        super.onDraw(r3);
        if (this.b == true) goto L5;
        return;
    L5:
        if (Build.VERSION.SDK_INT <= 22) goto L9;
        b(r3);
        return;
    }
}
