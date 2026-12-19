package com.google.android.gms.maps.model;

import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public final class GroundOverlay {
    private final com.google.android.gms.internal.maps.zzk zzcw;

    public GroundOverlay(com.google.android.gms.internal.maps.zzk r1) {
        this.zzcw = (com.google.android.gms.internal.maps.zzk) Preconditions.checkNotNull(r1);
    }

    public final boolean equals(Object r2) {
        if ((r2 instanceof GroundOverlay) == true) goto L11;
        return false;
    L11:
        return this.zzcw.zzb(((GroundOverlay) r2).zzcw);
    L8:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final float getBearing() {
        return this.zzcw.getBearing();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final LatLngBounds getBounds() {
        return this.zzcw.getBounds();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final float getHeight() {
        return this.zzcw.getHeight();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final String getId() {
        return this.zzcw.getId();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final LatLng getPosition() {
        return this.zzcw.getPosition();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    @Nullable
    public final Object getTag() {
        return ObjectWrapper.unwrap(this.zzcw.zzk());
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final float getTransparency() {
        return this.zzcw.getTransparency();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final float getWidth() {
        return this.zzcw.getWidth();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final float getZIndex() {
        return this.zzcw.getZIndex();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final int hashCode() {
        return this.zzcw.zzj();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final boolean isClickable() {
        return this.zzcw.isClickable();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final boolean isVisible() {
        return this.zzcw.isVisible();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void remove() {
        this.zzcw.remove();     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setBearing(float r2) {
        this.zzcw.setBearing(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setClickable(boolean r2) {
        this.zzcw.setClickable(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setDimensions(float r2) {
        this.zzcw.setDimensions(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setDimensions(float r2, float r3) {
        this.zzcw.zza(r2, r3);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setImage(@NonNull BitmapDescriptor r2) {
        Preconditions.checkNotNull(r2, "imageDescriptor must not be null");
        IObjectWrapper r3 = r2.zzb();     // Catch: RemoteException -> L5
        this.zzcw.zzf(r3);     // Catch: RemoteException -> L5
        return;
    L5:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setPosition(LatLng r2) {
        this.zzcw.setPosition(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setPositionFromBounds(LatLngBounds r2) {
        this.zzcw.setPositionFromBounds(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setTag(@Nullable Object r2) {
        this.zzcw.zze(ObjectWrapper.wrap(r2));     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setTransparency(float r2) {
        this.zzcw.setTransparency(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setVisible(boolean r2) {
        this.zzcw.setVisible(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setZIndex(float r2) {
        this.zzcw.setZIndex(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }
}
