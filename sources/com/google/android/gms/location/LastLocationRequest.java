package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "LastLocationRequestCreator")
public final class LastLocationRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<LastLocationRequest> CREATOR = null;

    @SafeParcelable.Field(defaultValueUnchecked = "Long.MAX_VALUE", getter = "getMaxUpdateAgeMillis", id = 1)
    private final long zza;

    @SafeParcelable.Field(defaultValueUnchecked = "com.google.android.gms.location.Granularity.GRANULARITY_PERMISSION_LEVEL", getter = "getGranularity", id = 2)
    private final int zzb;

    @SafeParcelable.Field(defaultValue = "false", getter = "isBypass", id = 3)
    private final boolean zzc;

    public static class Builder {
        private long zza;
        private int zzb;
        private boolean zzc;

        public Builder() {
            this.zza = Long.MAX_VALUE;
        }

        public Builder(@NonNull LastLocationRequest r3) {
            this.zza = r3.getMaxUpdateAgeMillis();
            this.zzb = r3.getGranularity();
            this.zzc = r3.zza();
        }

        @NonNull
        public LastLocationRequest build() {
            return new LastLocationRequest(this.zza, this.zzb, this.zzc);
        }

        @NonNull
        public Builder setGranularity(int r1) {
            zzbc.zza(r1);
            this.zzb = r1;
            return this;
        }

        @NonNull
        public Builder setMaxUpdateAgeMillis(long r4) {
            if (r4 <= 0) goto L5;
            boolean r0 = true;
        L6:
            Preconditions.checkArgument(r0, "maxUpdateAgeMillis must be greater than 0");
            this.zza = r4;
            return this;
        L5:
            r0 = false;
            goto L6
        }
    }

    static {
        CREATOR = new zzbm();
    }

    @SafeParcelable.Constructor
    LastLocationRequest(@SafeParcelable.Param(id = 1) long r1, @SafeParcelable.Param(id = 2) int r3, @SafeParcelable.Param(id = 3) boolean r4) {
        this.zza = r1;
        this.zzb = r3;
        this.zzc = r4;
    }

    public boolean equals(@Nullable Object r7) {
        if ((r7 instanceof LastLocationRequest) == true) goto L5;
        return false;
    L5:
        LastLocationRequest r8 = (LastLocationRequest) r7;
        if (this.zza == r8.zza) goto L8;
    L13:
        return false;
    L8:
        if (this.zzb != r8.zzb) goto L13;
        if (this.zzc != r8.zzc) goto L13;
        return true;
    }

    public int getGranularity() {
        return this.zzb;
    }

    public long getMaxUpdateAgeMillis() {
        return this.zza;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{Long.valueOf(this.zza), Integer.valueOf(this.zzb), Boolean.valueOf(this.zzc)});
    }

    @NonNull
    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append("LastLocationRequest[");
        if (this.zza == Long.MAX_VALUE) goto L6;
        r0.append("maxAge=");
        com.google.android.gms.internal.location.zzbo.zza(this.zza, r0);
    L6:
        if (this.zzb == 0) goto L9;
        r0.append(", ");
        r0.append(zzbc.zzb(this.zzb));
    L9:
        if (this.zzc == false) goto L11;
        r0.append(", bypass");
    L11:
        r0.append(']');
        return r0.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r4, int r5) {
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeLong(r4, 1, getMaxUpdateAgeMillis());
        SafeParcelWriter.writeInt(r4, 2, getGranularity());
        SafeParcelWriter.writeBoolean(r4, 3, this.zzc);
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }

    public final boolean zza() {
        return this.zzc;
    }
}
