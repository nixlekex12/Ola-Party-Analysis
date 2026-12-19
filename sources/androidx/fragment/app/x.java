package androidx.fragment.app;

import java.io.Writer;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
final class x extends Writer {
    private final String a;
    private StringBuilder b;

    x(String r3) {
        this.b = new StringBuilder(TJ.FLAG_FORCESSE3);
        this.a = r3;
    }

    private void a() {
        if (this.b.length() <= 0) goto L6;
        StringBuilder r0 = this.b;
        r0.delete(0, r0.length());
        return;
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        a();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        a();
    }

    @Override // java.io.Writer
    public void write(char[] r4, int r5, int r6) {
        int r0 = 0;
    L3:
        if (r0 >= r6) goto L9;
        char r1 = r4[r5 + r0];
        if (r1 != '\n') goto L7;
        a();
    L8:
        r0 = r0 + 1;
        goto L3
    L7:
        this.b.append(r1);
        goto L8
    }
}
