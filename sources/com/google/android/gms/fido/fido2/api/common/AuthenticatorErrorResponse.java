package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelableSerializer;

/* JADX INFO: loaded from: classes2.dex */
@SafeParcelable.Class(creator = "AuthenticatorErrorResponseCreator")
@SafeParcelable.Reserved({1})
public class AuthenticatorErrorResponse extends AuthenticatorResponse {

    @NonNull
    public static final Parcelable.Creator<AuthenticatorErrorResponse> CREATOR = null;

    @NonNull
    @SafeParcelable.Field(getter = "getErrorCodeAsInt", id = 2, type = "int")
    private final ErrorCode zza;

    @Nullable
    @SafeParcelable.Field(getter = "getErrorMessage", id = 3)
    private final String zzb;

    @SafeParcelable.Field(defaultValue = "0", getter = "getInternalErrorCode", id = 4, type = "int")
    private final int zzc;

    static {
        CREATOR = new zzl();
    }

    @SafeParcelable.Constructor
    AuthenticatorErrorResponse(@NonNull @SafeParcelable.Param(id = 2) int r1, @Nullable @SafeParcelable.Param(id = 3) String r2, @SafeParcelable.Param(id = 4) int r3) {
        this.zza = ErrorCode.toErrorCode(r1);     // Catch: ErrorCode.UnsupportedErrorCodeException -> L6
        this.zzb = r2;
        this.zzc = r3;
        return;
    L6:
        e = move-exception;
        throw new IllegalArgumentException(e);
    }

    @NonNull
    public static AuthenticatorErrorResponse deserializeFromBytes(@NonNull byte[] r1) {
        return (AuthenticatorErrorResponse) SafeParcelableSerializer.deserializeFromBytes(r1, CREATOR);
    }

    public boolean equals(@NonNull Object r4) {
        if ((r4 instanceof AuthenticatorErrorResponse) == true) goto L5;
        return false;
    L5:
        AuthenticatorErrorResponse r5 = (AuthenticatorErrorResponse) r4;
        if (Objects.equal(this.zza, r5.zza) == true) goto L8;
    L13:
        return false;
    L8:
        if (Objects.equal(this.zzb, r5.zzb) == false) goto L13;
        if (Objects.equal(Integer.valueOf(this.zzc), Integer.valueOf(r5.zzc)) == false) goto L13;
        return true;
    }

    @Override // com.google.android.gms.fido.fido2.api.common.AuthenticatorResponse
    @NonNull
    public byte[] getClientDataJSON() {
        throw new UnsupportedOperationException();
    }

    @NonNull
    public ErrorCode getErrorCode() {
        return this.zza;
    }

    public int getErrorCodeAsInt() {
        return this.zza.getCode();
    }

    @Nullable
    public String getErrorMessage() {
        return this.zzb;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{this.zza, this.zzb, Integer.valueOf(this.zzc)});
    }

    @Override // com.google.android.gms.fido.fido2.api.common.AuthenticatorResponse
    @NonNull
    public byte[] serializeToBytes() {
        return SafeParcelableSerializer.serializeToBytes(this);
    }

    @NonNull
    public String toString() {
        com.google.android.gms.internal.fido.zzaj r0 = com.google.android.gms.internal.fido.zzak.zza(this);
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
        SafeParcelWriter.writeInt(r4, 4, this.zzc);
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }
}
