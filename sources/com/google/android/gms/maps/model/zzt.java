package com.google.android.gms.maps.model;

import com.google.android.gms.internal.maps.zzag;

/* JADX INFO: loaded from: classes3.dex */
final class zzt extends zzag {
    private final /* synthetic */ TileProvider zzen;

    zzt(TileOverlayOptions r1, TileProvider r2) {
        this.zzen = r2;
    }

    @Override // com.google.android.gms.internal.maps.zzaf
    public final Tile getTile(int r2, int r3, int r4) {
        return this.zzen.getTile(r2, r3, r4);
    }
}
