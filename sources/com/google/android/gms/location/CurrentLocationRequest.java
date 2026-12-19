package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.util.WorkSourceUtil;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "CurrentLocationRequestCreator")
public final class CurrentLocationRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<CurrentLocationRequest> CREATOR = null;

    @SafeParcelable.Field(defaultValueUnchecked = "Long.MAX_VALUE", getter = "getMaxUpdateAgeMillis", id = 1)
    private final long zza;

    @SafeParcelable.Field(defaultValueUnchecked = "Granularity.GRANULARITY_PERMISSION_LEVEL", getter = "getGranularity", id = 2)
    private final int zzb;

    @SafeParcelable.Field(defaultValueUnchecked = "Priority.PRIORITY_BALANCED_POWER_ACCURACY", getter = "getPriority", id = 3)
    private final int zzc;

    @SafeParcelable.Field(defaultValueUnchecked = "Long.MAX_VALUE", getter = "getDurationMillis", id = 4)
    private final long zzd;

    @SafeParcelable.Field(defaultValue = "false", getter = "isBypass", id = 5)
    private final boolean zze;

    @SafeParcelable.Field(defaultValueUnchecked = "new android.os.WorkSource()", getter = "getWorkSource", id = 6)
    private final WorkSource zzf;

    public static class Builder {
        private long zza;
        private int zzb;
        private int zzc;
        private long zzd;
        private boolean zze;

        @Nullable
        private WorkSource zzf;

        public Builder() {
            this.zza = 60000;
            this.zzc = LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY;
            this.zzd = Long.MAX_VALUE;
        }

        public Builder(@NonNull CurrentLocationRequest r3) {
            this.zza = r3.getMaxUpdateAgeMillis();
            this.zzb = r3.getGranularity();
            this.zzc = r3.getPriority();
            this.zzd = r3.getDurationMillis();
            this.zze = r3.zzb();
            this.zzf = new WorkSource(r3.zza());
        }

        @NonNull
        public CurrentLocationRequest build() {
            return new CurrentLocationRequest(this.zza, this.zzb, this.zzc, this.zzd, this.zze, new WorkSource(this.zzf));
        }

        @NonNull
        public Builder setDurationMillis(long r4) {
            if (r4 <= 0) goto L5;
            boolean r0 = true;
        L6:
            Preconditions.checkArgument(r0, "durationMillis must be greater than 0");
            this.zzd = r4;
            return this;
        L5:
            r0 = false;
            goto L6
        }

        @NonNull
        public Builder setGranularity(int r1) {
            zzbc.zza(r1);
            this.zzb = r1;
            return this;
        }

        @NonNull
        public Builder setMaxUpdateAgeMillis(long r4) {
            if (r4 < 0) goto L5;
            boolean r0 = true;
        L6:
            Preconditions.checkArgument(r0, "maxUpdateAgeMillis must be greater than or equal to 0");
            this.zza = r4;
            return this;
        L5:
            r0 = false;
            goto L6
        }

        @NonNull
        public Builder setPriority(int r5) {
            int r1 = LocationRequest.PRIORITY_NO_POWER;
            if (r5 != 100) goto L5;
        L11:
            r1 = r5;
        L12:
            boolean r3 = true;
        L13:
            Preconditions.checkArgument(r3, "priority %d must be a Priority.PRIORITY_* constants", new Object[]{Integer.valueOf(r5)});
            this.zzc = r1;
            return this;
        L5:
            if (r5 == 102) goto L11;
            if (r5 == 104) goto L11;
            if (r5 != 105) goto L10;
            r5 = LocationRequest.PRIORITY_NO_POWER;
            goto L12
        L10:
            r1 = r5;
            r3 = false;
            goto L13
        }

        @NonNull
        public final Builder zza(boolean r1) {
            this.zze = r1;
            return this;
        }

        @NonNull
        public final Builder zzb(@Nullable WorkSource r1) {
            this.zzf = r1;
            return this;
        }
    }

    static {
        CREATOR = new zzt();
    }

    @SafeParcelable.Constructor
    CurrentLocationRequest(@SafeParcelable.Param(id = 1) long r1, @SafeParcelable.Param(id = 2) int r3, @SafeParcelable.Param(id = 3) int r4, @SafeParcelable.Param(id = 4) long r5, @SafeParcelable.Param(id = 5) boolean r7, @SafeParcelable.Param(id = 6) WorkSource r8) {
        this.zza = r1;
        this.zzb = r3;
        this.zzc = r4;
        this.zzd = r5;
        this.zze = r7;
        this.zzf = r8;
    }

    public boolean equals(@Nullable Object r7) {
        if ((r7 instanceof CurrentLocationRequest) == true) goto L5;
        return false;
    L5:
        CurrentLocationRequest r8 = (CurrentLocationRequest) r7;
        if (this.zza == r8.zza) goto L8;
    L19:
        return false;
    L8:
        if (this.zzb != r8.zzb) goto L19;
        if (this.zzc != r8.zzc) goto L19;
        if (this.zzd != r8.zzd) goto L19;
        if (this.zze != r8.zze) goto L19;
        if (Objects.equal(this.zzf, r8.zzf) == false) goto L19;
        return true;
    }

    public long getDurationMillis() {
        return this.zzd;
    }

    public int getGranularity() {
        return this.zzb;
    }

    public long getMaxUpdateAgeMillis() {
        return this.zza;
    }

    public int getPriority() {
        return this.zzc;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{Long.valueOf(this.zza), Integer.valueOf(this.zzb), Integer.valueOf(this.zzc), Long.valueOf(this.zzd)});
    }

    @NonNull
    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append("CurrentLocationRequest[");
        int r1 = this.zzc;
        if (r1 != 100) goto L5;
        String r2 = "HIGH_ACCURACY";
    L16:
        r0.append(r2);
        if (this.zza == Long.MAX_VALUE) goto L20;
        r0.append(", maxAge=");
        com.google.android.gms.internal.location.zzbo.zza(this.zza, r0);
    L20:
        if (this.zzd == Long.MAX_VALUE) goto L23;
        r0.append(", duration=");
        r0.append(this.zzd);
        r0.append("ms");
    L23:
        if (this.zzb == 0) goto L26;
        r0.append(", ");
        r0.append(zzbc.zzb(this.zzb));
    L26:
        if (this.zze == false) goto L29;
        r0.append(", bypass");
    L29:
        if (WorkSourceUtil.isEmpty(this.zzf) == true) goto L31;
        r0.append(", workSource=");
        r0.append(this.zzf);
    L31:
        r0.append(']');
        return r0.toString();
    L5:
        if (r1 != 102) goto L7;
        r2 = "BALANCED_POWER_ACCURACY";
        goto L16
    L7:
        if (r1 != 104) goto L9;
        r2 = "LOW_POWER";
        goto L16
    L9:
        if (r1 != 105) goto L12;
        r2 = "PASSIVE";
        goto L16
    L12:
        throw new IllegalArgumentException();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r5, int r6) {
        int r0 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeLong(r5, 1, getMaxUpdateAgeMillis());
        SafeParcelWriter.writeInt(r5, 2, getGranularity());
        SafeParcelWriter.writeInt(r5, 3, getPriority());
        SafeParcelWriter.writeLong(r5, 4, getDurationMillis());
        SafeParcelWriter.writeBoolean(r5, 5, this.zze);
        SafeParcelWriter.writeParcelable(r5, 6, this.zzf, r6, false);
        SafeParcelWriter.finishObjectHeader(r5, r0);
    }

    @NonNull
    public final WorkSource zza() {
        return this.zzf;
    }

    public final boolean zzb() {
        return this.zze;
    }
}
