package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes3.dex */
@ShowFirstParty
@SafeParcelable.Class(creator = "ActivityRecognitionRequestCreator")
@SafeParcelable.Reserved({1000})
public final class zzl extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzl> CREATOR = null;

    @SafeParcelable.Field(getter = "getIntervalMillis", id = 1)
    private final long zza;

    @SafeParcelable.Field(getter = "getTriggerUpdate", id = 2)
    private final boolean zzb;

    @Nullable
    @SafeParcelable.Field(getter = "getWorkSource", id = 3)
    private final WorkSource zzc;

    @Nullable
    @SafeParcelable.Field(getter = "getTag", id = 4)
    private final String zzd;

    @Nullable
    @SafeParcelable.Field(getter = "getNondefaultActivities", id = 5)
    private final int[] zze;

    @SafeParcelable.Field(getter = "getRequestSensorData", id = 6)
    private final boolean zzf;

    @Nullable
    @SafeParcelable.Field(getter = "getAccountName", id = 7)
    private final String zzg;

    @SafeParcelable.Field(defaultValueUnchecked = "ActivityRecognitionRequest.DEFAULT_MAX_REPORT_LATENCY_MILLIS", getter = "getMaxReportLatencyMillis", id = 8)
    private final long zzh;

    @Nullable
    @SafeParcelable.Field(getter = "getContextAttributionTag", id = 9)
    private String zzi;

    static {
        CREATOR = new zzm();
    }

    @SafeParcelable.Constructor
    zzl(@SafeParcelable.Param(id = 1) long r1, @SafeParcelable.Param(id = 2) boolean r3, @Nullable @SafeParcelable.Param(id = 3) WorkSource r4, @Nullable @SafeParcelable.Param(id = 4) String r5, @Nullable @SafeParcelable.Param(id = 5) int[] r6, @SafeParcelable.Param(id = 6) boolean r7, @Nullable @SafeParcelable.Param(id = 7) String r8, @SafeParcelable.Param(id = 8) long r9, @Nullable @SafeParcelable.Param(id = 9) String r11) {
        this.zza = r1;
        this.zzb = r3;
        this.zzc = r4;
        this.zzd = r5;
        this.zze = r6;
        this.zzf = r7;
        this.zzg = r8;
        this.zzh = r9;
        this.zzi = r11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r5, int r6) {
        Preconditions.checkNotNull(r5);
        int r0 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeLong(r5, 1, this.zza);
        SafeParcelWriter.writeBoolean(r5, 2, this.zzb);
        SafeParcelWriter.writeParcelable(r5, 3, this.zzc, r6, false);
        SafeParcelWriter.writeString(r5, 4, this.zzd, false);
        SafeParcelWriter.writeIntArray(r5, 5, this.zze, false);
        SafeParcelWriter.writeBoolean(r5, 6, this.zzf);
        SafeParcelWriter.writeString(r5, 7, this.zzg, false);
        SafeParcelWriter.writeLong(r5, 8, this.zzh);
        SafeParcelWriter.writeString(r5, 9, this.zzi, false);
        SafeParcelWriter.finishObjectHeader(r5, r0);
    }

    public final zzl zza(@Nullable String r1) {
        this.zzi = r1;
        return this;
    }
}
