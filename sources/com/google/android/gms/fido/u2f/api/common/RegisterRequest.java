package com.google.android.gms.fido.u2f.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@SafeParcelable.Class(creator = "RegisterRequestCreator")
@Deprecated
public class RegisterRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<RegisterRequest> CREATOR = null;

    @SafeParcelable.VersionField(getter = "getVersionCode", id = 1)
    private final int zza;

    @SafeParcelable.Field(getter = "getProtocolVersionAsString", id = 2, type = "java.lang.String")
    private final ProtocolVersion zzb;

    @SafeParcelable.Field(getter = "getChallengeValue", id = 3)
    private final byte[] zzc;

    @SafeParcelable.Field(getter = "getAppId", id = 4)
    private final String zzd;

    static {
        CREATOR = new zzg();
    }

    @SafeParcelable.Constructor
    RegisterRequest(@SafeParcelable.Param(id = 1) int r1, @SafeParcelable.Param(id = 2) String r2, @SafeParcelable.Param(id = 3) byte[] r3, @SafeParcelable.Param(id = 4) String r4) {
        this.zza = r1;
        this.zzb = ProtocolVersion.fromString(r2);     // Catch: ProtocolVersion.UnsupportedProtocolException -> L6
        this.zzc = r3;
        this.zzd = r4;
        return;
    L6:
        e = move-exception;
        throw new IllegalArgumentException(e);
    }

    public RegisterRequest(@NonNull ProtocolVersion r3, @NonNull byte[] r4, @NonNull String r5) {
        boolean r0 = true;
        this.zza = 1;
        this.zzb = (ProtocolVersion) Preconditions.checkNotNull(r3);
        this.zzc = (byte[]) Preconditions.checkNotNull(r4);
        if (r3 == ProtocolVersion.V1) goto L5;
    L9:
        this.zzd = r5;
        return;
    L5:
        if (r4.length == 65) goto L8;
        r0 = false;
    L8:
        Preconditions.checkArgument(r0, "invalid challengeValue length for V1");
        goto L9
    }

    @NonNull
    public static RegisterRequest parseFromJson(@NonNull JSONObject r5) throws JSONException {
        String r2 = null;
        if (r5.has("version") == false) goto L5;
        String r0 = r5.getString("version");
    L25:
        ProtocolVersion r1 = ProtocolVersion.fromString(r0);     // Catch: ProtocolVersion.UnsupportedProtocolException -> L20
        byte[] r3 = Base64.decode(r5.getString("challenge"), 8);     // Catch: IllegalArgumentException -> L17
        if (r5.has("appId") == false) goto L23;
        r2 = r5.getString("appId");
    L23:
        return new RegisterRequest(r1, r3, r2);
    L14:
        e = move-exception;
        throw new JSONException(e.getMessage());
    L17:
        e = move-exception;
        throw new JSONException(e.toString());
    L20:
        e = move-exception;
        throw new JSONException(e.toString());
    L5:
        r0 = null;
        goto L25
    }

    public boolean equals(@NonNull Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof RegisterRequest) == true) goto L8;
        return false;
    L8:
        RegisterRequest r6 = (RegisterRequest) r5;
        if (Arrays.equals(this.zzc, r6.zzc) == true) goto L12;
        return false;
    L12:
        if (this.zzb == r6.zzb) goto L14;
        return false;
    L14:
        String r1 = this.zzd;
        String r7 = r6.zzd;
        if (r1 != null) goto L19;
        if (r7 == null) goto L21;
        return false;
    L21:
        return true;
    L19:
        if (r1.equals(r7) == true) goto L21;
        return false;
    }

    @NonNull
    public String getAppId() {
        return this.zzd;
    }

    @NonNull
    public byte[] getChallengeValue() {
        return this.zzc;
    }

    @NonNull
    public ProtocolVersion getProtocolVersion() {
        return this.zzb;
    }

    public int getVersionCode() {
        return this.zza;
    }

    public int hashCode() {
        int r0 = Arrays.hashCode(this.zzc) + 31;
        int r1 = r0 * 31;
        int r2 = r1 + this.zzb.hashCode();
        String r3 = this.zzd;
        if (r3 != null) goto L5;
        int r4 = 0;
    L7:
        return (r2 * 31) + r4;
    L5:
        r4 = r3.hashCode();
        goto L7
    }

    @NonNull
    public JSONObject toJson() {
        JSONObject r0 = new JSONObject();
        r0.put("version", this.zzb.toString());     // Catch: JSONException -> L7
        r0.put("challenge", Base64.encodeToString(this.zzc, 11));     // Catch: JSONException -> L7
        String r1 = this.zzd;     // Catch: JSONException -> L7
        if (r1 == null) goto L6;
        r0.put("appId", r1);     // Catch: JSONException -> L7
    L6:
        return r0;
    L7:
        e = move-exception;
        throw new RuntimeException(e);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r4, int r5) {
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeInt(r4, 1, getVersionCode());
        SafeParcelWriter.writeString(r4, 2, this.zzb.toString(), false);
        SafeParcelWriter.writeByteArray(r4, 3, getChallengeValue(), false);
        SafeParcelWriter.writeString(r4, 4, getAppId(), false);
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }
}
