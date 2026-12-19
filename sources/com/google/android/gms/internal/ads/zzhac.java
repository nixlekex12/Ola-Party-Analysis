package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzhac implements Iterable<Byte>, Serializable {
    private static final Comparator zza = null;
    public static final zzhac zzb = null;
    private static final zzhab zzd = null;
    private int zzc;

    static {
        zzb = new zzgzy(zzhcb.zzd);
        int r0 = zzgzm.zza;
        zzd = new zzhab(null);
        zza = new zzgzs();
    }

    zzhac() {
    }

    private static zzhac zzc(Iterator r3, int r4) {
        if (r4 <= 0) goto L13;
        if (r4 == 1) goto L14;
        int r0 = r4 >>> 1;
        zzhac r1 = zzc(r3, r0);
        zzhac r5 = zzc(r3, r4 - r0);
        if ((Integer.MAX_VALUE - r1.zzd()) < r5.zzd()) goto L11;
        return zzhdy.zzD(r1, r5);
    L11:
        throw new IllegalArgumentException("ByteString would be too long: " + r1.zzd() + "+" + r5.zzd());
    L14:
        return (zzhac) r3.next();
    L13:
        throw new IllegalArgumentException(String.format("length (%s) must be >= 1", new Object[]{Integer.valueOf(r4)}));
    }

    static int zzq(int r3, int r4, int r5) {
        int r1 = r4 - r3;
        if ((((r3 | r4) | r1) | (r5 - r4)) >= 0) goto L12;
        if (r3 < 0) goto L11;
        if (r4 >= r3) goto L9;
        throw new IndexOutOfBoundsException("Beginning index larger than ending index: " + r3 + ", " + r4);
    L9:
        throw new IndexOutOfBoundsException("End index: " + r4 + " >= " + r5);
    L11:
        throw new IndexOutOfBoundsException("Beginning index: " + r3 + " < 0");
    L12:
        return r1;
    }

    public static zzgzz zzt() {
        return new zzgzz(TJ.FLAG_FORCESSE3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static zzhac zzu(Iterable r3) {
        if ((r3 instanceof Collection) == true) goto L8;
        Iterator r0 = r3.iterator();
        int r1 = 0;
    L6:
        if (r0.hasNext() == false) goto L9;
        r0.next();
        r1 = r1 + 1;
    L9:
        if (r1 != 0) goto L13;
        return zzb;
    L13:
        return zzc(r3.iterator(), r1);
    L8:
        r1 = r3.size();
        goto L9
    }

    public static zzhac zzv(byte[] r3, int r4, int r5) {
        zzq(r4, r4 + r5, r3.length);
        byte[] r1 = new byte[r5];
        System.arraycopy(r3, r4, r1, 0, r5);
        return new zzgzy(r1);
    }

    public static zzhac zzw(String r2) {
        return new zzgzy(r2.getBytes(zzhcb.zzb));
    }

    static void zzz(int r3, int r4) {
        if (((r4 - (r3 + 1)) | r3) >= 0) goto L9;
        if (r3 >= 0) goto L8;
        throw new ArrayIndexOutOfBoundsException("Index < 0: " + r3);
    L8:
        throw new ArrayIndexOutOfBoundsException("Index > length: " + r3 + ", " + r4);
    }

    public abstract boolean equals(Object r1);

    public final int hashCode() {
        int r0 = this.zzc;
        if (r0 != 0) goto L8;
        int r1 = zzd();
        r0 = zzi(r1, 0, r1);
        if (r0 != 0) goto L7;
        r0 = 1;
    L7:
        this.zzc = r0;
    L8:
        return r0;
    }

    @Override // java.lang.Iterable
    public /* bridge */ /* synthetic */ Iterator<Byte> iterator() {
        return zzs();
    }

    public final String toString() {
        Locale r0 = Locale.ROOT;
        Object[] r1 = new Object[3];
        r1[0] = Integer.toHexString(System.identityHashCode(this));
        r1[1] = Integer.valueOf(zzd());
        if (zzd() > 50) goto L5;
        String r2 = zzheo.zza(this);
    L6:
        r1[2] = r2;
        return String.format(r0, "<ByteString@%s size=%d contents=\"%s\">", r1);
    L5:
        r2 = zzheo.zza(zzk(0, 47)).concat("...");
        goto L6
    }

    @Deprecated
    public final void zzA(byte[] r3, int r4, int r5, int r6) {
        zzq(0, r6, zzd());
        zzq(r5, r5 + r6, r3.length);
        if (r6 <= 0) goto L6;
        zze(r3, 0, r5, r6);
        return;
    }

    public final byte[] zzB() {
        int r0 = zzd();
        if (r0 == 0) goto L5;
        byte[] r1 = new byte[r0];
        zze(r1, 0, 0, r0);
        return r1;
    L5:
        return zzhcb.zzd;
    }

    public abstract byte zza(int r1);

    abstract byte zzb(int r1);

    public abstract int zzd();

    protected abstract void zze(byte[] r1, int r2, int r3, int r4);

    protected abstract int zzf();

    protected abstract boolean zzh();

    protected abstract int zzi(int r1, int r2, int r3);

    protected abstract int zzj(int r1, int r2, int r3);

    public abstract zzhac zzk(int r1, int r2);

    public abstract zzham zzl();

    protected abstract String zzm(Charset r1);

    public abstract ByteBuffer zzn();

    abstract void zzo(zzgzq r1) throws IOException;

    public abstract boolean zzp();

    protected final int zzr() {
        return this.zzc;
    }

    public zzgzv zzs() {
        return new zzgzr(this);
    }

    public final String zzx(Charset r2) {
        if (zzd() != 0) goto L6;
        return "";
    L6:
        return zzm(r2);
    }

    public final String zzy() {
        return zzx(zzhcb.zzb);
    }
}
