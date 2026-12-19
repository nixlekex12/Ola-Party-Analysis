package com.yy.appbase.ui.dialog;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.ListView;
import android.widget.TextView;
import com.live.party.R;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;

/* JADX INFO: loaded from: classes5.dex */
public class CommonPickerListView extends ListView implements AbsListView.OnScrollListener {
    private Paint a;
    private Paint b;
    private LinearGradient c;
    private LinearGradient d;
    private boolean f;
    private int g;
    private int h;
    private int i;
    private float j;
    private int k;
    private int l;
    private int m;
    private int n;
    private int o;
    private int p;
    private Typeface q;
    private String r;

    public CommonPickerListView(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public CommonPickerListView(Context r2, AttributeSet r3, int r4) {
        super(r2, r3, r4);
        this.g = 6;
        this.h = w0.d(15.0f);
        this.i = x0.b(R.color.date_packer_ok);
        this.j = 0.75f;
        this.k = 3;
        this.l = 100;
        this.m = 18;
        this.n = 18;
        this.o = x0.b(R.color.black);
        this.p = x0.b(R.color.txt_color_four);
        this.q = Typeface.DEFAULT;
        this.r = "";
        c(r2, r3, r4);
        setOnScrollListener(this);
        Paint r5 = new Paint();
        this.a = r5;
        r5.setStrokeWidth(this.g);
        this.a.setColor(this.i);
    }

    private int a(int r2, int r3) {
        int r4 = (r2 % r3) + (this.k / 2);
        if (r4 > (r3 - 1)) goto L5;
        return r4;
    L5:
        return r4 % r3;
    }

    private void c(Context r4, AttributeSet r5, int r6) {
        if (r4 == null) goto L21;
        if (r5 != null) goto L5;
        return;
    L5:
        if (r4.getTheme() == null) goto L26;
        TypedArray r7 = r4.getTheme().obtainStyledAttributes(r5, new int[]{R.attr.pickerCenterTextColor, R.attr.pickerCenterTextSize, R.attr.pickerItemScrollOffset, R.attr.pickerLineColor, R.attr.pickerLineHeight, R.attr.pickerLinePadding, R.attr.pickerOtherTextColor, R.attr.pickerOtherTextSize, R.attr.pickerShaderHeight, R.attr.pickerShowCount}, r6, 0);
        if (r7 != null) goto L22;
        return;
    L22:
        this.g = r7.getDimensionPixelSize(4, 6);     // Catch: Throwable -> L13 Exception -> L15
        this.i = r7.getColor(3, x0.b(R.color.date_packer_ok));     // Catch: Throwable -> L13 Exception -> L15
        this.j = r7.getFloat(2, 0.75f);     // Catch: Throwable -> L13 Exception -> L15
        this.k = r7.getInteger(9, 3);     // Catch: Throwable -> L13 Exception -> L15
        this.l = r7.getDimensionPixelSize(8, 100);     // Catch: Throwable -> L13 Exception -> L15
        this.m = r7.getInteger(1, 18);     // Catch: Throwable -> L13 Exception -> L15
        this.n = r7.getInteger(7, 18);     // Catch: Throwable -> L13 Exception -> L15
        this.o = r7.getColor(0, x0.b(R.color.black));     // Catch: Throwable -> L13 Exception -> L15
        this.p = r7.getColor(6, x0.b(R.color.txt_color_four));     // Catch: Throwable -> L13 Exception -> L15
        this.h = r7.getDimensionPixelSize(5, w0.d(15.0f));     // Catch: Throwable -> L13 Exception -> L15
    L17:
        r7.recycle();
        return;
    L15:
        e = move-exception;
        com.yy.base.logger.m.d("PickerListView", e.toString(), new Object[0]);     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        r7.recycle();
        throw th;
    L26:
        return;
    }

    private void d() {
        if (this.f == true) goto L6;
        Paint r1 = new Paint();
        this.b = r1;
        r1.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.c = new LinearGradient(0.0f, 0.0f, 0.0f, this.l, -16777216, 0, Shader.TileMode.CLAMP);
        this.d = new LinearGradient(0.0f, getHeight() - this.l, 0.0f, getHeight(), 0, -16777216, Shader.TileMode.CLAMP);
        this.f = true;
        return;
    }

    private float getBottomLineY() {
        return (float) (((double) (getHeight() / this.k)) * getCenterCeil());
    }

    private double getCenterCeil() {
        return Math.ceil(((double) this.k) / 2.0d);
    }

    private double getCenterFloor() {
        return Math.floor(((double) this.k) / 2.0d);
    }

    private float getTopLineY() {
        return (float) (((double) (getHeight() / this.k)) * getCenterFloor());
    }

    public int b(int r2) {
        if (r2 > 0) goto L6;
        return 0;
    L6:
        return a(getFirstVisiblePosition(), r2);
    }

    @Override // android.widget.AbsListView, android.view.View
    public void draw(Canvas r9) {
        d();
        r9.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
        super.draw(r9);
        this.b.setShader(this.c);
        r9.drawRect(0.0f, 0.0f, getWidth(), this.l, this.b);
        this.b.setShader(this.d);
        r9.drawRect(0.0f, getHeight() - this.l, getWidth(), getHeight(), this.b);
        r9.drawLine(this.h, getTopLineY(), getWidth() - this.h, getTopLineY(), this.a);
        r9.drawLine(this.h, getBottomLineY(), getWidth() - this.h, getBottomLineY(), this.a);
    }

    public void e(Long r4, int r5) {
        if (r5 <= 0) goto L5;
        setSelection((int) ((r4.longValue() + ((long) ((1073741823 / r5) * r5))) - ((long) (this.k / 2))));
        return;
    }

    public String getCenterText() {
        return this.r;
    }

    @Override // android.view.View
    protected void onDraw(Canvas r1) {
        super.onDraw(r1);
    }

    @Override // android.widget.AbsListView.OnScrollListener
    @SuppressLint({"ResourceAsColor"})
    public void onScroll(AbsListView r10, int r11, int r12, int r13) {
        if ((r10 instanceof ListView) == false) goto L21;
        int r14 = 0;
    L6:
        if (r14 >= r10.getChildCount()) goto L26;
        TextView r15 = null;
        View r0 = r10.getChildAt(r14);
        if ((r0 instanceof TextView) == false) goto L11;
        r15 = (TextView) r0;
    L13:
        if (r15 == null) goto L20;
        int r1 = r0.getHeight() / 2;
        float r2 = r1;
        double r5 = r10.getHeight() / this.k;
        if ((r0.getY() + r2) > (getCenterFloor() * r5)) goto L17;
    L19:
        r15.setTextColor(this.p);
        r15.setTextSize(this.n);
        r15.setTypeface(this.q);
        goto L20
    L17:
        if ((r0.getY() + r2) >= (r5 * getCenterCeil())) goto L19;
        r15.setTextColor(this.o);
        r15.setTextSize(this.m);
        r15.setTypeface(this.q);
        this.r = r15.getText().toString();
    L20:
        r14 = r14 + 1;
        goto L6
    L11:
        if ((r0 instanceof ViewGroup) == false) goto L13;
        r15 = (TextView) ((ViewGroup) r0).getChildAt(0);
        goto L13
    L26:
        return;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView r3, int r4) {
        if (r4 == 0) goto L4;
        return;
    L4:
        if ((r3 instanceof ListView) == false) goto L15;
        float r5 = (0 - r3.getChildAt(0).getTop()) / (r3.getMeasuredHeight() / this.k);
        if (r5 >= this.j) goto L9;
        r3.setSelection(r3.getFirstVisiblePosition());
    L9:
        if (r5 >= this.j) goto L11;
        return;
    L11:
        if (r5 >= 1.0f) goto L17;
        r3.setSelection(r3.getFirstVisiblePosition() + 1);
        return;
    L17:
        return;
    }

    public void setShowCount(int r1) {
        if (r1 > 0) goto L4;
        return;
    L4:
        this.k = r1;
    }
}
