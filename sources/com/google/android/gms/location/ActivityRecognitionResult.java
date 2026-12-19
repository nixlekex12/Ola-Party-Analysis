package com.google.android.gms.location;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelableSerializer;
import com.google.android.gms.common.util.VisibleForTesting;
import java.lang.reflect.Array;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "ActivityRecognitionResultCreator")
@SafeParcelable.Reserved({1000})
public class ActivityRecognitionResult extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<ActivityRecognitionResult> CREATOR = null;

    @SafeParcelable.Field(id = 1)
    List zza;

    @SafeParcelable.Field(id = 2)
    long zzb;

    @SafeParcelable.Field(id = 3)
    long zzc;

    @SafeParcelable.Field(id = 4)
    int zzd;

    @Nullable
    @SafeParcelable.Field(id = 5)
    Bundle zze;

    static {
        CREATOR = new zzn();
    }

    @VisibleForTesting
    public ActivityRecognitionResult(@NonNull DetectedActivity r9, long r10, long r12) {
        this(Collections.singletonList(r9), r10, r12, 0, null);
    }

    public ActivityRecognitionResult(@NonNull List<DetectedActivity> r9, long r10, long r12) {
        this(r9, r10, r12, 0, null);
    }

    @ShowFirstParty
    @SafeParcelable.Constructor
    public ActivityRecognitionResult(@NonNull @SafeParcelable.Param(id = 1) List r6, @SafeParcelable.Param(id = 2) long r7, @SafeParcelable.Param(id = 3) long r9, @SafeParcelable.Param(id = 4) int r11, @Nullable @SafeParcelable.Param(id = 5) Bundle r12) {
        boolean r0 = true;
        if (r6 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        Preconditions.checkArgument(r2, "Must have at least 1 detected activity");
        if (r7 > 0) goto L11;
    L13:
        r0 = false;
    L14:
        Preconditions.checkArgument(r0, "Must set times");
        this.zza = r6;
        this.zzb = r7;
        this.zzc = r9;
        this.zzd = r11;
        this.zze = r12;
        return;
    L11:
        if (r9 <= 0) goto L13;
    L5:
        if (r6.size() <= 0) goto L7;
        r2 = true;
        goto L8
    }

    @Nullable
    public static ActivityRecognitionResult extractResult(@NonNull Intent r3) {
        if (hasResult(r3) == true) goto L5;
    L4:
        ActivityRecognitionResult r0 = null;
    L15:
        if (r0 == null) goto L17;
        return r0;
    L17:
        List r4 = zza(r3);
        if (r4 != null) goto L20;
    L24:
        return null;
    L20:
        if (r4.isEmpty() == true) goto L24;
        return (ActivityRecognitionResult) r4.get(r4.size() - 1);
    L5:
        Bundle r1 = r3.getExtras();
        if (r1 == null) goto L4;
        Object r2 = r1.get("com.google.android.location.internal.EXTRA_ACTIVITY_RESULT");
        if ((r2 instanceof byte[]) == false) goto L13;
        r2 = SafeParcelableSerializer.deserializeFromBytes((byte[]) r2, CREATOR);
    L11:
        r0 = (ActivityRecognitionResult) r2;
        goto L15
    L13:
        if ((r2 instanceof ActivityRecognitionResult) == false) goto L4;
        goto L4
    }

    public static boolean hasResult(@Nullable Intent r3) {
        if (r3 != null) goto L6;
        return false;
    L6:
        if (r3.hasExtra("com.google.android.location.internal.EXTRA_ACTIVITY_RESULT") == false) goto L8;
        return true;
    L8:
        List r4 = zza(r3);
        if (r4 != null) goto L11;
    L13:
        return false;
    L11:
        if (r4.isEmpty() == true) goto L13;
        return true;
    }

    @Nullable
    public static List zza(@NonNull Intent r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        if (r2.hasExtra("com.google.android.location.internal.EXTRA_ACTIVITY_RESULT_LIST") == true) goto L7;
        return null;
    L7:
        return SafeParcelableSerializer.deserializeIterableFromIntentExtra(r2, "com.google.android.location.internal.EXTRA_ACTIVITY_RESULT_LIST", CREATOR);
    }

    private static boolean zzb(@Nullable Bundle r9, @Nullable Bundle r10) {
        if (r9 != null) goto L7;
        if (r10 != null) goto L6;
        return true;
    L6:
        return false;
    L7:
        if (r10 != null) goto L10;
        return false;
    L10:
        if (r9.size() == r10.size()) goto L12;
        return false;
    L12:
        Iterator<String> r2 = r9.keySet().iterator();
    L14:
        if (r2.hasNext() == false) goto L45;
        String r3 = r2.next();
        if (r10.containsKey(r3) == false) goto L17;
        Object r4 = r9.get(r3);
        Object r5 = r10.get(r3);
        if (r4 == null) goto L20;
        if ((r4 instanceof Bundle) == true) goto L25;
        if (r4.getClass().isArray() == true) goto L29;
        if (r4.equals(r5) == true) goto L14;
        return false;
    L29:
        if (r5 == null) goto L41;
        if (r5.getClass().isArray() == false) goto L41;
        int r6 = Array.getLength(r4);
        if (r6 != Array.getLength(r5)) goto L41;
        int r7 = 0;
    L36:
        if (r7 >= r6) goto L14;
        if (Objects.equal(Array.get(r4, r7), Array.get(r5, r7)) == false) goto L41;
        r7 = r7 + 1;
    L41:
        return false;
    L25:
        if (zzb(r9.getBundle(r3), r10.getBundle(r3)) == true) goto L14;
        return false;
    L20:
        if (r5 == null) goto L14;
        return false;
    L17:
        return false;
    L45:
        return true;
    }

    @ShowFirstParty
    public final boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if (r8 != null) goto L8;
    L21:
        return false;
    L8:
        if (getClass() != r8.getClass()) goto L21;
        ActivityRecognitionResult r9 = (ActivityRecognitionResult) r8;
        if (this.zzb != r9.zzb) goto L21;
        if (this.zzc != r9.zzc) goto L21;
        if (this.zzd != r9.zzd) goto L21;
        if (Objects.equal(this.zza, r9.zza) == false) goto L21;
        if (zzb(this.zze, r9.zze) == false) goto L21;
        return true;
    }

    public int getActivityConfidence(int r4) {
        Iterator r0 = this.zza.iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        DetectedActivity r1 = (DetectedActivity) r0.next();
        if (r1.getType() != r4) goto L4;
        return r1.getConfidence();
    L9:
        return 0;
    }

    public long getElapsedRealtimeMillis() {
        return this.zzc;
    }

    @NonNull
    public DetectedActivity getMostProbableActivity() {
        return (DetectedActivity) this.zza.get(0);
    }

    @NonNull
    public List<DetectedActivity> getProbableActivities() {
        return this.zza;
    }

    public long getTime() {
        return this.zzb;
    }

    @ShowFirstParty
    public final int hashCode() {
        return Objects.hashCode(new Object[]{Long.valueOf(this.zzb), Long.valueOf(this.zzc), Integer.valueOf(this.zzd), this.zza, this.zze});
    }

    @NonNull
    public String toString() {
        String r0 = String.valueOf(this.zza);
        long r1 = this.zzb;
        long r3 = this.zzc;
        StringBuilder r6 = new StringBuilder(r0.length() + 124);
        r6.append("ActivityRecognitionResult [probableActivities=");
        r6.append(r0);
        r6.append(", timeMillis=");
        r6.append(r1);
        r6.append(", elapsedRealtimeMillis=");
        r6.append(r3);
        r6.append("]");
        return r6.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r5, int r6) {
        int r7 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeTypedList(r5, 1, this.zza, false);
        SafeParcelWriter.writeLong(r5, 2, this.zzb);
        SafeParcelWriter.writeLong(r5, 3, this.zzc);
        SafeParcelWriter.writeInt(r5, 4, this.zzd);
        SafeParcelWriter.writeBundle(r5, 5, this.zze, false);
        SafeParcelWriter.finishObjectHeader(r5, r7);
    }
}
