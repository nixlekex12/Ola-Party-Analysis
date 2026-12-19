package com.google.android.gms.maps.model;

import com.google.android.gms.internal.maps.zzaf;

/* JADX INFO: loaded from: classes3.dex */
final class zzs implements TileProvider {
    private final zzaf zzel;
    private final /* synthetic */ TileOverlayOptions zzem;

    zzs(TileOverlayOptions r1) {
        this.zzem = r1;
        this.zzel = TileOverlayOptions.zza(r1);
    }

    @Override // com.google.android.gms.maps.model.TileProvider
    public final Tile getTile(int r2, int r3, int r4) {
        return this.zzel.getTile(r2, r3, r4);
    L4:
        return null;
    }
}
