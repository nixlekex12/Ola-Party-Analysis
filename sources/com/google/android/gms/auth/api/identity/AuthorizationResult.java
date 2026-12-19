package com.google.android.gms.auth.api.identity;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@SafeParcelable.Class(creator = "AuthorizationResultCreator")
public final class AuthorizationResult extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<AuthorizationResult> CREATOR = null;

    @Nullable
    @SafeParcelable.Field(getter = "getServerAuthCode", id = 1)
    private final String zba;

    @Nullable
    @SafeParcelable.Field(getter = "getAccessToken", id = 2)
    private final String zbb;

    @Nullable
    @SafeParcelable.Field(getter = "getIdToken", id = 3)
    private final String zbc;

    @SafeParcelable.Field(getter = "getGrantedScopes", id = 4)
    private final List zbd;

    @Nullable
    @SafeParcelable.Field(getter = "toGoogleSignInAccount", id = 5)
    private final GoogleSignInAccount zbe;

    @Nullable
    @SafeParcelable.Field(getter = "getPendingIntent", id = 6)
    private final PendingIntent zbf;

    static {
        CREATOR = new zbe();
    }

    @SafeParcelable.Constructor
    public AuthorizationResult(@Nullable @SafeParcelable.Param(id = 1) String r1, @Nullable @SafeParcelable.Param(id = 2) String r2, @Nullable @SafeParcelable.Param(id = 3) String r3, @NonNull @SafeParcelable.Param(id = 4) List<String> r4, @Nullable @SafeParcelable.Param(id = 5) GoogleSignInAccount r5, @Nullable @SafeParcelable.Param(id = 6) PendingIntent r6) {
        this.zba = r1;
        this.zbb = r2;
        this.zbc = r3;
        this.zbd = (List) Preconditions.checkNotNull(r4);
        this.zbf = r6;
        this.zbe = r5;
    }

    public boolean equals(@Nullable Object r4) {
        if ((r4 instanceof AuthorizationResult) == true) goto L5;
        return false;
    L5:
        AuthorizationResult r5 = (AuthorizationResult) r4;
        if (Objects.equal(this.zba, r5.zba) == true) goto L8;
    L19:
        return false;
    L8:
        if (Objects.equal(this.zbb, r5.zbb) == false) goto L19;
        if (Objects.equal(this.zbc, r5.zbc) == false) goto L19;
        if (Objects.equal(this.zbd, r5.zbd) == false) goto L19;
        if (Objects.equal(this.zbf, r5.zbf) == false) goto L19;
        if (Objects.equal(this.zbe, r5.zbe) == false) goto L19;
        return true;
    }

    @Nullable
    public String getAccessToken() {
        return this.zbb;
    }

    @NonNull
    public List<String> getGrantedScopes() {
        return this.zbd;
    }

    @Nullable
    public PendingIntent getPendingIntent() {
        return this.zbf;
    }

    @Nullable
    public String getServerAuthCode() {
        return this.zba;
    }

    public boolean hasResolution() {
        if (this.zbf == null) goto L6;
        return true;
    L6:
        return false;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{this.zba, this.zbb, this.zbc, this.zbd, this.zbf, this.zbe});
    }

    @Nullable
    public GoogleSignInAccount toGoogleSignInAccount() {
        return this.zbe;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r5, int r6) {
        int r0 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeString(r5, 1, getServerAuthCode(), false);
        SafeParcelWriter.writeString(r5, 2, getAccessToken(), false);
        SafeParcelWriter.writeString(r5, 3, this.zbc, false);
        SafeParcelWriter.writeStringList(r5, 4, getGrantedScopes(), false);
        SafeParcelWriter.writeParcelable(r5, 5, toGoogleSignInAccount(), r6, false);
        SafeParcelWriter.writeParcelable(r5, 6, getPendingIntent(), r6, false);
        SafeParcelWriter.finishObjectHeader(r5, r0);
    }
}
