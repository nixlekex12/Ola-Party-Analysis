package com.yy.hiyo.channel.plugins.micup.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import com.live.party.R;
import com.yy.base.memoryrecycle.b;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;

/* JADX INFO: loaded from: classes7.dex */
public class StepProgressView extends YYView {
    private int f;
    private int g;
    private int h;
    private int i;
    private int j;
    private int k;
    private int l;
    private int m;
    private int n;
    private int o;
    private int p;
    private RectF q;
    private Paint r;
    private Paint s;
    private Paint t;
    private Bitmap u;
    private Bitmap v;
    private Canvas w;

    public StepProgressView(Context r3, AttributeSet r4) {
        super(r3, r4);
        this.q = new RectF();
        TypedArray r5 = r3.obtainStyledAttributes(r4, new int[]{R.attr.step_bar_radius, R.attr.step_bar_textColor, R.attr.step_bar_textPaddingHor, R.attr.step_bar_textPaddingVer, R.attr.step_bar_textSize, R.attr.step_bar_width, R.attr.step_color, R.attr.step_maxValue, R.attr.step_progrese_left_top_radius, R.attr.step_progress_height, R.attr.step_value});
        this.f = r5.getColor(6, -1);
        this.g = r5.getDimensionPixelSize(9, w0.d(3.0f));
        this.h = r5.getColor(1, Color.parseColor("#008aff"));
        this.i = r5.getDimensionPixelSize(4, w0.n(10.0f));
        this.j = r5.getDimensionPixelSize(0, w0.d(2.0f));
        this.k = r5.getDimensionPixelSize(5, 0);
        this.l = r5.getDimensionPixelSize(2, 0);
        this.m = r5.getDimensionPixelSize(3, 0);
        this.o = r5.getInteger(7, 10);
        this.p = r5.getInteger(10, 0);
        this.n = r5.getDimensionPixelSize(8, 0);
        r5.recycle();
        b();
    }

    private void b() {
        Paint r0 = new Paint();
        this.r = r0;
        r0.setAntiAlias(true);
        this.r.setColor(this.f);
        this.r.setStyle(Paint.Style.FILL);
        Paint r1 = new Paint();
        this.s = r1;
        r1.setAntiAlias(true);
        this.s.setColor(this.h);
        this.s.setTextSize(this.i);
        this.s.setTypeface(FontUtils.b(FontUtils.FontType.DINMittelschriftAlternate));
        Paint r2 = new Paint();
        this.t = r2;
        r2.setFilterBitmap(false);
        this.t.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
    }

    private void c() {
        if (this.v == null) goto L8;
        Canvas r0 = this.w;
        if (r0 == null) goto L8;
        r0.drawColor(0, PorterDuff.Mode.CLEAR);
        return;
    L8:
        this.v = b.a(getMeasuredWidth(), getMeasuredHeight(), Bitmap.Config.ARGB_8888);
        this.w = new Canvas(this.v);
    }

    private String getBarString() {
        return p1.o("%d/%d", new Object[]{Integer.valueOf(this.p), Integer.valueOf(this.o)});
    }

    private Bitmap getMaskBitmap() {
        if (this.u != null) goto L6;
        int r0 = getMeasuredWidth() + this.n;
        int r1 = getMeasuredHeight() + this.n;
        Bitmap r2 = b.a(r0, r1, Bitmap.Config.ARGB_8888);
        Canvas r3 = new Canvas(r2);
        Paint r4 = new Paint();
        r4.setAntiAlias(true);
        r4.setStyle(Paint.Style.FILL);
        r4.setColor(-16777216);
        RectF r5 = new RectF(0.0f, 0.0f, r0, r1);
        int r6 = this.n;
        r3.drawRoundRect(r5, r6, r6, r4);
        this.u = r2;
    L6:
        return this.u;
    }

    @Override // com.yy.base.memoryrecycle.views.YYView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYView, android.view.View
    public void invalidate() {
        this.u = null;
        this.w = null;
        this.v = null;
        super.invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas r12) {
        super.onDraw(r12);
        if (getMeasuredWidth() > 0) goto L5;
        return;
    L5:
        if (getMeasuredHeight() <= 0) goto L20;
        c();
        int r0 = (getMeasuredWidth() * this.p) / this.o;
        int r1 = getMeasuredHeight();
        int r2 = this.g;
        int r3 = (r1 - r2) / 2;
        float r9 = r3;
        this.w.drawRect(0.0f, r9, r0, r3 + r2, this.r);
        String r4 = getBarString();
        int r5 = (int) this.s.measureText(r4);
        Paint.FontMetrics r6 = this.s.getFontMetrics();
        int r7 = (int) (r6.descent - r6.ascent);
        int r8 = this.k;
        if (r8 > 0) goto L11;
        r8 = (this.l * 2) + r5;
    L11:
        int r10 = r7 + (this.m * 2);
        int r11 = r8 / 2;
        int r13 = r0 - r11;
        if (r13 >= 0) goto L15;
        r13 = 0;
    L17:
        int r14 = (getMeasuredHeight() - r10) / 2;
        RectF r15 = this.q;
        r15.left = r13;
        r15.top = r14;
        r15.right = r8 + r13;
        r15.bottom = r10 + r14;
        Canvas r16 = this.w;
        int r17 = this.j;
        r16.drawRoundRect(r15, r17, r17, this.r);
        this.w.drawText(r4, (r13 + r11) - (r5 / 2), (int) ((getMeasuredHeight() / 2) + ((Math.abs(r6.ascent) - r6.descent) / 2.0f)), this.s);
        this.w.drawBitmap(getMaskBitmap(), 0.0f, r9, this.t);
        r12.drawBitmap(this.v, 0.0f, 0.0f, null);
        return;
    L15:
        if ((r13 + r8) <= getMeasuredWidth()) goto L17;
        r13 = getMeasuredWidth() - r8;
        goto L17
    }

    public void setMaxValue(int r1) {
        this.o = r1;
        invalidate();
    }

    public void setValue(int r1) {
        this.p = r1;
        invalidate();
    }
}
