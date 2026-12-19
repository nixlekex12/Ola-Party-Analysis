package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdwh {
    private final zzbmo zza;

    zzdwh(zzbmo r1) {
        this.zza = r1;
    }

    private final void zzs(zzdwg r2) throws RemoteException {
        String r3 = zzdwg.zza(r2);
        com.google.android.gms.ads.internal.util.client.zzm.zzi("Dispatching AFMA event on publisher webview: ".concat(r3));
        this.zza.zzb(r3);
    }

    public final void zza() throws RemoteException {
        zzs(new zzdwg("initialize", null));
    }

    public final void zzb(long r4) throws RemoteException {
        zzdwg r0 = new zzdwg("interstitial", null);
        zzdwg.zzd(r0, Long.valueOf(r4));
        zzdwg.zzc(r0, "onAdClicked");
        String r5 = zzdwg.zza(r0);
        this.zza.zzb(r5);
    }

    public final void zzc(long r4) throws RemoteException {
        zzdwg r0 = new zzdwg("interstitial", null);
        zzdwg.zzd(r0, Long.valueOf(r4));
        zzdwg.zzc(r0, "onAdClosed");
        zzs(r0);
    }

    public final void zzd(long r4, int r6) throws RemoteException {
        zzdwg r0 = new zzdwg("interstitial", null);
        zzdwg.zzd(r0, Long.valueOf(r4));
        zzdwg.zzc(r0, "onAdFailedToLoad");
        zzdwg.zzb(r0, Integer.valueOf(r6));
        zzs(r0);
    }

    public final void zze(long r4) throws RemoteException {
        zzdwg r0 = new zzdwg("interstitial", null);
        zzdwg.zzd(r0, Long.valueOf(r4));
        zzdwg.zzc(r0, "onAdLoaded");
        zzs(r0);
    }

    public final void zzf(long r4) throws RemoteException {
        zzdwg r0 = new zzdwg("interstitial", null);
        zzdwg.zzd(r0, Long.valueOf(r4));
        zzdwg.zzc(r0, "onNativeAdObjectNotAvailable");
        zzs(r0);
    }

    public final void zzg(long r4) throws RemoteException {
        zzdwg r0 = new zzdwg("interstitial", null);
        zzdwg.zzd(r0, Long.valueOf(r4));
        zzdwg.zzc(r0, "onAdOpened");
        zzs(r0);
    }

    public final void zzh(long r4) throws RemoteException {
        zzdwg r0 = new zzdwg("creation", null);
        zzdwg.zzd(r0, Long.valueOf(r4));
        zzdwg.zzc(r0, "nativeObjectCreated");
        zzs(r0);
    }

    public final void zzi(long r4) throws RemoteException {
        zzdwg r0 = new zzdwg("creation", null);
        zzdwg.zzd(r0, Long.valueOf(r4));
        zzdwg.zzc(r0, "nativeObjectNotCreated");
        zzs(r0);
    }

    public final void zzj(long r4) throws RemoteException {
        zzdwg r0 = new zzdwg("rewarded", null);
        zzdwg.zzd(r0, Long.valueOf(r4));
        zzdwg.zzc(r0, "onAdClicked");
        zzs(r0);
    }

    public final void zzk(long r4) throws RemoteException {
        zzdwg r0 = new zzdwg("rewarded", null);
        zzdwg.zzd(r0, Long.valueOf(r4));
        zzdwg.zzc(r0, "onRewardedAdClosed");
        zzs(r0);
    }

    public final void zzl(long r4, zzbyx r6) throws RemoteException {
        zzdwg r0 = new zzdwg("rewarded", null);
        zzdwg.zzd(r0, Long.valueOf(r4));
        zzdwg.zzc(r0, "onUserEarnedReward");
        zzdwg.zzf(r0, r6.zzf());
        zzdwg.zze(r0, Integer.valueOf(r6.zze()));
        zzs(r0);
    }

    public final void zzm(long r4, int r6) throws RemoteException {
        zzdwg r0 = new zzdwg("rewarded", null);
        zzdwg.zzd(r0, Long.valueOf(r4));
        zzdwg.zzc(r0, "onRewardedAdFailedToLoad");
        zzdwg.zzb(r0, Integer.valueOf(r6));
        zzs(r0);
    }

    public final void zzn(long r4, int r6) throws RemoteException {
        zzdwg r0 = new zzdwg("rewarded", null);
        zzdwg.zzd(r0, Long.valueOf(r4));
        zzdwg.zzc(r0, "onRewardedAdFailedToShow");
        zzdwg.zzb(r0, Integer.valueOf(r6));
        zzs(r0);
    }

    public final void zzo(long r4) throws RemoteException {
        zzdwg r0 = new zzdwg("rewarded", null);
        zzdwg.zzd(r0, Long.valueOf(r4));
        zzdwg.zzc(r0, "onAdImpression");
        zzs(r0);
    }

    public final void zzp(long r4) throws RemoteException {
        zzdwg r0 = new zzdwg("rewarded", null);
        zzdwg.zzd(r0, Long.valueOf(r4));
        zzdwg.zzc(r0, "onRewardedAdLoaded");
        zzs(r0);
    }

    public final void zzq(long r4) throws RemoteException {
        zzdwg r0 = new zzdwg("rewarded", null);
        zzdwg.zzd(r0, Long.valueOf(r4));
        zzdwg.zzc(r0, "onNativeAdObjectNotAvailable");
        zzs(r0);
    }

    public final void zzr(long r4) throws RemoteException {
        zzdwg r0 = new zzdwg("rewarded", null);
        zzdwg.zzd(r0, Long.valueOf(r4));
        zzdwg.zzc(r0, "onRewardedAdOpened");
        zzs(r0);
    }
}
