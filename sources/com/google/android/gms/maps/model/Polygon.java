package com.google.android.gms.maps.model;

import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.maps.zzw;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class Polygon {
    private final zzw zzdw;

    public Polygon(zzw r1) {
        this.zzdw = (zzw) Preconditions.checkNotNull(r1);
    }

    public final boolean equals(Object r2) {
        if ((r2 instanceof Polygon) == true) goto L11;
        return false;
    L11:
        return this.zzdw.zzb(((Polygon) r2).zzdw);
    L8:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final int getFillColor() {
        return this.zzdw.getFillColor();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final List<List<LatLng>> getHoles() {
        return this.zzdw.getHoles();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final String getId() {
        return this.zzdw.getId();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final List<LatLng> getPoints() {
        return this.zzdw.getPoints();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final int getStrokeColor() {
        return this.zzdw.getStrokeColor();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final int getStrokeJointType() {
        return this.zzdw.getStrokeJointType();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    @Nullable
    public final List<PatternItem> getStrokePattern() {
        return PatternItem.zza(this.zzdw.getStrokePattern());
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final float getStrokeWidth() {
        return this.zzdw.getStrokeWidth();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    @Nullable
    public final Object getTag() {
        return ObjectWrapper.unwrap(this.zzdw.zzk());
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final float getZIndex() {
        return this.zzdw.getZIndex();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final int hashCode() {
        return this.zzdw.zzj();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final boolean isClickable() {
        return this.zzdw.isClickable();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final boolean isGeodesic() {
        return this.zzdw.isGeodesic();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final boolean isVisible() {
        return this.zzdw.isVisible();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void remove() {
        this.zzdw.remove();     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setClickable(boolean r2) {
        this.zzdw.setClickable(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setFillColor(int r2) {
        this.zzdw.setFillColor(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setGeodesic(boolean r2) {
        this.zzdw.setGeodesic(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setHoles(List<? extends List<LatLng>> r2) {
        this.zzdw.setHoles(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setPoints(List<LatLng> r2) {
        this.zzdw.setPoints(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setStrokeColor(int r2) {
        this.zzdw.setStrokeColor(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setStrokeJointType(int r2) {
        this.zzdw.setStrokeJointType(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setStrokePattern(@Nullable List<PatternItem> r2) {
        this.zzdw.setStrokePattern(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setStrokeWidth(float r2) {
        this.zzdw.setStrokeWidth(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setTag(@Nullable Object r2) {
        this.zzdw.zze(ObjectWrapper.wrap(r2));     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setVisible(boolean r2) {
        this.zzdw.setVisible(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setZIndex(float r2) {
        this.zzdw.setZIndex(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }
}
