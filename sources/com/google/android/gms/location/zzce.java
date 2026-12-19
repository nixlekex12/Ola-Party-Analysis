package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes3.dex */
@ShowFirstParty
@SafeParcelable.Class(creator = "UserPreferredSleepWindowCreator")
@SafeParcelable.Reserved({1000})
public final class zzce extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzce> CREATOR = null;

    @SafeParcelable.Field(getter = "getStartHour", id = 1)
    private final int zza;

    @SafeParcelable.Field(getter = "getStartMinute", id = 2)
    private final int zzb;

    @SafeParcelable.Field(getter = "getEndHour", id = 3)
    private final int zzc;

    @SafeParcelable.Field(getter = "getEndMinute", id = 4)
    private final int zzd;

    static {
        CREATOR = new zzcf();
    }

    @SafeParcelable.Constructor
    public zzce(@SafeParcelable.Param(id = 1) int r7, @SafeParcelable.Param(id = 2) int r8, @SafeParcelable.Param(id = 3) int r9, @SafeParcelable.Param(id = 4) int r10) {
        boolean r1 = true;
        if (r7 < 0) goto L6;
        if (r7 > 23) goto L6;
        boolean r3 = true;
    L7:
        Preconditions.checkState(r3, "Start hour must be in range [0, 23].");
        if (r8 < 0) goto L11;
        if (r8 > 59) goto L11;
        boolean r4 = true;
    L12:
        Preconditions.checkState(r4, "Start minute must be in range [0, 59].");
        if (r9 < 0) goto L16;
        if (r9 > 23) goto L16;
        boolean r0 = true;
    L17:
        Preconditions.checkState(r0, "End hour must be in range [0, 23].");
        if (r10 < 0) goto L21;
        if (r10 > 59) goto L21;
        boolean r2 = true;
    L22:
        Preconditions.checkState(r2, "End minute must be in range [0, 59].");
        if ((((r7 + r8) + r9) + r10) > 0) goto L26;
        r1 = false;
    L26:
        Preconditions.checkState(r1, "Parameters can't be all 0.");
        this.zza = r7;
        this.zzb = r8;
        this.zzc = r9;
        this.zzd = r10;
        return;
    L21:
        r2 = false;
    L16:
        r0 = false;
    L11:
        r4 = false;
    L6:
        r3 = false;
        goto L7
    }

    public final boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof zzce) == true) goto L8;
        return false;
    L8:
        zzce r6 = (zzce) r5;
        if (this.zza == r6.zza) goto L11;
    L17:
        return false;
    L11:
        if (this.zzb != r6.zzb) goto L17;
        if (this.zzc != r6.zzc) goto L17;
        if (this.zzd != r6.zzd) goto L17;
        return true;
    }

    public final int hashCode() {
        return Objects.hashCode(new Object[]{Integer.valueOf(this.zza), Integer.valueOf(this.zzb), Integer.valueOf(this.zzc), Integer.valueOf(this.zzd)});
    }

    public final String toString() {
        int r0 = this.zza;
        int r1 = this.zzb;
        int r2 = this.zzc;
        int r3 = this.zzd;
        StringBuilder r4 = new StringBuilder(117);
        r4.append("UserPreferredSleepWindow [startHour=");
        r4.append(r0);
        r4.append(", startMinute=");
        r4.append(r1);
        r4.append(", endHour=");
        r4.append(r2);
        r4.append(", endMinute=");
        r4.append(r3);
        r4.append(']');
        return r4.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r3, int r4) {
        Preconditions.checkNotNull(r3);
        int r5 = SafeParcelWriter.beginObjectHeader(r3);
        SafeParcelWriter.writeInt(r3, 1, this.zza);
        SafeParcelWriter.writeInt(r3, 2, this.zzb);
        SafeParcelWriter.writeInt(r3, 3, this.zzc);
        SafeParcelWriter.writeInt(r3, 4, this.zzd);
        SafeParcelWriter.finishObjectHeader(r3, r5);
    }
}
