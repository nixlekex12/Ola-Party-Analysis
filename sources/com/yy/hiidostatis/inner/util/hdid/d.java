package com.yy.hiidostatis.inner.util.hdid;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class d {
    String a;
    String b;
    String c;
    String d;
    String e;
    JSONObject f;
    long g;
    int h;
    String i;

    public d() {
        this.d = "0";
    }

    public boolean equals(Object r3) {
        if (r3 != null) goto L6;
        return false;
    L6:
        if (hashCode() != r3.hashCode()) goto L9;
        return true;
    L9:
        return false;
    }

    public int hashCode() {
        return toString().hashCode();
    }

    public String toString() {
        return String.format("%s,%s,%s", new Object[]{this.a + "", this.b + "", this.c + ""});
    }
}
