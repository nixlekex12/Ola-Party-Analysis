package com.google.android.gms.auth.api.credentials;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
@SafeParcelable.Class(creator = "CredentialRequestCreator")
@Deprecated
public final class CredentialRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<CredentialRequest> CREATOR = null;

    @SafeParcelable.Field(id = 1000)
    final int zba;

    @SafeParcelable.Field(getter = "isPasswordLoginSupported", id = 1)
    private final boolean zbb;

    @SafeParcelable.Field(getter = "getAccountTypes", id = 2)
    private final String[] zbc;

    @SafeParcelable.Field(getter = "getCredentialPickerConfig", id = 3)
    private final CredentialPickerConfig zbd;

    @SafeParcelable.Field(getter = "getCredentialHintPickerConfig", id = 4)
    private final CredentialPickerConfig zbe;

    @SafeParcelable.Field(getter = "isIdTokenRequested", id = 5)
    private final boolean zbf;

    @Nullable
    @SafeParcelable.Field(getter = "getServerClientId", id = 6)
    private final String zbg;

    @Nullable
    @SafeParcelable.Field(getter = "getIdTokenNonce", id = 7)
    private final String zbh;

    @SafeParcelable.Field(getter = "getRequireUserMediation", id = 8)
    private final boolean zbi;

    public static final class Builder {
        private boolean zba;
        private String[] zbb;
        private CredentialPickerConfig zbc;
        private CredentialPickerConfig zbd;
        private boolean zbe;

        @Nullable
        private String zbf;

        @Nullable
        private String zbg;

        public Builder() {
        }

        @NonNull
        public CredentialRequest build() {
            if (this.zbb != null) goto L6;
            this.zbb = new String[0];
        L6:
            if (this.zba == true) goto L13;
            if (this.zbb.length != 0) goto L13;
            throw new IllegalStateException("At least one authentication method must be specified");
        L13:
            return new CredentialRequest(4, this.zba, this.zbb, this.zbc, this.zbd, this.zbe, this.zbf, this.zbg, false);
        }

        @NonNull
        public Builder setAccountTypes(@NonNull String... r1) {
            if (r1 != null) goto L4;
            r1 = new String[0];
        L4:
            this.zbb = r1;
            return this;
        }

        @NonNull
        public Builder setCredentialHintPickerConfig(@NonNull CredentialPickerConfig r1) {
            this.zbd = r1;
            return this;
        }

        @NonNull
        public Builder setCredentialPickerConfig(@NonNull CredentialPickerConfig r1) {
            this.zbc = r1;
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
        public Builder setPasswordLoginSupported(boolean r1) {
            this.zba = r1;
            return this;
        }

        @NonNull
        public Builder setServerClientId(@Nullable String r1) {
            this.zbf = r1;
            return this;
        }

        @NonNull
        @Deprecated
        public Builder setSupportsPasswordLogin(boolean r1) {
            setPasswordLoginSupported(r1);
            return this;
        }
    }

    static {
        CREATOR = new zbc();
    }

    @SafeParcelable.Constructor
    CredentialRequest(@SafeParcelable.Param(id = 1000) int r1, @SafeParcelable.Param(id = 1) boolean r2, @SafeParcelable.Param(id = 2) String[] r3, @Nullable @SafeParcelable.Param(id = 3) CredentialPickerConfig r4, @Nullable @SafeParcelable.Param(id = 4) CredentialPickerConfig r5, @SafeParcelable.Param(id = 5) boolean r6, @Nullable @SafeParcelable.Param(id = 6) String r7, @Nullable @SafeParcelable.Param(id = 7) String r8, @SafeParcelable.Param(id = 8) boolean r9) {
        this.zba = r1;
        this.zbb = r2;
        this.zbc = (String[]) Preconditions.checkNotNull(r3);
        if (r4 != null) goto L5;
        r4 = new CredentialPickerConfig.Builder().build();
    L5:
        this.zbd = r4;
        if (r5 != null) goto L8;
        r5 = new CredentialPickerConfig.Builder().build();
    L8:
        this.zbe = r5;
        if (r1 >= 3) goto L11;
        this.zbf = true;
        this.zbg = null;
        this.zbh = null;
    L12:
        this.zbi = r9;
        return;
    L11:
        this.zbf = r6;
        this.zbg = r7;
        this.zbh = r8;
        goto L12
    }

    @NonNull
    public String[] getAccountTypes() {
        return this.zbc;
    }

    @NonNull
    public Set<String> getAccountTypesSet() {
        return new HashSet(Arrays.asList(this.zbc));
    }

    @NonNull
    public CredentialPickerConfig getCredentialHintPickerConfig() {
        return this.zbe;
    }

    @NonNull
    public CredentialPickerConfig getCredentialPickerConfig() {
        return this.zbd;
    }

    @Nullable
    public String getIdTokenNonce() {
        return this.zbh;
    }

    @Nullable
    public String getServerClientId() {
        return this.zbg;
    }

    @Deprecated
    public boolean getSupportsPasswordLogin() {
        return isPasswordLoginSupported();
    }

    public boolean isIdTokenRequested() {
        return this.zbf;
    }

    public boolean isPasswordLoginSupported() {
        return this.zbb;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r5, int r6) {
        int r0 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeBoolean(r5, 1, isPasswordLoginSupported());
        SafeParcelWriter.writeStringArray(r5, 2, getAccountTypes(), false);
        SafeParcelWriter.writeParcelable(r5, 3, getCredentialPickerConfig(), r6, false);
        SafeParcelWriter.writeParcelable(r5, 4, getCredentialHintPickerConfig(), r6, false);
        SafeParcelWriter.writeBoolean(r5, 5, isIdTokenRequested());
        SafeParcelWriter.writeString(r5, 6, getServerClientId(), false);
        SafeParcelWriter.writeString(r5, 7, getIdTokenNonce(), false);
        SafeParcelWriter.writeBoolean(r5, 8, this.zbi);
        SafeParcelWriter.writeInt(r5, 1000, this.zba);
        SafeParcelWriter.finishObjectHeader(r5, r0);
    }
}
