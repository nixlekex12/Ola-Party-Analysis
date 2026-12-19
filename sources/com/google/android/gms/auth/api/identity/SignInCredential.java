package com.google.android.gms.auth.api.identity;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredential;

/* JADX INFO: loaded from: classes2.dex */
@SafeParcelable.Class(creator = "SignInCredentialCreator")
public final class SignInCredential extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<SignInCredential> CREATOR = null;

    @SafeParcelable.Field(getter = "getId", id = 1)
    private final String zba;

    @Nullable
    @SafeParcelable.Field(getter = "getDisplayName", id = 2)
    private final String zbb;

    @Nullable
    @SafeParcelable.Field(getter = "getGivenName", id = 3)
    private final String zbc;

    @Nullable
    @SafeParcelable.Field(getter = "getFamilyName", id = 4)
    private final String zbd;

    @Nullable
    @SafeParcelable.Field(getter = "getProfilePictureUri", id = 5)
    private final Uri zbe;

    @Nullable
    @SafeParcelable.Field(getter = "getPassword", id = 6)
    private final String zbf;

    @Nullable
    @SafeParcelable.Field(getter = "getGoogleIdToken", id = 7)
    private final String zbg;

    @Nullable
    @SafeParcelable.Field(getter = "getPhoneNumber", id = 8)
    private final String zbh;

    @Nullable
    @SafeParcelable.Field(getter = "getPublicKeyCredential", id = 9)
    private final PublicKeyCredential zbi;

    static {
        CREATOR = new zbt();
    }

    @SafeParcelable.Constructor
    SignInCredential(@SafeParcelable.Param(id = 1) String r1, @Nullable @SafeParcelable.Param(id = 2) String r2, @Nullable @SafeParcelable.Param(id = 3) String r3, @Nullable @SafeParcelable.Param(id = 4) String r4, @Nullable @SafeParcelable.Param(id = 5) Uri r5, @Nullable @SafeParcelable.Param(id = 6) String r6, @Nullable @SafeParcelable.Param(id = 7) String r7, @Nullable @SafeParcelable.Param(id = 8) String r8, @Nullable @SafeParcelable.Param(id = 9) PublicKeyCredential r9) {
        this.zba = Preconditions.checkNotEmpty(r1);
        this.zbb = r2;
        this.zbc = r3;
        this.zbd = r4;
        this.zbe = r5;
        this.zbf = r6;
        this.zbg = r7;
        this.zbh = r8;
        this.zbi = r9;
    }

    public boolean equals(@Nullable Object r4) {
        if ((r4 instanceof SignInCredential) == true) goto L5;
        return false;
    L5:
        SignInCredential r5 = (SignInCredential) r4;
        if (Objects.equal(this.zba, r5.zba) == true) goto L8;
    L25:
        return false;
    L8:
        if (Objects.equal(this.zbb, r5.zbb) == false) goto L25;
        if (Objects.equal(this.zbc, r5.zbc) == false) goto L25;
        if (Objects.equal(this.zbd, r5.zbd) == false) goto L25;
        if (Objects.equal(this.zbe, r5.zbe) == false) goto L25;
        if (Objects.equal(this.zbf, r5.zbf) == false) goto L25;
        if (Objects.equal(this.zbg, r5.zbg) == false) goto L25;
        if (Objects.equal(this.zbh, r5.zbh) == false) goto L25;
        if (Objects.equal(this.zbi, r5.zbi) == false) goto L25;
        return true;
    }

    @Nullable
    public String getDisplayName() {
        return this.zbb;
    }

    @Nullable
    public String getFamilyName() {
        return this.zbd;
    }

    @Nullable
    public String getGivenName() {
        return this.zbc;
    }

    @Nullable
    public String getGoogleIdToken() {
        return this.zbg;
    }

    @NonNull
    public String getId() {
        return this.zba;
    }

    @Nullable
    public String getPassword() {
        return this.zbf;
    }

    @Nullable
    @Deprecated
    public String getPhoneNumber() {
        return this.zbh;
    }

    @Nullable
    public Uri getProfilePictureUri() {
        return this.zbe;
    }

    @Nullable
    public PublicKeyCredential getPublicKeyCredential() {
        return this.zbi;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{this.zba, this.zbb, this.zbc, this.zbd, this.zbe, this.zbf, this.zbg, this.zbh, this.zbi});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r5, int r6) {
        int r0 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeString(r5, 1, getId(), false);
        SafeParcelWriter.writeString(r5, 2, getDisplayName(), false);
        SafeParcelWriter.writeString(r5, 3, getGivenName(), false);
        SafeParcelWriter.writeString(r5, 4, getFamilyName(), false);
        SafeParcelWriter.writeParcelable(r5, 5, getProfilePictureUri(), r6, false);
        SafeParcelWriter.writeString(r5, 6, getPassword(), false);
        SafeParcelWriter.writeString(r5, 7, getGoogleIdToken(), false);
        SafeParcelWriter.writeString(r5, 8, getPhoneNumber(), false);
        SafeParcelWriter.writeParcelable(r5, 9, getPublicKeyCredential(), r6, false);
        SafeParcelWriter.finishObjectHeader(r5, r0);
    }
}
