package com.google.android.gms.auth.api.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes2.dex */
@SafeParcelable.Class(creator = "SignInConfigurationCreator")
@SafeParcelable.Reserved({1})
public final class SignInConfiguration extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<SignInConfiguration> CREATOR = null;

    @SafeParcelable.Field(getter = "getConsumerPkgName", id = 2)
    private final String zba;

    @SafeParcelable.Field(getter = "getGoogleConfig", id = 5)
    private final GoogleSignInOptions zbb;

    static {
        CREATOR = new zbu();
    }

    @SafeParcelable.Constructor
    public SignInConfiguration(@NonNull @SafeParcelable.Param(id = 2) String r1, @NonNull @SafeParcelable.Param(id = 5) GoogleSignInOptions r2) {
        this.zba = Preconditions.checkNotEmpty(r1);
        this.zbb = r2;
    }

    public final boolean equals(@Nullable Object r4) {
        if ((r4 instanceof SignInConfiguration) == true) goto L5;
        return false;
    L5:
        SignInConfiguration r5 = (SignInConfiguration) r4;
        if (this.zba.equals(r5.zba) == false) goto L16;
        GoogleSignInOptions r0 = this.zbb;
        GoogleSignInOptions r6 = r5.zbb;
        if (r0 != null) goto L12;
        if (r6 != null) goto L16;
        return true;
    L12:
        if (r0.equals(r6) == false) goto L16;
        return true;
    L16:
        return false;
    }

    public final int hashCode() {
        return new HashAccumulator().addObject(this.zba).addObject(this.zbb).hash();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel r5, int r6) {
        int r0 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeString(r5, 2, this.zba, false);
        SafeParcelWriter.writeParcelable(r5, 5, this.zbb, r6, false);
        SafeParcelWriter.finishObjectHeader(r5, r0);
    }

    @NonNull
    public final GoogleSignInOptions zba() {
        return this.zbb;
    }
}
