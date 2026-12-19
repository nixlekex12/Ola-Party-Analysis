package com.google.android.gms.internal.ads;

import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgzz extends OutputStream {
    private static final byte[] zza = null;
    private final int zzb;
    private final ArrayList zzc;
    private int zzd;
    private byte[] zze;
    private int zzf;

    static {
        zza = new byte[0];
    }

    zzgzz(int r2) {
        this.zzb = TJ.FLAG_FORCESSE3;
        this.zzc = new ArrayList();
        this.zze = new byte[TJ.FLAG_FORCESSE3];
    }

    private final void zzd(int r3) {
        zzgzy r0 = new zzgzy(this.zze);
        this.zzc.add(r0);
        int r1 = this.zzd + this.zze.length;
        this.zzd = r1;
        this.zze = new byte[Math.max(this.zzb, Math.max(r3, r1 >>> 1))];
        this.zzf = 0;
    }

    public final String toString() {
        return String.format("<ByteString.Output@%s size=%d>", new Object[]{Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(zza())});
    }

    @Override // java.io.OutputStream
    public final synchronized void write(int r4) {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.zzf != this.zze.length) goto L6;
        zzd(1);     // Catch: Throwable -> L9
    L6:
        byte[] r0 = this.zze;     // Catch: Throwable -> L9
        int r1 = this.zzf;     // Catch: Throwable -> L9
        this.zzf = r1 + 1;     // Catch: Throwable -> L9
        r0[r1] = (byte) r4;     // Catch: Throwable -> L9
        monitor-exit(this);
    }

    @Override // java.io.OutputStream
    public final synchronized void write(byte[] r4, int r5, int r6) {
        monitor-enter(this);
        byte[] r0 = this.zze;     // Catch: Throwable -> L11
        int r1 = r0.length;     // Catch: Throwable -> L11
        int r2 = this.zzf;     // Catch: Throwable -> L11
        int r3 = r1 - r2;     // Catch: Throwable -> L11
        if (r6 > r3) goto L8;
        System.arraycopy(r4, r5, r0, r2, r6);     // Catch: Throwable -> L11
        this.zzf += r6;     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L8:
        System.arraycopy(r4, r5, r0, r2, r3);     // Catch: Throwable -> L11
        int r7 = r6 - r3;     // Catch: Throwable -> L11
        zzd(r7);     // Catch: Throwable -> L11
        System.arraycopy(r4, r5 + r3, this.zze, 0, r7);     // Catch: Throwable -> L11
        this.zzf = r7;     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L11:
        th = move-exception;
        throw th;
    }

    public final synchronized int zza() {
        monitor-enter(this);
        int r0 = this.zzd + this.zzf;
        monitor-exit(this);
        return r0;
    L7:
        th = move-exception;
        throw th;
    }

    public final synchronized zzhac zzb() {
        monitor-enter(this);
        int r0 = this.zzf;     // Catch: Throwable -> L11
        byte[] r1 = this.zze;     // Catch: Throwable -> L11
        if (r0 >= r1.length) goto L7;
        if (r0 <= 0) goto L8;
        this.zzc.add(new zzgzy(Arrays.copyOf(r1, r0)));     // Catch: Throwable -> L11
    L8:
        this.zzd += this.zzf;     // Catch: Throwable -> L11
        this.zzf = 0;     // Catch: Throwable -> L11
        zzhac r2 = zzhac.zzu(this.zzc);     // Catch: Throwable -> L11
        monitor-exit(this);
        return r2;
    L7:
        this.zzc.add(new zzgzy(this.zze));     // Catch: Throwable -> L11
        this.zze = zza;     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzc() {
        monitor-enter(this);
        this.zzc.clear();     // Catch: Throwable -> L6
        this.zzd = 0;     // Catch: Throwable -> L6
        this.zzf = 0;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
