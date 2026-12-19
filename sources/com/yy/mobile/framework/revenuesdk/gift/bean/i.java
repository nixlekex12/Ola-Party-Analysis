package com.yy.mobile.framework.revenuesdk.gift.bean;

/* JADX INFO: loaded from: classes10.dex */
public class i {
    public int a;
    public int b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;

    public i() {
    }

    public boolean equals(Object r5) {
        if (r5 != null) goto L6;
        return false;
    L6:
        if (this != r5) goto L9;
        return true;
    L9:
        if (getClass() == r5.getClass()) goto L12;
        return false;
    L12:
        if (this.a != ((i) r5).a) goto L15;
        return true;
    L15:
        return false;
    }
}
