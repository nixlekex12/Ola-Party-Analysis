package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.util.Comparator;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "DetectedActivityCreator")
@SafeParcelable.Reserved({1000})
public class DetectedActivity extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<DetectedActivity> CREATOR = null;

    @NonNull
    public static final Comparator zza = null;

    @SafeParcelable.Field(id = 1)
    int zzb;

    @SafeParcelable.Field(id = 2)
    int zzc;

    static {
        zza = new zzu();
        CREATOR = new zzv();
    }

    @SafeParcelable.Constructor
    public DetectedActivity(@SafeParcelable.Param(id = 1) int r1, @SafeParcelable.Param(id = 2) int r2) {
        this.zzb = r1;
        this.zzc = r2;
    }

    @ShowFirstParty
    public final boolean equals(@Nullable Object r4) {
        if ((r4 instanceof DetectedActivity) == false) goto L10;
        DetectedActivity r5 = (DetectedActivity) r4;
        if (this.zzb != r5.zzb) goto L10;
        if (this.zzc != r5.zzc) goto L10;
        return true;
    L10:
        return false;
    }

    public int getConfidence() {
        return this.zzc;
    }

    public int getType() {
        int r0 = this.zzb;
        if (r0 > 22) goto L7;
        if (r0 < 0) goto L9;
        return r0;
    L9:
        return 4;
    L7:
        return 4;
    }

    @ShowFirstParty
    public final int hashCode() {
        return Objects.hashCode(new Object[]{Integer.valueOf(this.zzb), Integer.valueOf(this.zzc)});
    }

    @NonNull
    public String toString() {
        int r0 = getType();
        if (r0 != 0) goto L5;
        String r1 = "IN_VEHICLE";
    L33:
        int r2 = this.zzc;
        StringBuilder r3 = new StringBuilder(String.valueOf(r1).length() + 48);
        r3.append("DetectedActivity [type=");
        r3.append(r1);
        r3.append(", confidence=");
        r3.append(r2);
        r3.append("]");
        return r3.toString();
    L5:
        if (r0 != 1) goto L7;
        r1 = "ON_BICYCLE";
        goto L33
    L7:
        if (r0 != 2) goto L9;
        r1 = "ON_FOOT";
        goto L33
    L9:
        if (r0 != 3) goto L11;
        r1 = "STILL";
        goto L33
    L11:
        if (r0 != 4) goto L13;
        r1 = GrsBaseInfo.CountryCodeSource.UNKNOWN;
        goto L33
    L13:
        if (r0 != 5) goto L15;
        r1 = "TILTING";
        goto L33
    L15:
        if (r0 != 7) goto L17;
        r1 = "WALKING";
        goto L33
    L17:
        if (r0 != 8) goto L19;
        r1 = "RUNNING";
        goto L33
    L19:
        if (r0 != 16) goto L21;
        r1 = "IN_ROAD_VEHICLE";
        goto L33
    L21:
        if (r0 == 17) goto L23;
        r1 = Integer.toString(r0);
        goto L33
    L23:
        r1 = "IN_RAIL_VEHICLE";
        goto L33
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r3, int r4) {
        Preconditions.checkNotNull(r3);
        int r5 = SafeParcelWriter.beginObjectHeader(r3);
        SafeParcelWriter.writeInt(r3, 1, this.zzb);
        SafeParcelWriter.writeInt(r3, 2, this.zzc);
        SafeParcelWriter.finishObjectHeader(r3, r5);
    }
}
