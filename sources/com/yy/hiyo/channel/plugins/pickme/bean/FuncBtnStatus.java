package com.yy.hiyo.channel.plugins.pickme.bean;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes7.dex */
public class FuncBtnStatus {
    private int a;
    private boolean b;

    @Retention(RetentionPolicy.SOURCE)
    public @interface TypeInt {
    }

    public FuncBtnStatus(int r1, boolean r2) {
        this.a = r1;
        this.b = r2;
    }

    public int a() {
        return this.a;
    }

    public boolean b() {
        return this.b;
    }

    public boolean equals(Object r4) {
        if (r4 != null) goto L5;
        return false;
    L5:
        if ((r4 instanceof FuncBtnStatus) == false) goto L13;
        FuncBtnStatus r5 = (FuncBtnStatus) r4;
        if (this.a == r5.a) goto L9;
        return false;
    L9:
        if (this.b != r5.b) goto L15;
        return true;
    L15:
        return false;
    L13:
        return false;
    }

    public String toString() {
        return "FuncBtnStatus{type=" + this.a + ", canClick=" + this.b + '}';
    }
}
