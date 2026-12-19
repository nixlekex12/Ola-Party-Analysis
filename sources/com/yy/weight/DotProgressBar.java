package com.yy.weight;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w0;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class DotProgressBar extends YYView {

    @NotNull
    public static final a p = null;
    private int f;
    private int g;
    private int h;
    private int i;
    private int j;
    private boolean k;
    private int l;
    private int m;

    @NotNull
    private final Paint n;

    @NotNull
    private final b o;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements Runnable {
        final /* synthetic */ DotProgressBar a;

        b(DotProgressBar r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (DotProgressBar.d(this.a) == 0) goto L5;
            DotProgressBar r0 = this.a;
            DotProgressBar.e(r0, (DotProgressBar.b(r0) + 1) % DotProgressBar.d(this.a));
        L5:
            this.a.invalidate();
            u.X(this, DotProgressBar.c(this.a));
        }
    }

    static {
        p = new a(null);
    }

    @JvmOverloads
    public DotProgressBar(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public DotProgressBar(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        Paint r5 = new Paint();
        r5.setStyle(Paint.Style.FILL);
        this.n = r5;
        this.o = new b(this);
        TypedArray r6 = r2.getTheme().obtainStyledAttributes(r3, new int[]{R.attr.activeDotColor, R.attr.activeDotIndex, R.attr.dotNumbers, R.attr.dotSize, R.attr.dotSpacing, R.attr.inactiveDotsColor, R.attr.jumpSpeed}, 0, 0);
        Intrinsics.checkNotNullExpressionValue(r6, "context.theme.obtainStyl…ble.DotProgressBar, 0, 0)");
        this.k = false;
        this.j = r6.getColor(0, -1);     // Catch: Throwable -> L6
        this.i = r6.getColor(5, -16776961);     // Catch: Throwable -> L6
        this.m = r6.getDimensionPixelSize(2, 3);     // Catch: Throwable -> L6
        this.f = r6.getDimensionPixelSize(3, w0.d(5.0f));     // Catch: Throwable -> L6
        this.g = r6.getDimensionPixelSize(4, w0.d(10.0f));     // Catch: Throwable -> L6
        this.l = r6.getInteger(1, 0);     // Catch: Throwable -> L6
        this.h = r6.getInt(6, 150);     // Catch: Throwable -> L6
        r6.recycle();
        return;
    L6:
        th = move-exception;
        r6.recycle();
        throw th;
    }

    public /* synthetic */ DotProgressBar(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static final /* synthetic */ int b(DotProgressBar r0) {
        return r0.l;
    }

    public static final /* synthetic */ int c(DotProgressBar r0) {
        return r0.h;
    }

    public static final /* synthetic */ int d(DotProgressBar r0) {
        return r0.m;
    }

    public static final /* synthetic */ void e(DotProgressBar r0, int r1) {
        r0.l = r1;
    }

    private final void f() {
        this.k = true;
        this.l = -1;
        u.Y(this.o);
        u.W(this.o);
    }

    private final void g() {
        this.k = false;
        u.Y(this.o);
        invalidate();
    }

    @Override // com.yy.base.memoryrecycle.views.YYView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.view.View
    protected void onDraw(@NotNull Canvas r7) {
        Intrinsics.checkNotNullParameter(r7, "canvas");
        int r0 = this.m;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L11;
        int r2 = getPaddingLeft();
        int r3 = this.g;
        int r4 = (r2 + (r3 / 2)) + ((r3 + this.f) * r1);
        if (this.k == true) goto L7;
    L9:
        Paint r5 = this.n;
        int r6 = this.i;
    L10:
        r5.setColor(r6);
        float r8 = r4 + (this.f / 2);
        int r9 = getPaddingTop();
        int r10 = this.f;
        r7.drawCircle(r8, r9 + (r10 / 2), r10 / 2, this.n);
        r1 = r1 + 1;
        goto L3
    L7:
        if (this.l != r1) goto L9;
        r5 = this.n;
        r6 = this.j;
        goto L10
    }

    @Override // android.view.View
    protected void onMeasure(int r3, int r4) {
        int r5 = (getPaddingTop() + getPaddingBottom()) + this.f;
        setMeasuredDimension((getPaddingLeft() + getPaddingRight()) + ((this.g + this.f) * this.m), r5);
    }

    @Override // com.yy.base.memoryrecycle.views.YYView, android.view.View
    public void setVisibility(int r1) {
        super.setVisibility(r1);
        if (r1 != 0) goto L5;
        f();
        return;
    L5:
        g();
    }
}
