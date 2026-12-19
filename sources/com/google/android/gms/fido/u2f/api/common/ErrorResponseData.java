package com.google.android.gms.fido.u2f.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.internal.fido.zzaj;
import com.google.android.gms.internal.fido.zzak;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@SafeParcelable.Class(creator = "ErrorResponseDataCreator")
@SafeParcelable.Reserved({1})
@Deprecated
public class ErrorResponseData extends ResponseData {

    @NonNull
    public static final Parcelable.Creator<ErrorResponseData> CREATOR = null;

    @SafeParcelable.Field(getter = "getErrorCodeAsInt", id = 2, type = "int")
    private final ErrorCode zza;

    @SafeParcelable.Field(getter = "getErrorMessage", id = 3)
    private final String zzb;

    static {
        CREATOR = new zzd();
    }

    @SafeParcelable.Constructor
    ErrorResponseData(@SafeParcelable.Param(id = 2) int r1, @SafeParcelable.Param(id = 3) String r2) {
        this.zza = ErrorCode.toErrorCode(r1);
        this.zzb = r2;
    }

    public ErrorResponseData(@NonNull ErrorCode r1) {
        this.zza = (ErrorCode) Preconditions.checkNotNull(r1);
        this.zzb = null;
    }

    public ErrorResponseData(@NonNull ErrorCode r1, @NonNull String r2) {
        this.zza = (ErrorCode) Preconditions.checkNotNull(r1);
        this.zzb = r2;
    }

    public boolean equals(@Nullable Object r4) {
        if ((r4 instanceof ErrorResponseData) == true) goto L5;
        return false;
    L5:
        ErrorResponseData r5 = (ErrorResponseData) r4;
        if (Objects.equal(this.zza, r5.zza) == true) goto L8;
    L11:
        return false;
    L8:
        if (Objects.equal(this.zzb, r5.zzb) == false) goto L11;
        return true;
    }

    @NonNull
    public ErrorCode getErrorCode() {
        return this.zza;
    }

    public int getErrorCodeAsInt() {
        return this.zza.getCode();
    }

    @NonNull
    public String getErrorMessage() {
        return this.zzb;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{this.zza, this.zzb});
    }

    @Override // com.google.android.gms.fido.u2f.api.common.ResponseData
    @NonNull
    public final JSONObject toJsonObject() {
        JSONObject r0 = new JSONObject();
        r0.put("errorCode", this.zza.getCode());     // Catch: JSONException -> L7
        String r1 = this.zzb;     // Catch: JSONException -> L7
        if (r1 == null) goto L6;
        r0.put("errorMessage", r1);     // Catch: JSONException -> L7
    L6:
        return r0;
    L7:
        e = move-exception;
        throw new RuntimeException(e);
    }

    @NonNull
    public String toString() {
        zzaj r0 = zzak.zza(this);
        r0.zza("errorCode", this.zza.getCode());
        String r1 = this.zzb;
        if (r1 == null) goto L6;
        r0.zzb("errorMessage", r1);
    L6:
        return r0.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r4, int r5) {
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeInt(r4, 2, getErrorCodeAsInt());
        SafeParcelWriter.writeString(r4, 3, getErrorMessage(), false);
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }
}
