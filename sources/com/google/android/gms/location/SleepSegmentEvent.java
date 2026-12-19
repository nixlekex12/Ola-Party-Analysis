package com.google.android.gms.location;

import android.content.Intent;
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
import com.google.android.gms.common.internal.safeparcel.SafeParcelableSerializer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "SleepSegmentEventCreator")
@SafeParcelable.Reserved({1000})
public class SleepSegmentEvent extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<SleepSegmentEvent> CREATOR = null;

    @SafeParcelable.Field(getter = "getStartTimeMillis", id = 1)
    private final long zza;

    @SafeParcelable.Field(getter = "getEndTimeMillis", id = 2)
    private final long zzb;

    @SafeParcelable.Field(getter = "getStatus", id = 3)
    private final int zzc;

    @SafeParcelable.Field(getter = "getMissingDataDurationMinutes", id = 4)
    private final int zzd;

    @SafeParcelable.Field(getter = "getNinetiethPctConfidence", id = 5)
    private final int zze;

    static {
        CREATOR = new zzcc();
    }

    @ShowFirstParty
    @SafeParcelable.Constructor
    public SleepSegmentEvent(@SafeParcelable.Param(id = 1) long r3, @SafeParcelable.Param(id = 2) long r5, @SafeParcelable.Param(id = 3) int r7, @SafeParcelable.Param(id = 4) int r8, @SafeParcelable.Param(id = 5) int r9) {
        if (r3 > r5) goto L5;
        boolean r0 = true;
    L6:
        Preconditions.checkArgument(r0, "endTimeMillis must be greater than or equal to startTimeMillis");
        this.zza = r3;
        this.zzb = r5;
        this.zzc = r7;
        this.zzd = r8;
        this.zze = r9;
        return;
    L5:
        r0 = false;
        goto L6
    }

    @NonNull
    public static List<SleepSegmentEvent> extractEvents(@NonNull Intent r5) {
        Preconditions.checkNotNull(r5);
        if (hasEvents(r5) == false) goto L5;
        ArrayList r6 = (ArrayList) r5.getSerializableExtra("com.google.android.location.internal.EXTRA_SLEEP_SEGMENT_RESULT");
        if (r6 == null) goto L9;
        ArrayList r0 = new ArrayList(r6.size());
        int r1 = r6.size();
        int r2 = 0;
    L11:
        if (r2 >= r1) goto L14;
        byte[] r3 = (byte[]) r6.get(r2);
        Preconditions.checkNotNull(r3);
        r0.add((SleepSegmentEvent) SafeParcelableSerializer.deserializeFromBytes(r3, CREATOR));
        r2 = r2 + 1;
        goto L11
    L14:
        return Collections.unmodifiableList(r0);
    L9:
        return Collections.emptyList();
    L5:
        return Collections.emptyList();
    }

    public static boolean hasEvents(@Nullable Intent r1) {
        if (r1 != null) goto L6;
        return false;
    L6:
        return r1.hasExtra("com.google.android.location.internal.EXTRA_SLEEP_SEGMENT_RESULT");
    }

    public boolean equals(@Nullable Object r7) {
        if ((r7 instanceof SleepSegmentEvent) == false) goto L16;
        SleepSegmentEvent r8 = (SleepSegmentEvent) r7;
        if (this.zza != r8.getStartTimeMillis()) goto L16;
        if (this.zzb != r8.getEndTimeMillis()) goto L16;
        if (this.zzc != r8.getStatus()) goto L16;
        if (this.zzd != r8.zzd) goto L16;
        if (this.zze != r8.zze) goto L16;
        return true;
    L16:
        return false;
    }

    public long getEndTimeMillis() {
        return this.zzb;
    }

    public long getSegmentDurationMillis() {
        return this.zzb - this.zza;
    }

    public long getStartTimeMillis() {
        return this.zza;
    }

    public int getStatus() {
        return this.zzc;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{Long.valueOf(this.zza), Long.valueOf(this.zzb), Integer.valueOf(this.zzc)});
    }

    @NonNull
    public String toString() {
        long r0 = this.zza;
        long r2 = this.zzb;
        int r4 = this.zzc;
        StringBuilder r5 = new StringBuilder(84);
        r5.append("startMillis=");
        r5.append(r0);
        r5.append(", endMillis=");
        r5.append(r2);
        r5.append(", status=");
        r5.append(r4);
        return r5.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r4, int r5) {
        Preconditions.checkNotNull(r4);
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeLong(r4, 1, getStartTimeMillis());
        SafeParcelWriter.writeLong(r4, 2, getEndTimeMillis());
        SafeParcelWriter.writeInt(r4, 3, getStatus());
        SafeParcelWriter.writeInt(r4, 4, this.zzd);
        SafeParcelWriter.writeInt(r4, 5, this.zze);
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }
}
