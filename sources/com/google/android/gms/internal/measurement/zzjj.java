package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzjj extends zzir {
    private static final Logger zzb = null;
    private static final boolean zzc = false;
    zzjk zza;

    static {
        zzb = Logger.getLogger(zzjj.class.getName());
        zzc = zzmv.zzx();
    }

    private zzjj() {
    }

    /* synthetic */ zzjj(zzji r1) {
    }

    public static int zzA(int r1) {
        if ((r1 & (-128)) != 0) goto L7;
        return 1;
    L7:
        if ((r1 & (-16384)) != 0) goto L11;
        return 2;
    L11:
        if (((-2097152) & r1) != 0) goto L15;
        return 3;
    L15:
        if ((r1 & (-268435456)) != 0) goto L18;
        return 4;
    L18:
        return 5;
    }

    public static int zzB(long r7) {
        if (((-128) & r7) != 0) goto L6;
        return 1;
    L6:
        if (r7 >= 0) goto L10;
        return 10;
    L10:
        if (((-34359738368L) & r7) == 0) goto L12;
        r7 = r7 >>> 28;
        int r0 = 6;
    L14:
        if (((-2097152) & r7) == 0) goto L17;
        r0 = r0 + 2;
        r7 = r7 >>> 14;
    L17:
        if ((r7 & (-16384)) != 0) goto L19;
        return r0;
    L19:
        return r0 + 1;
    L12:
        r0 = 2;
        goto L14
    }

    public static zzjj zzC(byte[] r3) {
        return new zzjg(r3, 0, r3.length);
    }

    static /* bridge */ /* synthetic */ boolean zzF() {
        return zzc;
    }

    public static int zzt(zzjb r1) {
        int r2 = r1.zzd();
        return zzA(r2) + r2;
    }

    @Deprecated
    static int zzu(int r2, zzlj r3, zzlu r4) {
        int r5 = zzA(r2 << 3);
        int r6 = r5 + r5;
        zzil r7 = (zzil) r3;
        int r0 = r7.zzbu();
        if (r0 != (-1)) goto L6;
        r0 = r4.zza(r7);
        r7.zzbx(r0);
    L6:
        return r6 + r0;
    }

    public static int zzv(int r0) {
        if (r0 >= 0) goto L4;
        return 10;
    L4:
        return zzA(r0);
    }

    public static int zzw(zzkp r1) {
        int r2 = r1.zza();
        return zzA(r2) + r2;
    }

    static int zzx(zzlj r2, zzlu r3) {
        zzil r4 = (zzil) r2;
        int r0 = r4.zzbu();
        if (r0 != (-1)) goto L6;
        r0 = r3.zza(r4);
        r4.zzbx(r0);
    L6:
        return zzA(r0) + r0;
    }

    public static int zzy(String r1) {
        int r2 = zzna.zzc(r1);     // Catch: zzmz -> L4
    L6:
        return zzA(r2) + r2;
    L4:
        r2 = r1.getBytes(zzkk.zzb).length;
        goto L6
    }

    public static int zzz(int r0) {
        return zzA(r0 << 3);
    }

    public final void zzD() {
        if (zza() != 0) goto L6;
        return;
    L6:
        throw new IllegalStateException("Did not write as much data as expected.");
    }

    final void zzE(String r7, zzmz r8) throws IOException {
        zzb.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", r8);
        byte[] r9 = r7.getBytes(zzkk.zzb);
        int r10 = r9.length;     // Catch: IndexOutOfBoundsException -> L5
        zzq(r10);     // Catch: IndexOutOfBoundsException -> L5
        zzl(r9, 0, r10);     // Catch: IndexOutOfBoundsException -> L5
        return;
    L5:
        e = move-exception;
        throw new zzjh(e);
    }

    public abstract int zza();

    public abstract void zzb(byte r1) throws IOException;

    public abstract void zzd(int r1, boolean r2) throws IOException;

    public abstract void zze(int r1, zzjb r2) throws IOException;

    public abstract void zzf(int r1, int r2) throws IOException;

    public abstract void zzg(int r1) throws IOException;

    public abstract void zzh(int r1, long r2) throws IOException;

    public abstract void zzi(long r1) throws IOException;

    public abstract void zzj(int r1, int r2) throws IOException;

    public abstract void zzk(int r1) throws IOException;

    public abstract void zzl(byte[] r1, int r2, int r3) throws IOException;

    public abstract void zzm(int r1, String r2) throws IOException;

    public abstract void zzo(int r1, int r2) throws IOException;

    public abstract void zzp(int r1, int r2) throws IOException;

    public abstract void zzq(int r1) throws IOException;

    public abstract void zzr(int r1, long r2) throws IOException;

    public abstract void zzs(long r1) throws IOException;
}
