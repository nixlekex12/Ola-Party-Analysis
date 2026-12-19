package com.google.android.gms.internal.ads;

import android.media.Spatializer;

/* JADX INFO: loaded from: classes3.dex */
final class zzyw implements Spatializer.OnSpatializerStateChangedListener {
    final /* synthetic */ zzze zza;

    zzyw(zzyx r1, zzze r2) {
        this.zza = r2;
    }

    @Override // android.media.Spatializer.OnSpatializerStateChangedListener
    public final void onSpatializerAvailableChanged(Spatializer r1, boolean r2) {
        zzze.zzi(this.zza);
    }

    @Override // android.media.Spatializer.OnSpatializerStateChangedListener
    public final void onSpatializerEnabledChanged(Spatializer r1, boolean r2) {
        zzze.zzi(this.zza);
    }
}
