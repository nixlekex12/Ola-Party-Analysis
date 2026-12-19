package com.google.android.gms.maps.model;

import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.maps.zzac;

/* JADX INFO: loaded from: classes3.dex */
public final class TileOverlay {
    private final zzac zzeh;

    public TileOverlay(zzac r1) {
        this.zzeh = (zzac) Preconditions.checkNotNull(r1);
    }

    public final void clearTileCache() {
        this.zzeh.clearTileCache();     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final boolean equals(Object r2) {
        if ((r2 instanceof TileOverlay) == true) goto L11;
        return false;
    L11:
        return this.zzeh.zza(((TileOverlay) r2).zzeh);
    L8:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final boolean getFadeIn() {
        return this.zzeh.getFadeIn();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final String getId() {
        return this.zzeh.getId();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final float getTransparency() {
        return this.zzeh.getTransparency();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final float getZIndex() {
        return this.zzeh.getZIndex();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final int hashCode() {
        return this.zzeh.zzj();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final boolean isVisible() {
        return this.zzeh.isVisible();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void remove() {
        this.zzeh.remove();     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setFadeIn(boolean r2) {
        this.zzeh.setFadeIn(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setTransparency(float r2) {
        this.zzeh.setTransparency(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setVisible(boolean r2) {
        this.zzeh.setVisible(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setZIndex(float r2) {
        this.zzeh.setZIndex(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }
}
