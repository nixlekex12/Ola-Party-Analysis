package com.android.volley;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class e {
    private final String a;
    private final String b;

    public e(String r1, String r2) {
        this.a = r1;
        this.b = r2;
    }

    public final String a() {
        return this.a;
    }

    public final String b() {
        return this.b;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L17:
        return false;
    L8:
        if (e.class != r5.getClass()) goto L17;
        e r6 = (e) r5;
        if (TextUtils.equals(this.a, r6.a) == true) goto L13;
    L15:
        return false;
    L13:
        if (TextUtils.equals(this.b, r6.b) == false) goto L15;
        return true;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    public String toString() {
        return "Header[name=" + this.a + ",value=" + this.b + "]";
    }
}
