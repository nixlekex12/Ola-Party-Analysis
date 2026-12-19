package com.google.android.gms.fido.u2f.api.common;

import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.Preconditions;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class ClientData {
    private final String zza;
    private final String zzb;
    private final String zzc;
    private final ChannelIdValue zzd;

    public static class Builder implements Cloneable {
        private String zza;
        private String zzb;
        private String zzc;
        private ChannelIdValue zzd;

        Builder() {
            this.zzd = ChannelIdValue.ABSENT;
        }

        Builder(String r1, String r2, String r3, ChannelIdValue r4) {
            this.zza = r1;
            this.zzb = r2;
            this.zzc = r3;
            this.zzd = r4;
        }

        @NonNull
        public static Builder newInstance() {
            return new Builder();
        }

        @NonNull
        public ClientData build() {
            return new ClientData(this.zza, this.zzb, this.zzc, this.zzd);
        }

        @NonNull
        public Builder clone() {
            return new Builder(this.zza, this.zzb, this.zzc, this.zzd);
        }

        @NonNull
        /* JADX INFO: renamed from: clone, reason: collision with other method in class */
        public final /* bridge */ /* synthetic */ Object m18clone() throws CloneNotSupportedException {
            return clone();
        }

        @NonNull
        public Builder setChallenge(@NonNull String r1) {
            this.zzb = r1;
            return this;
        }

        @NonNull
        public Builder setChannelId(@NonNull ChannelIdValue r1) {
            this.zzd = r1;
            return this;
        }

        @NonNull
        public Builder setOrigin(@NonNull String r1) {
            this.zzc = r1;
            return this;
        }

        @NonNull
        public Builder setType(@NonNull String r1) {
            this.zza = r1;
            return this;
        }
    }

    ClientData(String r1, String r2, String r3, ChannelIdValue r4) {
        this.zza = (String) Preconditions.checkNotNull(r1);
        this.zzb = (String) Preconditions.checkNotNull(r2);
        this.zzc = (String) Preconditions.checkNotNull(r3);
        this.zzd = (ChannelIdValue) Preconditions.checkNotNull(r4);
    }

    public boolean equals(@NonNull Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof ClientData) == true) goto L8;
        return false;
    L8:
        ClientData r6 = (ClientData) r5;
        if (this.zza.equals(r6.zza) == true) goto L11;
    L17:
        return false;
    L11:
        if (this.zzb.equals(r6.zzb) == false) goto L17;
        if (this.zzc.equals(r6.zzc) == false) goto L17;
        if (this.zzd.equals(r6.zzd) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.zza.hashCode() + 31;
        int r1 = r0 * 31;
        int r2 = r1 + this.zzb.hashCode();
        int r3 = r2 * 31;
        int r4 = r3 + this.zzc.hashCode();
        int r5 = r4 * 31;
        return r5 + this.zzd.hashCode();
    }

    @NonNull
    public String toJsonString() {
        JSONObject r0 = new JSONObject();
        r0.put("typ", this.zza);     // Catch: JSONException -> L15
        r0.put("challenge", this.zzb);     // Catch: JSONException -> L15
        r0.put("origin", this.zzc);     // Catch: JSONException -> L15
        ChannelIdValue.ChannelIdValueType r1 = ChannelIdValue.ChannelIdValueType.ABSENT;     // Catch: JSONException -> L15
        int r2 = this.zzd.getType().ordinal();     // Catch: JSONException -> L15
        if (r2 != 1) goto L7;
        Object r3 = this.zzd.getStringValue();     // Catch: JSONException -> L15
    L10:
        r0.put("cid_pubkey", r3);     // Catch: JSONException -> L15
    L14:
        return r0.toString();
    L7:
        if (r2 != 2) goto L14;
        r3 = this.zzd.getObjectValue();     // Catch: JSONException -> L15
    L15:
        e = move-exception;
        throw new RuntimeException(e);
    }
}
