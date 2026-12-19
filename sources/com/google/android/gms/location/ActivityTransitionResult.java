package com.google.android.gms.location;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelableSerializer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "ActivityTransitionResultCreator")
@SafeParcelable.Reserved({1000})
public class ActivityTransitionResult extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ActivityTransitionResult> CREATOR = null;

    @SafeParcelable.Field(getter = "getTransitionEvents", id = 1)
    private final List zza;

    @Nullable
    @SafeParcelable.Field(getter = "getExtras", id = 2)
    private Bundle zzb;

    static {
        CREATOR = new zzs();
    }

    public ActivityTransitionResult(@NonNull @SafeParcelable.Param(id = 1) List<ActivityTransitionEvent> r8) {
        Preconditions.checkNotNull(r8, "transitionEvents list can't be null.");
        if (r8.isEmpty() == true) goto L12;
        int r1 = 1;
    L6:
        if (r1 >= r8.size()) goto L12;
        if (r8.get(r1).getElapsedRealTimeNanos() < r8.get(r1 - 1).getElapsedRealTimeNanos()) goto L10;
        boolean r2 = true;
    L11:
        Preconditions.checkArgument(r2);
        r1 = r1 + 1;
        goto L6
    L10:
        r2 = false;
    L12:
        this.zza = Collections.unmodifiableList(r8);
    }

    @ShowFirstParty
    @SafeParcelable.Constructor
    public ActivityTransitionResult(@NonNull @SafeParcelable.Param(id = 1) List r1, @Nullable @SafeParcelable.Param(id = 2) Bundle r2) {
        this(r1);
        this.zzb = r2;
    }

    @Nullable
    public static ActivityTransitionResult extractResult(@NonNull Intent r2) {
        if (hasResult(r2) == true) goto L7;
        return null;
    L7:
        return (ActivityTransitionResult) SafeParcelableSerializer.deserializeFromIntentExtra(r2, "com.google.android.location.internal.EXTRA_ACTIVITY_TRANSITION_RESULT", CREATOR);
    }

    public static boolean hasResult(@Nullable Intent r1) {
        if (r1 != null) goto L6;
        return false;
    L6:
        return r1.hasExtra("com.google.android.location.internal.EXTRA_ACTIVITY_TRANSITION_RESULT");
    }

    public boolean equals(@Nullable Object r3) {
        if (this != r3) goto L5;
        return true;
    L5:
        if (r3 != null) goto L7;
        return false;
    L7:
        if (getClass() == r3.getClass()) goto L10;
        return false;
    L10:
        return this.zza.equals(((ActivityTransitionResult) r3).zza);
    }

    @NonNull
    public List<ActivityTransitionEvent> getTransitionEvents() {
        return this.zza;
    }

    public int hashCode() {
        return this.zza.hashCode();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r4, int r5) {
        Preconditions.checkNotNull(r4);
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeTypedList(r4, 1, getTransitionEvents(), false);
        SafeParcelWriter.writeBundle(r4, 2, this.zzb, false);
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }
}
