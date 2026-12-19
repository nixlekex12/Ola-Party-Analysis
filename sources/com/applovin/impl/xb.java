package com.applovin.impl;

import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public class xb {
    public TextView a;
    public TextView b;
    public ImageView c;
    public ImageView d;
    private yb e;
    private int f;

    public xb() {
    }

    public int a() {
        return this.f;
    }

    public void a(int r1) {
        this.f = r1;
    }

    public void a(yb r6) {
        this.e = r6;
        this.a.setText(r6.k());
        this.a.setTextColor(r6.l());
        if (this.b == null) goto L11;
        if (TextUtils.isEmpty(r6.f()) == true) goto L9;
        this.b.setTypeface(null, 0);
        this.b.setVisibility(0);
        this.b.setText(r6.f());
        this.b.setTextColor(r6.g());
        if (r6.p() == false) goto L11;
        this.b.setTypeface(null, 1);
        goto L11
    L9:
        this.b.setVisibility(8);
    L11:
        if (this.c == null) goto L17;
        if (r6.h() <= 0) goto L15;
        this.c.setImageResource(r6.h());
        this.c.setColorFilter(r6.i());
        this.c.setVisibility(0);
        goto L17
    L15:
        this.c.setVisibility(8);
    L17:
        if (this.d != null) goto L19;
        return;
    L19:
        if (r6.d() <= 0) goto L21;
        this.d.setImageResource(r6.d());
        this.d.setColorFilter(r6.e());
        this.d.setVisibility(0);
        return;
    L21:
        this.d.setVisibility(8);
    }

    public yb b() {
        return this.e;
    }
}
