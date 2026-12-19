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
@SafeParcelable.Class(creator = "RegisterResponseDataCreator")
@SafeParcelable.Reserved({1})
@Deprecated
public class RegisterResponseData extends ResponseData {

    @NonNull
    public static final Parcelable.Creator<RegisterResponseData> CREATOR = null;

    @SafeParcelable.Field(getter = "getRegisterData", id = 2)
    private final byte[] zza;

    @SafeParcelable.Field(getter = "getProtocolVersionAsString", id = 3, type = "java.lang.String")
    private final ProtocolVersion zzb;

    @Nullable
    @SafeParcelable.Field(getter = "getClientDataString", id = 4)
    private final String zzc;

    static {
        CREATOR = new zzi();
    }

    public RegisterResponseData(@NonNull byte[] r1) {
        this.zza = (byte[]) Preconditions.checkNotNull(r1);
        this.zzb = ProtocolVersion.V1;
        this.zzc = null;
    }

    public RegisterResponseData(@NonNull byte[] r3, @NonNull ProtocolVersion r4, @Nullable String r5) {
        this.zza = (byte[]) Preconditions.checkNotNull(r3);
        this.zzb = (ProtocolVersion) Preconditions.checkNotNull(r4);
        boolean r0 = true;
        if (r4 == ProtocolVersion.UNKNOWN) goto L5;
        boolean r6 = true;
    L6:
        Preconditions.checkArgument(r6);
        if (r4 != ProtocolVersion.V1) goto L14;
        if (r5 == null) goto L11;
        r0 = false;
    L11:
        Preconditions.checkArgument(r0);
        String r7 = null;
    L12:
        this.zzc = r7;
        return;
    L14:
        r7 = (String) Preconditions.checkNotNull(r5);
        goto L12
    L5:
        r6 = false;
        goto L6
    }

    @SafeParcelable.Constructor
    RegisterResponseData(@SafeParcelable.Param(id = 2) byte[] r1, @SafeParcelable.Param(id = 3) String r2, @Nullable @SafeParcelable.Param(id = 4) String r3) {
        this.zza = r1;
        this.zzb = ProtocolVersion.fromString(r2);     // Catch: ProtocolVersion.UnsupportedProtocolException -> L6
        this.zzc = r3;
        return;
    L6:
        e = move-exception;
        throw new IllegalArgumentException(e);
    }

    public boolean equals(@Nullable Object r4) {
        if ((r4 instanceof RegisterResponseData) == true) goto L5;
        return false;
    L5:
        RegisterResponseData r5 = (RegisterResponseData) r4;
        if (Objects.equal(this.zzb, r5.zzb) == true) goto L8;
    L13:
        return false;
    L8:
        if (Arrays.equals(this.zza, r5.zza) == false) goto L13;
        if (Objects.equal(this.zzc, r5.zzc) == false) goto L13;
        return true;
    }

    @NonNull
    public String getClientDataString() {
        return this.zzc;
    }

    @NonNull
    public ProtocolVersion getProtocolVersion() {
        return this.zzb;
    }

    @NonNull
    public byte[] getRegisterData() {
        return this.zza;
    }

    public int getVersionCode() {
        ProtocolVersion r0 = ProtocolVersion.UNKNOWN;
        int r1 = this.zzb.ordinal();
        int r2 = 1;
        if (r1 == 1) goto L8;
        r2 = 2;
        if (r1 == 2) goto L8;
        return -1;
    L8:
        return r2;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{this.zzb, Integer.valueOf(Arrays.hashCode(this.zza)), this.zzc});
    }

    @Override // com.google.android.gms.fido.u2f.api.common.ResponseData
    @NonNull
    public JSONObject toJsonObject() {
        JSONObject r0 = new JSONObject();     // Catch: JSONException -> L6
        r0.put("registrationData", Base64.encodeToString(this.zza, 11));     // Catch: JSONException -> L6
        r0.put("version", this.zzb.toString());     // Catch: JSONException -> L6
        String r1 = this.zzc;     // Catch: JSONException -> L6
        if (r1 == null) goto L5;
        r0.put("clientData", Base64.encodeToString(r1.getBytes(), 11));     // Catch: JSONException -> L6
    L5:
        return r0;
    L6:
        e = move-exception;
        throw new RuntimeException(e);
    }

    @NonNull
    public String toString() {
        zzaj r0 = zzak.zza(this);
        r0.zzb("protocolVersion", this.zzb);
        zzbf r1 = zzbf.zzd();
        byte[] r2 = this.zza;
        r0.zzb("registerData", r1.zze(r2, 0, r2.length));
        String r3 = this.zzc;
        if (r3 == null) goto L6;
        r0.zzb("clientDataString", r3);
    L6:
        return r0.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r4, int r5) {
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeByteArray(r4, 2, getRegisterData(), false);
        SafeParcelWriter.writeString(r4, 3, this.zzb.toString(), false);
        SafeParcelWriter.writeString(r4, 4, getClientDataString(), false);
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }
}
