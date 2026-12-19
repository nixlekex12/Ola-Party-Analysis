package org.chromium.base;

import android.os.StrictMode;
import java.io.Closeable;

/* JADX INFO: loaded from: classes10.dex */
public final class n implements Closeable {
    private final StrictMode.ThreadPolicy a;
    private final StrictMode.VmPolicy b;

    private n(StrictMode.ThreadPolicy r2) {
        this(r2, null);
    }

    private n(StrictMode.ThreadPolicy r1, StrictMode.VmPolicy r2) {
        this.a = r1;
        this.b = r2;
    }

    private n(StrictMode.VmPolicy r2) {
        this(null, r2);
    }

    public static n a() {
        StrictMode.VmPolicy r0 = StrictMode.getVmPolicy();
        StrictMode.setVmPolicy(StrictMode.VmPolicy.LAX);
        return new n(r0);
    }

    public static n b() {
        return new n(StrictMode.allowThreadDiskReads());
    }

    public static n c() {
        return new n(StrictMode.allowThreadDiskWrites());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        StrictMode.ThreadPolicy r0 = this.a;
        if (r0 == null) goto L5;
        StrictMode.setThreadPolicy(r0);
    L5:
        StrictMode.VmPolicy r1 = this.b;
        if (r1 == null) goto L9;
        StrictMode.setVmPolicy(r1);
        return;
    }
}
