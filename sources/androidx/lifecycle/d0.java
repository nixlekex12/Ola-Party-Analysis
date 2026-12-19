package androidx.lifecycle;

import androidx.annotation.MainThread;
import androidx.annotation.Nullable;
import java.io.Closeable;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class d0 {

    @Nullable
    private final Map<String, Object> mBagOfTags;
    private volatile boolean mCleared;

    public d0() {
        this.mBagOfTags = new HashMap();
        this.mCleared = false;
    }

    private static void closeWithRuntimeException(Object r1) {
        if ((r1 instanceof Closeable) == true) goto L10;
        return;
    L10:
        ((Closeable) r1).close();     // Catch: IOException -> L6
        return;
    L6:
        e = move-exception;
        throw new RuntimeException(e);
    }

    @MainThread
    final void clear() {
        this.mCleared = true;
        Map<String, Object> r0 = this.mBagOfTags;
        if (r0 == null) goto L14;
        monitor-enter(r0);
        Iterator<Object> r1 = this.mBagOfTags.values().iterator();     // Catch: Throwable -> L11
    L7:
        if (r1.hasNext() == false) goto L9;
        closeWithRuntimeException(r1.next());     // Catch: Throwable -> L11
        goto L7
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    L14:
        onCleared();
    }

    <T> T getTag(String r3) {
        Map<String, Object> r0 = this.mBagOfTags;
        if (r0 != null) goto L6;
        return null;
    L6:
        monitor-enter(r0);
        T r4 = (T) this.mBagOfTags.get(r3);
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r4;
    L10:
        th = move-exception;
        throw th;
    }

    protected void onCleared() {
    }

    <T> T setTagIfAbsent(String r4, T r5) {
        Map<String, Object> r0 = this.mBagOfTags;
        monitor-enter(r0);
        Object r1 = this.mBagOfTags.get(r4);     // Catch: Throwable -> L15
        if (r1 != null) goto L7;
        this.mBagOfTags.put(r4, r5);     // Catch: Throwable -> L15
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L15
        if (r1 == null) goto L12;
        r5 = (T) r1;
    L12:
        if (this.mCleared == false) goto L14;
        closeWithRuntimeException(r5);
    L14:
        return r5;
    L15:
        th = move-exception;
        throw th;
    }
}
