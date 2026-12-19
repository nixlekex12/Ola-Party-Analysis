package com.yy.mobile.http;

import com.inmobi.commons.core.configs.CrashConfig;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public class x {
    public final int a;
    public final Map<String, String> b;
    public final boolean c;
    public byte[] d;
    public String e;
    public String f;

    public x(int r1, byte[] r2, Map<String, String> r3, boolean r4, String r5, String r6) {
        this.a = r1;
        this.d = r2;
        this.b = r3;
        this.c = r4;
        this.e = r5;
        this.f = r6;
    }

    public x(byte[] r8, Map<String, String> r9, String r10) {
        this(CrashConfig.DEFAULT_MAX_NO_OF_LINES, r8, r9, false, "okhttp", r10);
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append("ResponseData{statusCode=");
        r0.append(this.a);
        r0.append(", headers=");
        r0.append(this.b);
        r0.append(", notModified=");
        r0.append(this.c);
        r0.append(", dataSize=");
        byte[] r1 = this.d;
        if (r1 != null) goto L5;
        Object r2 = "null";
    L6:
        r0.append(r2);
        r0.append('}');
        return r0.toString();
    L5:
        r2 = Integer.valueOf(r1.length);
        goto L6
    }
}
