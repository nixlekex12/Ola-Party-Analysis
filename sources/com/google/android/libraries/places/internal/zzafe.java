package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzafe implements Iterable, Serializable {
    private static final Comparator zza = null;
    public static final zzafe zzb = null;
    private static final zzafd zzd = null;
    private int zzc;

    static {
        zzb = new zzafb(zzagi.zzd);
        int r0 = zzaet.zza;
        zzd = new zzafd(null);
        zza = new zzaew();
    }

    zzafe() {
    }

    static int zzj(int r2, int r3, int r4) {
        if (((r4 - r3) | r3) < 0) goto L6;
        return r3;
    L6:
        throw new IndexOutOfBoundsException("End index: " + r3 + " >= " + r4);
    }

    public abstract boolean equals(Object r1);

    public final int hashCode() {
        int r0 = this.zzc;
        if (r0 != 0) goto L8;
        int r1 = zzd();
        r0 = zze(r1, 0, r1);
        if (r0 != 0) goto L7;
        r0 = 1;
    L7:
        this.zzc = r0;
    L8:
        return r0;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new zzaev(this);
    }

    public final String toString() {
        Locale r0 = Locale.ROOT;
        Object[] r1 = new Object[3];
        r1[0] = Integer.toHexString(System.identityHashCode(this));
        r1[1] = Integer.valueOf(zzd());
        if (zzd() > 50) goto L5;
        String r2 = zzaih.zza(this);
    L6:
        r1[2] = r2;
        return String.format(r0, "<ByteString@%s size=%d contents=\"%s\">", r1);
    L5:
        r2 = zzaih.zza(zzf(0, 47)).concat("...");
        goto L6
    }

    public abstract byte zza(int r1);

    abstract byte zzb(int r1);

    public abstract int zzd();

    protected abstract int zze(int r1, int r2, int r3);

    public abstract zzafe zzf(int r1, int r2);

    protected abstract String zzg(Charset r1);

    abstract void zzh(zzaeu r1) throws IOException;

    public abstract boolean zzi();

    protected final int zzk() {
        return this.zzc;
    }

    public final String zzl(Charset r2) {
        if (zzd() != 0) goto L6;
        return "";
    L6:
        return zzg(r2);
    }
}
