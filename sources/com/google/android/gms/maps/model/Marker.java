package com.google.android.gms.maps.model;

import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public final class Marker {
    private final com.google.android.gms.internal.maps.zzt zzdm;

    public Marker(com.google.android.gms.internal.maps.zzt r1) {
        this.zzdm = (com.google.android.gms.internal.maps.zzt) Preconditions.checkNotNull(r1);
    }

    public final boolean equals(Object r2) {
        if ((r2 instanceof Marker) == true) goto L11;
        return false;
    L11:
        return this.zzdm.zzj(((Marker) r2).zzdm);
    L8:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final float getAlpha() {
        return this.zzdm.getAlpha();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final String getId() {
        return this.zzdm.getId();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final LatLng getPosition() {
        return this.zzdm.getPosition();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final float getRotation() {
        return this.zzdm.getRotation();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final String getSnippet() {
        return this.zzdm.getSnippet();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    @Nullable
    public final Object getTag() {
        return ObjectWrapper.unwrap(this.zzdm.zzk());
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final String getTitle() {
        return this.zzdm.getTitle();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final float getZIndex() {
        return this.zzdm.getZIndex();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final int hashCode() {
        return this.zzdm.zzj();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void hideInfoWindow() {
        this.zzdm.hideInfoWindow();     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final boolean isDraggable() {
        return this.zzdm.isDraggable();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final boolean isFlat() {
        return this.zzdm.isFlat();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final boolean isInfoWindowShown() {
        return this.zzdm.isInfoWindowShown();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final boolean isVisible() {
        return this.zzdm.isVisible();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void remove() {
        this.zzdm.remove();     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setAlpha(float r2) {
        this.zzdm.setAlpha(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setAnchor(float r2, float r3) {
        this.zzdm.setAnchor(r2, r3);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setDraggable(boolean r2) {
        this.zzdm.setDraggable(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setFlat(boolean r2) {
        this.zzdm.setFlat(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setIcon(@Nullable BitmapDescriptor r2) {
        if (r2 != null) goto L5;
        this.zzdm.zzg(null);     // Catch: RemoteException -> L7
        return;
    L5:
        IObjectWrapper r3 = r2.zzb();     // Catch: RemoteException -> L7
        this.zzdm.zzg(r3);     // Catch: RemoteException -> L7
        return;
    L7:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setInfoWindowAnchor(float r2, float r3) {
        this.zzdm.setInfoWindowAnchor(r2, r3);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setPosition(@NonNull LatLng r2) {
        if (r2 == null) goto L9;
        this.zzdm.setPosition(r2);     // Catch: RemoteException -> L5
        return;
    L5:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    L9:
        throw new IllegalArgumentException("latlng cannot be null - a position is required.");
    }

    public final void setRotation(float r2) {
        this.zzdm.setRotation(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setSnippet(@Nullable String r2) {
        this.zzdm.setSnippet(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setTag(@Nullable Object r2) {
        this.zzdm.zze(ObjectWrapper.wrap(r2));     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setTitle(@Nullable String r2) {
        this.zzdm.setTitle(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setVisible(boolean r2) {
        this.zzdm.setVisible(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setZIndex(float r2) {
        this.zzdm.setZIndex(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void showInfoWindow() {
        this.zzdm.showInfoWindow();     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }
}
