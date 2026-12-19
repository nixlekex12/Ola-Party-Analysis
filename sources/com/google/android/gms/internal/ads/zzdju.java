package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import android.view.View;
import androidx.annotation.Nullable;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdju implements zzczl, zzdgn {
    private final zzcaq zza;
    private final Context zzb;
    private final zzcau zzc;

    @Nullable
    private final View zzd;
    private String zze;
    private final zzbdv.zza.EnumC0351zza zzf;

    public zzdju(zzcaq r1, Context r2, zzcau r3, @Nullable View r4, zzbdv.zza.EnumC0351zza r5) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zzf = r5;
    }

    @Override // com.google.android.gms.internal.ads.zzczl
    public final void zza() {
        this.zza.zzb(false);
    }

    @Override // com.google.android.gms.internal.ads.zzczl
    public final void zzb() {
    }

    @Override // com.google.android.gms.internal.ads.zzczl
    public final void zzc() {
        View r0 = this.zzd;
        if (r0 != null) goto L5;
    L7:
        this.zza.zzb(true);
        return;
    L5:
        if (this.zze == null) goto L7;
        this.zzc.zzo(r0.getContext(), this.zze);
        goto L7
    }

    @Override // com.google.android.gms.internal.ads.zzczl
    @ParametersAreNonnullByDefault
    public final void zzds(zzbyh r7, String r8, String r9) {
        if (this.zzc.zzp(this.zzb) == false) goto L11;
        zzcau r0 = this.zzc;     // Catch: RemoteException -> L6
        Context r1 = this.zzb;     // Catch: RemoteException -> L6
        r0.zzl(r1, r0.zza(r1), this.zza.zza(), r7.zzc(), r7.zzb());     // Catch: RemoteException -> L6
        return;
    L6:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("Remote Exception to get reward item.", e);
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzczl
    public final void zze() {
    }

    @Override // com.google.android.gms.internal.ads.zzczl
    public final void zzf() {
    }

    @Override // com.google.android.gms.internal.ads.zzdgn
    public final void zzk() {
    }

    @Override // com.google.android.gms.internal.ads.zzdgn
    public final void zzl() {
        if (this.zzf != zzbdv.zza.EnumC0351zza.zzk) goto L5;
        return;
    L5:
        String r0 = this.zzc.zzc(this.zzb);
        this.zze = r0;
        zzbdv.zza.EnumC0351zza r1 = this.zzf;
        String r2 = String.valueOf(r0);
        if (r1 != zzbdv.zza.EnumC0351zza.zzh) goto L8;
        String r3 = "/Rewarded";
    L9:
        this.zze = r2.concat(r3);
        return;
    L8:
        r3 = "/Interstitial";
        goto L9
    }
}
