package com.google.android.gms.fido.u2f.api.common;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
@SafeParcelable.Class(creator = "SignRequestParamsCreator")
@SafeParcelable.Reserved({1})
@Deprecated
public class SignRequestParams extends RequestParams {

    @NonNull
    public static final Parcelable.Creator<SignRequestParams> CREATOR = null;

    @SafeParcelable.Field(getter = "getRequestId", id = 2)
    private final Integer zza;

    @Nullable
    @SafeParcelable.Field(getter = "getTimeoutSeconds", id = 3)
    private final Double zzb;

    @SafeParcelable.Field(getter = "getAppId", id = 4)
    private final Uri zzc;

    @SafeParcelable.Field(getter = "getDefaultSignChallenge", id = 5)
    private final byte[] zzd;

    @SafeParcelable.Field(getter = "getRegisteredKeys", id = 6)
    private final List zze;

    @SafeParcelable.Field(getter = "getChannelIdValue", id = 7)
    private final ChannelIdValue zzf;

    @SafeParcelable.Field(getter = "getDisplayHint", id = 8)
    private final String zzg;
    private final Set zzh;

    public static final class Builder {
        Integer zza;

        @Nullable
        Double zzb;
        Uri zzc;
        byte[] zzd;
        List zze;
        ChannelIdValue zzf;
        String zzg;

        public Builder() {
        }

        @NonNull
        public SignRequestParams build() {
            return new SignRequestParams(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg);
        }

        @NonNull
        public Builder setAppId(@NonNull Uri r1) {
            this.zzc = r1;
            return this;
        }

        @NonNull
        public Builder setChannelIdValue(@NonNull ChannelIdValue r1) {
            this.zzf = r1;
            return this;
        }

        @NonNull
        public Builder setDefaultSignChallenge(@NonNull byte[] r1) {
            this.zzd = r1;
            return this;
        }

        @NonNull
        public Builder setDisplayHint(@NonNull String r1) {
            this.zzg = r1;
            return this;
        }

        @NonNull
        public Builder setRegisteredKeys(@NonNull List<RegisteredKey> r1) {
            this.zze = r1;
            return this;
        }

        @NonNull
        public Builder setRequestId(@NonNull Integer r1) {
            this.zza = r1;
            return this;
        }

        @NonNull
        public Builder setTimeoutSeconds(@Nullable Double r1) {
            this.zzb = r1;
            return this;
        }
    }

    static {
        CREATOR = new zzk();
    }

    @SafeParcelable.Constructor
    SignRequestParams(@SafeParcelable.Param(id = 2) Integer r3, @Nullable @SafeParcelable.Param(id = 3) Double r4, @SafeParcelable.Param(id = 4) Uri r5, @SafeParcelable.Param(id = 5) byte[] r6, @SafeParcelable.Param(id = 6) List r7, @SafeParcelable.Param(id = 7) ChannelIdValue r8, @SafeParcelable.Param(id = 8) String r9) {
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r5;
        this.zzd = r6;
        boolean r10 = false;
        if (r7 != null) goto L5;
    L7:
        boolean r11 = false;
    L8:
        Preconditions.checkArgument(r11, "registeredKeys must not be null or empty");
        this.zze = r7;
        this.zzf = r8;
        HashSet r12 = new HashSet();
        if (r5 == null) goto L11;
        r12.add(r5);
    L11:
        Iterator r13 = r7.iterator();
    L13:
        if (r13.hasNext() == false) goto L23;
        RegisteredKey r14 = (RegisteredKey) r13.next();
        if (r14.getAppId() != null) goto L19;
        if (r5 != null) goto L19;
        boolean r0 = false;
    L20:
        Preconditions.checkArgument(r0, "registered key has null appId and no request appId is provided");
        r14.getChallengeValue();
        Preconditions.checkArgument(true, "register request has null challenge and no default challenge isprovided");
        if (r14.getAppId() == null) goto L13;
        r12.add(Uri.parse(r14.getAppId()));
    L19:
        r0 = true;
        goto L20
    L23:
        this.zzh = r12;
        if (r9 != null) goto L26;
    L27:
        r10 = true;
    L28:
        Preconditions.checkArgument(r10, "Display Hint cannot be longer than 80 characters");
        this.zzg = r9;
        return;
    L26:
        if (r9.length() > 80) goto L28;
    L5:
        if (r7.isEmpty() == true) goto L7;
        r11 = true;
        goto L8
    }

    public boolean equals(@NonNull Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof SignRequestParams) == true) goto L8;
        return false;
    L8:
        SignRequestParams r6 = (SignRequestParams) r5;
        if (Objects.equal(this.zza, r6.zza) == true) goto L11;
    L25:
        return false;
    L11:
        if (Objects.equal(this.zzb, r6.zzb) == false) goto L25;
        if (Objects.equal(this.zzc, r6.zzc) == false) goto L25;
        if (Arrays.equals(this.zzd, r6.zzd) == false) goto L25;
        if (this.zze.containsAll(r6.zze) == false) goto L25;
        if (r6.zze.containsAll(this.zze) == false) goto L25;
        if (Objects.equal(this.zzf, r6.zzf) == false) goto L25;
        if (Objects.equal(this.zzg, r6.zzg) == false) goto L25;
        return true;
    }

    @Override // com.google.android.gms.fido.u2f.api.common.RequestParams
    @NonNull
    public Set<Uri> getAllAppIds() {
        return this.zzh;
    }

    @Override // com.google.android.gms.fido.u2f.api.common.RequestParams
    @NonNull
    public Uri getAppId() {
        return this.zzc;
    }

    @Override // com.google.android.gms.fido.u2f.api.common.RequestParams
    @NonNull
    public ChannelIdValue getChannelIdValue() {
        return this.zzf;
    }

    @NonNull
    public byte[] getDefaultSignChallenge() {
        return this.zzd;
    }

    @Override // com.google.android.gms.fido.u2f.api.common.RequestParams
    @NonNull
    public String getDisplayHint() {
        return this.zzg;
    }

    @Override // com.google.android.gms.fido.u2f.api.common.RequestParams
    @NonNull
    public List<RegisteredKey> getRegisteredKeys() {
        return this.zze;
    }

    @Override // com.google.android.gms.fido.u2f.api.common.RequestParams
    @NonNull
    public Integer getRequestId() {
        return this.zza;
    }

    @Override // com.google.android.gms.fido.u2f.api.common.RequestParams
    @Nullable
    public Double getTimeoutSeconds() {
        return this.zzb;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{this.zza, this.zzc, this.zzb, this.zze, this.zzf, this.zzg, Integer.valueOf(Arrays.hashCode(this.zzd))});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r5, int r6) {
        int r0 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeIntegerObject(r5, 2, getRequestId(), false);
        SafeParcelWriter.writeDoubleObject(r5, 3, getTimeoutSeconds(), false);
        SafeParcelWriter.writeParcelable(r5, 4, getAppId(), r6, false);
        SafeParcelWriter.writeByteArray(r5, 5, getDefaultSignChallenge(), false);
        SafeParcelWriter.writeTypedList(r5, 6, getRegisteredKeys(), false);
        SafeParcelWriter.writeParcelable(r5, 7, getChannelIdValue(), r6, false);
        SafeParcelWriter.writeString(r5, 8, getDisplayHint(), false);
        SafeParcelWriter.finishObjectHeader(r5, r0);
    }
}
