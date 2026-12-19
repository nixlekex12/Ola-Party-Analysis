package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "LocationRequestCreator")
@SafeParcelable.Reserved({1000})
public final class LocationRequest extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<LocationRequest> CREATOR = null;

    @Deprecated
    public static final int PRIORITY_BALANCED_POWER_ACCURACY = 102;

    @Deprecated
    public static final int PRIORITY_HIGH_ACCURACY = 100;

    @Deprecated
    public static final int PRIORITY_LOW_POWER = 104;

    @Deprecated
    public static final int PRIORITY_NO_POWER = 105;

    @SafeParcelable.Field(defaultValueUnchecked = "Priority.PRIORITY_BALANCED_POWER_ACCURACY", id = 1)
    int zza;

    @SafeParcelable.Field(defaultValueUnchecked = "LocationRequest.DEFAULT_INTERVAL", id = 2)
    long zzb;

    @SafeParcelable.Field(defaultValueUnchecked = "LocationRequest.DEFAULT_FASTEST_INTERVAL", id = 3)
    long zzc;

    @SafeParcelable.Field(defaultValue = "false", id = 4)
    boolean zzd;

    @SafeParcelable.Field(defaultValueUnchecked = "Long.MAX_VALUE", id = 5)
    long zze;

    @SafeParcelable.Field(defaultValueUnchecked = "Integer.MAX_VALUE", id = 6)
    int zzf;

    @SafeParcelable.Field(defaultValue = "0", id = 7)
    float zzg;

    @SafeParcelable.Field(defaultValue = "0", id = 8)
    long zzh;

    @SafeParcelable.Field(defaultValue = "false", id = 9)
    boolean zzi;

    static {
        CREATOR = new zzbo();
    }

    @Deprecated
    public LocationRequest() {
        this(PRIORITY_BALANCED_POWER_ACCURACY, 3600000, 600000, false, Long.MAX_VALUE, Integer.MAX_VALUE, 0.0f, 0, false);
    }

    @SafeParcelable.Constructor
    LocationRequest(@SafeParcelable.Param(id = 1) int r1, @SafeParcelable.Param(id = 2) long r2, @SafeParcelable.Param(id = 3) long r4, @SafeParcelable.Param(id = 4) boolean r6, @SafeParcelable.Param(id = 5) long r7, @SafeParcelable.Param(id = 6) int r9, @SafeParcelable.Param(id = 7) float r10, @SafeParcelable.Param(id = 8) long r11, @SafeParcelable.Param(id = 9) boolean r13) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r4;
        this.zzd = r6;
        this.zze = r7;
        this.zzf = r9;
        this.zzg = r10;
        this.zzh = r11;
        this.zzi = r13;
    }

    @NonNull
    public static LocationRequest create() {
        return new LocationRequest(PRIORITY_BALANCED_POWER_ACCURACY, 3600000, 600000, false, Long.MAX_VALUE, Integer.MAX_VALUE, 0.0f, 0, true);
    }

    public boolean equals(@Nullable Object r7) {
        if ((r7 instanceof LocationRequest) == false) goto L24;
        LocationRequest r8 = (LocationRequest) r7;
        if (this.zza != r8.zza) goto L24;
        if (this.zzb != r8.zzb) goto L24;
        if (this.zzc != r8.zzc) goto L24;
        if (this.zzd != r8.zzd) goto L24;
        if (this.zze != r8.zze) goto L24;
        if (this.zzf != r8.zzf) goto L24;
        if (this.zzg != r8.zzg) goto L24;
        if (getMaxWaitTime() != r8.getMaxWaitTime()) goto L24;
        if (this.zzi != r8.zzi) goto L24;
        return true;
    L24:
        return false;
    }

    public long getExpirationTime() {
        return this.zze;
    }

    public long getFastestInterval() {
        return this.zzc;
    }

    public long getInterval() {
        return this.zzb;
    }

    public long getMaxWaitTime() {
        long r0 = this.zzh;
        long r2 = this.zzb;
        if (r0 >= r2) goto L5;
        return r2;
    L5:
        return r0;
    }

    public int getNumUpdates() {
        return this.zzf;
    }

    public int getPriority() {
        return this.zza;
    }

    public float getSmallestDisplacement() {
        return this.zzg;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{Integer.valueOf(this.zza), Long.valueOf(this.zzb), Float.valueOf(this.zzg), Long.valueOf(this.zzh)});
    }

    public boolean isFastestIntervalExplicitlySet() {
        return this.zzd;
    }

    public boolean isWaitForAccurateLocation() {
        return this.zzi;
    }

    @NonNull
    public LocationRequest setExpirationDuration(long r8) {
        long r0 = SystemClock.elapsedRealtime();
        long r2 = Long.MAX_VALUE;
        if (r8 > (Long.MAX_VALUE - r0)) goto L6;
        r2 = r8 + r0;
    L6:
        this.zze = r2;
        if (r2 >= 0) goto L9;
        this.zze = 0;
    L9:
        return this;
    }

    @NonNull
    @Deprecated
    public LocationRequest setExpirationTime(long r4) {
        this.zze = r4;
        if (r4 >= 0) goto L5;
        this.zze = 0;
    L5:
        return this;
    }

    @NonNull
    public LocationRequest setFastestInterval(long r6) {
        if (r6 < 0) goto L5;
        boolean r2 = true;
    L6:
        Preconditions.checkArgument(r2, "illegal fastest interval: %d", new Object[]{Long.valueOf(r6)});
        this.zzd = true;
        this.zzc = r6;
        return this;
    L5:
        r2 = false;
        goto L6
    }

    @NonNull
    public LocationRequest setInterval(long r6) {
        if (r6 < 0) goto L5;
        boolean r2 = true;
    L6:
        Preconditions.checkArgument(r2, "illegal interval: %d", new Object[]{Long.valueOf(r6)});
        this.zzb = r6;
        if (this.zzd == true) goto L9;
        this.zzc = (long) (r6 / 6.0d);
    L9:
        return this;
    L5:
        r2 = false;
        goto L6
    }

    @NonNull
    public LocationRequest setMaxWaitTime(long r6) {
        if (r6 < 0) goto L5;
        boolean r2 = true;
    L6:
        Preconditions.checkArgument(r2, "illegal max wait time: %d", new Object[]{Long.valueOf(r6)});
        this.zzh = r6;
        return this;
    L5:
        r2 = false;
        goto L6
    }

    @NonNull
    public LocationRequest setNumUpdates(int r4) {
        if (r4 <= 0) goto L5;
        this.zzf = r4;
        return this;
    L5:
        StringBuilder r1 = new StringBuilder(31);
        r1.append("invalid numUpdates: ");
        r1.append(r4);
        throw new IllegalArgumentException(r1.toString());
    }

    @NonNull
    public LocationRequest setPriority(int r5) {
        if (r5 != 100) goto L5;
    L11:
        boolean r0 = true;
    L12:
        Preconditions.checkArgument(r0, "illegal priority: %d", new Object[]{Integer.valueOf(r5)});
        this.zza = r5;
        return this;
    L5:
        if (r5 == 102) goto L11;
        if (r5 == 104) goto L11;
        if (r5 != 105) goto L10;
        r5 = PRIORITY_NO_POWER;
        goto L11
    L10:
        r0 = false;
        goto L12
    }

    @NonNull
    public LocationRequest setSmallestDisplacement(float r4) {
        if (r4 < 0.0f) goto L6;
        this.zzg = r4;
        return this;
    L6:
        StringBuilder r1 = new StringBuilder(37);
        r1.append("invalid displacement: ");
        r1.append(r4);
        throw new IllegalArgumentException(r1.toString());
    }

    @NonNull
    public LocationRequest setWaitForAccurateLocation(boolean r1) {
        this.zzi = r1;
        return this;
    }

    @NonNull
    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append("Request[");
        int r1 = this.zza;
        if (r1 != 100) goto L5;
        String r2 = "PRIORITY_HIGH_ACCURACY";
    L14:
        r0.append(r2);
        if (this.zza == 105) goto L17;
        r0.append(" requested=");
        r0.append(this.zzb);
        r0.append("ms");
    L17:
        r0.append(" fastest=");
        r0.append(this.zzc);
        r0.append("ms");
        if (this.zzh <= this.zzb) goto L21;
        r0.append(" maxWait=");
        r0.append(this.zzh);
        r0.append("ms");
    L21:
        if (this.zzg <= 0.0f) goto L23;
        r0.append(" smallestDisplacement=");
        r0.append(this.zzg);
        r0.append("m");
    L23:
        long r3 = this.zze;
        if (r3 == Long.MAX_VALUE) goto L27;
        long r5 = SystemClock.elapsedRealtime();
        r0.append(" expireIn=");
        r0.append(r3 - r5);
        r0.append("ms");
    L27:
        if (this.zzf == Integer.MAX_VALUE) goto L29;
        r0.append(" num=");
        r0.append(this.zzf);
    L29:
        r0.append(']');
        return r0.toString();
    L5:
        if (r1 != 102) goto L7;
        r2 = "PRIORITY_BALANCED_POWER_ACCURACY";
        goto L14
    L7:
        if (r1 == 104) goto L11;
        if (r1 == 105) goto L10;
        r2 = "???";
        goto L14
    L10:
        r2 = "PRIORITY_NO_POWER";
        goto L14
    L11:
        r2 = "PRIORITY_LOW_POWER";
        goto L14
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r4, int r5) {
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeInt(r4, 1, this.zza);
        SafeParcelWriter.writeLong(r4, 2, this.zzb);
        SafeParcelWriter.writeLong(r4, 3, this.zzc);
        SafeParcelWriter.writeBoolean(r4, 4, this.zzd);
        SafeParcelWriter.writeLong(r4, 5, this.zze);
        SafeParcelWriter.writeInt(r4, 6, this.zzf);
        SafeParcelWriter.writeFloat(r4, 7, this.zzg);
        SafeParcelWriter.writeLong(r4, 8, this.zzh);
        SafeParcelWriter.writeBoolean(r4, 9, this.zzi);
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }
}
