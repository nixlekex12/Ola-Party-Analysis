package com.google.android.gms.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
@SafeParcelable.Class(creator = "FeatureCreator")
public class Feature extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<Feature> CREATOR = null;

    @SafeParcelable.Field(getter = "getName", id = 1)
    private final String zza;

    @SafeParcelable.Field(getter = "getOldVersion", id = 2)
    @Deprecated
    private final int zzb;

    @SafeParcelable.Field(defaultValue = "-1", getter = "getVersion", id = 3)
    private final long zzc;

    static {
        CREATOR = new zzc();
    }

    @SafeParcelable.Constructor
    public Feature(@NonNull @SafeParcelable.Param(id = 1) String r1, @SafeParcelable.Param(id = 2) int r2, @SafeParcelable.Param(id = 3) long r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    @KeepForSdk
    public Feature(@NonNull String r1, long r2) {
        this.zza = r1;
        this.zzc = r2;
        this.zzb = -1;
    }

    public final boolean equals(@Nullable Object r7) {
        if ((r7 instanceof Feature) == false) goto L16;
        Feature r8 = (Feature) r7;
        if (getName() == null) goto L9;
        if (getName().equals(r8.getName()) == false) goto L9;
    L13:
        if (getVersion() != r8.getVersion()) goto L16;
        return true;
    L9:
        if (getName() != null) goto L16;
        if (r8.getName() == null) goto L13;
    L16:
        return false;
    }

    @NonNull
    @KeepForSdk
    public String getName() {
        return this.zza;
    }

    @KeepForSdk
    public long getVersion() {
        long r0 = this.zzc;
        if (r0 == (-1)) goto L5;
        return r0;
    L5:
        return this.zzb;
    }

    public final int hashCode() {
        return Objects.hashCode(new Object[]{getName(), Long.valueOf(getVersion())});
    }

    @NonNull
    public final String toString() {
        Objects.ToStringHelper r0 = Objects.toStringHelper(this);
        r0.add("name", getName());
        r0.add("version", Long.valueOf(getVersion()));
        return r0.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel r4, int r5) {
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeString(r4, 1, getName(), false);
        SafeParcelWriter.writeInt(r4, 2, this.zzb);
        SafeParcelWriter.writeLong(r4, 3, getVersion());
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }
}
