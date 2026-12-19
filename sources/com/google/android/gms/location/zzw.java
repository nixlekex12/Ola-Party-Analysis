package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes3.dex */
@ShowFirstParty
@SafeParcelable.Class(creator = "DeviceOrientationRequestCreator")
public final class zzw extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzw> CREATOR = null;

    @SafeParcelable.Field(defaultValueUnchecked = "DeviceOrientationRequest.DEFAULT_SHOULD_USE_MAG", id = 1)
    boolean zza;

    @SafeParcelable.Field(defaultValueUnchecked = "DeviceOrientationRequest.DEFAULT_MINIMUM_SAMPLING_PERIOD_MS", id = 2)
    long zzb;

    @SafeParcelable.Field(defaultValueUnchecked = "DeviceOrientationRequest.DEFAULT_SMALLEST_ANGLE_CHANGE_RADIANS", id = 3)
    float zzc;

    @SafeParcelable.Field(defaultValueUnchecked = "DeviceOrientationRequest.DEFAULT_EXPIRE_AT_MS", id = 4)
    long zzd;

    @SafeParcelable.Field(defaultValueUnchecked = "DeviceOrientationRequest.DEFAULT_NUM_UPDATES", id = 5)
    int zze;

    static {
        CREATOR = new zzx();
    }

    public zzw() {
        this(true, 50, 0.0f, Long.MAX_VALUE, Integer.MAX_VALUE);
    }

    @SafeParcelable.Constructor
    zzw(@SafeParcelable.Param(id = 1) boolean r1, @SafeParcelable.Param(id = 2) long r2, @SafeParcelable.Param(id = 3) float r4, @SafeParcelable.Param(id = 4) long r5, @SafeParcelable.Param(id = 5) int r7) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r4;
        this.zzd = r5;
        this.zze = r7;
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof zzw) == true) goto L8;
        return false;
    L8:
        zzw r9 = (zzw) r8;
        if (this.zza == r9.zza) goto L11;
    L19:
        return false;
    L11:
        if (this.zzb != r9.zzb) goto L19;
        if (Float.compare(this.zzc, r9.zzc) != 0) goto L19;
        if (this.zzd != r9.zzd) goto L19;
        if (this.zze != r9.zze) goto L19;
        return true;
    }

    public final int hashCode() {
        return Objects.hashCode(new Object[]{Boolean.valueOf(this.zza), Long.valueOf(this.zzb), Float.valueOf(this.zzc), Long.valueOf(this.zzd), Integer.valueOf(this.zze)});
    }

    public final String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append("DeviceOrientationRequest[mShouldUseMag=");
        r0.append(this.zza);
        r0.append(" mMinimumSamplingPeriodMs=");
        r0.append(this.zzb);
        r0.append(" mSmallestAngleChangeRadians=");
        r0.append(this.zzc);
        long r1 = this.zzd;
        if (r1 == Long.MAX_VALUE) goto L6;
        long r3 = SystemClock.elapsedRealtime();
        r0.append(" expireIn=");
        r0.append(r1 - r3);
        r0.append("ms");
    L6:
        if (this.zze == Integer.MAX_VALUE) goto L8;
        r0.append(" num=");
        r0.append(this.zze);
    L8:
        r0.append(']');
        return r0.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r4, int r5) {
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeBoolean(r4, 1, this.zza);
        SafeParcelWriter.writeLong(r4, 2, this.zzb);
        SafeParcelWriter.writeFloat(r4, 3, this.zzc);
        SafeParcelWriter.writeLong(r4, 4, this.zzd);
        SafeParcelWriter.writeInt(r4, 5, this.zze);
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }
}
