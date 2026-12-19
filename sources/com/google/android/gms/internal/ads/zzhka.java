package com.google.android.gms.internal.ads;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
public class zzhka implements Iterator, Closeable, zzass {
    private static final zzasr zza = null;
    private static final zzhkh zzb = null;
    protected zzaso zzc;
    protected zzhkb zzd;
    zzasr zze;
    long zzf;
    long zzg;
    private final List zzh;

    static {
        zza = new zzhjz("eof ");
        zzb = zzhkh.zzb(zzhka.class);
    }

    public zzhka() {
        this.zzh = new ArrayList();
    }

    public void close() throws IOException {
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        zzasr r0 = this.zze;
        if (r0 != zza) goto L6;
        return false;
    L6:
        if (r0 == null) goto L12;
        return true;
    L12:
        this.zze = zzd();     // Catch: NoSuchElementException -> L10
        return true;
    L10:
        this.zze = zza;
        return false;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return zzd();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append(getClass().getSimpleName());
        r0.append("[");
        int r1 = 0;
    L4:
        if (r1 >= this.zzh.size()) goto L8;
        if (r1 <= 0) goto L7;
        r0.append(";");
    L7:
        r0.append(((zzasr) this.zzh.get(r1)).toString());
        r1 = r1 + 1;
        goto L4
    L8:
        r0.append("]");
        return r0.toString();
    }

    public final zzasr zzd() {
        zzasr r0 = this.zze;
        if (r0 != null) goto L5;
    L9:
        zzhkb r1 = this.zzd;
        if (r1 != null) goto L12;
    L24:
        this.zze = zza;
        throw new NoSuchElementException();
    L12:
        if (this.zzf >= this.zzg) goto L24;
        monitor-enter(r1);     // Catch: IOException -> L20 EOFException -> L22
        this.zzd.zze(this.zzf);     // Catch: Throwable -> L17
        zzasr r2 = this.zzc.zzb(this.zzd, this);     // Catch: Throwable -> L17
        this.zzf = this.zzd.zzb();     // Catch: Throwable -> L17
        monitor-exit(r1);     // Catch: Throwable -> L17
        return r2;
    L17:
        th = move-exception;
        throw th;     // Catch: IOException -> L20 EOFException -> L22
    L23:
        throw new NoSuchElementException();
    L21:
        throw new NoSuchElementException();
    L5:
        if (r0 == zza) goto L9;
        this.zze = null;
        return r0;
    }

    public final List zze() {
        if (this.zzd == null) goto L9;
        if (this.zze == zza) goto L9;
        return new zzhkg(this.zzh, this);
    L9:
        return this.zzh;
    }

    public final void zzf(zzhkb r3, long r4, zzaso r6) throws IOException {
        this.zzd = r3;
        this.zzf = r3.zzb();
        r3.zze(r3.zzb() + r4);
        this.zzg = r3.zzb();
        this.zzc = r6;
    }
}
