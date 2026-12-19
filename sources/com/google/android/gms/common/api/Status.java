package com.google.android.gms.common.api;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.activity.result.IntentSenderRequest;
import androidx.activity.result.b;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.CheckReturnValue;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import com.huawei.hms.adapter.internal.CommonCode;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;

/* JADX INFO: loaded from: classes2.dex */
@SafeParcelable.Class(creator = "StatusCreator")
public final class Status extends AbstractSafeParcelable implements Result, ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<Status> CREATOR = null;

    @NonNull
    @ShowFirstParty
    @KeepForSdk
    public static final Status RESULT_CANCELED = null;

    @NonNull
    @KeepForSdk
    public static final Status RESULT_DEAD_CLIENT = null;

    @NonNull
    @ShowFirstParty
    @KeepForSdk
    public static final Status RESULT_INTERNAL_ERROR = null;

    @NonNull
    @ShowFirstParty
    @KeepForSdk
    public static final Status RESULT_INTERRUPTED = null;

    @NonNull
    @ShowFirstParty
    @KeepForSdk
    public static final Status RESULT_SUCCESS = null;

    @NonNull
    @ShowFirstParty
    @KeepForSdk
    public static final Status RESULT_SUCCESS_CACHE = null;

    @NonNull
    @ShowFirstParty
    @KeepForSdk
    public static final Status RESULT_TIMEOUT = null;

    @NonNull
    @ShowFirstParty
    public static final Status zza = null;

    @SafeParcelable.Field(getter = "getStatusCode", id = 1)
    private final int zzb;

    @Nullable
    @SafeParcelable.Field(getter = "getStatusMessage", id = 2)
    private final String zzc;

    @Nullable
    @SafeParcelable.Field(getter = "getPendingIntent", id = 3)
    private final PendingIntent zzd;

    @Nullable
    @SafeParcelable.Field(getter = "getConnectionResult", id = 4)
    private final ConnectionResult zze;

    static {
        RESULT_SUCCESS_CACHE = new Status(-1);
        RESULT_SUCCESS = new Status(0);
        RESULT_INTERRUPTED = new Status(14);
        RESULT_INTERNAL_ERROR = new Status(8);
        RESULT_TIMEOUT = new Status(15);
        RESULT_CANCELED = new Status(16);
        zza = new Status(17);
        RESULT_DEAD_CLIENT = new Status(18);
        CREATOR = new zzb();
    }

    public Status(int r2) {
        this(r2, null);
    }

    public Status(int r2, @Nullable String r3) {
        this(r2, r3, null);
    }

    public Status(int r2, @Nullable String r3, @Nullable PendingIntent r4) {
        this(r2, r3, r4, null);
    }

    @SafeParcelable.Constructor
    Status(@SafeParcelable.Param(id = 1) int r1, @Nullable @SafeParcelable.Param(id = 2) String r2, @Nullable @SafeParcelable.Param(id = 3) PendingIntent r3, @Nullable @SafeParcelable.Param(id = 4) ConnectionResult r4) {
        this.zzb = r1;
        this.zzc = r2;
        this.zzd = r3;
        this.zze = r4;
    }

    public Status(@NonNull ConnectionResult r2, @NonNull String r3) {
        this(r2, r3, 17);
    }

    @KeepForSdk
    @Deprecated
    public Status(@NonNull ConnectionResult r2, @NonNull String r3, int r4) {
        this(r4, r3, r2.getResolution(), r2);
    }

    public boolean equals(@Nullable Object r4) {
        if ((r4 instanceof Status) == true) goto L5;
        return false;
    L5:
        Status r5 = (Status) r4;
        if (this.zzb == r5.zzb) goto L8;
    L15:
        return false;
    L8:
        if (Objects.equal(this.zzc, r5.zzc) == false) goto L15;
        if (Objects.equal(this.zzd, r5.zzd) == false) goto L15;
        if (Objects.equal(this.zze, r5.zze) == false) goto L15;
        return true;
    }

    @Nullable
    public ConnectionResult getConnectionResult() {
        return this.zze;
    }

    @Nullable
    public PendingIntent getResolution() {
        return this.zzd;
    }

    @Override // com.google.android.gms.common.api.Result
    @NonNull
    @CanIgnoreReturnValue
    public Status getStatus() {
        return this;
    }

    @ResultIgnorabilityUnspecified
    public int getStatusCode() {
        return this.zzb;
    }

    @Nullable
    public String getStatusMessage() {
        return this.zzc;
    }

    public boolean hasResolution() {
        if (this.zzd == null) goto L6;
        return true;
    L6:
        return false;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{Integer.valueOf(this.zzb), this.zzc, this.zzd, this.zze});
    }

    public boolean isCanceled() {
        if (this.zzb != 16) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean isInterrupted() {
        if (this.zzb != 14) goto L6;
        return true;
    L6:
        return false;
    }

    @CheckReturnValue
    public boolean isSuccess() {
        if (this.zzb > 0) goto L6;
        return true;
    L6:
        return false;
    }

    public void startResolutionForResult(@NonNull Activity r9, int r10) throws IntentSender.SendIntentException {
        if (hasResolution() == true) goto L5;
        return;
    L5:
        PendingIntent r0 = this.zzd;
        Preconditions.checkNotNull(r0);
        r9.startIntentSenderForResult(r0.getIntentSender(), r10, null, 0, 0, 0);
    }

    public void startResolutionForResult(@NonNull b<IntentSenderRequest> r3) {
        if (hasResolution() == true) goto L5;
        return;
    L5:
        PendingIntent r0 = this.zzd;
        Preconditions.checkNotNull(r0);
        r3.b(new IntentSenderRequest.b(r0.getIntentSender()).a());
    }

    @NonNull
    public String toString() {
        Objects.ToStringHelper r0 = Objects.toStringHelper(this);
        r0.add(HiAnalyticsConstant.HaKey.BI_KEY_RESULT, zza());
        r0.add(CommonCode.MapKey.HAS_RESOLUTION, this.zzd);
        return r0.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r5, int r6) {
        int r0 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeInt(r5, 1, getStatusCode());
        SafeParcelWriter.writeString(r5, 2, getStatusMessage(), false);
        SafeParcelWriter.writeParcelable(r5, 3, this.zzd, r6, false);
        SafeParcelWriter.writeParcelable(r5, 4, getConnectionResult(), r6, false);
        SafeParcelWriter.finishObjectHeader(r5, r0);
    }

    @NonNull
    public final String zza() {
        String r0 = this.zzc;
        if (r0 == null) goto L6;
        return r0;
    L6:
        return CommonStatusCodes.getStatusCodeString(this.zzb);
    }
}
