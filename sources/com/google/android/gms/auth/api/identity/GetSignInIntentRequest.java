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
@SafeParcelable.Class(creator = "GetSignInIntentRequestCreator")
public class GetSignInIntentRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<GetSignInIntentRequest> CREATOR = null;

    @SafeParcelable.Field(getter = "getServerClientId", id = 1)
    private final String zba;

    @Nullable
    @SafeParcelable.Field(getter = "getHostedDomainFilter", id = 2)
    private final String zbb;

    @Nullable
    @SafeParcelable.Field(getter = "getSessionId", id = 3)
    private final String zbc;

    @Nullable
    @SafeParcelable.Field(getter = "getNonce", id = 4)
    private final String zbd;

    @SafeParcelable.Field(getter = "requestVerifiedPhoneNumber", id = 5)
    private final boolean zbe;

    @SafeParcelable.Field(getter = "getTheme", id = 6)
    private final int zbf;

    public static final class Builder {
        private String zba;

        @Nullable
        private String zbb;

        @Nullable
        private String zbc;

        @Nullable
        private String zbd;
        private boolean zbe;
        private int zbf;

        public Builder() {
        }

        @NonNull
        public GetSignInIntentRequest build() {
            return new GetSignInIntentRequest(this.zba, this.zbb, this.zbc, this.zbd, this.zbe, this.zbf);
        }

        @NonNull
        public Builder filterByHostedDomain(@Nullable String r1) {
            this.zbb = r1;
            return this;
        }

        @NonNull
        public Builder setNonce(@Nullable String r1) {
            this.zbd = r1;
            return this;
        }

        @NonNull
        @Deprecated
        public Builder setRequestVerifiedPhoneNumber(boolean r1) {
            this.zbe = r1;
            return this;
        }

        @NonNull
        public Builder setServerClientId(@NonNull String r1) {
            Preconditions.checkNotNull(r1);
            this.zba = r1;
            return this;
        }

        @NonNull
        public final Builder zba(@Nullable String r1) {
            this.zbc = r1;
            return this;
        }

        @NonNull
        public final Builder zbb(int r1) {
            this.zbf = r1;
            return this;
        }
    }

    static {
        CREATOR = new zbk();
    }

    @SafeParcelable.Constructor
    GetSignInIntentRequest(@SafeParcelable.Param(id = 1) String r1, @Nullable @SafeParcelable.Param(id = 2) String r2, @Nullable @SafeParcelable.Param(id = 3) String r3, @Nullable @SafeParcelable.Param(id = 4) String r4, @SafeParcelable.Param(id = 5) boolean r5, @SafeParcelable.Param(id = 6) int r6) {
        Preconditions.checkNotNull(r1);
        this.zba = r1;
        this.zbb = r2;
        this.zbc = r3;
        this.zbd = r4;
        this.zbe = r5;
        this.zbf = r6;
    }

    @NonNull
    public static Builder builder() {
        return new Builder();
    }

    @NonNull
    public static Builder zba(@NonNull GetSignInIntentRequest r2) {
        Preconditions.checkNotNull(r2);
        Builder r0 = builder();
        r0.setServerClientId(r2.getServerClientId());
        r0.setNonce(r2.getNonce());
        r0.filterByHostedDomain(r2.getHostedDomainFilter());
        r0.setRequestVerifiedPhoneNumber(r2.zbe);
        r0.zbb(r2.zbf);
        String r3 = r2.zbc;
        if (r3 == null) goto L5;
        r0.zba(r3);
    L5:
        return r0;
    }

    public boolean equals(@Nullable Object r4) {
        if ((r4 instanceof GetSignInIntentRequest) == true) goto L5;
        return false;
    L5:
        GetSignInIntentRequest r5 = (GetSignInIntentRequest) r4;
        if (Objects.equal(this.zba, r5.zba) == true) goto L8;
    L17:
        return false;
    L8:
        if (Objects.equal(this.zbd, r5.zbd) == false) goto L17;
        if (Objects.equal(this.zbb, r5.zbb) == false) goto L17;
        if (Objects.equal(Boolean.valueOf(this.zbe), Boolean.valueOf(r5.zbe)) == false) goto L17;
        if (this.zbf != r5.zbf) goto L17;
        return true;
    }

    @Nullable
    public String getHostedDomainFilter() {
        return this.zbb;
    }

    @Nullable
    public String getNonce() {
        return this.zbd;
    }

    @NonNull
    public String getServerClientId() {
        return this.zba;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{this.zba, this.zbb, this.zbd, Boolean.valueOf(this.zbe), Integer.valueOf(this.zbf)});
    }

    @Deprecated
    public boolean requestVerifiedPhoneNumber() {
        return this.zbe;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r4, int r5) {
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeString(r4, 1, getServerClientId(), false);
        SafeParcelWriter.writeString(r4, 2, getHostedDomainFilter(), false);
        SafeParcelWriter.writeString(r4, 3, this.zbc, false);
        SafeParcelWriter.writeString(r4, 4, getNonce(), false);
        SafeParcelWriter.writeBoolean(r4, 5, requestVerifiedPhoneNumber());
        SafeParcelWriter.writeInt(r4, 6, this.zbf);
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }
}
