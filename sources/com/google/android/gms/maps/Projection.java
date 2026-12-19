package com.google.android.gms.maps;

import android.graphics.Point;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.maps.internal.IProjectionDelegate;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import com.google.android.gms.maps.model.VisibleRegion;

/* JADX INFO: loaded from: classes3.dex */
public final class Projection {
    private final IProjectionDelegate zzbn;

    Projection(IProjectionDelegate r1) {
        this.zzbn = r1;
    }

    public final LatLng fromScreenLocation(Point r2) {
        return this.zzbn.fromScreenLocation(ObjectWrapper.wrap(r2));
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final VisibleRegion getVisibleRegion() {
        return this.zzbn.getVisibleRegion();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final Point toScreenLocation(LatLng r2) {
        return (Point) ObjectWrapper.unwrap(this.zzbn.toScreenLocation(r2));
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }
}
