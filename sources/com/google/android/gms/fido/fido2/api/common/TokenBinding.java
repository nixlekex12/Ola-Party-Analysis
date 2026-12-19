package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@SafeParcelable.Class(creator = "TokenBindingCreator")
@SafeParcelable.Reserved({1})
public class TokenBinding extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<TokenBinding> CREATOR = null;

    @NonNull
    public static final TokenBinding NOT_SUPPORTED = null;

    @NonNull
    public static final TokenBinding SUPPORTED = null;

    @NonNull
    @SafeParcelable.Field(getter = "getTokenBindingStatusAsString", id = 2, type = "java.lang.String")
    private final TokenBindingStatus zza;

    @Nullable
    @SafeParcelable.Field(getter = "getTokenBindingId", id = 3)
    private final String zzb;

    public static final enum TokenBindingStatus extends Enum<TokenBindingStatus> implements Parcelable {

        @NonNull
        public static final Parcelable.Creator<TokenBindingStatus> CREATOR = null;

        @NonNull
        public static final TokenBindingStatus NOT_SUPPORTED = null;

        @NonNull
        public static final TokenBindingStatus PRESENT = null;

        @NonNull
        public static final TokenBindingStatus SUPPORTED = null;
        private static final /* synthetic */ TokenBindingStatus[] zza = null;

        @NonNull
        private final String zzb;

        static {
            TokenBindingStatus r0 = new TokenBindingStatus("PRESENT", 0, "present");
            PRESENT = r0;
            TokenBindingStatus r1 = new TokenBindingStatus("SUPPORTED", 1, "supported");
            SUPPORTED = r1;
            TokenBindingStatus r3 = new TokenBindingStatus("NOT_SUPPORTED", 2, "not-supported");
            NOT_SUPPORTED = r3;
            zza = new TokenBindingStatus[]{r0, r1, r3};
            CREATOR = new zzat();
        }

        private TokenBindingStatus(@NonNull String r1, int r2, String r3) {
            super(r1, r2);
            this.zzb = r3;
        }

        @NonNull
        public static TokenBindingStatus fromString(@NonNull String r5) throws UnsupportedTokenBindingStatusException {
            TokenBindingStatus[] r0 = values();
            int r1 = r0.length;
            int r2 = 0;
        L3:
            if (r2 >= r1) goto L9;
            TokenBindingStatus r3 = r0[r2];
            if (r5.equals(r3.zzb) == true) goto L6;
            r2 = r2 + 1;
            goto L3
        L6:
            return r3;
        L9:
            throw new UnsupportedTokenBindingStatusException(r5);
        }

        @NonNull
        public static TokenBindingStatus valueOf(@NonNull String r1) {
            return (TokenBindingStatus) Enum.valueOf(TokenBindingStatus.class, r1);
        }

        @NonNull
        public static TokenBindingStatus[] values() {
            return (TokenBindingStatus[]) zza.clone();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // java.lang.Enum
        @NonNull
        public String toString() {
            return this.zzb;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NonNull Parcel r1, int r2) {
            r1.writeString(this.zzb);
        }
    }

    public static class UnsupportedTokenBindingStatusException extends Exception {
        public UnsupportedTokenBindingStatusException(@NonNull String r3) {
            super(String.format("TokenBindingStatus %s not supported", new Object[]{r3}));
        }
    }

    static {
        CREATOR = new zzau();
        SUPPORTED = new TokenBinding(TokenBindingStatus.SUPPORTED.toString(), null);
        NOT_SUPPORTED = new TokenBinding(TokenBindingStatus.NOT_SUPPORTED.toString(), null);
    }

    public TokenBinding(@NonNull String r2) {
        this(TokenBindingStatus.PRESENT.toString(), (String) Preconditions.checkNotNull(r2));
    }

    @SafeParcelable.Constructor
    TokenBinding(@NonNull @SafeParcelable.Param(id = 2) String r1, @Nullable @SafeParcelable.Param(id = 3) String r2) {
        Preconditions.checkNotNull(r1);
        this.zza = TokenBindingStatus.fromString(r1);     // Catch: UnsupportedTokenBindingStatusException -> L6
        this.zzb = r2;
        return;
    L6:
        e = move-exception;
        throw new IllegalArgumentException(e);
    }

    public boolean equals(@NonNull Object r4) {
        if ((r4 instanceof TokenBinding) == true) goto L5;
        return false;
    L5:
        TokenBinding r5 = (TokenBinding) r4;
        if (com.google.android.gms.internal.fido.zzal.zza(this.zza, r5.zza) == true) goto L8;
    L11:
        return false;
    L8:
        if (com.google.android.gms.internal.fido.zzal.zza(this.zzb, r5.zzb) == false) goto L11;
        return true;
    }

    @Nullable
    public String getTokenBindingId() {
        return this.zzb;
    }

    @NonNull
    public String getTokenBindingStatusAsString() {
        return this.zza.toString();
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.zza, this.zzb});
    }

    @NonNull
    public JSONObject toJsonObject() throws JSONException {
        return new JSONObject().put("status", this.zza).put("id", this.zzb);
    L4:
        e = move-exception;
        throw new RuntimeException(e);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r4, int r5) {
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeString(r4, 2, getTokenBindingStatusAsString(), false);
        SafeParcelWriter.writeString(r4, 3, getTokenBindingId(), false);
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }
}
