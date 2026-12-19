package com.yy.weight;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public class LoadingView extends YYView implements Runnable {
    private final int f;
    private final int g;
    private float h;
    private float i;
    private int j;
    private int k;
    private int l;
    private Paint m;
    private Handler n;
    private List<Integer> o;

    public LoadingView(Context r4) {
        super(r4);
        int r0 = b(com.yy.base.g.b, 5.0f);
        this.f = r0;
        int r1 = b(com.yy.base.g.b, 5.0f);
        this.g = r1;
        this.h = r0;
        this.i = r1;
        this.j = -65536;
        this.k = 3;
        this.l = 250;
        this.n = new Handler(Looper.getMainLooper());
        this.o = new ArrayList(3);
        c(r4, null);
    }

    public LoadingView(Context r4, @Nullable AttributeSet r5) {
        super(r4, r5);
        int r0 = b(com.yy.base.g.b, 5.0f);
        this.f = r0;
        int r1 = b(com.yy.base.g.b, 5.0f);
        this.g = r1;
        this.h = r0;
        this.i = r1;
        this.j = -65536;
        this.k = 3;
        this.l = 250;
        this.n = new Handler(Looper.getMainLooper());
        this.o = new ArrayList(3);
        c(r4, r5);
    }

    public LoadingView(Context r3, @Nullable AttributeSet r4, int r5) {
        super(r3, r4, r5);
        int r6 = b(com.yy.base.g.b, 5.0f);
        this.f = r6;
        int r0 = b(com.yy.base.g.b, 5.0f);
        this.g = r0;
        this.h = r6;
        this.i = r0;
        this.j = -65536;
        this.k = 3;
        this.l = 250;
        this.n = new Handler(Looper.getMainLooper());
        this.o = new ArrayList(3);
        c(r3, r4);
    }

    public static int b(Context r0, float r1) {
        return (int) ((r1 * r0.getResources().getDisplayMetrics().density) + 0.5f);
    }

    private void c(Context r5, AttributeSet r6) {
        int r0 = 0;
        if (r6 == null) goto L6;
        TypedArray r7 = r5.obtainStyledAttributes(r6, new int[]{R.attr.lv_color, R.attr.lv_flashTime, R.attr.lv_number, R.attr.lv_radius, R.attr.lv_space});
        this.h = r7.getDimension(3, this.f);
        this.i = r7.getDimension(4, this.g);
        this.j = r7.getColor(0, -65536);
        this.k = r7.getInt(2, 3);
        this.l = r7.getInt(1, 250);
        r7.recycle();
    L6:
        if (this.k > 0) goto L9;
        this.k = 3;
    L9:
        if (this.l > 0) goto L11;
        this.l = 500;
    L11:
        int r8 = this.k;
        if (r0 >= r8) goto L14;
        this.o.add(Integer.valueOf(((int) ((r0 / r8) * 235.0f)) + 20));
        r0 = r0 + 1;
        goto L11
    L14:
        Paint r9 = new Paint();
        this.m = r9;
        int r10 = this.j;
        if (r10 <= 0) goto L17;
        r9.setColor(r10);
    L17:
        this.m.setAntiAlias(true);
    }

    @Override // com.yy.base.memoryrecycle.views.YYView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.n != null) goto L6;
        return;
    L6:
        if (getVisibility() != 0) goto L9;
        this.n.removeCallbacks(this);
        run();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYView, android.view.View
    protected void onDetachedFromWindow() {
        if (this.n != null) goto L5;
        return;
    L5:
        super.onDetachedFromWindow();
        this.n.removeCallbacks(this);
    }

    @Override // android.view.View
    protected void onDraw(Canvas r7) {
        super.onDraw(r7);
        int r0 = 0;
    L4:
        if (r0 >= this.k) goto L6;
        this.m.setColor(Color.argb(this.o.get(r0).intValue(), Color.red(this.j), Color.green(this.j), Color.blue(this.j)));
        float r1 = getPaddingLeft();
        float r2 = this.h;
        float r3 = r0;
        r7.drawCircle(((r1 + r2) + ((r2 * 2.0f) * r3)) + (this.i * r3), getHeight() / 2, this.h, this.m);
        r0 = r0 + 1;
        goto L4
    }

    @Override // android.view.View
    protected void onMeasure(int r3, int r4) {
        float r5 = this.h * 2.0f;
        int r0 = this.k;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((((int) ((r5 * r0) + (this.i * (r0 - 1)))) + getPaddingLeft()) + getPaddingRight(), 1073741824), View.MeasureSpec.makeMeasureSpec((int) (((this.h * 2.0f) + getPaddingTop()) + getPaddingBottom()), 1073741824));
    }

    @Override // android.view.View
    protected void onVisibilityChanged(@NonNull View r2, int r3) {
        super.onVisibilityChanged(r2, r3);
        if (this.n != null) goto L6;
        return;
    L6:
        if (g.a.a() == false) goto L12;
        if (r2 == this) goto L12;
        if (r3 == 0) goto L10;
    L14:
        this.n.removeCallbacks(this);
        return;
    L10:
        if (getVisibility() != 0) goto L14;
    L13:
        this.n.removeCallbacks(this);
        run();
        return;
    L12:
        if (r3 != 0) goto L14;
        goto L13
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean r2) {
        super.onWindowFocusChanged(r2);
        Handler r0 = this.n;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.removeCallbacks(this);
        if (r2 == false) goto L9;
        run();
        return;
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int r2) {
        super.onWindowVisibilityChanged(r2);
        Handler r0 = this.n;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.removeCallbacks(this);
        if (r2 != 0) goto L9;
        run();
        return;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.o.isEmpty() == true) goto L8;
        List<Integer> r0 = this.o;
        this.o.add(0, Integer.valueOf(r0.remove(r0.size() - 1).intValue()));
        invalidate();
        Handler r1 = this.n;
        if (r1 == null) goto L9;
        r1.postDelayed(this, this.l);
        return;
    L9:
        return;
    }

    public void setColor(int r2) {
        this.j = r2;
        this.m.setColor(r2);
        invalidate();
    }

    public void setFlashTime(int r1) {
        if (r1 > 0) goto L4;
        r1 = 500;
    L4:
        this.l = r1;
    }

    public void setNumber(int r5) {
        if (r5 > 0) goto L4;
        r5 = 3;
    L4:
        this.k = r5;
        this.o.clear();
        int r0 = 0;
    L5:
        if (r0 >= r5) goto L7;
        this.o.add(Integer.valueOf(((int) ((r0 / r5) * 235.0f)) + 20));
        r0 = r0 + 1;
        goto L5
    L7:
        invalidate();
    }

    public void setRadius(float r1) {
        this.h = r1;
        invalidate();
    }

    public void setSpace(float r1) {
        this.i = r1;
        invalidate();
    }
}
