package com.google.android.gms.maps;

import com.google.android.gms.maps.model.Circle;

/* JADX INFO: loaded from: classes3.dex */
final class zzo extends com.google.android.gms.maps.internal.zzw {
    private final /* synthetic */ GoogleMap.OnCircleClickListener zzw;

    zzo(GoogleMap r1, GoogleMap.OnCircleClickListener r2) {
        this.zzw = r2;
    }

    @Override // com.google.android.gms.maps.internal.zzv
    public final void zza(com.google.android.gms.internal.maps.zzh r3) {
        this.zzw.onCircleClick(new Circle(r3));
    }
}
