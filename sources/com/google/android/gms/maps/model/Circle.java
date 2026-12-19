package com.google.android.gms.maps.model;

import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class Circle {
    private final com.google.android.gms.internal.maps.zzh zzco;

    public Circle(com.google.android.gms.internal.maps.zzh r1) {
        this.zzco = (com.google.android.gms.internal.maps.zzh) Preconditions.checkNotNull(r1);
    }

    public final boolean equals(Object r2) {
        if ((r2 instanceof Circle) == true) goto L11;
        return false;
    L11:
        return this.zzco.zzb(((Circle) r2).zzco);
    L8:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final LatLng getCenter() {
        return this.zzco.getCenter();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final int getFillColor() {
        return this.zzco.getFillColor();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final String getId() {
        return this.zzco.getId();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final double getRadius() {
        return this.zzco.getRadius();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final int getStrokeColor() {
        return this.zzco.getStrokeColor();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    @Nullable
    public final List<PatternItem> getStrokePattern() {
        return PatternItem.zza(this.zzco.getStrokePattern());
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final float getStrokeWidth() {
        return this.zzco.getStrokeWidth();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    @Nullable
    public final Object getTag() {
        return ObjectWrapper.unwrap(this.zzco.zzk());
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final float getZIndex() {
        return this.zzco.getZIndex();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final int hashCode() {
        return this.zzco.zzj();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final boolean isClickable() {
        return this.zzco.isClickable();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final boolean isVisible() {
        return this.zzco.isVisible();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void remove() {
        this.zzco.remove();     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setCenter(LatLng r2) {
        this.zzco.setCenter(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setClickable(boolean r2) {
        this.zzco.setClickable(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setFillColor(int r2) {
        this.zzco.setFillColor(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setRadius(double r2) {
        this.zzco.setRadius(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setStrokeColor(int r2) {
        this.zzco.setStrokeColor(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setStrokePattern(@Nullable List<PatternItem> r2) {
        this.zzco.setStrokePattern(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setStrokeWidth(float r2) {
        this.zzco.setStrokeWidth(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setTag(@Nullable Object r2) {
        this.zzco.zze(ObjectWrapper.wrap(r2));     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setVisible(boolean r2) {
        this.zzco.setVisible(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setZIndex(float r2) {
        this.zzco.setZIndex(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }
}
