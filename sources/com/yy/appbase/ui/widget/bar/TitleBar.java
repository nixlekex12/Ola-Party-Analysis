package com.yy.appbase.ui.widget.bar;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.base.logger.m;

/* JADX INFO: loaded from: classes5.dex */
public class TitleBar extends ConstraintLayout {
    protected View a;
    protected View b;
    protected View c;
    protected View d;
    protected int f;
    private int g;
    private int h;
    private int i;
    private int j;
    private Context k;
    private LayoutInflater l;

    public TitleBar(Context r3, AttributeSet r4) {
        super(r3, r4);
        p3(r3, r4, 0);     // Catch: Throwable -> L5
        return;
    L5:
        th = move-exception;
        m.d("TitleBar", "zy TitleBar error == " + th, new Object[0]);
    }

    public TitleBar(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        p3(r1, r2, r3);
    }

    private void p3(Context r4, AttributeSet r5, int r6) {
        this.k = r4;
        LayoutInflater r0 = LayoutInflater.from(r4);
        this.l = r0;
        r0.inflate(R.layout.layout_title_bar_base, this, true);
        TypedArray r7 = r4.obtainStyledAttributes(r5, new int[]{R.attr.bg, R.attr.bottom, R.attr.center, R.attr.left, R.attr.right}, r6, 0);
        this.f = r7.getResourceId(0, -1);
        int r8 = r7.getResourceId(3, -1);
        int r1 = r7.getResourceId(4, -1);
        int r2 = r7.getResourceId(2, -1);
        int r9 = r7.getResourceId(1, -1);
        setLeftLayout(r8);
        setRightLayout(r1);
        setCenterLayout(r2);
        setBottomLayout(r9);
        setBg(this.f);
        r7.recycle();
    }

    public int getBg() {
        return this.f;
    }

    public int getBottomLayout() {
        return this.j;
    }

    public int getCenterLayout() {
        return this.i;
    }

    public View getCenterView() {
        return this.c;
    }

    public int getLeftLayout() {
        return this.g;
    }

    public View getLeftView() {
        return this.a;
    }

    public int getRightLayout() {
        return this.h;
    }

    public View getRightView() {
        return this.b;
    }

    public void r3(View r4, int r5) {
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-2, -1);
        r0.addRule(r5);
        s3(r4, r0);
    }

    public void s3(View r2, RelativeLayout.LayoutParams r3) {
        if (r2 != null) goto L4;
        return;
    L4:
        View r0 = this.c;
        if (r0 == null) goto L7;
        removeView(r0);
    L7:
        this.c = r2;
        ((ViewGroup) findViewById(R.id.title_center)).addView(this.c, r3);
    }

    public void setBg(int r1) {
        this.f = r1;
        if (r1 <= 0) goto L6;
        setBackgroundResource(r1);
        return;
    }

    public void setBottomLayout(int r4) {
        this.j = r4;
        if (r4 <= 0) goto L6;
        setBottomView(this.l.inflate(r4, null, false));
        return;
    }

    public void setBottomView(View r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        View r0 = this.d;
        if (r0 == null) goto L7;
        removeView(r0);
    L7:
        this.d = r3;
        RelativeLayout.LayoutParams r4 = new RelativeLayout.LayoutParams(-2, 1);
        ((ViewGroup) findViewById(R.id.title_bottom_line)).addView(this.d, r4);
    }

    public void setCenterLayout(int r3) {
        this.i = r3;
        if (r3 <= 0) goto L6;
        setCenterView(this.l.inflate(r3, null));
        return;
    }

    public void setCenterView(View r2) {
        r3(r2, 16);
    }

    public void setLeftLayout(int r3) {
        this.g = r3;
        if (r3 <= 0) goto L6;
        setLeftView(this.l.inflate(r3, null));
        return;
    }

    public void setLeftView(View r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        View r0 = this.a;
        if (r0 == null) goto L7;
        removeView(r0);
    L7:
        this.a = r3;
        RelativeLayout.LayoutParams r4 = new RelativeLayout.LayoutParams(-2, -1);
        r4.addRule(16);
        ((ViewGroup) findViewById(R.id.title_left)).addView(this.a, r4);
    }

    public void setRightLayout(int r3) {
        this.h = r3;
        if (r3 <= 0) goto L6;
        setRightView(this.l.inflate(r3, this, false));
        return;
    }

    public void setRightView(View r4) {
        ViewGroup.LayoutParams r0 = r4.getLayoutParams();
        int r1 = 0;
        if (r0 == null) goto L5;
        r1 = r0.width;
        int r2 = r0.height;
    L7:
        if (r1 != 0) goto L10;
        r1 = -2;
    L10:
        if (r2 != 0) goto L13;
        r2 = -1;
    L13:
        RelativeLayout.LayoutParams r3 = new RelativeLayout.LayoutParams(r1, r2);
        r3.addRule(15);
        t3(r4, r3);
        return;
    L5:
        r2 = 0;
        goto L7
    }

    public void t3(View r2, RelativeLayout.LayoutParams r3) {
        if (r2 != null) goto L4;
        return;
    L4:
        View r0 = this.b;
        if (r0 == null) goto L7;
        removeView(r0);
    L7:
        this.b = r2;
        ((ViewGroup) findViewById(R.id.title_right)).addView(this.b, r3);
    }
}
