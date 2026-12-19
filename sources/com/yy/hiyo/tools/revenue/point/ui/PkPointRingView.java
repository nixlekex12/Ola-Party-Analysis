package com.yy.hiyo.tools.revenue.point.ui;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.yy.base.utils.w0;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class PkPointRingView extends View {

    @NotNull
    private final Paint a;

    @NotNull
    private final RectF b;
    private final float c;
    private float d;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ Function1 a;
        final /* synthetic */ PkPointRingView b;

        public a(Function1 r1, PkPointRingView r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.invoke(this.b);
        }
    }

    @JvmOverloads
    public PkPointRingView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public PkPointRingView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        Paint r5 = new Paint(1);
        this.a = r5;
        this.b = new RectF();
        float r6 = w0.d(4);
        this.c = r6;
        r5.setStyle(Paint.Style.STROKE);
        r5.setColor(-256);
        r5.setStrokeWidth(r6);
        if (isInEditMode() == false) goto L6;
        setAngle(90.0f);
        return;
    }

    public /* synthetic */ PkPointRingView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static /* synthetic */ void a(PkPointRingView r0, Function1 r1, ValueAnimator r2) {
        d(r0, r1, r2);
    }

    private final void b(Animator r1, String r2) {
        com.yy.base.ani.a.c(r1, this, r2);
    }

    private static final void d(PkPointRingView r3, Function1 r4, ValueAnimator r5) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$onEnd");
        Intrinsics.checkNotNullParameter(r5, "it");
        Object r1 = r5.getAnimatedValue();
        Intrinsics.f(r1, "null cannot be cast to non-null type kotlin.Float");
        r3.setAngle((-90) + (((Float) r1).floatValue() * 360));
        if (r5.getAnimatedFraction() != 1.0f) goto L5;
        boolean r6 = true;
    L6:
        if (r6 == false) goto L9;
        com.yy.base.taskexecutor.u.X(new a(r4, r3), 0);
        return;
    L9:
        return;
    L5:
        r6 = false;
        goto L6
    }

    public final void c(long r3, @NotNull final Function1<? super View, Unit> r5) {
        Intrinsics.checkNotNullParameter(r5, "onEnd");
        ValueAnimator r0 = com.yy.base.ani.h.ofFloat(new float[]{0.0f, 1.0f});
        r0.addUpdateListener(new j(this, r5));
        r0.setDuration(r3);
        Intrinsics.checkNotNullExpressionValue(r0, "this");
        b(r0, "");
        r0.start();
    }

    public final float getAngle() {
        return this.d;
    }

    @Override // android.view.View
    protected void onDraw(@NotNull Canvas r8) {
        Intrinsics.checkNotNullParameter(r8, "canvas");
        super.onDraw(r8);
        RectF r2 = this.b;
        float r3 = this.d;
        r8.drawArc(r2, r3, 270 - r3, false, this.a);
    }

    @Override // android.view.View
    protected void onMeasure(int r4, int r5) {
        super.onMeasure(r4, r5);
        RectF r6 = this.b;
        float r7 = this.c;
        r6.set(r7, r7, getMeasuredWidth() - this.c, getMeasuredHeight() - this.c);
    }

    public final void setAngle(float r1) {
        this.d = r1;
        invalidate();
    }
}
