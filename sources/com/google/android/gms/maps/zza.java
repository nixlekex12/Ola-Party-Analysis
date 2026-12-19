package com.google.android.gms.maps;

import com.google.android.gms.maps.model.IndoorBuilding;

/* JADX INFO: loaded from: classes3.dex */
final class zza extends com.google.android.gms.maps.internal.zzaa {
    private final /* synthetic */ GoogleMap.OnIndoorStateChangeListener zzi;

    zza(GoogleMap r1, GoogleMap.OnIndoorStateChangeListener r2) {
        this.zzi = r2;
    }

    @Override // com.google.android.gms.maps.internal.zzz
    public final void onIndoorBuildingFocused() {
        this.zzi.onIndoorBuildingFocused();
    }

    @Override // com.google.android.gms.maps.internal.zzz
    public final void zza(com.google.android.gms.internal.maps.zzn r3) {
        this.zzi.onIndoorLevelActivated(new IndoorBuilding(r3));
    }
}
