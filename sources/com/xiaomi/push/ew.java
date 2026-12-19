package com.xiaomi.push;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes4.dex */
public class ew extends ey {
    protected InputStream a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected OutputStream f599a;

    protected ew() {
    }

    public ew(OutputStream r1) {
        this.f599a = r1;
    }

    @Override // com.xiaomi.push.ey
    public int a(byte[] r2, int r3, int r4) {
        InputStream r0 = this.a;
        if (r0 == null) goto L13;
        int r5 = r0.read(r2, r3, r4);     // Catch: IOException -> L9
        if (r5 < 0) goto L8;
        return r5;
    L8:
        throw new ez(4);
    L9:
        e = move-exception;
        throw new ez(0, e);
    L13:
        throw new ez(1, "Cannot read from null inputStream");
    }

    @Override // com.xiaomi.push.ey
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void mo578a(byte[] r2, int r3, int r4) {
        OutputStream r0 = this.f599a;
        if (r0 == null) goto L10;
        r0.write(r2, r3, r4);     // Catch: IOException -> L6
        return;
    L6:
        e = move-exception;
        throw new ez(0, e);
    L10:
        throw new ez(1, "Cannot write to null outputStream");
    }
}
