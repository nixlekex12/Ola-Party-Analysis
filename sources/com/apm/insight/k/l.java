package com.apm.insight.k;

import androidx.annotation.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class l {
    private final int a;
    private String b;
    private JSONObject c;
    private byte[] d;

    public l(int r1) {
        this.a = r1;
    }

    public l(int r1, String r2) {
        this.a = r1;
        this.b = r2;
    }

    public l(int r1, Throwable r2) {
        this.a = r1;
        if (r2 == null) goto L6;
        this.b = r2.getMessage();
        return;
    }

    public l(int r1, JSONObject r2) {
        this.a = r1;
        this.c = r2;
    }

    public l(int r1, byte[] r2) {
        this.a = r1;
        this.d = r2;
    }

    public boolean a() {
        if (this.a == 207) goto L5;
        return true;
    L5:
        return false;
    }

    @Nullable
    public byte[] b() {
        return this.d;
    }
}
