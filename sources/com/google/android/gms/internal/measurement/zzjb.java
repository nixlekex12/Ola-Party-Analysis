package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzjb implements Iterable, Serializable {
    private static final Comparator zza = null;
    public static final zzjb zzb = null;
    private static final zzja zzd = null;
    private int zzc;

    static {
        zzb = new zziy(zzkk.zzd);
        int r0 = zzin.zza;
        zzd = new zzja(null);
        zza = new zzit();
    }

    zzjb() {
    }

    static int zzj(int r3, int r4, int r5) {
        int r0 = r4 - r3;
        if ((((r3 | r4) | r0) | (r5 - r4)) >= 0) goto L12;
        if (r3 < 0) goto L11;
        if (r4 >= r3) goto L9;
        throw new IndexOutOfBoundsException("Beginning index larger than ending index: " + r3 + ", " + r4);
    L9:
        throw new IndexOutOfBoundsException("End index: " + r4 + " >= " + r5);
    L11:
        throw new IndexOutOfBoundsException("Beginning index: " + r3 + " < 0");
    L12:
        return r0;
    }

    public static zzjb zzl(byte[] r3, int r4, int r5) {
        zzj(r4, r4 + r5, r3.length);
        byte[] r1 = new byte[r5];
        System.arraycopy(r3, r4, r1, 0, r5);
        return new zziy(r1);
    }

    public static zzjb zzm(String r2) {
        return new zziy(r2.getBytes(zzkk.zzb));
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
        return new zzis(this);
    }

    public final String toString() {
        Locale r0 = Locale.ROOT;
        Object[] r1 = new Object[3];
        r1[0] = Integer.toHexString(System.identityHashCode(this));
        r1[1] = Integer.valueOf(zzd());
        if (zzd() > 50) goto L5;
        String r2 = zzmj.zza(this);
    L6:
        r1[2] = r2;
        return String.format(r0, "<ByteString@%s size=%d contents=\"%s\">", r1);
    L5:
        r2 = zzmj.zza(zzf(0, 47)).concat("...");
        goto L6
    }

    public abstract byte zza(int r1);

    abstract byte zzb(int r1);

    public abstract int zzd();

    protected abstract int zze(int r1, int r2, int r3);

    public abstract zzjb zzf(int r1, int r2);

    protected abstract String zzg(Charset r1);

    abstract void zzh(zzir r1) throws IOException;

    public abstract boolean zzi();

    protected final int zzk() {
        return this.zzc;
    }

    public final String zzn(Charset r2) {
        if (zzd() != 0) goto L6;
        return "";
    L6:
        return zzg(r2);
    }
}
