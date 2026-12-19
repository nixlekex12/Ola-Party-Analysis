package com.facebook.ads.redexgen.X;

import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class I6 extends BufferedOutputStream {
    public boolean A00;

    public I6(OutputStream r1) {
        super(r1);
    }

    public I6(OutputStream r1, int r2) {
        super(r1, r2);
    }

    public final void A00(OutputStream r2) {
        AbstractC3336Ha.A04(this.A00);
        this.out = r2;
        this.count = 0;
        this.A00 = false;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.A00 = true;
        Throwable e = null;
        flush();     // Catch: Throwable -> L4
    L15:
        this.out.close();     // Catch: Throwable -> L6
    L9:
        if (e == null) goto L12;
        IF.A0Y(e);
        throw null;
    L12:
        return;
    L6:
        thrown = move-exception;
        if (e != null) goto L9;
        e = thrown;
    L4:
        e = th;
        goto L15
    }
}
