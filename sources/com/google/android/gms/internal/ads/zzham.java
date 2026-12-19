package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.InputStream;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzham {
    public static final /* synthetic */ int zzd = 0;
    private static volatile int zze = 100;
    int zza;
    final int zzb;
    zzhan zzc;

    static {
    }

    /* synthetic */ zzham(zzhal r1) {
        this.zzb = zze;
    }

    public static int zzF(int r1) {
        int r0 = r1 & 1;
        return (r1 >>> 1) ^ (-r0);
    }

    public static int zzG(int r3, InputStream r4) throws IOException {
        if ((r3 & TJ.FLAG_FORCESSE3) != 0) goto L5;
        return r3;
    L5:
        int r5 = r3 & 127;
        int r0 = 7;
    L7:
        if (r0 >= 32) goto L17;
        int r1 = r4.read();
        if (r1 == (-1)) goto L15;
        r5 = r5 | ((r1 & 127) << r0);
        if ((r1 & TJ.FLAG_FORCESSE3) == 0) goto L12;
        r0 = r0 + 7;
        goto L7
    L12:
        return r5;
    L15:
        throw zzhcd.zzj();
    L17:
        if (r0 >= 64) goto L27;
        int r2 = r4.read();
        if (r2 == (-1)) goto L25;
        if ((r2 & TJ.FLAG_FORCESSE3) == 0) goto L22;
        r0 = r0 + 7;
        goto L17
    L22:
        return r5;
    L25:
        throw zzhcd.zzj();
    L27:
        throw zzhcd.zze();
    }

    public static long zzH(long r3) {
        long r0 = 1 & r3;
        return (r3 >>> 1) ^ (-r0);
    }

    public static zzham zzI(InputStream r2, int r3) {
        if (r2 != null) goto L6;
        byte[] r4 = zzhcb.zzd;
        int r5 = r4.length;
        return zzJ(r4, 0, 0, false);
    L6:
        return new zzhai(r2, 4096, null);
    }

    static zzham zzJ(byte[] r7, int r8, int r9, boolean r10) {
        zzhae r6 = new zzhae(r7, r8, r9, r10, null);
        r6.zze(r9);     // Catch: zzhcd -> L5
        return r6;
    L5:
        e = move-exception;
        throw new IllegalArgumentException(e);
    }

    public abstract void zzA(int r1);

    public abstract boolean zzC() throws IOException;

    public abstract boolean zzD() throws IOException;

    public abstract boolean zzE(int r1) throws IOException;

    public abstract double zzb() throws IOException;

    public abstract float zzc() throws IOException;

    public abstract int zzd();

    public abstract int zze(int r1) throws zzhcd;

    public abstract int zzf() throws IOException;

    public abstract int zzg() throws IOException;

    public abstract int zzh() throws IOException;

    public abstract int zzk() throws IOException;

    public abstract int zzl() throws IOException;

    public abstract int zzm() throws IOException;

    public abstract int zzn() throws IOException;

    public abstract long zzo() throws IOException;

    public abstract long zzp() throws IOException;

    public abstract long zzt() throws IOException;

    public abstract long zzu() throws IOException;

    public abstract long zzv() throws IOException;

    public abstract zzhac zzw() throws IOException;

    public abstract String zzx() throws IOException;

    public abstract String zzy() throws IOException;

    public abstract void zzz(int r1) throws zzhcd;
}
