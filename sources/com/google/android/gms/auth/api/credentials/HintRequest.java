package com.google.android.gms.auth.api.credentials;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes2.dex */
@SafeParcelable.Class(creator = "HintRequestCreator")
@Deprecated
public final class HintRequest extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<HintRequest> CREATOR = null;

    @SafeParcelable.Field(id = 1000)
    final int zba;

    @SafeParcelable.Field(getter = "getHintPickerConfig", id = 1)
    private final CredentialPickerConfig zbb;

    @SafeParcelable.Field(getter = "isEmailAddressIdentifierSupported", id = 2)
    private final boolean zbc;

    @SafeParcelable.Field(getter = "isPhoneNumberIdentifierSupported", id = 3)
    private final boolean zbd;

    @SafeParcelable.Field(getter = "getAccountTypes", id = 4)
    private final String[] zbe;

    @SafeParcelable.Field(getter = "isIdTokenRequested", id = 5)
    private final boolean zbf;

    @Nullable
    @SafeParcelable.Field(getter = "getServerClientId", id = 6)
    private final String zbg;

    @Nullable
    @SafeParcelable.Field(getter = "getIdTokenNonce", id = 7)
    private final String zbh;

    public static final class Builder {
        private boolean zba;
        private boolean zbb;
        private String[] zbc;
        private CredentialPickerConfig zbd;
        private boolean zbe;

        @Nullable
        private String zbf;

        @Nullable
        private String zbg;

        public Builder() {
            this.zbd = new CredentialPickerConfig.Builder().build();
            this.zbe = false;
        }

        @NonNull
        public HintRequest build() {
            if (this.zbc != null) goto L6;
            this.zbc = new String[0];
        L6:
            if (this.zba == true) goto L15;
            if (this.zbb == true) goto L15;
            if (this.zbc.length != 0) goto L15;
            throw new IllegalStateException("At least one authentication method must be specified");
        L15:
            return new HintRequest(2, this.zbd, this.zba, this.zbb, this.zbc, this.zbe, this.zbf, this.zbg);
        }

        @NonNull
        public Builder setAccountTypes(@NonNull String... r1) {
            if (r1 != null) goto L4;
            r1 = new String[0];
        L4:
            this.zbc = r1;
            return this;
        }

        @NonNull
        public Builder setEmailAddressIdentifierSupported(boolean r1) {
            this.zba = r1;
            return this;
        }

        @NonNull
        public Builder setHintPickerConfig(@NonNull CredentialPickerConfig r1) {
            this.zbd = (CredentialPickerConfig) Preconditions.checkNotNull(r1);
            return this;
        }

        @NonNull
        public Builder setIdTokenNonce(@Nullable String r1) {
            this.zbg = r1;
            return this;
        }

        @NonNull
        public Builder setIdTokenRequested(boolean r1) {
            this.zbe = r1;
            return this;
        }

        @NonNull
        public Builder setPhoneNumberIdentifierSupported(boolean r1) {
            this.zbb = r1;
            return this;
        }

        @NonNull
        public Builder setServerClientId(@Nullable String r1) {
            this.zbf = r1;
            return this;
        }
    }

    static {
        CREATOR = new zbe();
    }

    @SafeParcelable.Constructor
    HintRequest(@SafeParcelable.Param(id = 1000) int r1, @SafeParcelable.Param(id = 1) CredentialPickerConfig r2, @SafeParcelable.Param(id = 2) boolean r3, @SafeParcelable.Param(id = 3) boolean r4, @SafeParcelable.Param(id = 4) String[] r5, @SafeParcelable.Param(id = 5) boolean r6, @Nullable @SafeParcelable.Param(id = 6) String r7, @Nullable @SafeParcelable.Param(id = 7) String r8) {
        this.zba = r1;
        this.zbb = (CredentialPickerConfig) Preconditions.checkNotNull(r2);
        this.zbc = r3;
        this.zbd = r4;
        this.zbe = (String[]) Preconditions.checkNotNull(r5);
        if (r1 >= 2) goto L6;
        this.zbf = true;
        this.zbg = null;
        this.zbh = null;
        return;
    L6:
        this.zbf = r6;
        this.zbg = r7;
        this.zbh = r8;
    }

    @NonNull
    public String[] getAccountTypes() {
        return this.zbe;
    }

    @NonNull
    public CredentialPickerConfig getHintPickerConfig() {
        return this.zbb;
    }

    @Nullable
    public String getIdTokenNonce() {
        return this.zbh;
    }

    @Nullable
    public String getServerClientId() {
        return this.zbg;
    }

    public boolean isEmailAddressIdentifierSupported() {
        return this.zbc;
    }

    public boolean isIdTokenRequested() {
        return this.zbf;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r5, int r6) {
        int r0 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeParcelable(r5, 1, getHintPickerConfig(), r6, false);
        SafeParcelWriter.writeBoolean(r5, 2, isEmailAddressIdentifierSupported());
        SafeParcelWriter.writeBoolean(r5, 3, this.zbd);
        SafeParcelWriter.writeStringArray(r5, 4, getAccountTypes(), false);
        SafeParcelWriter.writeBoolean(r5, 5, isIdTokenRequested());
        SafeParcelWriter.writeString(r5, 6, getServerClientId(), false);
        SafeParcelWriter.writeString(r5, 7, getIdTokenNonce(), false);
        SafeParcelWriter.writeInt(r5, 1000, this.zba);
        SafeParcelWriter.finishObjectHeader(r5, r0);
    }
}
