package com.google.android.gms.common;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.huawei.hms.adapter.internal.CommonCode;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;

/* JADX INFO: loaded from: classes2.dex */
@SafeParcelable.Class(creator = "ConnectionResultCreator")
public final class ConnectionResult extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ConnectionResult> CREATOR = null;

    @Deprecated
    public static final int DRIVE_EXTERNAL_STORAGE_REQUIRED = 1500;

    @NonNull
    @ShowFirstParty
    @KeepForSdk
    public static final ConnectionResult RESULT_SUCCESS = null;

    @SafeParcelable.VersionField(id = 1)
    final int zza;

    @SafeParcelable.Field(getter = "getErrorCode", id = 2)
    private final int zzb;

    @Nullable
    @SafeParcelable.Field(getter = "getResolution", id = 3)
    private final PendingIntent zzc;

    @Nullable
    @SafeParcelable.Field(getter = "getErrorMessage", id = 4)
    private final String zzd;

    static {
        RESULT_SUCCESS = new ConnectionResult(0);
        CREATOR = new zzb();
    }

    public ConnectionResult(int r2) {
        this(r2, null, null);
    }

    @SafeParcelable.Constructor
    ConnectionResult(@SafeParcelable.Param(id = 1) int r1, @SafeParcelable.Param(id = 2) int r2, @Nullable @SafeParcelable.Param(id = 3) PendingIntent r3, @Nullable @SafeParcelable.Param(id = 4) String r4) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
    }

    public ConnectionResult(int r2, @Nullable PendingIntent r3) {
        this(r2, r3, null);
    }

    public ConnectionResult(int r2, @Nullable PendingIntent r3, @Nullable String r4) {
        this(1, r2, r3, r4);
    }

    @NonNull
    static String zza(int r2) {
        if (r2 != 99) goto L5;
        return "UNFINISHED";
    L5:
        if (r2 == 1500) goto L60;
        switch(r2) {
            case -1: goto L58;
            case 0: goto L56;
            case 1: goto L54;
            case 2: goto L52;
            case 3: goto L50;
            case 4: goto L48;
            case 5: goto L46;
            case 6: goto L44;
            case 7: goto L42;
            case 8: goto L40;
            case 9: goto L38;
            case 10: goto L36;
            case 11: goto L34;
            default: goto L7;
        };
    L7:
        switch(r2) {
            case 13: goto L32;
            case 14: goto L30;
            case 15: goto L28;
            case 16: goto L26;
            case 17: goto L24;
            case 18: goto L22;
            case 19: goto L20;
            case 20: goto L18;
            case 21: goto L16;
            case 22: goto L14;
            case 23: goto L12;
            case 24: goto L10;
            default: goto L9;
        };
    L10:
        return "API_DISABLED_FOR_CONNECTION";
    L12:
        return "API_DISABLED";
    L14:
        return "RESOLUTION_ACTIVITY_NOT_FOUND";
    L16:
        return "API_VERSION_UPDATE_REQUIRED";
    L18:
        return "RESTRICTED_PROFILE";
    L20:
        return "SERVICE_MISSING_PERMISSION";
    L22:
        return "SERVICE_UPDATING";
    L24:
        return "SIGN_IN_FAILED";
    L26:
        return "API_UNAVAILABLE";
    L28:
        return "INTERRUPTED";
    L30:
        return "TIMEOUT";
    L32:
        return "CANCELED";
    L9:
        return "UNKNOWN_ERROR_CODE(" + r2 + ")";
    L34:
        return "LICENSE_CHECK_FAILED";
    L36:
        return "DEVELOPER_ERROR";
    L38:
        return "SERVICE_INVALID";
    L40:
        return "INTERNAL_ERROR";
    L42:
        return "NETWORK_ERROR";
    L44:
        return "RESOLUTION_REQUIRED";
    L46:
        return "INVALID_ACCOUNT";
    L48:
        return "SIGN_IN_REQUIRED";
    L50:
        return "SERVICE_DISABLED";
    L52:
        return "SERVICE_VERSION_UPDATE_REQUIRED";
    L54:
        return "SERVICE_MISSING";
    L56:
        return "SUCCESS";
    L58:
        return GrsBaseInfo.CountryCodeSource.UNKNOWN;
    L60:
        return "DRIVE_EXTERNAL_STORAGE_REQUIRED";
    }

    public boolean equals(@Nullable Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ConnectionResult) == true) goto L8;
        return false;
    L8:
        ConnectionResult r6 = (ConnectionResult) r5;
        if (this.zzb == r6.zzb) goto L11;
    L15:
        return false;
    L11:
        if (Objects.equal(this.zzc, r6.zzc) == false) goto L15;
        if (Objects.equal(this.zzd, r6.zzd) == false) goto L15;
        return true;
    }

    public int getErrorCode() {
        return this.zzb;
    }

    @Nullable
    public String getErrorMessage() {
        return this.zzd;
    }

    @Nullable
    public PendingIntent getResolution() {
        return this.zzc;
    }

    public boolean hasResolution() {
        if (this.zzb != 0) goto L5;
        return false;
    L5:
        if (this.zzc == null) goto L10;
        return true;
    L10:
        return false;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{Integer.valueOf(this.zzb), this.zzc, this.zzd});
    }

    public boolean isSuccess() {
        if (this.zzb != 0) goto L6;
        return true;
    L6:
        return false;
    }

    public void startResolutionForResult(@NonNull Activity r9, int r10) throws IntentSender.SendIntentException {
        if (hasResolution() == true) goto L5;
        return;
    L5:
        PendingIntent r0 = this.zzc;
        Preconditions.checkNotNull(r0);
        r9.startIntentSenderForResult(r0.getIntentSender(), r10, null, 0, 0, 0);
    }

    @NonNull
    public String toString() {
        Objects.ToStringHelper r0 = Objects.toStringHelper(this);
        r0.add(HiAnalyticsConstant.HaKey.BI_KEY_RESULT, zza(this.zzb));
        r0.add(CommonCode.MapKey.HAS_RESOLUTION, this.zzc);
        r0.add(CrashHianalyticsData.MESSAGE, this.zzd);
        return r0.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r5, int r6) {
        int r0 = this.zza;
        int r1 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeInt(r5, 1, r0);
        SafeParcelWriter.writeInt(r5, 2, getErrorCode());
        SafeParcelWriter.writeParcelable(r5, 3, getResolution(), r6, false);
        SafeParcelWriter.writeString(r5, 4, getErrorMessage(), false);
        SafeParcelWriter.finishObjectHeader(r5, r1);
    }
}
