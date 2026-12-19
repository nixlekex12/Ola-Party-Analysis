package com.google.android.gms.internal.ads;

import android.net.Uri;
import com.google.android.gms.common.util.Clock;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcfy extends zzcfp implements zzcdu {
    public static final /* synthetic */ int zzd = 0;
    private zzcdv zze;
    private String zzf;
    private boolean zzg;
    private boolean zzh;
    private zzcfh zzi;
    private long zzj;
    private long zzk;

    public zzcfy(zzcee r4, zzced r5) {
        super(r4);
        zzcgq r0 = new zzcgq(r4.getContext(), r5, (zzcee) this.zzc.get(), null);
        com.google.android.gms.ads.internal.util.client.zzm.zzi("ExoPlayerAdapter initialized.");
        this.zze = r0;
        r0.zzL(this);
    }

    protected static final String zzc(String r1) {
        return "cache:".concat(String.valueOf(com.google.android.gms.ads.internal.util.client.zzf.zzf(r1)));
    }

    private static String zzd(String r2, Exception r3) {
        return r2 + "/" + r3.getClass().getCanonicalName() + ":" + r3.getMessage();
    }

    private final void zzx(long r3) {
        com.google.android.gms.ads.internal.util.zzt.zza.postDelayed(new zzcfx(this), r3);
    }

    @Override // com.google.android.gms.internal.ads.zzcfp, com.google.android.gms.common.api.Releasable
    public final void release() {
        zzcdv r0 = this.zze;
        if (r0 == null) goto L6;
        r0.zzL(null);
        this.zze.zzH();
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzcdu
    public final void zzD(int r1, int r2) {
    }

    public final zzcdv zza() {
        monitor-enter(this);
        this.zzh = true;     // Catch: Throwable -> L8
        notify();     // Catch: Throwable -> L8
        monitor-exit(this);     // Catch: Throwable -> L8
        this.zze.zzL(null);
        zzcdv r0 = this.zze;
        this.zze = null;
        return r0;
    L8:
        th = move-exception;
        throw th;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v11, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22, types: [com.google.android.gms.internal.ads.zzcfp, com.google.android.gms.internal.ads.zzcfy] */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26, types: [com.google.android.gms.internal.ads.zzcfy] */
    /* JADX WARN: Type inference failed for: r2v30 */
    final /* synthetic */ void zzb() {
        String r13 = zzc(this.zzf);
        Object r17 = "error";
        zzbeg r0 = zzbep.zzx;     // Catch: Exception -> L88
        zzben r1 = com.google.android.gms.ads.internal.client.zzba.zzc();     // Catch: Exception -> L88
        long r2 = ((Long) r1.zza(r0)).longValue() * 1000;     // Catch: Exception -> L88
        long r11 = ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzw)).intValue();     // Catch: Exception -> L88
        zzcfy r3 = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzbR)).booleanValue();     // Catch: Exception -> L88
        monitor-enter(this);     // Catch: Exception -> L88
        int r5 = ((com.google.android.gms.ads.internal.zzu.zzB().currentTimeMillis() - this.zzj) > r2 ? 1 : ((com.google.android.gms.ads.internal.zzu.zzB().currentTimeMillis() - this.zzj) == r2 ? 0 : -1));
        if (r5 <= 0) goto L103;
        String r6 = r13;
        r3 = this;
    L78:
        th = th;
        r17 = "downloadTimeout";
    L84:
        monitor-exit(this);     // Catch: Throwable -> L80
        throw th;     // Catch: Exception -> L86
    L86:
        e = e;
    L90:
        String r4 = r17;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Failed to preload url " + r3.zzf + " Exception: " + e.getMessage());
        com.google.android.gms.ads.internal.zzu.zzo().zzv(e, "VideoStreamExoPlayerCache.preload");
        release();
        r3.zzg(r3.zzf, r6, r4, zzd(r4, e));
        zzcfy r7 = r3;
    L91:
        com.google.android.gms.ads.internal.zzu.zzy().zzc(r7.zzi);
        return;
    L77:
        throw new IOException("Timeout reached. Limit: " + r2 + " ms");     // Catch: Throwable -> L78
    L103:
        if (this.zzg == true) goto L71;
        if (this.zzh == false) goto L14;
        monitor-exit(this);     // Catch: Throwable -> L82
        r7 = this;
        goto L91
    L14:
        if (this.zze.zzV() == false) goto L67;
        long r9 = this.zze.zzz();     // Catch: Throwable -> L82
        if (r9 <= 0) goto L60;
        long r8 = this.zze.zzv();     // Catch: Throwable -> L82
        if (r8 != this.zzk) goto L21;
        long r10 = r8;
        String r31 = r13;
        r3 = this;
        long r12 = r9;
    L47:
        if (r10 < r12) goto L55;
        r3.zzj(r3.zzf, r31, r12);     // Catch: Throwable -> L80
    L51:
        monitor-exit(this);     // Catch: Throwable -> L80
        r7 = r3;
    L53:
        th = th;
    L54:
        r6 = r31;
        goto L84
    L55:
        long r14 = r3.zze.zzw();     // Catch: Throwable -> L80
        zzcfy r15 = r3;
        if (r14 < r11) goto L61;
        r15 = r3;
        if (r10 > 0) goto L51;
    L61:
        monitor-exit(this);     // Catch: Throwable -> L80
        r15.zzx(((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzy)).longValue());
        return;
    L21:
        if (r8 <= 0) goto L23;
        boolean r16 = true;
    L104:
        String r18 = this.zzf;     // Catch: Throwable -> L43
        if (r3 == 0) goto L28;
        long r20 = this.zze.zzA();     // Catch: Throwable -> L82
    L29:
        if (r3 == 0) goto L31;
        long r22 = this.zze.zzx();     // Catch: Throwable -> L82
    L32:
        if (r3 != 0) goto L34;
        long r24 = -1;
    L36:
        r31 = r13;
        zzo(r18, r13, r8, r9, r16, r20, r22, r24, zzcdv.zzs(), zzcdv.zzu());     // Catch: Throwable -> L41
        r3 = this;
        r10 = r8;
        r3.zzk = r10;     // Catch: Throwable -> L53
        r12 = r9;
        r3 = r3;
    L41:
        th = th;
        r3 = this;
        goto L54
    L34:
        r24 = this.zze.zzB();     // Catch: Throwable -> L82
        goto L36
    L31:
        r22 = -1;
        goto L32
    L28:
        r20 = -1;
    L43:
        th = th;
        r3 = this;
        r6 = r13;
        goto L84
    L23:
        r16 = false;
        goto L104
    L60:
        r15 = this;
        goto L61
    L67:
        throw new IOException("ExoPlayer was released during preloading.");     // Catch: Throwable -> L72
    L71:
        throw new IOException("Abort requested before buffering finished. ");     // Catch: Throwable -> L72
    L72:
        th = th;
        r17 = r1;
        r6 = r5;
    L82:
        th = th;
        r6 = r13;
        r3 = this;
    L80:
        th = th;
    L88:
        e = e;
        r6 = r13;
        r3 = this;
        goto L90
    }

    @Override // com.google.android.gms.internal.ads.zzcfp
    public final void zzf() {
        monitor-enter(this);
        this.zzg = true;     // Catch: Throwable -> L10
        notify();     // Catch: Throwable -> L10
        release();     // Catch: Throwable -> L10
        monitor-exit(this);     // Catch: Throwable -> L10
        String r0 = this.zzf;
        if (r0 == null) goto L15;
        String r1 = zzc(r0);
        zzg(this.zzf, r1, "externalAbort", "Programmatic precache abort.");
        return;
    L15:
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzcdu
    public final void zzi(final boolean r4, final long r5) {
        final zzcee r0 = (zzcee) this.zzc.get();
        if (r0 == null) goto L6;
        zzcci.zze.execute(new zzcfw(r0, r4, r5));
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzcdu
    public final void zzk(String r2, Exception r3) {
        com.google.android.gms.ads.internal.util.client.zzm.zzk("Precache error", r3);
        com.google.android.gms.ads.internal.zzu.zzo().zzv(r3, "VideoStreamExoPlayerCache.onError");
    }

    @Override // com.google.android.gms.internal.ads.zzcdu
    public final void zzl(String r2, Exception r3) {
        com.google.android.gms.ads.internal.util.client.zzm.zzk("Precache exception", r3);
        com.google.android.gms.ads.internal.zzu.zzo().zzv(r3, "VideoStreamExoPlayerCache.onException");
    }

    @Override // com.google.android.gms.internal.ads.zzcdu
    public final void zzm(int r1) {
    }

    @Override // com.google.android.gms.internal.ads.zzcfp
    public final void zzp(int r2) {
        this.zze.zzJ(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzcfp
    public final void zzq(int r2) {
        this.zze.zzK(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzcfp
    public final void zzr(int r2) {
        this.zze.zzM(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzcfp
    public final void zzs(int r2) {
        this.zze.zzN(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzcfp
    public final boolean zzt(String r3) {
        return zzu(r3, new String[]{r3});
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [com.google.android.gms.internal.ads.zzcee] */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r15v0, types: [com.google.android.gms.internal.ads.zzcfp, com.google.android.gms.internal.ads.zzcfy] */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [com.google.android.gms.internal.ads.zzcfy] */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r17v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18, types: [long] */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [com.google.android.gms.internal.ads.zzcfp] */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v11, types: [int] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    @Override // com.google.android.gms.internal.ads.zzcfp
    public final boolean zzu(String r46, String[] r47) {
        ?? r15 = this;
        ?? r13 = r46;
        r15.zzf = r13;
        ?? r17 = "error";
        String r14 = zzc(r46);
        Uri[] r1 = new Uri[r47.length];     // Catch: Exception -> L92
        int r2 = 0;
    L5:
        if (r2 >= r47.length) goto L7;
        r1[r2] = Uri.parse(r47[r2]);     // Catch: Exception -> L92
        r2 = r2 + 1;     // Catch: Exception -> L92
        goto L5
    L7:
        r15.zze.zzF(r1, r15.zzb);     // Catch: Exception -> L92
        ?? r0 = (zzcee) r15.zzc.get();     // Catch: Exception -> L92
        if (r0 == 0) goto L10;
        r0.zzt(r14, r15);     // Catch: Exception -> L92
    L10:
        Clock r3 = com.google.android.gms.ads.internal.zzu.zzB();     // Catch: Exception -> L92
        long r19 = r3.currentTimeMillis();     // Catch: Exception -> L92
        long r11 = ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzy)).longValue();     // Catch: Exception -> L92
        long r9 = ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzx)).longValue() * 1000;     // Catch: Exception -> L92
        long r6 = ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzw)).intValue();     // Catch: Exception -> L92
        boolean r21 = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzbR)).booleanValue();     // Catch: Exception -> L92
        ?? r4 = -1;
        long r7 = r6;
        r13 = r13;
        r15 = r15;
    L11:
        monitor-enter(this);     // Catch: Exception -> L92
    L86:
        th = th;
        ?? r8 = r13;
        String r10 = r14;
        ?? r5 = r15;
    L88:
        monitor-exit(this);     // Catch: Throwable -> L84
        throw th;     // Catch: Exception -> L90
    L90:
        e = e;
    L94:
        ?? r12 = r17;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Failed to preload url " + r8 + " Exception: " + e.getMessage());
        com.google.android.gms.ads.internal.zzu.zzo().zzv(e, "VideoStreamExoPlayerCache.preload");
        release();
        r5.zzg(r8, r10, r12, zzd(r12, e));
        return false;
    L13:
        if ((r3.currentTimeMillis() - r19) > r9) goto L81;
        if (r15.zzg == true) goto L77;
        if (r15.zzh == true) goto L18;
        if (r15.zze.zzV() == false) goto L73;
        long r16 = r15.zze.zzz();     // Catch: Throwable -> L86
        if (r16 <= 0) goto L63;
        long r27 = r15.zze.zzv();     // Catch: Throwable -> L86
        if (r27 != r4) goto L27;
        String r44 = r14;
        long r18 = r16;
        ?? r20 = r4;
        r8 = r7;
    L49:
        r5 = (r27 > r18 ? 1 : (r27 == r18 ? 0 : -1));
        if (r5 >= 0) goto L52;
        zzcfy r22 = this;
        r8 = r46;
        r10 = r44;
        if (r22.zze.zzw() >= r7) goto L59;
    L62:
        ?? r23 = r20;
        r5 = r22;
        long r38 = r7;
    L100:
        r5.wait(r11);     // Catch: InterruptedException -> L67 Throwable -> L84
        monitor-exit(this);     // Catch: Throwable -> L84
        r11 = r11;
        r15 = r5;
        r13 = r8;
        r14 = r10;
        r7 = r38;
        r9 = r9;
        r4 = r23;
        goto L11
    L82:
        th = th;
        r17 = r23;
    L69:
        throw new IOException("Wait interrupted.");     // Catch: Throwable -> L82
    L59:
        if (r27 <= 0) goto L62;
    L53:
        monitor-exit(this);     // Catch: Throwable -> L84
    L61:
        return true;
    L84:
        th = th;
        goto L88
    L52:
        zzj(r46, r44, r18);     // Catch: Throwable -> L84
        goto L53
    L27:
        if (r27 <= 0) goto L29;
        boolean r24 = true;
    L30:
        if (r21 == false) goto L32;
        long r29 = r15.zze.zzA();     // Catch: Throwable -> L86
    L33:
        if (r21 == false) goto L35;
        long r31 = r15.zze.zzx();     // Catch: Throwable -> L86
    L36:
        if (r21 == true) goto L38;
        long r33 = -1;
    L98:
        long r25 = r16;
        r44 = r14;
        zzo(r46, r14, r27, r25, r24, r29, r31, r33, zzcdv.zzs(), zzcdv.zzu());     // Catch: Throwable -> L44
        r20 = r27;
        r18 = r16;
        r8 = r25;
    L44:
        th = th;
        r5 = this;
        r8 = r46;
        r10 = r44;
    L46:
        th = th;
        r5 = this;
        r8 = r46;
        r10 = r14;
        goto L88
    L38:
        r33 = r15.zze.zzB();     // Catch: Throwable -> L86
        goto L98
    L35:
        r31 = -1;
        goto L36
    L32:
        r29 = -1;
        goto L33
    L29:
        r24 = false;
        goto L30
    L63:
        r38 = r7;
        r9 = r9;
        r8 = r13;
        r10 = r14;
        r5 = r15;
        r23 = r4;
        goto L100
    L73:
        throw new IOException("ExoPlayer was released during preloading.");     // Catch: Throwable -> L82
    L18:
        monitor-exit(this);     // Catch: Throwable -> L86
        goto L61
    L77:
        throw new IOException("Abort requested before buffering finished. ");     // Catch: Throwable -> L82
    L81:
        throw new IOException("Timeout reached. Limit: " + r9 + " ms");     // Catch: Throwable -> L82
    L92:
        e = e;
        r8 = r13;
        r10 = r14;
        r5 = r15;
        goto L94
    }

    @Override // com.google.android.gms.internal.ads.zzcdu
    public final void zzv() {
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Precache onRenderedFirstFrame");
    }

    @Override // com.google.android.gms.internal.ads.zzcfp
    public final boolean zzw(String r5, String[] r6, zzcfh r7) {
        this.zzf = r5;
        this.zzi = r7;
        String r8 = zzc(r5);
        Uri[] r1 = new Uri[r6.length];     // Catch: Exception -> L13
        int r2 = 0;
    L5:
        if (r2 >= r6.length) goto L7;
        r1[r2] = Uri.parse(r6[r2]);     // Catch: Exception -> L13
        r2 = r2 + 1;     // Catch: Exception -> L13
        goto L5
    L7:
        this.zze.zzF(r1, this.zzb);     // Catch: Exception -> L13
        zzcee r9 = (zzcee) this.zzc.get();     // Catch: Exception -> L13
        if (r9 == null) goto L10;
        r9.zzt(r8, this);     // Catch: Exception -> L13
    L10:
        this.zzj = com.google.android.gms.ads.internal.zzu.zzB().currentTimeMillis();     // Catch: Exception -> L13
        this.zzk = -1;     // Catch: Exception -> L13
        zzx(0);     // Catch: Exception -> L13
        return true;
    L13:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Failed to preload url " + r5 + " Exception: " + e.getMessage());
        com.google.android.gms.ads.internal.zzu.zzo().zzv(e, "VideoStreamExoPlayerCache.preload");
        release();
        zzg(r5, r8, "error", zzd("error", e));
        return false;
    }
}
