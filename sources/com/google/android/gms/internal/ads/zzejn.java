package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;

/* JADX INFO: loaded from: classes3.dex */
final class zzejn implements zzdjp {
    private final Context zza;
    private final VersionInfoParcel zzb;
    private final com.google.common.util.concurrent.m zzc;
    private final zzfgt zzd;
    private final zzchd zze;
    private final zzfho zzf;
    private final zzbls zzg;
    private final boolean zzh;
    private final zzegk zzi;

    zzejn(Context r1, VersionInfoParcel r2, com.google.common.util.concurrent.m r3, zzfgt r4, zzchd r5, zzfho r6, boolean r7, zzbls r8, zzegk r9) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
        this.zzf = r6;
        this.zzg = r8;
        this.zzh = r7;
        this.zzi = r9;
    }

    @Override // com.google.android.gms.internal.ads.zzdjp
    public final void zza(boolean r19, Context r20, zzczy r21) {
        zzdih r1 = (zzdih) zzgft.zzq(this.zzc);
        this.zze.zzaq(true);
        if (this.zzh == false) goto L5;
        boolean r6 = this.zzg.zze(false);
    L6:
        com.google.android.gms.ads.internal.zzu.zzp();
        Context r4 = this.zza;
        boolean r7 = this.zzh;
        boolean r8 = com.google.android.gms.ads.internal.util.zzt.zzI(r4);
        if (r7 == false) goto L9;
        boolean r9 = this.zzg.zzd();
    L11:
        if (this.zzh == false) goto L13;
        float r10 = this.zzg.zza();
    L14:
        boolean r5 = r6;
        float r11 = r10;
        com.google.android.gms.ads.internal.zzk r2 = new com.google.android.gms.ads.internal.zzk(r5, r8, r9, r11, -1, r19, this.zzd.zzP, false);
        if (r21 == null) goto L17;
        r21.zzf();
    L17:
        com.google.android.gms.ads.internal.zzu.zzi();
        zzdje r12 = r1.zzh();
        zzchd r13 = this.zze;
        zzfgt r3 = this.zzd;
        VersionInfoParcel r14 = this.zzb;
        int r15 = r3.zzR;
        String r16 = r3.zzC;
        zzfgy r17 = r3.zzt;
        String r18 = r17.zzb;
        String r110 = r17.zza;
        zzfho r22 = this.zzf;
        if (r3.zzaj == false) goto L20;
        zzegk r23 = this.zzi;
    L21:
        zzegk r111 = r23;
        com.google.android.gms.ads.internal.overlay.zzn.zza(r20, new AdOverlayInfoParcel(null, r12, null, r13, r15, r14, r16, r2, r18, r110, r22.zzf, r21, r111), true);
        return;
    L20:
        r23 = null;
        goto L21
    L13:
        r10 = 0.0f;
        goto L14
    L9:
        r9 = false;
        goto L11
    L5:
        r6 = false;
        goto L6
    }
}
