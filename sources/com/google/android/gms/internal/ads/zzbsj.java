package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.google.android.gms.ads.mediation.Adapter;
import com.google.android.gms.dynamic.ObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbsj extends zzbrk {
    private final Adapter zza;
    private final zzbys zzb;

    zzbsj(Adapter r1, zzbys r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final void zze() throws RemoteException {
        zzbys r0 = this.zzb;
        if (r0 == null) goto L6;
        r0.zze(ObjectWrapper.wrap(this.zza));
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final void zzf() throws RemoteException {
        zzbys r0 = this.zzb;
        if (r0 == null) goto L6;
        r0.zzf(ObjectWrapper.wrap(this.zza));
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final void zzg(int r3) throws RemoteException {
        zzbys r0 = this.zzb;
        if (r0 == null) goto L6;
        r0.zzg(ObjectWrapper.wrap(this.zza), r3);
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final void zzh(com.google.android.gms.ads.internal.client.zze r1) throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final void zzi(int r1, String r2) throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final void zzj(int r1) throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final void zzk(com.google.android.gms.ads.internal.client.zze r1) {
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final void zzl(String r1) {
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final void zzm() throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final void zzn() throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final void zzo() throws RemoteException {
        zzbys r0 = this.zzb;
        if (r0 == null) goto L6;
        r0.zzi(ObjectWrapper.wrap(this.zza));
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final void zzp() throws RemoteException {
        zzbys r0 = this.zzb;
        if (r0 == null) goto L6;
        r0.zzj(ObjectWrapper.wrap(this.zza));
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final void zzq(String r1, String r2) throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final void zzr(zzbip r1, String r2) throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final void zzs(zzbyt r1) throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final void zzt(zzbyx r5) throws RemoteException {
        zzbys r0 = this.zzb;
        if (r0 == null) goto L6;
        r0.zzm(ObjectWrapper.wrap(this.zza), new zzbyt(r5.zzf(), r5.zze()));
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final void zzu() throws RemoteException {
        zzbys r0 = this.zzb;
        if (r0 == null) goto L6;
        r0.zzn(ObjectWrapper.wrap(this.zza));
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final void zzv() throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final void zzw() throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final void zzx() throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final void zzy() throws RemoteException {
        zzbys r0 = this.zzb;
        if (r0 == null) goto L6;
        r0.zzo(ObjectWrapper.wrap(this.zza));
        return;
    }
}
