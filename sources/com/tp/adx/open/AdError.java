package com.tp.adx.open;

/* JADX INFO: loaded from: classes4.dex */
public class AdError {
    public final int a;
    public final String b;

    public AdError(int r1, String r2) {
        this.a = r1;
        this.b = r2;
    }

    public int getErrorCode() {
        return this.a;
    }

    public String getErrorMsg() {
        return this.b;
    }
}
