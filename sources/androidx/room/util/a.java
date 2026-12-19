package androidx.room.util;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class a {
    private static final Map<String, Lock> e = null;
    private final File a;
    private final Lock b;
    private final boolean c;
    private FileChannel d;

    static {
        e = new HashMap();
    }

    public a(@NonNull String r3, @NonNull File r4, boolean r5) {
        File r0 = new File(r4, r3 + ".lck");
        this.a = r0;
        this.b = a(r0.getAbsolutePath());
        this.c = r5;
    }

    private static Lock a(String r2) {
        Map<String, Lock> r0 = e;
        monitor-enter(r0);
        Lock r1 = r0.get(r2);     // Catch: Throwable -> L9
        if (r1 != null) goto L7;
        r1 = new ReentrantLock();     // Catch: Throwable -> L9
        r0.put(r2, r1);     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return r1;
    L9:
        th = move-exception;
        throw th;
    }

    public void b() {
        this.b.lock();
        if (this.c == true) goto L10;
        return;
    L10:
        FileChannel r0 = new FileOutputStream(this.a).getChannel();     // Catch: IOException -> L6
        this.d = r0;     // Catch: IOException -> L6
        r0.lock();     // Catch: IOException -> L6
        return;
    L6:
        e = move-exception;
        throw new IllegalStateException("Unable to grab copy lock.", e);
    }

    public void c() {
        FileChannel r0 = this.d;
        if (r0 != null) goto L8;
    L5:
        this.b.unlock();
        return;
    L8:
        r0.close();     // Catch: IOException -> L7
        goto L5
    }
}
