package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelableSerializer;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@SafeParcelable.Class(creator = "PublicKeyCredentialRequestOptionsCreator")
@SafeParcelable.Reserved({1})
public class PublicKeyCredentialRequestOptions extends RequestOptions {

    @NonNull
    public static final Parcelable.Creator<PublicKeyCredentialRequestOptions> CREATOR = null;

    @NonNull
    @SafeParcelable.Field(getter = "getChallenge", id = 2)
    private final byte[] zza;

    @Nullable
    @SafeParcelable.Field(getter = "getTimeoutSeconds", id = 3)
    private final Double zzb;

    @NonNull
    @SafeParcelable.Field(getter = "getRpId", id = 4)
    private final String zzc;

    @Nullable
    @SafeParcelable.Field(getter = "getAllowList", id = 5)
    private final List zzd;

    @Nullable
    @SafeParcelable.Field(getter = "getRequestId", id = 6)
    private final Integer zze;

    @Nullable
    @SafeParcelable.Field(getter = "getTokenBinding", id = 7)
    private final TokenBinding zzf;

    @Nullable
    @SafeParcelable.Field(getter = "getUserVerificationAsString", id = 8, type = "java.lang.String")
    private final zzay zzg;

    @Nullable
    @SafeParcelable.Field(getter = "getAuthenticationExtensions", id = 9)
    private final AuthenticationExtensions zzh;

    @Nullable
    @SafeParcelable.Field(getter = "getLongRequestId", id = 10)
    private final Long zzi;

    public static final class Builder {
        private byte[] zza;
        private Double zzb;
        private String zzc;
        private List zzd;
        private Integer zze;
        private TokenBinding zzf;
        private zzay zzg;
        private AuthenticationExtensions zzh;

        public Builder() {
        }

        public Builder(@Nullable PublicKeyCredentialRequestOptions r2) {
            if (r2 == null) goto L6;
            this.zza = r2.getChallenge();
            this.zzb = r2.getTimeoutSeconds();
            this.zzc = r2.getRpId();
            this.zzd = r2.getAllowList();
            this.zze = r2.getRequestId();
            this.zzf = r2.getTokenBinding();
            this.zzg = r2.zza();
            this.zzh = r2.getAuthenticationExtensions();
            return;
        }

        @NonNull
        public PublicKeyCredentialRequestOptions build() {
            byte[] r1 = this.zza;
            Double r2 = this.zzb;
            String r3 = this.zzc;
            List r4 = this.zzd;
            Integer r5 = this.zze;
            TokenBinding r6 = this.zzf;
            zzay r0 = this.zzg;
            if (r0 != null) goto L5;
            String r7 = null;
        L7:
            return new PublicKeyCredentialRequestOptions(r1, r2, r3, r4, r5, r6, r7, this.zzh, null);
        L5:
            r7 = r0.toString();
            goto L7
        }

        @NonNull
        public Builder setAllowList(@Nullable List<PublicKeyCredentialDescriptor> r1) {
            this.zzd = r1;
            return this;
        }

        @NonNull
        public Builder setAuthenticationExtensions(@Nullable AuthenticationExtensions r1) {
            this.zzh = r1;
            return this;
        }

        @NonNull
        public Builder setChallenge(@NonNull byte[] r1) {
            this.zza = (byte[]) Preconditions.checkNotNull(r1);
            return this;
        }

        @NonNull
        public Builder setRequestId(@Nullable Integer r1) {
            this.zze = r1;
            return this;
        }

        @NonNull
        public Builder setRpId(@NonNull String r1) {
            this.zzc = (String) Preconditions.checkNotNull(r1);
            return this;
        }

        @NonNull
        public Builder setTimeoutSeconds(@Nullable Double r1) {
            this.zzb = r1;
            return this;
        }

        @NonNull
        public Builder setTokenBinding(@Nullable TokenBinding r1) {
            this.zzf = r1;
            return this;
        }
    }

    static {
        CREATOR = new zzao();
    }

    @SafeParcelable.Constructor
    PublicKeyCredentialRequestOptions(@NonNull @SafeParcelable.Param(id = 2) byte[] r1, @Nullable @SafeParcelable.Param(id = 3) Double r2, @NonNull @SafeParcelable.Param(id = 4) String r3, @Nullable @SafeParcelable.Param(id = 5) List r4, @Nullable @SafeParcelable.Param(id = 6) Integer r5, @Nullable @SafeParcelable.Param(id = 7) TokenBinding r6, @Nullable @SafeParcelable.Param(id = 8) String r7, @Nullable @SafeParcelable.Param(id = 9) AuthenticationExtensions r8, @Nullable @SafeParcelable.Param(id = 10) Long r9) {
        this.zza = (byte[]) Preconditions.checkNotNull(r1);
        this.zzb = r2;
        this.zzc = (String) Preconditions.checkNotNull(r3);
        this.zzd = r4;
        this.zze = r5;
        this.zzf = r6;
        this.zzi = r9;
        if (r7 != null) goto L12;
        this.zzg = null;
    L10:
        this.zzh = r8;
        return;
    L12:
        this.zzg = zzay.zza(r7);     // Catch: zzax -> L6
    L6:
        e = move-exception;
        throw new IllegalArgumentException(e);
    }

    @NonNull
    public static PublicKeyCredentialRequestOptions deserializeFromBytes(@Nullable byte[] r1) {
        return (PublicKeyCredentialRequestOptions) SafeParcelableSerializer.deserializeFromBytes(r1, CREATOR);
    }

    public boolean equals(@NonNull Object r4) {
        if ((r4 instanceof PublicKeyCredentialRequestOptions) == true) goto L5;
        return false;
    L5:
        PublicKeyCredentialRequestOptions r5 = (PublicKeyCredentialRequestOptions) r4;
        if (Arrays.equals(this.zza, r5.zza) == true) goto L8;
    L34:
        return false;
    L8:
        if (Objects.equal(this.zzb, r5.zzb) == false) goto L34;
        if (Objects.equal(this.zzc, r5.zzc) == false) goto L34;
        List r0 = this.zzd;
        if (r0 == null) goto L14;
    L15:
        if (r0 == null) goto L34;
        List r2 = r5.zzd;
        if (r2 == null) goto L34;
        if (r0.containsAll(r2) == false) goto L34;
        if (r5.zzd.containsAll(this.zzd) == false) goto L34;
    L23:
        if (Objects.equal(this.zze, r5.zze) == false) goto L34;
        if (Objects.equal(this.zzf, r5.zzf) == false) goto L34;
        if (Objects.equal(this.zzg, r5.zzg) == false) goto L34;
        if (Objects.equal(this.zzh, r5.zzh) == false) goto L34;
        if (Objects.equal(this.zzi, r5.zzi) == false) goto L34;
        return true;
    L14:
        if (r5.zzd == null) goto L23;
        goto L15
    }

    @Nullable
    public List<PublicKeyCredentialDescriptor> getAllowList() {
        return this.zzd;
    }

    @Override // com.google.android.gms.fido.fido2.api.common.RequestOptions
    @Nullable
    public AuthenticationExtensions getAuthenticationExtensions() {
        return this.zzh;
    }

    @Override // com.google.android.gms.fido.fido2.api.common.RequestOptions
    @NonNull
    public byte[] getChallenge() {
        return this.zza;
    }

    @Override // com.google.android.gms.fido.fido2.api.common.RequestOptions
    @Nullable
    public Integer getRequestId() {
        return this.zze;
    }

    @NonNull
    public String getRpId() {
        return this.zzc;
    }

    @Override // com.google.android.gms.fido.fido2.api.common.RequestOptions
    @Nullable
    public Double getTimeoutSeconds() {
        return this.zzb;
    }

    @Override // com.google.android.gms.fido.fido2.api.common.RequestOptions
    @Nullable
    public TokenBinding getTokenBinding() {
        return this.zzf;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(this.zza)), this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg, this.zzh, this.zzi});
    }

    @Override // com.google.android.gms.fido.fido2.api.common.RequestOptions
    @NonNull
    public byte[] serializeToBytes() {
        return SafeParcelableSerializer.serializeToBytes(this);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r5, int r6) {
        int r0 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeByteArray(r5, 2, getChallenge(), false);
        SafeParcelWriter.writeDoubleObject(r5, 3, getTimeoutSeconds(), false);
        SafeParcelWriter.writeString(r5, 4, getRpId(), false);
        SafeParcelWriter.writeTypedList(r5, 5, getAllowList(), false);
        SafeParcelWriter.writeIntegerObject(r5, 6, getRequestId(), false);
        SafeParcelWriter.writeParcelable(r5, 7, getTokenBinding(), r6, false);
        zzay r1 = this.zzg;
        if (r1 != null) goto L5;
        String r2 = null;
    L6:
        SafeParcelWriter.writeString(r5, 8, r2, false);
        SafeParcelWriter.writeParcelable(r5, 9, getAuthenticationExtensions(), r6, false);
        SafeParcelWriter.writeLongObject(r5, 10, this.zzi, false);
        SafeParcelWriter.finishObjectHeader(r5, r0);
        return;
    L5:
        r2 = r1.toString();
        goto L6
    }

    @Nullable
    public final zzay zza() {
        return this.zzg;
    }
}
