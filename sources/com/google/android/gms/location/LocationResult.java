package com.google.android.gms.location;

import android.content.Intent;
import android.location.Location;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "LocationResultCreator")
@SafeParcelable.Reserved({1000})
public final class LocationResult extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<LocationResult> CREATOR = null;
    static final List zza = null;

    @SafeParcelable.Field(defaultValueUnchecked = "LocationResult.DEFAULT_LOCATIONS", getter = "getLocations", id = 1)
    private final List zzb;

    static {
        zza = Collections.emptyList();
        CREATOR = new zzbp();
    }

    @SafeParcelable.Constructor
    LocationResult(@SafeParcelable.Param(id = 1) List r1) {
        this.zzb = r1;
    }

    @NonNull
    public static LocationResult create(@NonNull List<Location> r1) {
        if (r1 != null) goto L5;
        r1 = zza;
    L5:
        return new LocationResult(r1);
    }

    @Nullable
    public static LocationResult extractResult(@NonNull Intent r1) {
        if (hasResult(r1) == true) goto L7;
        return null;
    L7:
        return (LocationResult) r1.getParcelableExtra("com.google.android.gms.location.EXTRA_LOCATION_RESULT");
    }

    public static boolean hasResult(@NonNull Intent r1) {
        if (r1 != null) goto L6;
        return false;
    L6:
        return r1.hasExtra("com.google.android.gms.location.EXTRA_LOCATION_RESULT");
    }

    public boolean equals(@Nullable Object r10) {
        if ((r10 instanceof LocationResult) == false) goto L31;
        LocationResult r11 = (LocationResult) r10;
        if (Build.VERSION.SDK_INT < 31) goto L9;
        return this.zzb.equals(r11.zzb);
    L9:
        if (this.zzb.size() == r11.zzb.size()) goto L11;
        return false;
    L11:
        Iterator r0 = this.zzb.iterator();
        Iterator r12 = r11.zzb.iterator();
    L13:
        if (r0.hasNext() == false) goto L29;
        Location r2 = (Location) r0.next();
        Location r3 = (Location) r12.next();
        if (Double.compare(r2.getLatitude(), r3.getLatitude()) != 0) goto L16;
        if (Double.compare(r2.getLongitude(), r3.getLongitude()) != 0) goto L19;
        if (r2.getTime() != r3.getTime()) goto L22;
        if (r2.getElapsedRealtimeNanos() != r3.getElapsedRealtimeNanos()) goto L25;
        if (Objects.equal(r2.getProvider(), r3.getProvider()) == true) goto L13;
        return false;
    L25:
        return false;
    L22:
        return false;
    L19:
        return false;
    L16:
        return false;
    L29:
        return true;
    L31:
        return false;
    }

    @Nullable
    public Location getLastLocation() {
        int r0 = this.zzb.size();
        if (r0 != 0) goto L7;
        return null;
    L7:
        return (Location) this.zzb.get(r0 - 1);
    }

    @NonNull
    public List<Location> getLocations() {
        return this.zzb;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{this.zzb});
    }

    @NonNull
    public String toString() {
        return "LocationResult".concat(String.valueOf(this.zzb));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r4, int r5) {
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeTypedList(r4, 1, getLocations(), false);
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }
}
