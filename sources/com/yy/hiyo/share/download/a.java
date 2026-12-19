package com.yy.hiyo.share.download;

import com.yy.base.utils.r;

/* JADX INFO: loaded from: classes9.dex */
public class a {
    private String a;
    private String b;
    private int c;

    public a() {
    }

    public String a() {
        return this.b;
    }

    public String b() {
        return this.a;
    }

    public void c(String r1) {
        this.b = r1;
    }

    public void d(String r1) {
        this.a = r1;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof a) == false) goto L14;
        a r6 = (a) r5;
        if (r.k(this.a, r6.a) == true) goto L10;
    L12:
        return false;
    L10:
        if (r.k(this.b, r6.b) == false) goto L12;
        return true;
    L14:
        return false;
    }

    public int hashCode() {
        if (this.c != 0) goto L6;
        this.c = (this.a + "#" + this.b).hashCode();
    L6:
        return this.c;
    }

    public String toString() {
        return "DownloadInfo{url:" + this.a + ",path:" + this.b + "}";
    }
}
