package com.yy.framework.core.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes5.dex */
public class MsgView extends YYTextView {
    private Context a;
    private GradientDrawable b;
    private int c;
    private int d;
    private int f;
    private int g;
    private boolean h;
    private boolean i;
    private boolean j;

    public MsgView(Context r2) {
        this(r2, null);
    }

    public MsgView(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public MsgView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.b = new GradientDrawable();
        this.j = false;
        this.a = r1;
        f(r1, r2);
    }

    private void f(Context r2, AttributeSet r3) {
        TypedArray r4 = r2.obtainStyledAttributes(r3, new int[]{R.attr.mv_backgroundColor, R.attr.mv_cornerRadius, R.attr.mv_isRadiusHalfHeight, R.attr.mv_isWidthHeightEqual, R.attr.mv_strokeColor, R.attr.mv_strokeWidth});
        this.c = r4.getColor(0, 0);
        this.d = r4.getDimensionPixelSize(1, 0);
        this.f = r4.getDimensionPixelSize(5, 0);
        this.g = r4.getColor(4, 0);
        this.h = r4.getBoolean(2, false);
        this.i = r4.getBoolean(3, false);
        this.j = false;
        r4.recycle();
    }

    private void h(GradientDrawable r1, int r2, int r3) {
        r1.setColor(r2);
        r1.setCornerRadius(this.d);
        r1.setStroke(this.f, r3);
    }

    protected int b(float r2) {
        return (int) ((r2 * this.a.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public boolean d() {
        return this.h;
    }

    public boolean e() {
        return this.i;
    }

    public void g() {
        StateListDrawable r0 = new StateListDrawable();
        h(this.b, this.c, this.g);
        r0.addState(new int[]{-16842919}, this.b);
        setBackground(r0);
    }

    public int getBackgroundColor() {
        return this.c;
    }

    public int getCornerRadius() {
        return this.d;
    }

    public int getStrokeColor() {
        return this.g;
    }

    public int getStrokeWidth() {
        return this.f;
    }

    @Override // com.yy.base.memoryrecycle.views.YYTextView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    protected void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
        super.onLayout(r1, r2, r3, r4, r5);
        if (this.j == false) goto L6;
        return;
    L6:
        if (d() == false) goto L8;
        setCornerRadius(getHeight() / 2);
        return;
    L8:
        g();
    }

    @Override // com.yy.base.memoryrecycle.views.YYTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    protected void onMeasure(int r2, int r3) {
        if (this.j == false) goto L5;
    L12:
        super.onMeasure(r2, r3);
        return;
    L5:
        if (e() == false) goto L12;
        if (getWidth() <= 0) goto L12;
        if (getHeight() <= 0) goto L12;
        int r4 = View.MeasureSpec.makeMeasureSpec(Math.max(getWidth(), getHeight()), 1073741824);
        super.onMeasure(r4, r4);
    }

    @Override // com.yy.base.memoryrecycle.views.YYTextView, android.view.View
    public void setBackgroundColor(int r1) {
        this.c = r1;
        g();
    }

    public void setCornerRadius(int r1) {
        this.d = b(r1);
        g();
    }

    public void setIsRadiusHalfHeight(boolean r1) {
        this.h = r1;
        g();
    }

    public void setIsWidthHeightEqual(boolean r1) {
        this.i = r1;
        g();
    }

    public void setOnlyBackgrounp(boolean r1) {
        this.j = r1;
    }

    public void setStrokeColor(int r1) {
        this.g = r1;
        g();
    }

    public void setStrokeWidth(int r1) {
        this.f = b(r1);
        g();
    }
}
