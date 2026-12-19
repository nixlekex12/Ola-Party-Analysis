package com.google.android.gms.auth.api.credentials;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nonnull;

/* JADX INFO: loaded from: classes2.dex */
@SafeParcelable.Class(creator = "CredentialCreator")
@SafeParcelable.Reserved({1000, 1001, 1002})
@Deprecated
public class Credential extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<Credential> CREATOR = null;

    @Nonnull
    @SafeParcelable.Field(getter = "getId", id = 1)
    private final String zba;

    @Nullable
    @SafeParcelable.Field(getter = "getName", id = 2)
    private final String zbb;

    @Nullable
    @SafeParcelable.Field(getter = "getProfilePictureUri", id = 3)
    private final Uri zbc;

    @Nonnull
    @SafeParcelable.Field(getter = "getIdTokens", id = 4)
    private final List zbd;

    @Nullable
    @SafeParcelable.Field(getter = "getPassword", id = 5)
    private final String zbe;

    @Nullable
    @SafeParcelable.Field(getter = "getAccountType", id = 6)
    private final String zbf;

    @Nullable
    @SafeParcelable.Field(getter = "getGivenName", id = 9)
    private final String zbg;

    @Nullable
    @SafeParcelable.Field(getter = "getFamilyName", id = 10)
    private final String zbh;

    @Deprecated
    public static class Builder {
        private final String zba;

        @Nullable
        private String zbb;

        @Nullable
        private Uri zbc;
        private List zbd;

        @Nullable
        private String zbe;

        @Nullable
        private String zbf;

        @Nullable
        private String zbg;

        @Nullable
        private String zbh;

        public Builder(@NonNull Credential r2) {
            this.zba = Credential.zbe(r2);
            this.zbb = Credential.zbf(r2);
            this.zbc = Credential.zba(r2);
            this.zbd = Credential.zbh(r2);
            this.zbe = Credential.zbg(r2);
            this.zbf = Credential.zbb(r2);
            this.zbg = Credential.zbd(r2);
            this.zbh = Credential.zbc(r2);
        }

        public Builder(@NonNull String r1) {
            this.zba = r1;
        }

        @NonNull
        public Credential build() {
            return new Credential(this.zba, this.zbb, this.zbc, this.zbd, this.zbe, this.zbf, this.zbg, this.zbh);
        }

        @NonNull
        public Builder setAccountType(@NonNull String r1) {
            this.zbf = r1;
            return this;
        }

        @NonNull
        public Builder setName(@NonNull String r1) {
            this.zbb = r1;
            return this;
        }

        @NonNull
        public Builder setPassword(@Nullable String r1) {
            this.zbe = r1;
            return this;
        }

        @NonNull
        public Builder setProfilePictureUri(@NonNull Uri r1) {
            this.zbc = r1;
            return this;
        }
    }

    static {
        CREATOR = new zba();
    }

    @SafeParcelable.Constructor
    Credential(@SafeParcelable.Param(id = 1) String r4, @Nullable @SafeParcelable.Param(id = 2) String r5, @Nullable @SafeParcelable.Param(id = 3) Uri r6, @SafeParcelable.Param(id = 4) List r7, @Nullable @SafeParcelable.Param(id = 5) String r8, @Nullable @SafeParcelable.Param(id = 6) String r9, @Nullable @SafeParcelable.Param(id = 9) String r10, @Nullable @SafeParcelable.Param(id = 10) String r11) {
        String r12 = ((String) Preconditions.checkNotNull(r4, "credential identifier cannot be null")).trim();
        Preconditions.checkNotEmpty(r12, "credential identifier cannot be empty");
        if (r8 != null) goto L5;
    L9:
        if (r9 == null) goto L35;
        if (TextUtils.isEmpty(r9) == false) goto L13;
    L12:
        Boolean r0 = Boolean.FALSE;
    L30:
        if (r0.booleanValue() == true) goto L35;
        throw new IllegalArgumentException("Account type must be a valid Http/Https URI");
    L13:
        Uri r1 = Uri.parse(r9);
        if (r1.isAbsolute() == false) goto L12;
        if (r1.isHierarchical() == false) goto L12;
        if (TextUtils.isEmpty(r1.getScheme()) == true) goto L12;
        if (TextUtils.isEmpty(r1.getAuthority()) == true) goto L12;
        boolean r2 = true;
        if ("http".equalsIgnoreCase(r1.getScheme()) == false) goto L25;
    L28:
        r0 = Boolean.valueOf(r2);
        goto L30
    L25:
        if ("https".equalsIgnoreCase(r1.getScheme()) == true) goto L28;
        r2 = false;
    L35:
        if (TextUtils.isEmpty(r9) == false) goto L37;
    L41:
        if (r5 != null) goto L43;
    L45:
        this.zbb = r5;
        this.zbc = r6;
        if (r7 != null) goto L48;
        List r13 = Collections.emptyList();
    L49:
        this.zbd = r13;
        this.zba = r12;
        this.zbe = r8;
        this.zbf = r9;
        this.zbg = r10;
        this.zbh = r11;
        return;
    L48:
        r13 = Collections.unmodifiableList(r7);
        goto L49
    L43:
        if (TextUtils.isEmpty(r5.trim()) == false) goto L45;
        r5 = null;
        goto L45
    L37:
        if (TextUtils.isEmpty(r8) == true) goto L41;
        throw new IllegalArgumentException("Password and AccountType are mutually exclusive");
    L5:
        if (TextUtils.isEmpty(r8) == false) goto L9;
        throw new IllegalArgumentException("Password must not be empty if set");
    }

    static /* bridge */ /* synthetic */ Uri zba(Credential r0) {
        return r0.zbc;
    }

    static /* bridge */ /* synthetic */ String zbb(Credential r0) {
        return r0.zbf;
    }

    static /* bridge */ /* synthetic */ String zbc(Credential r0) {
        return r0.zbh;
    }

    static /* bridge */ /* synthetic */ String zbd(Credential r0) {
        return r0.zbg;
    }

    static /* bridge */ /* synthetic */ String zbe(Credential r0) {
        return r0.zba;
    }

    static /* bridge */ /* synthetic */ String zbf(Credential r0) {
        return r0.zbb;
    }

    static /* bridge */ /* synthetic */ String zbg(Credential r0) {
        return r0.zbe;
    }

    static /* bridge */ /* synthetic */ List zbh(Credential r0) {
        return r0.zbd;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof Credential) == true) goto L8;
        return false;
    L8:
        Credential r6 = (Credential) r5;
        if (TextUtils.equals(this.zba, r6.zba) == true) goto L11;
    L19:
        return false;
    L11:
        if (TextUtils.equals(this.zbb, r6.zbb) == false) goto L19;
        if (Objects.equal(this.zbc, r6.zbc) == false) goto L19;
        if (TextUtils.equals(this.zbe, r6.zbe) == false) goto L19;
        if (TextUtils.equals(this.zbf, r6.zbf) == false) goto L19;
        return true;
    }

    @Nullable
    public String getAccountType() {
        return this.zbf;
    }

    @Nullable
    public String getFamilyName() {
        return this.zbh;
    }

    @Nullable
    public String getGivenName() {
        return this.zbg;
    }

    @Nonnull
    public String getId() {
        return this.zba;
    }

    @Nonnull
    public List<IdToken> getIdTokens() {
        return this.zbd;
    }

    @Nullable
    public String getName() {
        return this.zbb;
    }

    @Nullable
    public String getPassword() {
        return this.zbe;
    }

    @Nullable
    public Uri getProfilePictureUri() {
        return this.zbc;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{this.zba, this.zbb, this.zbc, this.zbe, this.zbf});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r5, int r6) {
        int r0 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeString(r5, 1, getId(), false);
        SafeParcelWriter.writeString(r5, 2, getName(), false);
        SafeParcelWriter.writeParcelable(r5, 3, getProfilePictureUri(), r6, false);
        SafeParcelWriter.writeTypedList(r5, 4, getIdTokens(), false);
        SafeParcelWriter.writeString(r5, 5, getPassword(), false);
        SafeParcelWriter.writeString(r5, 6, getAccountType(), false);
        SafeParcelWriter.writeString(r5, 9, getGivenName(), false);
        SafeParcelWriter.writeString(r5, 10, getFamilyName(), false);
        SafeParcelWriter.finishObjectHeader(r5, r0);
    }
}
