package com.yy.appbase.ui.toast;

import androidx.annotation.ColorInt;

/* JADX INFO: loaded from: classes5.dex */
public class g {
    public CharSequence a;
    public long b;

    @ColorInt
    public int c;
    public int d;
    public float e;
    public boolean f;

    public g() {
        this.a = "";
    }

    public boolean equals(Object r8) {
        if (r8 != this) goto L6;
        return true;
    L6:
        if ((r8 instanceof g) == false) goto L24;
        g r9 = (g) r8;
        CharSequence r1 = this.a;
        CharSequence r3 = "";
        if (r1 != null) goto L10;
        r1 = "";
    L10:
        this.a = r1;
        CharSequence r2 = r9.a;
        if (r2 == null) goto L14;
        r3 = r2;
    L14:
        r9.a = r3;
        if (this.a.equals(r3) == true) goto L18;
        return false;
    L18:
        if (this.c == r9.c) goto L21;
        return false;
    L21:
        if ((this.e - r9.e) <= 0.01d) goto L23;
        return false;
    L23:
        return true;
    L24:
        return false;
    }
}
