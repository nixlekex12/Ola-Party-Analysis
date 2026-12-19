package com.google.android.gms.maps.model;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public final class BitmapDescriptor {
    private final IObjectWrapper zze;

    public BitmapDescriptor(IObjectWrapper r1) {
        this.zze = (IObjectWrapper) Preconditions.checkNotNull(r1);
    }

    public final IObjectWrapper zzb() {
        return this.zze;
    }
}
