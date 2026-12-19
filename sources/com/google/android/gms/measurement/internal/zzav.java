package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "EventParcelCreator")
@SafeParcelable.Reserved({1})
public final class zzav extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzav> CREATOR = null;

    @SafeParcelable.Field(id = 2)
    public final String zza;

    @SafeParcelable.Field(id = 3)
    public final zzat zzb;

    @SafeParcelable.Field(id = 4)
    public final String zzc;

    @SafeParcelable.Field(id = 5)
    public final long zzd;

    static {
        CREATOR = new zzaw();
    }

    zzav(zzav r2, long r3) {
        Preconditions.checkNotNull(r2);
        this.zza = r2.zza;
        this.zzb = r2.zzb;
        this.zzc = r2.zzc;
        this.zzd = r3;
    }

    @SafeParcelable.Constructor
    public zzav(@SafeParcelable.Param(id = 2) String r1, @SafeParcelable.Param(id = 3) zzat r2, @SafeParcelable.Param(id = 4) String r3, @SafeParcelable.Param(id = 5) long r4) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
    }

    public final String toString() {
        return "origin=" + this.zzc + ",name=" + this.zza + ",params=" + String.valueOf(this.zzb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r1, int r2) {
        zzaw.zza(this, r1, r2);
    }
}
