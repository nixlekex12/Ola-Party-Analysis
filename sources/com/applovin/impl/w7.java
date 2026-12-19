package com.applovin.impl;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class w7 {
    private final ByteArrayOutputStream a;
    private final DataOutputStream b;

    public w7() {
        ByteArrayOutputStream r0 = new ByteArrayOutputStream(512);
        this.a = r0;
        this.b = new DataOutputStream(r0);
    }

    private static void a(DataOutputStream r0, String r1) {
        r0.writeBytes(r1);
        r0.writeByte(0);
    }

    public byte[] a(u7 r4) {
        this.a.reset();
        a(this.b, r4.a);     // Catch: IOException -> L9
        String r0 = r4.b;     // Catch: IOException -> L9
        if (r0 != null) goto L7;
        r0 = "";
    L7:
        a(this.b, r0);     // Catch: IOException -> L9
        this.b.writeLong(r4.c);     // Catch: IOException -> L9
        this.b.writeLong(r4.d);     // Catch: IOException -> L9
        this.b.write(r4.f);     // Catch: IOException -> L9
        this.b.flush();     // Catch: IOException -> L9
        return this.a.toByteArray();
    L9:
        e = move-exception;
        throw new RuntimeException(e);
    }
}
