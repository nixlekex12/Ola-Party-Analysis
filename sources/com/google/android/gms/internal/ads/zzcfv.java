package com.google.android.gms.internal.ads;

import android.net.Uri;
import com.google.android.gms.common.util.Clock;
import java.io.IOException;
import java.nio.ByteBuffer;
import okio.Segment;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcfv extends zzcfp implements zzie {
    private String zzd;
    private final zzced zze;
    private boolean zzf;
    private final zzcfu zzg;
    private final zzcfa zzh;
    private ByteBuffer zzi;
    private boolean zzj;
    private final Object zzk;
    private final String zzl;
    private final int zzm;
    private boolean zzn;

    public zzcfv(zzcee r2, zzced r3) {
        super(r2);
        this.zze = r3;
        this.zzg = new zzcfu();
        this.zzh = new zzcfa();
        this.zzk = new Object();
        if (r2 == null) goto L5;
        String r4 = r2.zzr();
    L6:
        this.zzl = (String) zzfyb.zzd(r4).zzb("");
        if (r2 == null) goto L9;
        int r5 = r2.zzf();
    L10:
        this.zzm = r5;
        return;
    L9:
        r5 = 0;
        goto L10
    L5:
        r4 = null;
        goto L6
    }

    protected static final String zzm(String r1) {
        return "cache:".concat(String.valueOf(com.google.android.gms.ads.internal.util.client.zzf.zzf(r1)));
    }

    private final void zzv() {
        int r6 = (int) this.zzg.zza();
        int r1 = (int) this.zzh.zza(this.zzi);
        int r5 = this.zzi.position();
        int r0 = Math.round(r1 * (r5 / r6));
        int r12 = zzcdv.zzs();
        int r13 = zzcdv.zzu();
        String r3 = this.zzd;
        String r4 = zzm(r3);
        long r7 = r0;
        if (r0 <= 0) goto L5;
        boolean r11 = true;
    L6:
        zzn(r3, r4, r5, r6, r7, r1, r11, r12, r13);
        return;
    L5:
        r11 = false;
        goto L6
    }

    @Override // com.google.android.gms.internal.ads.zzie
    public final void zza(zzhb r1, zzhh r2, boolean r3, int r4) {
    }

    @Override // com.google.android.gms.internal.ads.zzie
    public final void zzb(zzhb r1, zzhh r2, boolean r3) {
    }

    @Override // com.google.android.gms.internal.ads.zzie
    public final void zzc(zzhb r1, zzhh r2, boolean r3) {
    }

    @Override // com.google.android.gms.internal.ads.zzie
    public final void zzd(zzhb r1, zzhh r2, boolean r3) {
        if ((r1 instanceof zzhp) == false) goto L6;
        this.zzg.zzb((zzhp) r1);
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzcfp
    public final void zzf() {
        this.zzf = true;
    }

    public final String zzi() {
        return this.zzd;
    }

    public final ByteBuffer zzk() {
        Object r0 = this.zzk;
        monitor-enter(r0);
        ByteBuffer r1 = this.zzi;     // Catch: Throwable -> L13
        if (r1 != null) goto L7;
    L9:
        this.zzf = true;     // Catch: Throwable -> L13
        monitor-exit(r0);     // Catch: Throwable -> L13
        return this.zzi;
    L7:
        if (this.zzj == true) goto L9;
        r1.flip();     // Catch: Throwable -> L13
        this.zzj = true;     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        throw th;
    }

    public final boolean zzl() {
        return this.zzn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:? -> B:45:0x0149). Please report as a decompilation issue!!! */
    @Override // com.google.android.gms.internal.ads.zzcfp
    public final boolean zzt(String r22) {
        this.zzd = r22;
        String r3 = "error";
        String r4 = zzm(r22);
        int r5 = 0;
        zzhk r0 = new zzhk();     // Catch: Exception -> L51
        r0.zzf(this.zzb);     // Catch: Exception -> L51
        r0.zzc(this.zze.zzd);     // Catch: Exception -> L51
        r0.zzd(this.zze.zzf);     // Catch: Exception -> L51
        r0.zzb(true);     // Catch: Exception -> L51
        r0.zze(this);     // Catch: Exception -> L51
        zzhb r9 = r0.zzg();     // Catch: Exception -> L51
        if (this.zze.zzj == false) goto L6;
        r9 = new zzcey(this.zza, r9, this.zzl, this.zzm, null, null);     // Catch: Exception -> L51
    L6:
        r9.zzb(new zzhh(Uri.parse(r22), 0, -1, null));     // Catch: Exception -> L51
        zzcee r1 = (zzcee) this.zzc.get();     // Catch: Exception -> L51
        if (r1 == null) goto L9;
        r1.zzt(r4, this);     // Catch: Exception -> L51
    L9:
        Clock r2 = com.google.android.gms.ads.internal.zzu.zzB();     // Catch: Exception -> L51
        long r7 = r2.currentTimeMillis();     // Catch: Exception -> L51
        long r10 = ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzy)).longValue();     // Catch: Exception -> L51
        long r12 = ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzx)).longValue();     // Catch: Exception -> L51
        this.zzi = ByteBuffer.allocate(this.zze.zzc);     // Catch: Exception -> L51
        int r14 = Segment.SIZE;
        byte[] r15 = new byte[Segment.SIZE];     // Catch: Exception -> L51
        long r16 = r7;
    L10:
        int r6 = r9.zza(r15, r5, Math.min(this.zzi.remaining(), r14));     // Catch: Exception -> L51
        if (r6 == (-1)) goto L12;
        Object r17 = this.zzk;     // Catch: Exception -> L51
        monitor-enter(r17);     // Catch: Exception -> L51
    L47:
        th = th;
    L49:
        monitor-exit(r17);     // Catch: Throwable -> L45
        throw th;     // Catch: Exception -> L43
    L45:
        th = th;
        goto L49
    L17:
        if (this.zzf == true) goto L22;
        this.zzi.put(r15, 0, r6);     // Catch: Throwable -> L45
    L22:
        monitor-exit(r17);     // Catch: Throwable -> L45
    L43:
        e = e;
    L53:
        String r8 = r3;
    L54:
        String r11 = e.getClass().getCanonicalName() + ":" + e.getMessage();
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Failed to preload url " + r22 + " Exception: " + r11);
        zzg(r22, r4, r8, r11);
        return false;
    L24:
        if (this.zzi.remaining() <= 0) goto L25;
        r8 = 1;
        if (this.zzf == true) goto L42;
        long r13 = r2.currentTimeMillis();     // Catch: Exception -> L43
        if ((r13 - r16) < r10) goto L33;
        zzv();     // Catch: Exception -> L43
        r16 = r13;
    L33:
        if ((r13 - r7) > (1000 * r12)) goto L37;
        r3 = r3;
        r5 = 0;
        r14 = Segment.SIZE;
        goto L10
    L37:
        throw new IOException("Timeout exceeded. Limit: " + r12 + " sec");     // Catch: Exception -> L38
    L42:
        throw new IOException("Precache abort at " + this.zzi.limit() + " bytes");     // Catch: Exception -> L38
    L38:
        e = e;
        goto L54
    L25:
        zzv();     // Catch: Exception -> L43
    L26:
        return true;
    L12:
        this.zzn = true;     // Catch: Exception -> L51
        zzj(r22, r4, (int) this.zzh.zza(this.zzi));     // Catch: Exception -> L51
    L51:
        e = e;
        r3 = r3;
        goto L53
    }
}
