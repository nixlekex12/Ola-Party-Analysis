package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import android.os.HandlerThread;
import android.os.Trace;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzsz implements zztl {
    private final zzfyw zzb;
    private final zzfyw zzc;
    private boolean zzd;

    public zzsz(int r3) {
        zzsx r0 = new zzsx(r3);
        zzsy r1 = new zzsy(r3);
        this.zzb = r0;
        this.zzc = r1;
        this.zzd = true;
    }

    static /* synthetic */ HandlerThread zza(int r3) {
        return new com.yy.base.taskexecutor.hook.b(zztb.zzd(r3), "\u200bcom.google.android.gms.internal.ads.zzsz", "com.google.android.gms.internal.ads.zzsz#zza");
    }

    static /* synthetic */ HandlerThread zzb(int r3) {
        return new com.yy.base.taskexecutor.hook.b(zztb.zze(r3), "\u200bcom.google.android.gms.internal.ads.zzsz", "com.google.android.gms.internal.ads.zzsz#zzb");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.google.android.gms.internal.ads.zzta] */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.google.android.gms.internal.ads.zztb] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    public final zztb zzc(zztk r7) throws IOException {
        String r0 = r7.zza.zza;
        ?? r1 = 0;
        r1 = 0;
        Trace.beginSection("createCodec:" + r0);     // Catch: Exception -> L22
        MediaCodec r2 = MediaCodec.createByCodecName(r0);     // Catch: Exception -> L22
    L20:
        e = e;
    L24:
        if (r1 != 0) goto L27;
        if (r2 == null) goto L28;
        r2.release();
    L28:
        throw e;
    L27:
        r1.zzl();
        goto L28
    L5:
        if (this.zzd == false) goto L14;
        zzan r3 = r7.zzc;     // Catch: Exception -> L20
        int r4 = zzgd.zza;     // Catch: Exception -> L20
        if (r4 < 34) goto L14;
        if (r4 < 35) goto L12;
    L13:
        zztn r5 = new zzum(r2);     // Catch: Exception -> L20
        int r6 = 4;
    L15:
        zztb r8 = new zztb(r2, zza(((zzsx) this.zzb).zza), r5, r1);     // Catch: Exception -> L20
        Trace.endSection();     // Catch: Exception -> L18
        zztb.zzh(r8, r7.zzb, r7.zzd, null, r6);     // Catch: Exception -> L18
        return r8;
    L18:
        e = e;
        r1 = r8;
        goto L24
    L12:
        if (zzcg.zzh(r3.zzn) == true) goto L13;
    L14:
        r5 = new zztf(r2, zzb(((zzsy) this.zzc).zza));     // Catch: Exception -> L20
        r6 = 0;
    L22:
        e = e;
        r2 = null;
        goto L24
    }

    @Override // com.google.android.gms.internal.ads.zztl
    public final /* bridge */ /* synthetic */ zztm zzd(zztk r1) throws IOException {
        throw null;
    }

    public final void zze(boolean r1) {
        this.zzd = true;
    }
}
