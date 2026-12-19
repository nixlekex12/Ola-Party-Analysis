package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbqu extends zzciy {
    private final AppMeasurementSdk zza;

    zzbqu(AppMeasurementSdk r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzciz
    public final int zzb(String r2) throws RemoteException {
        return this.zza.getMaxUserProperties(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzciz
    public final long zzc() throws RemoteException {
        return this.zza.generateEventId();
    }

    @Override // com.google.android.gms.internal.ads.zzciz
    public final Bundle zzd(Bundle r2) throws RemoteException {
        return this.zza.performActionWithResponse(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzciz
    public final String zze() throws RemoteException {
        return this.zza.getAppIdOrigin();
    }

    @Override // com.google.android.gms.internal.ads.zzciz
    public final String zzf() throws RemoteException {
        return this.zza.getAppInstanceId();
    }

    @Override // com.google.android.gms.internal.ads.zzciz
    public final String zzg() throws RemoteException {
        return this.zza.getCurrentScreenClass();
    }

    @Override // com.google.android.gms.internal.ads.zzciz
    public final String zzh() throws RemoteException {
        return this.zza.getCurrentScreenName();
    }

    @Override // com.google.android.gms.internal.ads.zzciz
    public final String zzi() throws RemoteException {
        return this.zza.getGmpAppId();
    }

    @Override // com.google.android.gms.internal.ads.zzciz
    public final List zzj(String r2, String r3) throws RemoteException {
        return this.zza.getConditionalUserProperties(r2, r3);
    }

    @Override // com.google.android.gms.internal.ads.zzciz
    public final Map zzk(String r2, String r3, boolean r4) throws RemoteException {
        return this.zza.getUserProperties(r2, r3, r4);
    }

    @Override // com.google.android.gms.internal.ads.zzciz
    public final void zzl(String r2) throws RemoteException {
        this.zza.beginAdUnitExposure(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzciz
    public final void zzm(String r2, String r3, Bundle r4) throws RemoteException {
        this.zza.clearConditionalUserProperty(r2, r3, r4);
    }

    @Override // com.google.android.gms.internal.ads.zzciz
    public final void zzn(String r2) throws RemoteException {
        this.zza.endAdUnitExposure(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzciz
    public final void zzo(String r2, String r3, Bundle r4) throws RemoteException {
        this.zza.logEvent(r2, r3, r4);
    }

    @Override // com.google.android.gms.internal.ads.zzciz
    public final void zzp(Bundle r2) throws RemoteException {
        this.zza.performAction(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzciz
    public final void zzq(Bundle r2) throws RemoteException {
        this.zza.setConditionalUserProperty(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzciz
    public final void zzr(Bundle r2) throws RemoteException {
        this.zza.setConsent(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzciz
    public final void zzs(IObjectWrapper r2, String r3, String r4) throws RemoteException {
        if (r2 == null) goto L4;
        Activity r5 = (Activity) ObjectWrapper.unwrap(r2);
    L5:
        this.zza.setCurrentScreen(r5, r3, r4);
        return;
    L4:
        r5 = null;
        goto L5
    }

    @Override // com.google.android.gms.internal.ads.zzciz
    public final void zzt(String r2, String r3, IObjectWrapper r4) throws RemoteException {
        if (r4 == null) goto L4;
        Object r5 = ObjectWrapper.unwrap(r4);
    L5:
        this.zza.setUserProperty(r2, r3, r5);
        return;
    L4:
        r5 = null;
        goto L5
    }
}
