package com.google.android.gms.ads.internal.client;

import android.os.Bundle;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.ads.zzbyx;
import com.google.android.gms.internal.ads.zzbyz;
import com.google.android.gms.internal.ads.zzbzd;
import com.google.android.gms.internal.ads.zzbzh;
import com.google.android.gms.internal.ads.zzbzi;
import com.google.android.gms.internal.ads.zzbzo;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfc extends zzbyz {
    public zzfc() {
    }

    private static void zzr(final zzbzh r2) {
        com.google.android.gms.ads.internal.util.client.zzm.zzg("This app is using a lightweight version of the Google Mobile Ads SDK that requires the latest Google Play services to be installed, but Google Play services is either missing or out of date.");
        com.google.android.gms.ads.internal.util.client.zzf.zza.post(new zzfb(r2));
    }

    @Override // com.google.android.gms.internal.ads.zzbza
    public final Bundle zzb() throws RemoteException {
        return new Bundle();
    }

    @Override // com.google.android.gms.internal.ads.zzbza
    public final zzdn zzc() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzbza
    @Nullable
    public final zzbyx zzd() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzbza
    public final String zze() throws RemoteException {
        return "";
    }

    @Override // com.google.android.gms.internal.ads.zzbza
    public final void zzf(zzl r1, zzbzh r2) throws RemoteException {
        zzr(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzbza
    public final void zzg(zzl r1, zzbzh r2) throws RemoteException {
        zzr(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzbza
    public final void zzh(boolean r1) {
    }

    @Override // com.google.android.gms.internal.ads.zzbza
    public final void zzi(zzdd r1) throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.zzbza
    public final void zzj(zzdg r1) {
    }

    @Override // com.google.android.gms.internal.ads.zzbza
    public final void zzk(zzbzd r1) throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.zzbza
    public final void zzl(zzbzo r1) {
    }

    @Override // com.google.android.gms.internal.ads.zzbza
    public final void zzm(IObjectWrapper r1) throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.zzbza
    public final void zzn(IObjectWrapper r1, boolean r2) {
    }

    @Override // com.google.android.gms.internal.ads.zzbza
    public final boolean zzo() throws RemoteException {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzbza
    public final void zzp(zzbzi r1) throws RemoteException {
    }
}
