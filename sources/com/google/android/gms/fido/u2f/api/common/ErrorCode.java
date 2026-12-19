package com.google.android.gms.fido.u2f.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final enum ErrorCode extends Enum<ErrorCode> implements Parcelable {

    @NonNull
    public static final ErrorCode BAD_REQUEST = null;

    @NonNull
    public static final ErrorCode CONFIGURATION_UNSUPPORTED = null;

    @NonNull
    public static final Parcelable.Creator<ErrorCode> CREATOR = null;

    @NonNull
    public static final ErrorCode DEVICE_INELIGIBLE = null;

    @NonNull
    public static final ErrorCode OK = null;

    @NonNull
    public static final ErrorCode OTHER_ERROR = null;

    @NonNull
    public static final ErrorCode TIMEOUT = null;
    private static final String zza = null;
    private static final /* synthetic */ ErrorCode[] zzb = null;
    private final int zzc;

    static {
        ErrorCode r0 = new ErrorCode("OK", 0, 0);
        OK = r0;
        ErrorCode r1 = new ErrorCode("OTHER_ERROR", 1, 1);
        OTHER_ERROR = r1;
        ErrorCode r3 = new ErrorCode("BAD_REQUEST", 2, 2);
        BAD_REQUEST = r3;
        ErrorCode r5 = new ErrorCode("CONFIGURATION_UNSUPPORTED", 3, 3);
        CONFIGURATION_UNSUPPORTED = r5;
        ErrorCode r7 = new ErrorCode("DEVICE_INELIGIBLE", 4, 4);
        DEVICE_INELIGIBLE = r7;
        ErrorCode r9 = new ErrorCode("TIMEOUT", 5, 5);
        TIMEOUT = r9;
        zzb = new ErrorCode[]{r0, r1, r3, r5, r7, r9};
        zza = ErrorCode.class.getSimpleName();
        CREATOR = new zzc();
    }

    private ErrorCode(String r1, int r2, int r3) {
        super(r1, r2);
        this.zzc = r3;
    }

    @NonNull
    public static ErrorCode toErrorCode(int r5) {
        ErrorCode[] r0 = values();
        int r1 = r0.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L9;
        ErrorCode r3 = r0[r2];
        if (r5 == r3.zzc) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return r3;
    L9:
        return OTHER_ERROR;
    }

    @NonNull
    public static ErrorCode valueOf(@NonNull String r1) {
        return (ErrorCode) Enum.valueOf(ErrorCode.class, r1);
    }

    @NonNull
    public static ErrorCode[] values() {
        return (ErrorCode[]) zzb.clone();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getCode() {
        return this.zzc;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r1, int r2) {
        r1.writeInt(this.zzc);
    }
}
