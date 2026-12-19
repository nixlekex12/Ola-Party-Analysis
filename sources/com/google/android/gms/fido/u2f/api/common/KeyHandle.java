package com.google.android.gms.fido.u2f.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.util.Base64Utils;
import com.google.android.gms.fido.common.Transport;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@SafeParcelable.Class(creator = "KeyHandleCreator")
@Deprecated
public class KeyHandle extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<KeyHandle> CREATOR = null;

    @SafeParcelable.VersionField(getter = "getVersionCode", id = 1)
    private final int zza;

    @SafeParcelable.Field(getter = "getBytes", id = 2)
    private final byte[] zzb;

    @SafeParcelable.Field(getter = "getProtocolVersionAsString", id = 3, type = "java.lang.String")
    private final ProtocolVersion zzc;

    @Nullable
    @SafeParcelable.Field(getter = "getTransports", id = 4)
    private final List zzd;

    static {
        CREATOR = new zze();
    }

    @SafeParcelable.Constructor
    KeyHandle(@SafeParcelable.Param(id = 1) int r1, @SafeParcelable.Param(id = 2) byte[] r2, @SafeParcelable.Param(id = 3) String r3, @Nullable @SafeParcelable.Param(id = 4) List r4) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = ProtocolVersion.fromString(r3);     // Catch: ProtocolVersion.UnsupportedProtocolException -> L6
        this.zzd = r4;
        return;
    L6:
        e = move-exception;
        throw new IllegalArgumentException(e);
    }

    public KeyHandle(@NonNull byte[] r2, @NonNull ProtocolVersion r3, @Nullable List<Transport> r4) {
        this.zza = 1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
    }

    @NonNull
    public static KeyHandle parseFromJson(@NonNull JSONObject r5) throws JSONException {
        List<Transport> r2 = null;
        if (r5.has("version") == false) goto L5;
        String r0 = r5.getString("version");
    L21:
        ProtocolVersion r1 = ProtocolVersion.fromString(r0);     // Catch: ProtocolVersion.UnsupportedProtocolException -> L18
        byte[] r3 = Base64.decode(r5.getString("keyHandle"), 8);     // Catch: IllegalArgumentException -> L15
        if (r5.has("transports") == false) goto L14;
        r2 = Transport.parseTransports(r5.getJSONArray("transports"));
    L14:
        return new KeyHandle(r3, r1, r2);
    L15:
        e = move-exception;
        throw new JSONException(e.toString());
    L18:
        e = move-exception;
        throw new JSONException(e.toString());
    L5:
        r0 = null;
        goto L21
    }

    public boolean equals(@NonNull Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof KeyHandle) == true) goto L8;
        return false;
    L8:
        KeyHandle r6 = (KeyHandle) r5;
        if (Arrays.equals(this.zzb, r6.zzb) == true) goto L12;
        return false;
    L12:
        if (this.zzc.equals(r6.zzc) == true) goto L14;
        return false;
    L14:
        List r1 = this.zzd;
        if (r1 == null) goto L17;
    L20:
        if (r1 == null) goto L29;
        List r3 = r6.zzd;
        if (r3 == null) goto L29;
        if (r1.containsAll(r3) == false) goto L29;
        if (r6.zzd.containsAll(this.zzd) == false) goto L29;
        return true;
    L29:
        return false;
    L17:
        if (r6.zzd != null) goto L20;
        return true;
    }

    @NonNull
    public byte[] getBytes() {
        return this.zzb;
    }

    @NonNull
    public ProtocolVersion getProtocolVersion() {
        return this.zzc;
    }

    @NonNull
    public List<Transport> getTransports() {
        return this.zzd;
    }

    public int getVersionCode() {
        return this.zza;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(this.zzb)), this.zzc, this.zzd});
    }

    @NonNull
    public JSONObject toJson() {
        return zza();
    }

    @NonNull
    public String toString() {
        List r0 = this.zzd;
        if (r0 != null) goto L5;
        String r1 = "null";
    L7:
        return String.format("{keyHandle: %s, version: %s, transports: %s}", new Object[]{Base64Utils.encode(this.zzb), this.zzc, r1});
    L5:
        r1 = r0.toString();
        goto L7
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r4, int r5) {
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeInt(r4, 1, getVersionCode());
        SafeParcelWriter.writeByteArray(r4, 2, getBytes(), false);
        SafeParcelWriter.writeString(r4, 3, this.zzc.toString(), false);
        SafeParcelWriter.writeTypedList(r4, 4, getTransports(), false);
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }

    @NonNull
    public final JSONObject zza() {
        JSONObject r0 = new JSONObject();
        byte[] r1 = this.zzb;     // Catch: JSONException -> L17
        if (r1 == null) goto L6;
        r0.put("keyHandle", Base64.encodeToString(r1, 11));     // Catch: JSONException -> L17
    L6:
        ProtocolVersion r2 = this.zzc;     // Catch: JSONException -> L17
        if (r2 == null) goto L10;
        r0.put("version", r2.toString());     // Catch: JSONException -> L17
    L10:
        if (this.zzd == null) goto L16;
        JSONArray r3 = new JSONArray();     // Catch: JSONException -> L17
        Iterator r4 = this.zzd.iterator();     // Catch: JSONException -> L17
    L13:
        if (r4.hasNext() == false) goto L15;
        r3.put(((Transport) r4.next()).toString());     // Catch: JSONException -> L17
        goto L13
    L15:
        r0.put("transports", r3);     // Catch: JSONException -> L17
    L16:
        return r0;
    L17:
        e = move-exception;
        throw new RuntimeException(e);
    }
}
