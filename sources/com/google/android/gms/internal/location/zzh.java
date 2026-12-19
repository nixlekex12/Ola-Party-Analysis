package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "DeviceOrientationRequestInternalCreator")
public final class zzh extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzh> CREATOR = null;

    @VisibleForTesting
    static final List zza = null;
    static final com.google.android.gms.location.zzw zzb = null;

    @SafeParcelable.Field(defaultValueUnchecked = "DeviceOrientationRequestInternal.DEFAULT_DEVICE_ORIENTATION_REQUEST", id = 1)
    final com.google.android.gms.location.zzw zzc;

    @SafeParcelable.Field(defaultValueUnchecked = "DeviceOrientationRequestInternal.DEFAULT_CLIENTS", id = 2)
    final List zzd;

    @Nullable
    @SafeParcelable.Field(defaultValueUnchecked = "null", id = 3)
    final String zze;

    static {
        zza = Collections.emptyList();
        zzb = new com.google.android.gms.location.zzw();
        CREATOR = new zzi();
    }

    @SafeParcelable.Constructor
    zzh(@SafeParcelable.Param(id = 1) com.google.android.gms.location.zzw r1, @SafeParcelable.Param(id = 2) List r2, @SafeParcelable.Param(id = 3) String r3) {
        this.zzc = r1;
        this.zzd = r2;
        this.zze = r3;
    }

    public final boolean equals(Object r4) {
        if ((r4 instanceof zzh) == true) goto L5;
        return false;
    L5:
        zzh r5 = (zzh) r4;
        if (Objects.equal(this.zzc, r5.zzc) == true) goto L8;
    L13:
        return false;
    L8:
        if (Objects.equal(this.zzd, r5.zzd) == false) goto L13;
        if (Objects.equal(this.zze, r5.zze) == false) goto L13;
        return true;
    }

    public final int hashCode() {
        return this.zzc.hashCode();
    }

    public final String toString() {
        String r0 = String.valueOf(this.zzc);
        String r1 = String.valueOf(this.zzd);
        String r2 = this.zze;
        int r3 = r0.length();
        int r4 = r1.length();
        int r5 = (r3 + 77) + r4;
        StringBuilder r6 = new StringBuilder(r5 + String.valueOf(r2).length());
        r6.append("DeviceOrientationRequestInternal{deviceOrientationRequest=");
        r6.append(r0);
        r6.append(", clients=");
        r6.append(r1);
        r6.append(", tag='");
        r6.append(r2);
        r6.append("'}");
        return r6.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r5, int r6) {
        int r0 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeParcelable(r5, 1, this.zzc, r6, false);
        SafeParcelWriter.writeTypedList(r5, 2, this.zzd, false);
        SafeParcelWriter.writeString(r5, 3, this.zze, false);
        SafeParcelWriter.finishObjectHeader(r5, r0);
    }
}
