package com.yy.weight.span;

import androidx.annotation.Px;

/* JADX INFO: loaded from: classes10.dex */
public class d {
    public int a;
    public int b;

    public d() {
    }

    public static d a(@Px int r1, @Px int r2) {
        d r0 = new d();
        r0.a = r1;
        r0.b = r2;
        return r0;
    }

    public String toString() {
        return "Size{width=" + this.a + ", height=" + this.b + '}';
    }
}
