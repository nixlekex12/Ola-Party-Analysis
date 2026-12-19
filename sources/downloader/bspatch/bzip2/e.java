package downloader.bspatch.bzip2;

import java.io.InputStream;

/* JADX INFO: loaded from: classes10.dex */
public abstract class e extends InputStream {
    private long a;

    public e() {
    }

    protected void a(int r3) {
        b(r3);
    }

    protected void b(long r4) {
        if (r4 == (-1)) goto L6;
        this.a += r4;
        return;
    }
}
