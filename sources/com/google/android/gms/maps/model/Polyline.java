package com.google.android.gms.maps.model;

import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.maps.zzz;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class Polyline {
    private final zzz zzeb;

    public Polyline(zzz r1) {
        this.zzeb = (zzz) Preconditions.checkNotNull(r1);
    }

    public final boolean equals(Object r2) {
        if ((r2 instanceof Polyline) == true) goto L11;
        return false;
    L11:
        return this.zzeb.zzb(((Polyline) r2).zzeb);
    L8:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final int getColor() {
        return this.zzeb.getColor();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    @NonNull
    public final Cap getEndCap() {
        return this.zzeb.getEndCap().zzh();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final String getId() {
        return this.zzeb.getId();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final int getJointType() {
        return this.zzeb.getJointType();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    @Nullable
    public final List<PatternItem> getPattern() {
        return PatternItem.zza(this.zzeb.getPattern());
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final List<LatLng> getPoints() {
        return this.zzeb.getPoints();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    @NonNull
    public final Cap getStartCap() {
        return this.zzeb.getStartCap().zzh();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    @Nullable
    public final Object getTag() {
        return ObjectWrapper.unwrap(this.zzeb.zzk());
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final float getWidth() {
        return this.zzeb.getWidth();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final float getZIndex() {
        return this.zzeb.getZIndex();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final int hashCode() {
        return this.zzeb.zzj();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final boolean isClickable() {
        return this.zzeb.isClickable();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final boolean isGeodesic() {
        return this.zzeb.isGeodesic();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final boolean isVisible() {
        return this.zzeb.isVisible();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void remove() {
        this.zzeb.remove();     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setClickable(boolean r2) {
        this.zzeb.setClickable(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setColor(int r2) {
        this.zzeb.setColor(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setEndCap(@NonNull Cap r2) {
        Preconditions.checkNotNull(r2, "endCap must not be null");
        this.zzeb.setEndCap(r2);     // Catch: RemoteException -> L5
        return;
    L5:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setGeodesic(boolean r2) {
        this.zzeb.setGeodesic(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setJointType(int r2) {
        this.zzeb.setJointType(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setPattern(@Nullable List<PatternItem> r2) {
        this.zzeb.setPattern(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setPoints(List<LatLng> r2) {
        this.zzeb.setPoints(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setStartCap(@NonNull Cap r2) {
        Preconditions.checkNotNull(r2, "startCap must not be null");
        this.zzeb.setStartCap(r2);     // Catch: RemoteException -> L5
        return;
    L5:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setTag(@Nullable Object r2) {
        this.zzeb.zze(ObjectWrapper.wrap(r2));     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setVisible(boolean r2) {
        this.zzeb.setVisible(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setWidth(float r2) {
        this.zzeb.setWidth(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setZIndex(float r2) {
        this.zzeb.setZIndex(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }
}
