package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes2.dex */
@SafeParcelable.Class(creator = "AuthenticationExtensionsCreator")
@SafeParcelable.Reserved({1})
public class AuthenticationExtensions extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<AuthenticationExtensions> CREATOR = null;

    @Nullable
    @SafeParcelable.Field(getter = "getFidoAppIdExtension", id = 2)
    private final FidoAppIdExtension zza;

    @Nullable
    @SafeParcelable.Field(getter = "getCableAuthenticationExtension", id = 3)
    private final zzs zzb;

    @Nullable
    @SafeParcelable.Field(getter = "getUserVerificationMethodExtension", id = 4)
    private final UserVerificationMethodExtension zzc;

    @Nullable
    @SafeParcelable.Field(getter = "getGoogleMultiAssertionExtension", id = 5)
    private final zzz zzd;

    @Nullable
    @SafeParcelable.Field(getter = "getGoogleSessionIdExtension", id = 6)
    private final zzab zze;

    @Nullable
    @SafeParcelable.Field(getter = "getGoogleSilentVerificationExtension", id = 7)
    private final zzad zzf;

    @Nullable
    @SafeParcelable.Field(getter = "getDevicePublicKeyExtension", id = 8)
    private final zzu zzg;

    @Nullable
    @SafeParcelable.Field(getter = "getGoogleTunnelServerIdExtension", id = 9)
    private final zzag zzh;

    @Nullable
    @SafeParcelable.Field(getter = "getGoogleThirdPartyPaymentExtension", id = 10)
    private final GoogleThirdPartyPaymentExtension zzi;

    @Nullable
    @SafeParcelable.Field(getter = "getPrfExtension", id = 11)
    private final zzai zzj;

    public static final class Builder {
        private FidoAppIdExtension zza;
        private UserVerificationMethodExtension zzb;
        private zzs zzc;
        private zzz zzd;
        private zzab zze;
        private zzad zzf;
        private zzu zzg;
        private zzag zzh;
        private GoogleThirdPartyPaymentExtension zzi;
        private zzai zzj;

        public Builder() {
        }

        public Builder(@Nullable AuthenticationExtensions r2) {
            if (r2 == null) goto L6;
            this.zza = r2.getFidoAppIdExtension();
            this.zzb = r2.getUserVerificationMethodExtension();
            this.zzc = r2.zza();
            this.zzd = r2.zzc();
            this.zze = r2.zzd();
            this.zzf = r2.zze();
            this.zzg = r2.zzb();
            this.zzh = r2.zzg();
            this.zzi = r2.zzf();
            this.zzj = r2.zzh();
            return;
        }

        @NonNull
        public AuthenticationExtensions build() {
            return new AuthenticationExtensions(this.zza, this.zzc, this.zzb, this.zzd, this.zze, this.zzf, this.zzg, this.zzh, this.zzi, this.zzj);
        }

        @NonNull
        public Builder setFido2Extension(@Nullable FidoAppIdExtension r1) {
            this.zza = r1;
            return this;
        }

        @NonNull
        public Builder setGoogleThirdPartyPaymentExtension(@Nullable GoogleThirdPartyPaymentExtension r1) {
            this.zzi = r1;
            return this;
        }

        @NonNull
        public Builder setUserVerificationMethodExtension(@Nullable UserVerificationMethodExtension r1) {
            this.zzb = r1;
            return this;
        }
    }

    static {
        CREATOR = new zzd();
    }

    @SafeParcelable.Constructor
    AuthenticationExtensions(@Nullable @SafeParcelable.Param(id = 2) FidoAppIdExtension r1, @Nullable @SafeParcelable.Param(id = 3) zzs r2, @Nullable @SafeParcelable.Param(id = 4) UserVerificationMethodExtension r3, @Nullable @SafeParcelable.Param(id = 5) zzz r4, @Nullable @SafeParcelable.Param(id = 6) zzab r5, @Nullable @SafeParcelable.Param(id = 7) zzad r6, @Nullable @SafeParcelable.Param(id = 8) zzu r7, @Nullable @SafeParcelable.Param(id = 9) zzag r8, @Nullable @SafeParcelable.Param(id = 10) GoogleThirdPartyPaymentExtension r9, @Nullable @SafeParcelable.Param(id = 11) zzai r10) {
        this.zza = r1;
        this.zzc = r3;
        this.zzb = r2;
        this.zzd = r4;
        this.zze = r5;
        this.zzf = r6;
        this.zzg = r7;
        this.zzh = r8;
        this.zzi = r9;
        this.zzj = r10;
    }

    public boolean equals(@NonNull Object r4) {
        if ((r4 instanceof AuthenticationExtensions) == true) goto L5;
        return false;
    L5:
        AuthenticationExtensions r5 = (AuthenticationExtensions) r4;
        if (Objects.equal(this.zza, r5.zza) == true) goto L8;
    L27:
        return false;
    L8:
        if (Objects.equal(this.zzb, r5.zzb) == false) goto L27;
        if (Objects.equal(this.zzc, r5.zzc) == false) goto L27;
        if (Objects.equal(this.zzd, r5.zzd) == false) goto L27;
        if (Objects.equal(this.zze, r5.zze) == false) goto L27;
        if (Objects.equal(this.zzf, r5.zzf) == false) goto L27;
        if (Objects.equal(this.zzg, r5.zzg) == false) goto L27;
        if (Objects.equal(this.zzh, r5.zzh) == false) goto L27;
        if (Objects.equal(this.zzi, r5.zzi) == false) goto L27;
        if (Objects.equal(this.zzj, r5.zzj) == false) goto L27;
        return true;
    }

    @Nullable
    public FidoAppIdExtension getFidoAppIdExtension() {
        return this.zza;
    }

    @Nullable
    public UserVerificationMethodExtension getUserVerificationMethodExtension() {
        return this.zzc;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg, this.zzh, this.zzi, this.zzj});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r5, int r6) {
        int r0 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeParcelable(r5, 2, getFidoAppIdExtension(), r6, false);
        SafeParcelWriter.writeParcelable(r5, 3, this.zzb, r6, false);
        SafeParcelWriter.writeParcelable(r5, 4, getUserVerificationMethodExtension(), r6, false);
        SafeParcelWriter.writeParcelable(r5, 5, this.zzd, r6, false);
        SafeParcelWriter.writeParcelable(r5, 6, this.zze, r6, false);
        SafeParcelWriter.writeParcelable(r5, 7, this.zzf, r6, false);
        SafeParcelWriter.writeParcelable(r5, 8, this.zzg, r6, false);
        SafeParcelWriter.writeParcelable(r5, 9, this.zzh, r6, false);
        SafeParcelWriter.writeParcelable(r5, 10, this.zzi, r6, false);
        SafeParcelWriter.writeParcelable(r5, 11, this.zzj, r6, false);
        SafeParcelWriter.finishObjectHeader(r5, r0);
    }

    @Nullable
    public final zzs zza() {
        return this.zzb;
    }

    @Nullable
    public final zzu zzb() {
        return this.zzg;
    }

    @Nullable
    public final zzz zzc() {
        return this.zzd;
    }

    @Nullable
    public final zzab zzd() {
        return this.zze;
    }

    @Nullable
    public final zzad zze() {
        return this.zzf;
    }

    @Nullable
    public final GoogleThirdPartyPaymentExtension zzf() {
        return this.zzi;
    }

    @Nullable
    public final zzag zzg() {
        return this.zzh;
    }

    @Nullable
    public final zzai zzh() {
        return this.zzj;
    }
}
