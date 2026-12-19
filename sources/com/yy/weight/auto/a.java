package com.yy.weight.auto;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import com.live.party.R;

/* JADX INFO: loaded from: classes10.dex */
public class a {
    private String a;
    private int b;
    private float c;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;
    private int i;

    public a() {
        this.c = 1.0f;
    }

    public int a() {
        return this.i;
    }

    public int b() {
        return this.h;
    }

    public void c(Context r5, AttributeSet r6) {
        if (r6 == null) goto L18;
        TypedArray r7 = r5.obtainStyledAttributes(r6, new int[]{R.attr.adjustType, R.attr.scaleRate});
        int r8 = 0;
        String r1 = r7.getString(0);
        this.a = r1;
        if ("auto_adjust_width".equals(r1) == false) goto L7;
        this.b = 1;
    L16:
        this.c = r7.getFloat(1, 1.0f);
        r7.recycle();
        return;
    L7:
        if ("auto_adjust_height".equals(this.a) == false) goto L10;
        this.b = 2;
        goto L16
    L10:
        if ("auto_adjust_scale_width".equals(this.a) == false) goto L14;
        r8 = 3;
    L12:
        this.b = r8;
        goto L16
    L14:
        if ("auto_adjust_scale_height".equals(this.a) == false) goto L12;
        r8 = 4;
        goto L12
    }

    public void d(int r6, int r7) {
        int r0 = View.MeasureSpec.getSize(r6);
        int r1 = View.MeasureSpec.getSize(r7);
        int r2 = this.b;
        if (r2 != 1) goto L5;
        int r3 = this.d;
        if (r3 == 0) goto L25;
        int r4 = this.e;
        if (r4 == 0) goto L25;
        r0 = (int) (r1 * (r3 / r4));
    L14:
        r6 = View.MeasureSpec.makeMeasureSpec(r0, 1073741824);
    L25:
        this.f = r0;
        this.g = r1;
        this.h = r6;
        this.i = r7;
        return;
    L5:
        if (r2 != 2) goto L7;
        int r5 = this.d;
        if (r5 == 0) goto L25;
        int r8 = this.e;
        if (r8 == 0) goto L25;
        r1 = (int) (r0 / (r5 / r8));
    L12:
        r7 = View.MeasureSpec.makeMeasureSpec(r1, 1073741824);
        goto L25
    L7:
        if (r2 != 3) goto L9;
        r0 = (int) (r1 * this.c);
        goto L14
    L9:
        if (r2 != 4) goto L25;
        r1 = (int) (r0 / this.c);
        goto L12
    }

    public void e(int r1) {
        this.b = r1;
    }

    public void f(int r1) {
        this.e = r1;
    }

    public void g(int r1) {
        this.d = r1;
    }

    public void h(float r1) {
        this.c = r1;
    }
}
