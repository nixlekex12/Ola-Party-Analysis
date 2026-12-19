package com.google.android.gms.fido.fido2.api.common;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelableSerializer;

/* JADX INFO: loaded from: classes2.dex */
@SafeParcelable.Class(creator = "BrowserPublicKeyCredentialRequestOptionsCreator")
@SafeParcelable.Reserved({1})
public class BrowserPublicKeyCredentialRequestOptions extends BrowserRequestOptions {

    @NonNull
    public static final Parcelable.Creator<BrowserPublicKeyCredentialRequestOptions> CREATOR = null;

    @NonNull
    @SafeParcelable.Field(getter = "getPublicKeyCredentialRequestOptions", id = 2)
    private final PublicKeyCredentialRequestOptions zza;

    @NonNull
    @SafeParcelable.Field(getter = "getOrigin", id = 3)
    private final Uri zzb;

    @Nullable
    @SafeParcelable.Field(getter = "getClientDataHash", id = 4)
    private final byte[] zzc;

    public static final class Builder {
        private PublicKeyCredentialRequestOptions zza;
        private Uri zzb;
        private byte[] zzc;

        public Builder() {
        }

        @NonNull
        public BrowserPublicKeyCredentialRequestOptions build() {
            return new BrowserPublicKeyCredentialRequestOptions(this.zza, this.zzb, this.zzc);
        }

        @NonNull
        public Builder setClientDataHash(@NonNull byte[] r1) {
            BrowserPublicKeyCredentialRequestOptions.zzb(r1);
            this.zzc = r1;
            return this;
        }

        @NonNull
        public Builder setOrigin(@NonNull Uri r1) {
            BrowserPublicKeyCredentialRequestOptions.zza(r1);
            this.zzb = r1;
            return this;
        }

        @NonNull
        public Builder setPublicKeyCredentialRequestOptions(@NonNull PublicKeyCredentialRequestOptions r1) {
            this.zza = (PublicKeyCredentialRequestOptions) Preconditions.checkNotNull(r1);
            return this;
        }
    }

    static {
        CREATOR = new zzo();
    }

    @SafeParcelable.Constructor
    BrowserPublicKeyCredentialRequestOptions(@NonNull @SafeParcelable.Param(id = 2) PublicKeyCredentialRequestOptions r1, @NonNull @SafeParcelable.Param(id = 3) Uri r2, @Nullable @SafeParcelable.Param(id = 4) byte[] r3) {
        this.zza = (PublicKeyCredentialRequestOptions) Preconditions.checkNotNull(r1);
        zzc(r2);
        this.zzb = r2;
        zzd(r3);
        this.zzc = r3;
    }

    @NonNull
    public static BrowserPublicKeyCredentialRequestOptions deserializeFromBytes(@NonNull byte[] r1) {
        return (BrowserPublicKeyCredentialRequestOptions) SafeParcelableSerializer.deserializeFromBytes(r1, CREATOR);
    }

    static /* bridge */ /* synthetic */ Uri zza(Uri r0) {
        zzc(r0);
        return r0;
    }

    static /* bridge */ /* synthetic */ byte[] zzb(byte[] r0) {
        zzd(r0);
        return r0;
    }

    private static Uri zzc(Uri r4) {
        Preconditions.checkNotNull(r4);
        boolean r1 = true;
        if (r4.getScheme() == null) goto L5;
        boolean r0 = true;
    L6:
        Preconditions.checkArgument(r0, "origin scheme must be non-empty");
        if (r4.getAuthority() != null) goto L10;
        r1 = false;
    L10:
        Preconditions.checkArgument(r1, "origin authority must be non-empty");
        return r4;
    L5:
        r0 = false;
        goto L6
    }

    private static byte[] zzd(byte[] r3) {
        boolean r0 = true;
        if (r3 != null) goto L5;
    L8:
        Preconditions.checkArgument(r0, "clientDataHash must be 32 bytes long");
        return r3;
    L5:
        if (r3.length == 32) goto L8;
        r0 = false;
        goto L8
    }

    public boolean equals(@NonNull Object r4) {
        if ((r4 instanceof BrowserPublicKeyCredentialRequestOptions) == true) goto L5;
        return false;
    L5:
        BrowserPublicKeyCredentialRequestOptions r5 = (BrowserPublicKeyCredentialRequestOptions) r4;
        if (Objects.equal(this.zza, r5.zza) == true) goto L8;
    L11:
        return false;
    L8:
        if (Objects.equal(this.zzb, r5.zzb) == false) goto L11;
        return true;
    }

    @Override // com.google.android.gms.fido.fido2.api.common.RequestOptions
    @Nullable
    public AuthenticationExtensions getAuthenticationExtensions() {
        return this.zza.getAuthenticationExtensions();
    }

    @Override // com.google.android.gms.fido.fido2.api.common.RequestOptions
    @NonNull
    public byte[] getChallenge() {
        return this.zza.getChallenge();
    }

    @Override // com.google.android.gms.fido.fido2.api.common.BrowserRequestOptions
    @Nullable
    public byte[] getClientDataHash() {
        return this.zzc;
    }

    @Override // com.google.android.gms.fido.fido2.api.common.BrowserRequestOptions
    @NonNull
    public Uri getOrigin() {
        return this.zzb;
    }

    @NonNull
    public PublicKeyCredentialRequestOptions getPublicKeyCredentialRequestOptions() {
        return this.zza;
    }

    @Override // com.google.android.gms.fido.fido2.api.common.RequestOptions
    @Nullable
    public Integer getRequestId() {
        return this.zza.getRequestId();
    }

    @Override // com.google.android.gms.fido.fido2.api.common.RequestOptions
    @Nullable
    public Double getTimeoutSeconds() {
        return this.zza.getTimeoutSeconds();
    }

    @Override // com.google.android.gms.fido.fido2.api.common.RequestOptions
    @Nullable
    public TokenBinding getTokenBinding() {
        return this.zza.getTokenBinding();
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{this.zza, this.zzb});
    }

    @Override // com.google.android.gms.fido.fido2.api.common.RequestOptions
    @NonNull
    public byte[] serializeToBytes() {
        return SafeParcelableSerializer.serializeToBytes(this);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r5, int r6) {
        int r0 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeParcelable(r5, 2, getPublicKeyCredentialRequestOptions(), r6, false);
        SafeParcelWriter.writeParcelable(r5, 3, getOrigin(), r6, false);
        SafeParcelWriter.writeByteArray(r5, 4, getClientDataHash(), false);
        SafeParcelWriter.finishObjectHeader(r5, r0);
    }
}
