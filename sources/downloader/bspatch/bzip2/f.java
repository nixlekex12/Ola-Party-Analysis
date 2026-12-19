package downloader.bspatch.bzip2;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes10.dex */
public class f extends FilterInputStream {
    private long a;

    public f(InputStream r1) {
        super(r1);
    }

    protected final void a(long r4) {
        if (r4 == (-1)) goto L6;
        this.a += r4;
        return;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int r0 = ((FilterInputStream) this).in.read();
        if (r0 < 0) goto L5;
        a(1);
    L5:
        return r0;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] r3) throws IOException {
        return read(r3, 0, r3.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] r2, int r3, int r4) throws IOException {
        int r5 = ((FilterInputStream) this).in.read(r2, r3, r4);
        if (r5 < 0) goto L5;
        a(r5);
    L5:
        return r5;
    }
}
