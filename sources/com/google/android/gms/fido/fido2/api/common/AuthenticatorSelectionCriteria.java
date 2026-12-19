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
@SafeParcelable.Class(creator = "AuthenticatorSelectionCriteriaCreator")
@SafeParcelable.Reserved({1})
public class AuthenticatorSelectionCriteria extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<AuthenticatorSelectionCriteria> CREATOR = null;

    @Nullable
    @SafeParcelable.Field(getter = "getAttachmentAsString", id = 2, type = "java.lang.String")
    private final Attachment zza;

    @Nullable
    @SafeParcelable.Field(getter = "getRequireResidentKey", id = 3)
    private final Boolean zzb;

    @Nullable
    @SafeParcelable.Field(getter = "getRequireUserVerificationAsString", id = 4, type = "java.lang.String")
    private final zzay zzc;

    @Nullable
    @SafeParcelable.Field(getter = "getResidentKeyRequirementAsString", id = 5, type = "java.lang.String")
    private final ResidentKeyRequirement zzd;

    public static class Builder {
        private Attachment zza;
        private Boolean zzb;
        private ResidentKeyRequirement zzc;

        public Builder() {
        }

        @NonNull
        public AuthenticatorSelectionCriteria build() {
            Attachment r1 = this.zza;
            if (r1 != null) goto L5;
            String r2 = null;
        L6:
            Boolean r3 = this.zzb;
            ResidentKeyRequirement r4 = this.zzc;
            if (r4 != null) goto L9;
            String r5 = null;
        L11:
            return new AuthenticatorSelectionCriteria(r2, r3, null, r5);
        L9:
            r5 = r4.toString();
            goto L11
        L5:
            r2 = r1.toString();
            goto L6
        }

        @NonNull
        public Builder setAttachment(@Nullable Attachment r1) {
            this.zza = r1;
            return this;
        }

        @NonNull
        public Builder setRequireResidentKey(@Nullable Boolean r1) {
            this.zzb = r1;
            return this;
        }

        @NonNull
        public Builder setResidentKeyRequirement(@Nullable ResidentKeyRequirement r1) {
            this.zzc = r1;
            return this;
        }
    }

    static {
        CREATOR = new zzm();
    }

    @SafeParcelable.Constructor
    AuthenticatorSelectionCriteria(@Nullable @SafeParcelable.Param(id = 2) String r2, @Nullable @SafeParcelable.Param(id = 3) Boolean r3, @Nullable @SafeParcelable.Param(id = 4) String r4, @Nullable @SafeParcelable.Param(id = 5) String r5) {
        ResidentKeyRequirement r0 = null;
        if (r2 != null) goto L23;
        Attachment r6 = null;
    L6:
        this.zza = r6;     // Catch: Throwable -> L16 zzax -> L18 Attachment.UnsupportedAttachmentException -> L20
        this.zzb = r3;     // Catch: Throwable -> L16 zzax -> L18 Attachment.UnsupportedAttachmentException -> L20
        if (r4 != null) goto L9;
        zzay r7 = null;
    L10:
        this.zzc = r7;     // Catch: Throwable -> L16 zzax -> L18 Attachment.UnsupportedAttachmentException -> L20
        if (r5 == null) goto L14;
        r0 = ResidentKeyRequirement.fromString(r5);     // Catch: Throwable -> L16 zzax -> L18 Attachment.UnsupportedAttachmentException -> L20
    L14:
        this.zzd = r0;     // Catch: Throwable -> L16 zzax -> L18 Attachment.UnsupportedAttachmentException -> L20
        return;
    L16:
        e = move-exception;
        throw new IllegalArgumentException(e);
    L9:
        r7 = zzay.zza(r4);     // Catch: Throwable -> L16 zzax -> L18 Attachment.UnsupportedAttachmentException -> L20
        goto L10
    L23:
        r6 = Attachment.fromString(r2);     // Catch: Throwable -> L16 zzax -> L18 Attachment.UnsupportedAttachmentException -> L20
        goto L6
    }

    public boolean equals(@NonNull Object r4) {
        if ((r4 instanceof AuthenticatorSelectionCriteria) == true) goto L5;
        return false;
    L5:
        AuthenticatorSelectionCriteria r5 = (AuthenticatorSelectionCriteria) r4;
        if (Objects.equal(this.zza, r5.zza) == true) goto L8;
    L15:
        return false;
    L8:
        if (Objects.equal(this.zzb, r5.zzb) == false) goto L15;
        if (Objects.equal(this.zzc, r5.zzc) == false) goto L15;
        if (Objects.equal(this.zzd, r5.zzd) == false) goto L15;
        return true;
    }

    @Nullable
    public Attachment getAttachment() {
        return this.zza;
    }

    @Nullable
    public String getAttachmentAsString() {
        Attachment r0 = this.zza;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.toString();
    }

    @Nullable
    public Boolean getRequireResidentKey() {
        return this.zzb;
    }

    @Nullable
    public ResidentKeyRequirement getResidentKeyRequirement() {
        return this.zzd;
    }

    @Nullable
    public String getResidentKeyRequirementAsString() {
        ResidentKeyRequirement r0 = this.zzd;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.toString();
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{this.zza, this.zzb, this.zzc, this.zzd});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r4, int r5) {
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeString(r4, 2, getAttachmentAsString(), false);
        SafeParcelWriter.writeBooleanObject(r4, 3, getRequireResidentKey(), false);
        zzay r0 = this.zzc;
        if (r0 != null) goto L5;
        String r1 = null;
    L6:
        SafeParcelWriter.writeString(r4, 4, r1, false);
        SafeParcelWriter.writeString(r4, 5, getResidentKeyRequirementAsString(), false);
        SafeParcelWriter.finishObjectHeader(r4, r6);
        return;
    L5:
        r1 = r0.toString();
        goto L6
    }
}
