package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelableSerializer;
import com.google.android.gms.internal.fido.zzbf;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
@SafeParcelable.Class(creator = "AuthenticatorAttestationResponseCreator")
@SafeParcelable.Reserved({1})
public class AuthenticatorAttestationResponse extends AuthenticatorResponse {

    @NonNull
    public static final Parcelable.Creator<AuthenticatorAttestationResponse> CREATOR = null;

    @NonNull
    @SafeParcelable.Field(getter = "getKeyHandle", id = 2)
    private final byte[] zza;

    @NonNull
    @SafeParcelable.Field(getter = "getClientDataJSON", id = 3)
    private final byte[] zzb;

    @NonNull
    @SafeParcelable.Field(getter = "getAttestationObject", id = 4)
    private final byte[] zzc;

    @NonNull
    @SafeParcelable.Field(getter = "getTransports", id = 5)
    private final String[] zzd;

    static {
        CREATOR = new zzk();
    }

    @SafeParcelable.Constructor
    AuthenticatorAttestationResponse(@NonNull @SafeParcelable.Param(id = 2) byte[] r1, @NonNull @SafeParcelable.Param(id = 3) byte[] r2, @NonNull @SafeParcelable.Param(id = 4) byte[] r3, @NonNull @SafeParcelable.Param(id = 5) String[] r4) {
        this.zza = (byte[]) Preconditions.checkNotNull(r1);
        this.zzb = (byte[]) Preconditions.checkNotNull(r2);
        this.zzc = (byte[]) Preconditions.checkNotNull(r3);
        this.zzd = (String[]) Preconditions.checkNotNull(r4);
    }

    @NonNull
    public static AuthenticatorAttestationResponse deserializeFromBytes(@NonNull byte[] r1) {
        return (AuthenticatorAttestationResponse) SafeParcelableSerializer.deserializeFromBytes(r1, CREATOR);
    }

    public boolean equals(@NonNull Object r4) {
        if ((r4 instanceof AuthenticatorAttestationResponse) == true) goto L5;
        return false;
    L5:
        AuthenticatorAttestationResponse r5 = (AuthenticatorAttestationResponse) r4;
        if (Arrays.equals(this.zza, r5.zza) == true) goto L8;
    L13:
        return false;
    L8:
        if (Arrays.equals(this.zzb, r5.zzb) == false) goto L13;
        if (Arrays.equals(this.zzc, r5.zzc) == false) goto L13;
        return true;
    }

    @NonNull
    public byte[] getAttestationObject() {
        return this.zzc;
    }

    @Override // com.google.android.gms.fido.fido2.api.common.AuthenticatorResponse
    @NonNull
    public byte[] getClientDataJSON() {
        return this.zzb;
    }

    @NonNull
    @Deprecated
    public byte[] getKeyHandle() {
        return this.zza;
    }

    @NonNull
    public String[] getTransports() {
        return this.zzd;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(this.zza)), Integer.valueOf(Arrays.hashCode(this.zzb)), Integer.valueOf(Arrays.hashCode(this.zzc))});
    }

    @Override // com.google.android.gms.fido.fido2.api.common.AuthenticatorResponse
    @NonNull
    public byte[] serializeToBytes() {
        return SafeParcelableSerializer.serializeToBytes(this);
    }

    @NonNull
    public String toString() {
        com.google.android.gms.internal.fido.zzaj r0 = com.google.android.gms.internal.fido.zzak.zza(this);
        zzbf r1 = zzbf.zzd();
        byte[] r2 = this.zza;
        r0.zzb("keyHandle", r1.zze(r2, 0, r2.length));
        zzbf r3 = zzbf.zzd();
        byte[] r4 = this.zzb;
        r0.zzb("clientDataJSON", r3.zze(r4, 0, r4.length));
        zzbf r5 = zzbf.zzd();
        byte[] r6 = this.zzc;
        r0.zzb("attestationObject", r5.zze(r6, 0, r6.length));
        r0.zzb("transports", Arrays.toString(this.zzd));
        return r0.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r4, int r5) {
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeByteArray(r4, 2, getKeyHandle(), false);
        SafeParcelWriter.writeByteArray(r4, 3, getClientDataJSON(), false);
        SafeParcelWriter.writeByteArray(r4, 4, getAttestationObject(), false);
        SafeParcelWriter.writeStringArray(r4, 5, getTransports(), false);
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }
}
