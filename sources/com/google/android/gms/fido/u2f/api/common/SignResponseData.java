package com.google.android.gms.fido.u2f.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.internal.fido.zzaj;
import com.google.android.gms.internal.fido.zzak;
import com.google.android.gms.internal.fido.zzbf;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@SafeParcelable.Class(creator = "SignResponseDataCreator")
@SafeParcelable.Reserved({1})
@Deprecated
public class SignResponseData extends ResponseData {

    @NonNull
    public static final Parcelable.Creator<SignResponseData> CREATOR = null;

    @SafeParcelable.Field(getter = "getKeyHandle", id = 2)
    private final byte[] zza;

    @SafeParcelable.Field(getter = "getClientDataString", id = 3)
    private final String zzb;

    @SafeParcelable.Field(getter = "getSignatureData", id = 4)
    private final byte[] zzc;

    @SafeParcelable.Field(getter = "getApplication", id = 5)
    private final byte[] zzd;

    static {
        CREATOR = new zzl();
    }

    @Deprecated
    public SignResponseData(@NonNull byte[] r2, @NonNull String r3, @NonNull byte[] r4) {
        this(r2, r3, r4, new byte[0]);
    }

    @SafeParcelable.Constructor
    public SignResponseData(@NonNull @SafeParcelable.Param(id = 2) byte[] r1, @NonNull @SafeParcelable.Param(id = 3) String r2, @NonNull @SafeParcelable.Param(id = 4) byte[] r3, @NonNull @SafeParcelable.Param(id = 5) byte[] r4) {
        this.zza = (byte[]) Preconditions.checkNotNull(r1);
        this.zzb = (String) Preconditions.checkNotNull(r2);
        this.zzc = (byte[]) Preconditions.checkNotNull(r3);
        this.zzd = (byte[]) Preconditions.checkNotNull(r4);
    }

    public boolean equals(@Nullable Object r4) {
        if ((r4 instanceof SignResponseData) == true) goto L5;
        return false;
    L5:
        SignResponseData r5 = (SignResponseData) r4;
        if (Arrays.equals(this.zza, r5.zza) == true) goto L8;
    L15:
        return false;
    L8:
        if (Objects.equal(this.zzb, r5.zzb) == false) goto L15;
        if (Arrays.equals(this.zzc, r5.zzc) == false) goto L15;
        if (Arrays.equals(this.zzd, r5.zzd) == false) goto L15;
        return true;
    }

    @NonNull
    public String getClientDataString() {
        return this.zzb;
    }

    @NonNull
    public byte[] getKeyHandle() {
        return this.zza;
    }

    @NonNull
    public byte[] getSignatureData() {
        return this.zzc;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(this.zza)), this.zzb, Integer.valueOf(Arrays.hashCode(this.zzc)), Integer.valueOf(Arrays.hashCode(this.zzd))});
    }

    @Override // com.google.android.gms.fido.u2f.api.common.ResponseData
    @NonNull
    public JSONObject toJsonObject() {
        JSONObject r0 = new JSONObject();     // Catch: JSONException -> L4
        r0.put("keyHandle", Base64.encodeToString(this.zza, 11));     // Catch: JSONException -> L4
        r0.put("clientData", Base64.encodeToString(this.zzb.getBytes(), 11));     // Catch: JSONException -> L4
        r0.put("signatureData", Base64.encodeToString(this.zzc, 11));     // Catch: JSONException -> L4
        return r0;
    L4:
        e = move-exception;
        throw new RuntimeException(e);
    }

    @NonNull
    public String toString() {
        zzaj r0 = zzak.zza(this);
        zzbf r1 = zzbf.zzd();
        byte[] r2 = this.zza;
        r0.zzb("keyHandle", r1.zze(r2, 0, r2.length));
        r0.zzb("clientDataString", this.zzb);
        zzbf r3 = zzbf.zzd();
        byte[] r4 = this.zzc;
        r0.zzb("signatureData", r3.zze(r4, 0, r4.length));
        zzbf r5 = zzbf.zzd();
        byte[] r6 = this.zzd;
        r0.zzb("application", r5.zze(r6, 0, r6.length));
        return r0.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r4, int r5) {
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeByteArray(r4, 2, getKeyHandle(), false);
        SafeParcelWriter.writeString(r4, 3, getClientDataString(), false);
        SafeParcelWriter.writeByteArray(r4, 4, getSignatureData(), false);
        SafeParcelWriter.writeByteArray(r4, 5, this.zzd, false);
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }
}
