package com.google.android.gms.fido.u2f.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@SafeParcelable.Class(creator = "RegisteredKeyCreator")
@SafeParcelable.Reserved({1})
@Deprecated
public class RegisteredKey extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<RegisteredKey> CREATOR = null;

    @SafeParcelable.Field(getter = "getChallengeValue", id = 3)
    String zza;

    @SafeParcelable.Field(getter = "getKeyHandle", id = 2)
    private final KeyHandle zzb;

    @SafeParcelable.Field(getter = "getAppId", id = 4)
    private final String zzc;

    static {
        CREATOR = new zzj();
    }

    public RegisteredKey(@NonNull KeyHandle r2) {
        this(r2, null, null);
    }

    @SafeParcelable.Constructor
    public RegisteredKey(@NonNull @SafeParcelable.Param(id = 2) KeyHandle r1, @NonNull @SafeParcelable.Param(id = 3) String r2, @NonNull @SafeParcelable.Param(id = 4) String r3) {
        this.zzb = (KeyHandle) Preconditions.checkNotNull(r1);
        this.zza = r2;
        this.zzc = r3;
    }

    @NonNull
    public static RegisteredKey parseFromJson(@NonNull JSONObject r5) throws JSONException {
        String r2 = null;
        if (r5.has("challenge") == false) goto L5;
        String r0 = r5.getString("challenge");
    L6:
        KeyHandle r1 = KeyHandle.parseFromJson(r5);
        if (r5.has("appId") == false) goto L10;
        r2 = r5.getString("appId");
    L10:
        return new RegisteredKey(r1, r0, r2);
    L5:
        r0 = null;
        goto L6
    }

    public boolean equals(@NonNull Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof RegisteredKey) == true) goto L8;
        return false;
    L8:
        RegisteredKey r6 = (RegisteredKey) r5;
        String r1 = this.zza;
        if (r1 != null) goto L15;
        if (r6.zza == null) goto L18;
        return false;
    L18:
        if (this.zzb.equals(r6.zzb) == true) goto L20;
        return false;
    L20:
        String r2 = this.zzc;
        String r7 = r6.zzc;
        if (r2 != null) goto L25;
        if (r7 == null) goto L27;
        return false;
    L27:
        return true;
    L25:
        if (r2.equals(r7) == true) goto L27;
        return false;
    L15:
        if (r1.equals(r6.zza) == true) goto L18;
        return false;
    }

    @NonNull
    public String getAppId() {
        return this.zzc;
    }

    @NonNull
    public String getChallengeValue() {
        return this.zza;
    }

    @NonNull
    public KeyHandle getKeyHandle() {
        return this.zzb;
    }

    public int hashCode() {
        String r0 = this.zza;
        int r1 = 0;
        if (r0 != null) goto L5;
        int r2 = 0;
    L6:
        int r3 = ((r2 + 31) * 31) + this.zzb.hashCode();
        String r4 = this.zzc;
        if (r4 == null) goto L11;
        r1 = r4.hashCode();
    L11:
        return (r3 * 31) + r1;
    L5:
        r2 = r0.hashCode();
        goto L6
    }

    @NonNull
    public JSONObject toJson() {
        JSONObject r0 = new JSONObject();
        String r1 = this.zza;     // Catch: JSONException -> L14
        if (r1 == null) goto L6;
        r0.put("challenge", r1);     // Catch: JSONException -> L14
    L6:
        JSONObject r2 = this.zzb.zza();     // Catch: JSONException -> L14
        Iterator<String> r3 = r2.keys();     // Catch: JSONException -> L14
    L8:
        if (r3.hasNext() == false) goto L10;
        String r4 = r3.next();     // Catch: JSONException -> L14
        r0.put(r4, r2.get(r4));     // Catch: JSONException -> L14
        goto L8
    L10:
        String r5 = this.zzc;     // Catch: JSONException -> L14
        if (r5 == null) goto L13;
        r0.put("appId", r5);     // Catch: JSONException -> L14
    L13:
        return r0;
    L14:
        e = move-exception;
        throw new RuntimeException(e);
    }

    @NonNull
    public String toString() {
        JSONObject r0 = new JSONObject();     // Catch: JSONException -> L16
        r0.put("keyHandle", Base64.encodeToString(this.zzb.getBytes(), 11));     // Catch: JSONException -> L16
        if (this.zzb.getProtocolVersion() == ProtocolVersion.UNKNOWN) goto L6;
        r0.put("version", this.zzb.getProtocolVersion().toString());     // Catch: JSONException -> L16
    L6:
        if (this.zzb.getTransports() == null) goto L8;
        r0.put("transports", this.zzb.getTransports().toString());     // Catch: JSONException -> L16
    L8:
        String r1 = this.zza;     // Catch: JSONException -> L16
        if (r1 == null) goto L11;
        r0.put("challenge", r1);     // Catch: JSONException -> L16
    L11:
        String r2 = this.zzc;     // Catch: JSONException -> L16
        if (r2 == null) goto L14;
        r0.put("appId", r2);     // Catch: JSONException -> L16
    L14:
        return r0.toString();
    L16:
        e = move-exception;
        throw new RuntimeException(e);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r5, int r6) {
        int r0 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeParcelable(r5, 2, getKeyHandle(), r6, false);
        SafeParcelWriter.writeString(r5, 3, getChallengeValue(), false);
        SafeParcelWriter.writeString(r5, 4, getAppId(), false);
        SafeParcelWriter.finishObjectHeader(r5, r0);
    }
}
