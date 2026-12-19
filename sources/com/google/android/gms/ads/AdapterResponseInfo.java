package com.google.android.gms.ads;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzu;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class AdapterResponseInfo {
    private final zzu zza;

    @Nullable
    private final AdError zzb;

    private AdapterResponseInfo(zzu r1) {
        this.zza = r1;
        com.google.android.gms.ads.internal.client.zze r2 = r1.zzc;
        if (r2 != null) goto L5;
        AdError r3 = null;
    L6:
        this.zzb = r3;
        return;
    L5:
        r3 = r2.zza();
        goto L6
    }

    @Nullable
    public static AdapterResponseInfo zza(@Nullable zzu r1) {
        if (r1 != null) goto L4;
        return null;
    L4:
        return new AdapterResponseInfo(r1);
    }

    @Nullable
    public AdError getAdError() {
        return this.zzb;
    }

    @NonNull
    public String getAdSourceId() {
        return this.zza.zzf;
    }

    @NonNull
    public String getAdSourceInstanceId() {
        return this.zza.zzh;
    }

    @NonNull
    public String getAdSourceInstanceName() {
        return this.zza.zzg;
    }

    @NonNull
    public String getAdSourceName() {
        return this.zza.zze;
    }

    @NonNull
    public String getAdapterClassName() {
        return this.zza.zza;
    }

    @NonNull
    public Bundle getCredentials() {
        return this.zza.zzd;
    }

    public long getLatencyMillis() {
        return this.zza.zzb;
    }

    @NonNull
    public String toString() {
        return zzb().toString(2);
    L4:
        return "Error forming toString output.";
    }

    @NonNull
    public final JSONObject zzb() throws JSONException {
        JSONObject r0 = new JSONObject();
        r0.put("Adapter", this.zza.zza);
        r0.put("Latency", this.zza.zzb);
        String r1 = getAdSourceName();
        if (r1 != null) goto L5;
        r0.put("Ad Source Name", "null");
    L6:
        String r2 = getAdSourceId();
        if (r2 != null) goto L9;
        r0.put("Ad Source ID", "null");
    L10:
        String r3 = getAdSourceInstanceName();
        if (r3 != null) goto L13;
        r0.put("Ad Source Instance Name", "null");
    L14:
        String r4 = getAdSourceInstanceId();
        if (r4 != null) goto L17;
        r0.put("Ad Source Instance ID", "null");
    L18:
        JSONObject r5 = new JSONObject();
        Iterator<String> r6 = this.zza.zzd.keySet().iterator();
    L20:
        if (r6.hasNext() == false) goto L22;
        String r7 = r6.next();
        r5.put(r7, this.zza.zzd.get(r7));
        goto L20
    L22:
        r0.put("Credentials", r5);
        AdError r8 = this.zzb;
        if (r8 != null) goto L25;
        r0.put("Ad Error", "null");
    L26:
        return r0;
    L25:
        r0.put("Ad Error", r8.zzb());
        goto L26
    L17:
        r0.put("Ad Source Instance ID", r4);
        goto L18
    L13:
        r0.put("Ad Source Instance Name", r3);
        goto L14
    L9:
        r0.put("Ad Source ID", r2);
        goto L10
    L5:
        r0.put("Ad Source Name", r1);
        goto L6
    }
}
