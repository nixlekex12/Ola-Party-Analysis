package com.bumptech.glide.provider;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.ImageHeaderParser;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    private final List<ImageHeaderParser> a;

    public b() {
        this.a = new ArrayList();
    }

    public synchronized void a(@NonNull ImageHeaderParser r2) {
        monitor-enter(this);
        this.a.add(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @NonNull
    public synchronized List<ImageHeaderParser> b() {
        monitor-enter(this);
        List<ImageHeaderParser> r0 = this.a;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }
}
