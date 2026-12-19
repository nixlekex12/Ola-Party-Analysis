package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;

/* JADX INFO: loaded from: classes3.dex */
final class zzemh implements zzdjp {
    private final Context zza;
    private final zzdsd zzb;
    private final zzfho zzc;
    private final VersionInfoParcel zzd;
    private final zzfgt zze;
    private final com.google.common.util.concurrent.m zzf;
    private final zzchd zzg;
    private final zzbls zzh;
    private final boolean zzi;
    private final zzegk zzj;

    zzemh(Context r1, zzdsd r2, zzfho r3, VersionInfoParcel r4, zzfgt r5, com.google.common.util.concurrent.m r6, zzchd r7, zzbls r8, boolean r9, zzegk r10) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
        this.zzf = r6;
        this.zzg = r7;
        this.zzh = r8;
        this.zzi = r9;
        this.zzj = r10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzdjp
    public final void zza(boolean r22, Context r23, zzczy r24) {
        zzdri r0 = (zzdri) zzgft.zzq(this.zzf);
        zzfgt r2 = this.zze;     // Catch: zzchp -> L35
        zzegk r5 = null;
        if (this.zzg.zzaG() == true) goto L7;
    L5:
        zzchd r11 = this.zzg;     // Catch: zzchp -> L35
    L15:
        r11.zzaq(true);
        if (this.zzi == false) goto L18;
        boolean r13 = this.zzh.zze(false);
    L19:
        com.google.android.gms.ads.internal.zzu.zzp();
        Context r3 = this.zza;
        boolean r7 = this.zzi;
        boolean r14 = com.google.android.gms.ads.internal.util.zzt.zzI(r3);
        if (r7 == false) goto L22;
        boolean r15 = this.zzh.zzd();
    L24:
        if (this.zzi == false) goto L26;
        float r16 = this.zzh.zza();
    L27:
        zzfgt r4 = this.zze;
        com.google.android.gms.ads.internal.zzk r6 = new com.google.android.gms.ads.internal.zzk(r13, r14, r15, r16, -1, r22, r4.zzP, r4.zzQ);
        if (r24 == null) goto L30;
        r24.zzf();
    L30:
        com.google.android.gms.ads.internal.zzu.zzi();
        zzdje r9 = r0.zzh();
        zzfgt r1 = this.zze;
        VersionInfoParcel r17 = this.zzd;
        int r12 = r1.zzR;
        String r18 = r1.zzC;
        zzfgy r8 = r1.zzt;
        String r19 = r8.zzb;
        String r10 = r8.zza;
        zzfho r20 = this.zzc;
        if (r1.zzaj == false) goto L33;
        r5 = this.zzj;
    L33:
        com.google.android.gms.ads.internal.overlay.zzn.zza(r23, new AdOverlayInfoParcel(null, r9, null, r11, r12, r17, r18, r6, r19, r10, r20.zzf, r24, r5), true);
        return;
    L26:
        r16 = 0.0f;
        goto L27
    L22:
        r15 = false;
        goto L24
    L18:
        r13 = false;
        goto L19
    L7:
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzaN)).booleanValue() == false) goto L5;
        final zzchd r21 = this.zzb.zza(this.zzc.zze, null, null);     // Catch: zzchp -> L35
        zzbmh.zzb(r21, r0.zzg());     // Catch: zzchp -> L35
        final zzdsh r25 = new zzdsh();     // Catch: zzchp -> L35
        r25.zza(this.zza, (View) r21);     // Catch: zzchp -> L35
        zzdsc r26 = r0.zzl();     // Catch: zzchp -> L35
        if (this.zzi == false) goto L12;
        zzbls r27 = this.zzh;     // Catch: zzchp -> L35
    L13:
        r26.zzi(r21, true, r27);     // Catch: zzchp -> L35
        r21.zzN().zzB(new zzemf(r25, r21));     // Catch: zzchp -> L35
        r21.zzN().zzH(new zzemg(r21));     // Catch: zzchp -> L35
        zzfgy r28 = r2.zzt;     // Catch: zzchp -> L35
        r21.zzae(r28.zzb, r28.zza, null);     // Catch: zzchp -> L35
        r11 = r21;
        goto L15
    L12:
        r27 = null;
    L35:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
    }
}
