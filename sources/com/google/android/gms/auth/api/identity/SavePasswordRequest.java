package com.google.android.gms.auth.api.identity;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes2.dex */
@SafeParcelable.Class(creator = "SavePasswordRequestCreator")
public class SavePasswordRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<SavePasswordRequest> CREATOR = null;

    @SafeParcelable.Field(getter = "getSignInPassword", id = 1)
    private final SignInPassword zba;

    @Nullable
    @SafeParcelable.Field(getter = "getSessionId", id = 2)
    private final String zbb;

    @SafeParcelable.Field(getter = "getTheme", id = 3)
    private final int zbc;

    public static final class Builder {
        private SignInPassword zba;

        @Nullable
        private String zbb;
        private int zbc;

        public Builder() {
        }

        @NonNull
        public SavePasswordRequest build() {
            return new SavePasswordRequest(this.zba, this.zbb, this.zbc);
        }

        @NonNull
        public Builder setSignInPassword(@NonNull SignInPassword r1) {
            this.zba = r1;
            return this;
        }

        @NonNull
        public final Builder zba(@NonNull String r1) {
            this.zbb = r1;
            return this;
        }

        @NonNull
        public final Builder zbb(int r1) {
            this.zbc = r1;
            return this;
        }
    }

    static {
        CREATOR = new zbr();
    }

    @SafeParcelable.Constructor
    SavePasswordRequest(@SafeParcelable.Param(id = 1) SignInPassword r1, @Nullable @SafeParcelable.Param(id = 2) String r2, @SafeParcelable.Param(id = 3) int r3) {
        this.zba = (SignInPassword) Preconditions.checkNotNull(r1);
        this.zbb = r2;
        this.zbc = r3;
    }

    @NonNull
    public static Builder builder() {
        return new Builder();
    }

    @NonNull
    public static Builder zba(@NonNull SavePasswordRequest r2) {
        Preconditions.checkNotNull(r2);
        Builder r0 = builder();
        r0.setSignInPassword(r2.getSignInPassword());
        r0.zbb(r2.zbc);
        String r3 = r2.zbb;
        if (r3 == null) goto L5;
        r0.zba(r3);
    L5:
        return r0;
    }

    public boolean equals(@Nullable Object r4) {
        if ((r4 instanceof SavePasswordRequest) == true) goto L5;
        return false;
    L5:
        SavePasswordRequest r5 = (SavePasswordRequest) r4;
        if (Objects.equal(this.zba, r5.zba) == true) goto L8;
    L13:
        return false;
    L8:
        if (Objects.equal(this.zbb, r5.zbb) == false) goto L13;
        if (this.zbc != r5.zbc) goto L13;
        return true;
    }

    @NonNull
    public SignInPassword getSignInPassword() {
        return this.zba;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{this.zba, this.zbb});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r5, int r6) {
        int r0 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeParcelable(r5, 1, getSignInPassword(), r6, false);
        SafeParcelWriter.writeString(r5, 2, this.zbb, false);
        SafeParcelWriter.writeInt(r5, 3, this.zbc);
        SafeParcelWriter.finishObjectHeader(r5, r0);
    }
}
