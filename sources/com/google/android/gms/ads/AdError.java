package com.google.android.gms.ads;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class AdError {
    private final int zza;

    @NonNull
    private final String zzb;

    @NonNull
    private final String zzc;

    @Nullable
    private final AdError zzd;

    public AdError(int r2, @NonNull String r3, @NonNull String r4) {
        this(r2, r3, r4, null);
    }

    public AdError(int r1, @NonNull String r2, @NonNull String r3, @Nullable AdError r4) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
    }

    @Nullable
    public AdError getCause() {
        return this.zzd;
    }

    public int getCode() {
        return this.zza;
    }

    @NonNull
    public String getDomain() {
        return this.zzc;
    }

    @NonNull
    public String getMessage() {
        return this.zzb;
    }

    @NonNull
    public String toString() {
        return zzb().toString(2);
    L4:
        return "Error forming toString output.";
    }

    @NonNull
    public final com.google.android.gms.ads.internal.client.zze zza() {
        AdError r0 = this.zzd;
        if (r0 != null) goto L5;
        com.google.android.gms.ads.internal.client.zze r1 = null;
    L6:
        int r8 = this.zza;
        String r9 = this.zzb;
        String r10 = this.zzc;
        return new com.google.android.gms.ads.internal.client.zze(r8, r9, r10, r1, null);
    L5:
        String r4 = r0.zzc;
        String r3 = r0.zzb;
        r1 = new com.google.android.gms.ads.internal.client.zze(r0.zza, r3, r4, null, null);
        goto L6
    }

    @NonNull
    public JSONObject zzb() throws JSONException {
        JSONObject r0 = new JSONObject();
        r0.put("Code", this.zza);
        r0.put("Message", this.zzb);
        r0.put("Domain", this.zzc);
        AdError r1 = this.zzd;
        if (r1 != null) goto L5;
        Object r2 = "null";
    L6:
        r0.put("Cause", r2);
        return r0;
    L5:
        r2 = r1.zzb();
        goto L6
    }
}
