package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelableSerializer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
@SafeParcelable.Class(creator = "PublicKeyCredentialCreator")
public class PublicKeyCredential extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<PublicKeyCredential> CREATOR = null;

    @NonNull
    @SafeParcelable.Field(getter = "getId", id = 1)
    private final String zza;

    @NonNull
    @SafeParcelable.Field(getter = "getType", id = 2)
    private final String zzb;

    @NonNull
    @SafeParcelable.Field(getter = "getRawId", id = 3)
    private final byte[] zzc;

    @Nullable
    @SafeParcelable.Field(getter = "getRegisterResponse", id = 4)
    private final AuthenticatorAttestationResponse zzd;

    @Nullable
    @SafeParcelable.Field(getter = "getSignResponse", id = 5)
    private final AuthenticatorAssertionResponse zze;

    @Nullable
    @SafeParcelable.Field(getter = "getErrorResponse", id = 6)
    private final AuthenticatorErrorResponse zzf;

    @Nullable
    @SafeParcelable.Field(getter = "getClientExtensionResults", id = 7)
    private final AuthenticationExtensionsClientOutputs zzg;

    @Nullable
    @SafeParcelable.Field(getter = "getAuthenticatorAttachment", id = 8)
    private final String zzh;

    public static class Builder {
        private String zza;
        private byte[] zzb;
        private AuthenticatorResponse zzc;
        private AuthenticationExtensionsClientOutputs zzd;
        private String zze;

        public Builder() {
        }

        @NonNull
        public PublicKeyCredential build() {
            AuthenticatorResponse r0 = this.zzc;
            AuthenticatorErrorResponse r2 = null;
            if ((r0 instanceof AuthenticatorAttestationResponse) == false) goto L5;
            AuthenticatorAttestationResponse r7 = (AuthenticatorAttestationResponse) r0;
        L7:
            if ((r0 instanceof AuthenticatorAssertionResponse) == false) goto L9;
            AuthenticatorAssertionResponse r8 = (AuthenticatorAssertionResponse) r0;
        L11:
            if ((r0 instanceof AuthenticatorErrorResponse) == false) goto L14;
            r2 = (AuthenticatorErrorResponse) r0;
        L14:
            return new PublicKeyCredential(this.zza, PublicKeyCredentialType.PUBLIC_KEY.toString(), this.zzb, r7, r8, r2, this.zzd, this.zze);
        L9:
            r8 = null;
            goto L11
        L5:
            r7 = null;
            goto L7
        }

        @NonNull
        public Builder setAuthenticationExtensionsClientOutputs(@Nullable AuthenticationExtensionsClientOutputs r1) {
            this.zzd = r1;
            return this;
        }

        @NonNull
        public Builder setAuthenticatorAttachment(@NonNull String r1) {
            this.zze = r1;
            return this;
        }

        @NonNull
        public Builder setId(@NonNull String r1) {
            this.zza = r1;
            return this;
        }

        @NonNull
        public Builder setRawId(@NonNull byte[] r1) {
            this.zzb = r1;
            return this;
        }

        @NonNull
        public Builder setResponse(@NonNull AuthenticatorResponse r1) {
            this.zzc = r1;
            return this;
        }
    }

    static {
        CREATOR = new zzal();
    }

    @SafeParcelable.Constructor
    PublicKeyCredential(@NonNull @SafeParcelable.Param(id = 1) String r3, @NonNull @SafeParcelable.Param(id = 2) String r4, @NonNull @SafeParcelable.Param(id = 3) byte[] r5, @Nullable @SafeParcelable.Param(id = 4) AuthenticatorAttestationResponse r6, @Nullable @SafeParcelable.Param(id = 5) AuthenticatorAssertionResponse r7, @Nullable @SafeParcelable.Param(id = 6) AuthenticatorErrorResponse r8, @Nullable @SafeParcelable.Param(id = 7) AuthenticationExtensionsClientOutputs r9, @Nullable @SafeParcelable.Param(id = 8) String r10) {
        boolean r0 = true;
        if (r6 == null) goto L6;
        if (r7 != null) goto L6;
        if (r8 != null) goto L6;
    L14:
        Preconditions.checkArgument(r0);
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r5;
        this.zzd = r6;
        this.zze = r7;
        this.zzf = r8;
        this.zzg = r9;
        this.zzh = r10;
        return;
    L6:
        if (r6 != null) goto L9;
        if (r7 == null) goto L9;
        if (r8 == null) goto L14;
    L9:
        if (r6 != null) goto L13;
        if (r7 != null) goto L13;
        if (r8 != null) goto L14;
    L13:
        r0 = false;
        goto L14
    }

    @NonNull
    public static PublicKeyCredential deserializeFromBytes(@NonNull byte[] r1) {
        return (PublicKeyCredential) SafeParcelableSerializer.deserializeFromBytes(r1, CREATOR);
    }

    public boolean equals(@Nullable Object r4) {
        if ((r4 instanceof PublicKeyCredential) == true) goto L5;
        return false;
    L5:
        PublicKeyCredential r5 = (PublicKeyCredential) r4;
        if (Objects.equal(this.zza, r5.zza) == true) goto L8;
    L23:
        return false;
    L8:
        if (Objects.equal(this.zzb, r5.zzb) == false) goto L23;
        if (Arrays.equals(this.zzc, r5.zzc) == false) goto L23;
        if (Objects.equal(this.zzd, r5.zzd) == false) goto L23;
        if (Objects.equal(this.zze, r5.zze) == false) goto L23;
        if (Objects.equal(this.zzf, r5.zzf) == false) goto L23;
        if (Objects.equal(this.zzg, r5.zzg) == false) goto L23;
        if (Objects.equal(this.zzh, r5.zzh) == false) goto L23;
        return true;
    }

    @Nullable
    public String getAuthenticatorAttachment() {
        return this.zzh;
    }

    @Nullable
    public AuthenticationExtensionsClientOutputs getClientExtensionResults() {
        return this.zzg;
    }

    @NonNull
    public String getId() {
        return this.zza;
    }

    @NonNull
    public byte[] getRawId() {
        return this.zzc;
    }

    @NonNull
    public AuthenticatorResponse getResponse() {
        AuthenticatorAttestationResponse r0 = this.zzd;
        if (r0 == null) goto L5;
        return r0;
    L5:
        AuthenticatorAssertionResponse r1 = this.zze;
        if (r1 == null) goto L8;
        return r1;
    L8:
        AuthenticatorErrorResponse r2 = this.zzf;
        if (r2 == null) goto L12;
        return r2;
    L12:
        throw new IllegalStateException("No response set.");
    }

    @NonNull
    public String getType() {
        return this.zzb;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{this.zza, this.zzb, this.zzc, this.zze, this.zzd, this.zzf, this.zzg, this.zzh});
    }

    @NonNull
    public byte[] serializeToBytes() {
        return SafeParcelableSerializer.serializeToBytes(this);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r5, int r6) {
        int r0 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeString(r5, 1, getId(), false);
        SafeParcelWriter.writeString(r5, 2, getType(), false);
        SafeParcelWriter.writeByteArray(r5, 3, getRawId(), false);
        SafeParcelWriter.writeParcelable(r5, 4, this.zzd, r6, false);
        SafeParcelWriter.writeParcelable(r5, 5, this.zze, r6, false);
        SafeParcelWriter.writeParcelable(r5, 6, this.zzf, r6, false);
        SafeParcelWriter.writeParcelable(r5, 7, getClientExtensionResults(), r6, false);
        SafeParcelWriter.writeString(r5, 8, getAuthenticatorAttachment(), false);
        SafeParcelWriter.finishObjectHeader(r5, r0);
    }
}
