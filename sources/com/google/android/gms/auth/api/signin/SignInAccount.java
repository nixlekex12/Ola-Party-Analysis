package com.google.android.gms.auth.api.signin;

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
@SafeParcelable.Class(creator = "SignInAccountCreator")
@SafeParcelable.Reserved({1})
public class SignInAccount extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<SignInAccount> CREATOR = null;

    @SafeParcelable.Field(defaultValue = "", id = 4)
    @Deprecated
    final String zba;

    @SafeParcelable.Field(defaultValue = "", id = 8)
    @Deprecated
    final String zbb;

    @SafeParcelable.Field(getter = "getGoogleSignInAccount", id = 7)
    private final GoogleSignInAccount zbc;

    static {
        CREATOR = new zbc();
    }

    @SafeParcelable.Constructor
    SignInAccount(@SafeParcelable.Param(id = 4) String r1, @SafeParcelable.Param(id = 7) GoogleSignInAccount r2, @SafeParcelable.Param(id = 8) String r3) {
        this.zbc = r2;
        this.zba = Preconditions.checkNotEmpty(r1, "8.3 and 8.4 SDKs require non-null email");
        this.zbb = Preconditions.checkNotEmpty(r3, "8.3 and 8.4 SDKs require non-null userId");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel r5, int r6) {
        int r0 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeString(r5, 4, this.zba, false);
        SafeParcelWriter.writeParcelable(r5, 7, this.zbc, r6, false);
        SafeParcelWriter.writeString(r5, 8, this.zbb, false);
        SafeParcelWriter.finishObjectHeader(r5, r0);
    }

    @Nullable
    public final GoogleSignInAccount zba() {
        return this.zbc;
    }
}
