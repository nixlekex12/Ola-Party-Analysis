package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzarv {
    protected static final Comparator zza = null;
    private final List zzb;
    private final List zzc;
    private int zzd;

    static {
        zza = new zzaru();
    }

    public zzarv(int r2) {
        this.zzb = new ArrayList();
        this.zzc = new ArrayList(64);
        this.zzd = 0;
    }

    private final synchronized void zzc() {
        monitor-enter(this);
    L12:
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.zzd <= 4096) goto L7;
        byte[] r0 = (byte[]) this.zzb.remove(0);     // Catch: Throwable -> L9
        this.zzc.remove(r0);     // Catch: Throwable -> L9
        this.zzd -= r0.length;     // Catch: Throwable -> L9
        goto L12
    L7:
        monitor-exit(this);
    }

    public final synchronized void zza(byte[] r4) {
        monitor-enter(this);
        if (r4 != null) goto L18;
    L16:
        monitor-exit(this);
        return;
    L18:
        int r0 = r4.length;     // Catch: Throwable -> L13
        if (r0 > 4096) goto L16;
        this.zzb.add(r4);     // Catch: Throwable -> L13
        int r1 = Collections.binarySearch(this.zzc, r4, zza);     // Catch: Throwable -> L13
        if (r1 >= 0) goto L10;
        r1 = (-r1) - 1;     // Catch: Throwable -> L13
    L10:
        this.zzc.add(r1, r4);     // Catch: Throwable -> L13
        this.zzd += r0;     // Catch: Throwable -> L13
        zzc();     // Catch: Throwable -> L13
        monitor-exit(this);
        return;
    L13:
        th = move-exception;
        throw th;
    }

    public final synchronized byte[] zzb(int r4) {
        monitor-enter(this);
        int r0 = 0;
    L18:
    L15:
        th = move-exception;
        throw th;
    L5:
        if (r0 >= this.zzc.size()) goto L12;
        byte[] r1 = (byte[]) this.zzc.get(r0);     // Catch: Throwable -> L15
        int r2 = r1.length;     // Catch: Throwable -> L15
        if (r2 >= r4) goto L8;
        r0 = r0 + 1;
        goto L18
    L8:
        this.zzd -= r2;     // Catch: Throwable -> L15
        this.zzc.remove(r0);     // Catch: Throwable -> L15
        this.zzb.remove(r1);     // Catch: Throwable -> L15
        monitor-exit(this);
        return r1;
    L12:
        byte[] r5 = new byte[r4];     // Catch: Throwable -> L15
        monitor-exit(this);
        return r5;
    }
}
