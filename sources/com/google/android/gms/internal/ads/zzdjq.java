package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdjq implements zzdaz, com.google.android.gms.ads.internal.overlay.zzp, zzdaf {

    @Nullable
    @VisibleForTesting
    zzehg zza;
    private final Context zzb;

    @Nullable
    private final zzchd zzc;
    private final zzfgt zzd;
    private final VersionInfoParcel zze;
    private final zzbdv.zza.EnumC0351zza zzf;
    private final zzehe zzg;

    public zzdjq(Context r1, @Nullable zzchd r2, zzfgt r3, VersionInfoParcel r4, zzbdv.zza.EnumC0351zza r5, zzehe r6) {
        this.zzb = r1;
        this.zzc = r2;
        this.zzd = r3;
        this.zze = r4;
        this.zzf = r5;
        this.zzg = r6;
    }

    private final boolean zzg() {
        zzbeg r0 = zzbep.zzfc;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L5;
        return false;
    L5:
        if (this.zzg.zzd() == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzp
    public final void zzdH() {
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzp
    public final void zzdk() {
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzp
    public final void zzdq() {
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzp
    public final void zzdr() {
        zzbeg r0 = zzbep.zzfh;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L5;
        return;
    L5:
        if (this.zzc != null) goto L7;
        return;
    L7:
        if (this.zza != null) goto L11;
        if (zzg() == true) goto L11;
        return;
    L11:
        if (this.zza == null) goto L14;
        this.zzc.zzd("onSdkImpression", new androidx.collection.a());
        return;
    L14:
        this.zzg.zzb();
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzp
    public final void zzdt() {
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzp
    public final void zzdu(int r1) {
        this.zza = null;
    }

    @Override // com.google.android.gms.internal.ads.zzdaf
    public final void zzr() {
        if (zzg() == false) goto L7;
        this.zzg.zzb();
        return;
    L7:
        if (this.zza != null) goto L9;
        return;
    L9:
        if (this.zzc == null) goto L15;
        zzbeg r0 = zzbep.zzfh;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L16;
        this.zzc.zzd("onSdkImpression", new androidx.collection.a());
        return;
    L16:
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzdaz
    public final void zzs() {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzfk)).booleanValue() == true) goto L11;
        zzbdv.zza.EnumC0351zza r0 = this.zzf;
        if (r0 == zzbdv.zza.EnumC0351zza.zzh) goto L11;
        if (r0 == zzbdv.zza.EnumC0351zza.zzd) goto L11;
        if (r0 == zzbdv.zza.EnumC0351zza.zzk) goto L11;
        return;
    L11:
        if (this.zzd.zzU == true) goto L13;
        return;
    L13:
        if (this.zzc != null) goto L15;
        return;
    L15:
        if (com.google.android.gms.ads.internal.zzu.zzA().zzl(this.zzb) == true) goto L17;
        return;
    L17:
        if (zzg() == false) goto L20;
        this.zzg.zzc();
        return;
    L20:
        VersionInfoParcel r1 = this.zze;
        String r4 = r1.buddyApkVersion + "." + r1.clientJarVersion;
        zzfhr r2 = this.zzd.zzW;
        String r8 = r2.zza();
        if (r2.zzc() != 1) goto L24;
        zzehc r10 = zzehc.zzc;
        zzehd r9 = zzehd.zzb;
    L28:
        zzehg r3 = com.google.android.gms.ads.internal.zzu.zzA().zza(r4, this.zzc.zzG(), "", "javascript", r8, r9, r10, this.zzd.zzam);
        this.zza = r3;
        Object r5 = this.zzc;
        if (r3 == null) goto L44;
        zzfoj r6 = r3.zza();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzfb)).booleanValue() == false) goto L36;
        com.google.android.gms.ads.internal.zzu.zzA().zzj(r6, this.zzc.zzG());
        Iterator r7 = this.zzc.zzV().iterator();
    L34:
        if (r7.hasNext() == false) goto L37;
        com.google.android.gms.ads.internal.zzu.zzA().zzg(r6, (View) r7.next());
    L37:
        this.zzc.zzat(this.zza);
        com.google.android.gms.ads.internal.zzu.zzA().zzk(r6);
        this.zzc.zzd("onSdkLoaded", new androidx.collection.a());
        return;
    L36:
        com.google.android.gms.ads.internal.zzu.zzA().zzj(r6, (View) r5);
        goto L37
    L44:
        return;
    L24:
        if (this.zzd.zzZ != 2) goto L26;
        zzehd r11 = zzehd.zzd;
    L27:
        r9 = r11;
        r10 = zzehc.zza;
        goto L28
    L26:
        r11 = zzehd.zza;
        goto L27
    }
}
