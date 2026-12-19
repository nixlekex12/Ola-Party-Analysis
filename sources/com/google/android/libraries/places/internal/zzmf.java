package com.google.android.libraries.places.internal;

import java.io.Closeable;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
final class zzmf extends zzmh implements Closeable {
    private final AtomicBoolean zza;

    private zzmf() {
        this.zza = new AtomicBoolean();
    }

    /* synthetic */ zzmf(zzme r1) {
        this.zza = new AtomicBoolean();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
