package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;

/* JADX INFO: loaded from: classes3.dex */
final class zzehy implements zzdjp {
    private final VersionInfoParcel zza;
    private final com.google.common.util.concurrent.m zzb;
    private final zzfgt zzc;
    private final zzchd zzd;
    private final zzfho zze;
    private final zzbls zzf;
    private final boolean zzg;
    private final zzegk zzh;

    zzehy(VersionInfoParcel r1, com.google.common.util.concurrent.m r2, zzfgt r3, zzchd r4, zzfho r5, boolean r6, zzbls r7, zzegk r8) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
        this.zzg = r6;
        this.zzf = r7;
        this.zzh = r8;
    }

    @Override // com.google.android.gms.internal.ads.zzdjp
    public final void zza(boolean r19, Context r20, zzczy r21) {
        zzcrq r1 = (zzcrq) zzgft.zzq(this.zzb);
        this.zzd.zzaq(true);
        if (this.zzg == false) goto L5;
        boolean r5 = this.zzf.zze(true);
    L6:
        boolean r4 = this.zzg;
        if (r4 == false) goto L9;
        boolean r7 = this.zzf.zzd();
    L10:
        if (r4 == false) goto L12;
        float r8 = this.zzf.zza();
    L13:
        com.google.android.gms.ads.internal.zzk r2 = new com.google.android.gms.ads.internal.zzk(r5, true, r7, r8, -1, r19, this.zzc.zzP, false);
        if (r21 == null) goto L16;
        r21.zzf();
    L16:
        com.google.android.gms.ads.internal.zzu.zzi();
        zzdje r6 = r1.zzg();
        zzchd r9 = this.zzd;
        int r3 = this.zzc.zzR;
        if (r3 == (-1)) goto L19;
    L18:
        int r10 = r3;
    L28:
        VersionInfoParcel r11 = this.zza;
        zzfgt r12 = this.zzc;
        String r13 = r12.zzC;
        zzfgy r14 = r12.zzt;
        String r15 = r14.zzb;
        String r16 = r14.zza;
        zzfho r17 = this.zze;
        if (r12.zzaj == false) goto L31;
        zzegk r18 = this.zzh;
    L32:
        zzegk r110 = r18;
        com.google.android.gms.ads.internal.overlay.zzn.zza(r20, new AdOverlayInfoParcel(null, r6, null, r9, r10, r11, r13, r2, r15, r16, r17.zzf, r21, r110), true);
        return;
    L31:
        r18 = null;
        goto L32
    L19:
        com.google.android.gms.ads.internal.client.zzw r22 = this.zze.zzj;
        if (r22 == null) goto L27;
        int r23 = r22.zza;
        if (r23 != 1) goto L25;
        r10 = 7;
        goto L28
    L25:
        if (r23 != 2) goto L27;
        r10 = 6;
    L27:
        com.google.android.gms.ads.internal.util.client.zzm.zze("Error setting app open orientation; no targeting orientation available.");
        r3 = this.zzc.zzR;
        goto L18
    L12:
        r8 = 0.0f;
        goto L13
    L9:
        r7 = false;
        goto L10
    L5:
        r5 = true;
        goto L6
    }
}
