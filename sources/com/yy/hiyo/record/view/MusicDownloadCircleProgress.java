package com.yy.hiyo.record.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.live.party.R;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class MusicDownloadCircleProgress extends View {

    @NotNull
    public static final a l = null;
    private int a;
    private int b;
    private int c;
    private float d;

    @Nullable
    private Paint f;

    @Nullable
    private Paint g;
    private float h;
    private int i;

    @Nullable
    private RectF j;
    private float k;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        l = new a(null);
    }

    @JvmOverloads
    public MusicDownloadCircleProgress(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public MusicDownloadCircleProgress(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        this.a = 1364664;
        this.b = 2132071096;
        this.c = 16776960;
        this.d = 7.0f;
        this.h = 30.0f;
        TypedArray r5 = r2.obtainStyledAttributes(r3, new int[]{R.attr.backgroundColor, R.attr.innerColor, R.attr.outRingColor, R.attr.strokeWidth});
        Intrinsics.checkNotNullExpressionValue(r5, "context.obtainStyledAttr…e.DownloadCircleProgress)");
        a(r5);
    }

    public /* synthetic */ MusicDownloadCircleProgress(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    private final void a(TypedArray r5) {
        this.a = r5.getColor(0, 1364664);
        this.b = r5.getColor(2, 2132071096);
        this.d = r5.getDimension(3, 7.0f);
        this.c = r5.getColor(1, 16776960);
        r5.recycle();
        this.k = this.d / 2;
        Paint r6 = new Paint(1);
        this.f = r6;
        Intrinsics.e(r6);
        r6.setStyle(Paint.Style.STROKE);
        Paint r7 = this.f;
        Intrinsics.e(r7);
        r7.setColor(this.a);
        Paint r8 = this.f;
        Intrinsics.e(r8);
        r8.setStrokeWidth(this.d);
        Paint r9 = new Paint(1);
        this.g = r9;
        Intrinsics.e(r9);
        r9.setAntiAlias(false);
        Paint r10 = this.g;
        Intrinsics.e(r10);
        r10.setStyle(Paint.Style.FILL);
        Paint r11 = this.g;
        Intrinsics.e(r11);
        r11.setColor(this.c);
        Paint r12 = this.g;
        Intrinsics.e(r12);
        r12.setStrokeWidth(this.d);
    }

    @Override // android.view.View
    @SuppressLint({"DrawAllocation"})
    protected void onDraw(@NotNull Canvas r9) {
        Intrinsics.checkNotNullParameter(r9, "canvas");
        super.onDraw(r9);
        Paint r0 = this.f;
        Intrinsics.e(r0);
        r0.setColor(this.a);
        float r1 = this.k;
        int r2 = this.i;
        RectF r3 = new RectF(r1, r1, (r2 * 2) - r1, (r2 * 2) - r1);
        Paint r7 = this.f;
        Intrinsics.e(r7);
        r9.drawArc(r3, 0.0f, 360.0f, false, r7);
        float r4 = this.k;
        int r5 = this.i;
        this.j = new RectF(r4, r4, (r5 * 2) - r4, (r5 * 2) - r4);
        Paint r6 = this.f;
        Intrinsics.e(r6);
        r6.setColor(this.b);
        RectF r8 = this.j;
        Intrinsics.e(r8);
        float r10 = this.h;
        Paint r11 = this.f;
        Intrinsics.e(r11);
        r9.drawArc(r8, -90.0f, r10, false, r11);
        Paint r12 = this.g;
        if (r12 == null) goto L6;
        int r13 = this.i;
        r9.drawCircle(r13, r13, r13 * 0.766f, r12);
        return;
    }

    @Override // android.view.View
    protected void onMeasure(int r2, int r3) {
        super.onMeasure(r2, r3);
        int r4 = Math.min(View.getDefaultSize(getSuggestedMinimumWidth(), r2), View.getDefaultSize(getSuggestedMinimumHeight(), r3)) / 2;
        this.i = r4;
        setMeasuredDimension(r4 * 2, r4 * 2);
    }

    public final void setSweepAngle(float r3) {
        if (this.h >= 0.0f) goto L5;
        return;
    L5:
        this.h = r3;
        invalidate();
    }
}
