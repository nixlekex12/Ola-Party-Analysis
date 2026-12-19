package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzhat extends zzgzq {
    private static final Logger zza = null;
    private static final boolean zzb = false;
    public static final /* synthetic */ int zzf = 0;
    zzhau zze;

    static {
        zza = Logger.getLogger(zzhat.class.getName());
        zzb = zzhfa.zzA();
    }

    private zzhat() {
        throw null;
    }

    /* synthetic */ zzhat(zzhas r1) {
    }

    static int zzA(zzhde r0, zzhdz r1) {
        int r2 = ((zzgzi) r0).zzaM(r1);
        return zzD(r2) + r2;
    }

    static int zzB(int r1) {
        if (r1 <= 4096) goto L5;
        return 4096;
    L5:
        return r1;
    }

    public static int zzC(String r1) {
        int r2 = zzhff.zze(r1);     // Catch: zzhfe -> L4
    L6:
        return zzD(r2) + r2;
    L4:
        r2 = r1.getBytes(zzhcb.zzb).length;
        goto L6
    }

    public static int zzD(int r0) {
        return (352 - (Integer.numberOfLeadingZeros(r0) * 9)) >>> 6;
    }

    public static int zzE(long r0) {
        return (640 - (Long.numberOfLeadingZeros(r0) * 9)) >>> 6;
    }

    public static zzhat zzF(byte[] r1, int r2, int r3) {
        return new zzhap(r1, 0, r3);
    }

    static /* bridge */ /* synthetic */ boolean zzI() {
        return zzb;
    }

    @Deprecated
    static int zzy(int r0, zzhde r1, zzhdz r2) {
        int r3 = zzD(r0 << 3);
        return (r3 + r3) + ((zzgzi) r1).zzaM(r2);
    }

    public static int zzz(zzhde r1) {
        int r2 = r1.zzaY();
        return zzD(r2) + r2;
    }

    public final void zzG() {
        if (zzb() != 0) goto L6;
        return;
    L6:
        throw new IllegalStateException("Did not write as much data as expected.");
    }

    final void zzH(String r7, zzhfe r8) throws IOException {
        zza.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", r8);
        byte[] r9 = r7.getBytes(zzhcb.zzb);
        int r10 = r9.length;     // Catch: IndexOutOfBoundsException -> L5
        zzu(r10);     // Catch: IndexOutOfBoundsException -> L5
        zza(r9, 0, r10);     // Catch: IndexOutOfBoundsException -> L5
        return;
    L5:
        e = move-exception;
        throw new zzhaq(e);
    }

    public abstract void zzL() throws IOException;

    public abstract void zzM(byte r1) throws IOException;

    public abstract void zzN(int r1, boolean r2) throws IOException;

    public abstract void zzO(int r1, zzhac r2) throws IOException;

    @Override // com.google.android.gms.internal.ads.zzgzq
    public abstract void zza(byte[] r1, int r2, int r3) throws IOException;

    public abstract int zzb();

    public abstract void zzh(int r1, int r2) throws IOException;

    public abstract void zzi(int r1) throws IOException;

    public abstract void zzj(int r1, long r2) throws IOException;

    public abstract void zzk(long r1) throws IOException;

    public abstract void zzl(int r1, int r2) throws IOException;

    public abstract void zzm(int r1) throws IOException;

    abstract void zzn(int r1, zzhde r2, zzhdz r3) throws IOException;

    public abstract void zzo(int r1, zzhde r2) throws IOException;

    public abstract void zzp(int r1, zzhac r2) throws IOException;

    public abstract void zzq(int r1, String r2) throws IOException;

    public abstract void zzs(int r1, int r2) throws IOException;

    public abstract void zzt(int r1, int r2) throws IOException;

    public abstract void zzu(int r1) throws IOException;

    public abstract void zzv(int r1, long r2) throws IOException;

    public abstract void zzw(long r1) throws IOException;
}
