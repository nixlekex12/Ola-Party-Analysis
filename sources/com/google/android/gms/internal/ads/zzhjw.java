package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzhjw implements zzasr {
    private static final zzhkh zza = null;
    protected final String zzb;
    boolean zzc;
    boolean zzd;
    long zze;
    long zzf;
    zzhkb zzg;
    private zzass zzh;
    private ByteBuffer zzi;
    private ByteBuffer zzj;

    static {
        zza = zzhkh.zzb(zzhjw.class);
    }

    protected zzhjw(String r3) {
        this.zzf = -1;
        this.zzb = r3;
        this.zzd = true;
        this.zzc = true;
    }

    private final synchronized void zzd() {
        monitor-enter(this);
    L19:
        th = move-exception;
        throw th;
    L4:
        if (this.zzd == false) goto L23;
        monitor-exit(this);
        return;
    L23:
        zzhkh r0 = zza;     // Catch: IOException -> L14 Throwable -> L19
        String r2 = this.zzb;     // Catch: IOException -> L14 Throwable -> L19
        if (r2.length() == 0) goto L8;
        String r1 = "mem mapping ".concat(r2);     // Catch: IOException -> L14 Throwable -> L19
    L9:
        r0.zza(r1);     // Catch: IOException -> L14 Throwable -> L19
        this.zzi = this.zzg.zzd(this.zze, this.zzf);     // Catch: IOException -> L14 Throwable -> L19
    L11:
        this.zzd = true;     // Catch: Throwable -> L19
        monitor-exit(this);
        return;
    L8:
        r1 = new String("mem mapping ");     // Catch: IOException -> L14 Throwable -> L19
    L14:
        e = move-exception;
        throw new RuntimeException(e);     // Catch: Throwable -> L19
    }

    @Override // com.google.android.gms.internal.ads.zzasr
    public final String zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzasr
    public final void zzb(zzhkb r3, ByteBuffer r4, long r5, zzaso r7) throws IOException {
        this.zze = r3.zzb();
        r4.remaining();
        this.zzf = r5;
        this.zzg = r3;
        r3.zze(r3.zzb() + r5);
        this.zzd = false;
        this.zzc = false;
        zzg();
    }

    @Override // com.google.android.gms.internal.ads.zzasr
    public final void zzc(zzass r1) {
        this.zzh = r1;
    }

    protected abstract void zzf(ByteBuffer r1);

    public final synchronized void zzg() {
        monitor-enter(this);
        zzd();     // Catch: Throwable -> L17
        zzhkh r0 = zza;     // Catch: Throwable -> L17
        String r2 = this.zzb;     // Catch: Throwable -> L17
        if (r2.length() == 0) goto L6;
        String r1 = "parsing details of ".concat(r2);     // Catch: Throwable -> L17
    L7:
        r0.zza(r1);     // Catch: Throwable -> L17
        ByteBuffer r3 = this.zzi;     // Catch: Throwable -> L17
        if (r3 == null) goto L15;
        this.zzc = true;     // Catch: Throwable -> L17
        r3.rewind();     // Catch: Throwable -> L17
        zzf(r3);     // Catch: Throwable -> L17
        if (r3.remaining() <= 0) goto L12;
        this.zzj = r3.slice();     // Catch: Throwable -> L17
    L12:
        this.zzi = null;     // Catch: Throwable -> L17
        monitor-exit(this);
        return;
    L15:
        monitor-exit(this);
        return;
    L6:
        r1 = new String("parsing details of ");     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        throw th;
    }
}
