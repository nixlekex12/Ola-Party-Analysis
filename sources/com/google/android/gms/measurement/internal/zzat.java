package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "EventParamsCreator")
@SafeParcelable.Reserved({1})
public final class zzat extends AbstractSafeParcelable implements Iterable<String> {
    public static final Parcelable.Creator<zzat> CREATOR = null;

    @SafeParcelable.Field(getter = "z", id = 2)
    private final Bundle zza;

    static {
        CREATOR = new zzau();
    }

    @SafeParcelable.Constructor
    zzat(@SafeParcelable.Param(id = 2) Bundle r1) {
        this.zza = r1;
    }

    static /* bridge */ /* synthetic */ Bundle zzb(zzat r0) {
        return r0.zza;
    }

    @Override // java.lang.Iterable
    public final Iterator<String> iterator() {
        return new zzas(this);
    }

    public final String toString() {
        return this.zza.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r4, int r5) {
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeBundle(r4, 2, zzc(), false);
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }

    public final int zza() {
        return this.zza.size();
    }

    public final Bundle zzc() {
        return new Bundle(this.zza);
    }

    final Double zzd(String r3) {
        return Double.valueOf(this.zza.getDouble("value"));
    }

    final Long zze(String r3) {
        return Long.valueOf(this.zza.getLong("value"));
    }

    final Object zzf(String r2) {
        return this.zza.get(r2);
    }

    final String zzg(String r2) {
        return this.zza.getString(r2);
    }
}
