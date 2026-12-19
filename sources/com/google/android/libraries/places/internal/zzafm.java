package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzafm extends zzaeu {
    public static final /* synthetic */ int zzb = 0;
    private static final Logger zzc = null;
    private static final boolean zzd = false;
    zzafn zza;

    static {
        zzc = Logger.getLogger(zzafm.class.getName());
        zzd = zzait.zzx();
    }

    private zzafm() {
    }

    /* synthetic */ zzafm(zzafl r1) {
    }

    static /* bridge */ /* synthetic */ boolean zzC() {
        return zzd;
    }

    @Deprecated
    static int zzt(int r0, zzahh r1, zzahs r2) {
        int r3 = ((zzaer) r1).zzr(r2);
        int r4 = zzx(r0 << 3);
        return (r4 + r4) + r3;
    }

    public static int zzu(int r0) {
        if (r0 >= 0) goto L4;
        return 10;
    L4:
        return zzx(r0);
    }

    static int zzv(zzahh r0, zzahs r1) {
        int r2 = ((zzaer) r0).zzr(r1);
        return zzx(r2) + r2;
    }

    public static int zzw(String r1) {
        int r2 = zzaix.zzc(r1);     // Catch: zzaiw -> L4
    L6:
        return zzx(r2) + r2;
    L4:
        r2 = r1.getBytes(zzagi.zzb).length;
        goto L6
    }

    public static int zzx(int r1) {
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

    public static int zzy(long r7) {
        if (((-128) & r7) != 0) goto L6;
        return 1;
    L6:
        if (r7 >= 0) goto L10;
        return 10;
    L10:
        if (((-34359738368L) & r7) == 0) goto L12;
        int r0 = 6;
        r7 = r7 >>> 28;
    L14:
        if (((-2097152) & r7) == 0) goto L17;
        r7 = r7 >>> 14;
        r0 = r0 + 2;
    L17:
        if ((r7 & (-16384)) != 0) goto L19;
        return r0;
    L19:
        return r0 + 1;
    L12:
        r0 = 2;
        goto L14
    }

    public static zzafm zzz(byte[] r1, int r2, int r3) {
        return new zzafj(r1, 0, r3);
    }

    public final void zzA() {
        if (zza() != 0) goto L6;
        return;
    L6:
        throw new IllegalStateException("Did not write as much data as expected.");
    }

    final void zzB(String r7, zzaiw r8) throws IOException {
        zzc.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", r8);
        byte[] r9 = r7.getBytes(zzagi.zzb);
        int r10 = r9.length;     // Catch: IndexOutOfBoundsException -> L5
        zzq(r10);     // Catch: IndexOutOfBoundsException -> L5
        zzl(r9, 0, r10);     // Catch: IndexOutOfBoundsException -> L5
        return;
    L5:
        e = move-exception;
        throw new zzafk(e);
    }

    public abstract int zza();

    public abstract void zzb(byte r1) throws IOException;

    public abstract void zzd(int r1, boolean r2) throws IOException;

    public abstract void zze(int r1, zzafe r2) throws IOException;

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
