package com.yy.hiyo.channel.plugins.bocai.ui.view.game.view;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.live.party.R;
import com.yy.base.ani.g;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;

/* JADX INFO: loaded from: classes7.dex */
public class BocaiLoadingBtnView extends YYFrameLayout {
    private View a;
    private TextView b;
    private ImageView c;
    private String d;
    private int f;
    private int g;
    private int h;
    private int i;
    private boolean j;
    private ObjectAnimator k;

    public BocaiLoadingBtnView(Context r2, AttributeSet r3) {
        super(r2, r3);
        this.d = "";
        this.f = w0.d(16.0f);
        this.g = -1;
        this.h = w0.d(15.0f);
        this.i = w0.d(3.0f);
        this.j = false;
        TypedArray r4 = r2.obtainStyledAttributes(r3, new int[]{R.attr.btn_loadingSize, R.attr.btn_loadingSpace, R.attr.btn_text, R.attr.btn_textColor, R.attr.btn_textSize});
        hc(r4);
        r4.recycle();
        gc();
    }

    public BocaiLoadingBtnView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.d = "";
        this.f = w0.d(16.0f);
        this.g = -1;
        this.h = w0.d(15.0f);
        this.i = w0.d(3.0f);
        this.j = false;
        TypedArray r4 = r1.obtainStyledAttributes(r2, new int[]{R.attr.btn_loadingSize, R.attr.btn_loadingSpace, R.attr.btn_text, R.attr.btn_textColor, R.attr.btn_textSize});
        hc(r4);
        r4.recycle();
        gc();
    }

    private void gc() {
        View.inflate(getContext(), R.layout.layout_bocai_loading_btn_channel, this);
        this.a = findViewById(R.id.left_holder);
        this.b = (TextView) findViewById(R.id.text);
        this.c = (ImageView) findViewById(R.id.right_loading);
        setText(this.d);
        setTextSize(this.f);
        setTextColor(this.g);
        setLoadingSize(this.h);
        setLoadingSpace(this.i);
    }

    private void hc(TypedArray r3) {
        this.d = r3.getString(2);
        this.f = r3.getDimensionPixelSize(4, this.f);
        this.g = r3.getColor(3, this.g);
        this.h = r3.getDimensionPixelSize(0, this.h);
        this.i = r3.getDimensionPixelSize(1, this.i);
    }

    private void jc() {
        this.c.setVisibility(0);
        ObjectAnimator r0 = g.b(this.c, "rotation", new float[]{0.0f, 360.0f});
        this.k = r0;
        r0.setDuration(800);
        this.k.setRepeatCount(-1);
        this.k.setRepeatMode(1);
        this.k.setInterpolator(new LinearInterpolator());
        this.k.start();
    }

    private void lc() {
        ObjectAnimator r0 = this.k;
        if (r0 == null) goto L5;
        r0.cancel();
    L5:
        this.c.setVisibility(4);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public void setLoading(boolean r2) {
        if (this.j != r2) goto L5;
        return;
    L5:
        this.j = r2;
        if (r2 == false) goto L8;
        jc();
        return;
    L8:
        lc();
    }

    public void setLoadingSize(int r3) {
        this.h = r3;
        LinearLayout.LayoutParams r0 = (LinearLayout.LayoutParams) this.a.getLayoutParams();
        r0.width = r3;
        r0.height = r3;
        this.a.setLayoutParams(r0);
        LinearLayout.LayoutParams r1 = (LinearLayout.LayoutParams) this.c.getLayoutParams();
        r1.width = r3;
        r1.height = r3;
        this.c.setLayoutParams(r0);
    }

    public void setLoadingSpace(int r2) {
        this.i = r2;
        LinearLayout.LayoutParams r0 = (LinearLayout.LayoutParams) this.b.getLayoutParams();
        r0.leftMargin = r2;
        r0.rightMargin = r2;
    }

    public void setText(int r1) {
        setText(x0.k(r1));
    }

    public void setText(String r2) {
        this.d = r2;
        this.b.setText(r2);
    }

    public void setTextColor(int r2) {
        this.g = r2;
        this.b.setTextColor(r2);
    }

    public void setTextSize(int r3) {
        this.f = r3;
        this.b.setTextSize(0, r3);
    }
}
