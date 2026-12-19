package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final enum ErrorCode extends Enum<ErrorCode> implements Parcelable {

    @NonNull
    public static final ErrorCode ABORT_ERR = null;

    @NonNull
    public static final ErrorCode ATTESTATION_NOT_PRIVATE_ERR = null;

    @NonNull
    public static final ErrorCode CONSTRAINT_ERR = null;

    @NonNull
    public static final Parcelable.Creator<ErrorCode> CREATOR = null;

    @NonNull
    public static final ErrorCode DATA_ERR = null;

    @NonNull
    public static final ErrorCode ENCODING_ERR = null;

    @NonNull
    public static final ErrorCode INVALID_STATE_ERR = null;

    @NonNull
    public static final ErrorCode NETWORK_ERR = null;

    @NonNull
    public static final ErrorCode NOT_ALLOWED_ERR = null;

    @NonNull
    public static final ErrorCode NOT_SUPPORTED_ERR = null;

    @NonNull
    public static final ErrorCode SECURITY_ERR = null;

    @NonNull
    public static final ErrorCode TIMEOUT_ERR = null;

    @NonNull
    public static final ErrorCode UNKNOWN_ERR = null;
    private static final /* synthetic */ ErrorCode[] zza = null;
    private final int zzb;

    public static class UnsupportedErrorCodeException extends Exception {
        public UnsupportedErrorCodeException(int r4) {
            super(String.format(Locale.US, "Error code %d is not supported", new Object[]{Integer.valueOf(r4)}));
        }
    }

    static {
        ErrorCode r0 = new ErrorCode("NOT_SUPPORTED_ERR", 0, 9);
        NOT_SUPPORTED_ERR = r0;
        ErrorCode r1 = new ErrorCode("INVALID_STATE_ERR", 1, 11);
        INVALID_STATE_ERR = r1;
        ErrorCode r4 = new ErrorCode("SECURITY_ERR", 2, 18);
        SECURITY_ERR = r4;
        ErrorCode r7 = new ErrorCode("NETWORK_ERR", 3, 19);
        NETWORK_ERR = r7;
        ErrorCode r9 = new ErrorCode("ABORT_ERR", 4, 20);
        ABORT_ERR = r9;
        ErrorCode r11 = new ErrorCode("TIMEOUT_ERR", 5, 23);
        TIMEOUT_ERR = r11;
        ErrorCode r13 = new ErrorCode("ENCODING_ERR", 6, 27);
        ENCODING_ERR = r13;
        ErrorCode r12 = new ErrorCode("UNKNOWN_ERR", 7, 28);
        UNKNOWN_ERR = r12;
        ErrorCode r10 = new ErrorCode("CONSTRAINT_ERR", 8, 29);
        CONSTRAINT_ERR = r10;
        ErrorCode r8 = new ErrorCode("DATA_ERR", 9, 30);
        DATA_ERR = r8;
        ErrorCode r14 = new ErrorCode("NOT_ALLOWED_ERR", 10, 35);
        NOT_ALLOWED_ERR = r14;
        ErrorCode r5 = new ErrorCode("ATTESTATION_NOT_PRIVATE_ERR", 11, 36);
        ATTESTATION_NOT_PRIVATE_ERR = r5;
        zza = new ErrorCode[]{r0, r1, r4, r7, r9, r11, r13, r12, r10, r8, r14, r5};
        CREATOR = new zzw();
    }

    private ErrorCode(String r1, int r2, int r3) {
        super(r1, r2);
        this.zzb = r3;
    }

    @NonNull
    public static ErrorCode toErrorCode(int r5) throws UnsupportedErrorCodeException {
        ErrorCode[] r0 = values();
        int r1 = r0.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L9;
        ErrorCode r3 = r0[r2];
        if (r5 == r3.zzb) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return r3;
    L9:
        throw new UnsupportedErrorCodeException(r5);
    }

    @NonNull
    public static ErrorCode valueOf(@NonNull String r1) {
        return (ErrorCode) Enum.valueOf(ErrorCode.class, r1);
    }

    @NonNull
    public static ErrorCode[] values() {
        return (ErrorCode[]) zza.clone();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getCode() {
        return this.zzb;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r1, int r2) {
        r1.writeInt(this.zzb);
    }
}
