package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes3.dex */
@ShowFirstParty
@SafeParcelable.Class(creator = "NetworkLocationStatusCreator")
@Deprecated
public final class zzbv extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbv> CREATOR = null;

    @SafeParcelable.Field(defaultValueUnchecked = "LocationAvailability.STATUS_UNKNOWN", id = 1)
    public final int zza;

    @SafeParcelable.Field(defaultValueUnchecked = "LocationAvailability.STATUS_UNKNOWN", id = 2)
    public final int zzb;

    @SafeParcelable.Field(defaultValueUnchecked = "NetworkLocationStatus.STATUS_INVALID_TIMESTAMP", id = 3)
    public final long zzc;

    @SafeParcelable.Field(defaultValueUnchecked = "NetworkLocationStatus.STATUS_INVALID_TIMESTAMP", id = 4)
    public final long zzd;

    static {
        CREATOR = new zzbw();
    }

    @SafeParcelable.Constructor
    zzbv(@SafeParcelable.Param(id = 1) int r1, @SafeParcelable.Param(id = 2) int r2, @SafeParcelable.Param(id = 3) long r3, @SafeParcelable.Param(id = 4) long r5) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r5;
    }

    public final boolean equals(@Nullable Object r7) {
        if ((r7 instanceof zzbv) == false) goto L14;
        zzbv r8 = (zzbv) r7;
        if (this.zza != r8.zza) goto L14;
        if (this.zzb != r8.zzb) goto L14;
        if (this.zzc != r8.zzc) goto L14;
        if (this.zzd != r8.zzd) goto L14;
        return true;
    L14:
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(new Object[]{Integer.valueOf(this.zzb), Integer.valueOf(this.zza), Long.valueOf(this.zzd), Long.valueOf(this.zzc)});
    }

    public final String toString() {
        int r0 = this.zza;
        int r1 = this.zzb;
        long r2 = this.zzd;
        long r4 = this.zzc;
        StringBuilder r6 = new StringBuilder(147);
        r6.append("NetworkLocationStatus: Wifi status: ");
        r6.append(r0);
        r6.append(" Cell status: ");
        r6.append(r1);
        r6.append(" elapsed time NS: ");
        r6.append(r2);
        r6.append(" system time ms: ");
        r6.append(r4);
        return r6.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r4, int r5) {
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeInt(r4, 1, this.zza);
        SafeParcelWriter.writeInt(r4, 2, this.zzb);
        SafeParcelWriter.writeLong(r4, 3, this.zzc);
        SafeParcelWriter.writeLong(r4, 4, this.zzd);
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }
}
