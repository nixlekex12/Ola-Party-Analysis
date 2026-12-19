package com.yy.hiyo.ktvtool.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.util.AttributeSet;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;

/* JADX INFO: loaded from: classes8.dex */
@SuppressLint({"ClassComment"})
public class ShiningTextView extends YYTextView {
    private Paint a;
    private LinearGradient b;
    private Matrix c;
    private int d;
    private int f;
    private boolean g;
    private int h;
    private int i;
    Runnable j;

    class a implements Runnable {
        final /* synthetic */ ShiningTextView a;

        a(ShiningTextView r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ShiningTextView.b(this.a) == true) goto L6;
            return;
        L6:
            if (ShiningTextView.d(this.a) != null) goto L8;
            return;
        L8:
            if (ShiningTextView.e(this.a) == null) goto L15;
            ShiningTextView.h(this.a, 40);
            if (ShiningTextView.f(this.a) <= (ShiningTextView.i(this.a) * 2)) goto L12;
            ShiningTextView r0 = this.a;
            ShiningTextView.g(r0, -ShiningTextView.i(r0));
        L12:
            ShiningTextView.d(this.a).setTranslate(ShiningTextView.f(this.a), 0.0f);
            ShiningTextView.e(this.a).setLocalMatrix(ShiningTextView.d(this.a));
            this.a.postDelayed(this, 60);
            this.a.postInvalidate();
            return;
        }
    }

    public ShiningTextView(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.h = -16777216;
        this.i = -1;
        this.j = new a(this);
    }

    public ShiningTextView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.h = -16777216;
        this.i = -1;
        this.j = new a(this);
    }

    static /* synthetic */ boolean b(ShiningTextView r0) {
        return r0.g;
    }

    static /* synthetic */ Matrix d(ShiningTextView r0) {
        return r0.c;
    }

    static /* synthetic */ LinearGradient e(ShiningTextView r0) {
        return r0.b;
    }

    static /* synthetic */ int f(ShiningTextView r0) {
        return r0.f;
    }

    static /* synthetic */ int g(ShiningTextView r0, int r1) {
        r0.f = r1;
        return r1;
    }

    static /* synthetic */ int h(ShiningTextView r1, int r2) {
        int r0 = r1.f + r2;
        r1.f = r0;
        return r0;
    }

    static /* synthetic */ int i(ShiningTextView r0) {
        return r0.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYTextView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // android.view.View
    public boolean isFocused() {
        return true;
    }

    @Override // com.yy.base.memoryrecycle.views.YYTextView, android.widget.TextView, android.view.View
    protected void onDraw(Canvas r3) {
        r3.saveLayer(null, null, 31);
        super.onDraw(r3);
        r3.drawPaint(this.a);
        r3.restore();
    }

    @Override // android.view.View
    protected void onSizeChanged(int r9, int r10, int r11, int r12) {
        super.onSizeChanged(r9, r10, r11, r12);
        if (this.d != 0) goto L8;
        int r13 = getMeasuredWidth();
        this.d = r13;
        if (r13 <= 0) goto L9;
        Paint r14 = new Paint(1);
        this.a = r14;
        r14.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        float r3 = this.d;
        int r15 = this.h;
        LinearGradient r16 = new LinearGradient(0.0f, 0.0f, r3, 0.0f, new int[]{r15, this.i, r15}, null, Shader.TileMode.CLAMP);
        this.b = r16;
        this.a.setShader(r16);
        this.c = new Matrix();
        removeCallbacks(this.j);
        this.j.run();
        return;
    L9:
        return;
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int r3) {
        super.onWindowVisibilityChanged(r3);
        if (r3 != 0) goto L6;
        this.g = true;
        removeCallbacks(this.j);
        this.j.run();
        return;
    L6:
        if (r3 != 4) goto L9;
    L7:
        this.g = false;
        return;
    L9:
        if (r3 == 8) goto L7;
    }
}
