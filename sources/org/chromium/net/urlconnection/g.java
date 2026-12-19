package org.chromium.net.urlconnection;

import java.io.IOException;
import java.io.OutputStream;
import org.chromium.net.z;

/* JADX INFO: loaded from: classes10.dex */
abstract class g extends OutputStream {
    private IOException a;
    private boolean b;
    private boolean c;

    g() {
    }

    protected void a() throws IOException {
        IOException r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        throw r0;
    }

    protected void b() throws IOException {
        if (this.c == false) goto L5;
        a();
        throw new IOException("Writing after request completed.");
    L5:
        if (this.b == true) goto L8;
        return;
    L8:
        throw new IOException("Stream has been closed.");
    }

    abstract void c() throws IOException;

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.b = true;
    }

    abstract z d();

    abstract void e() throws IOException;

    void g(IOException r1) {
        this.a = r1;
        this.c = true;
    }
}
