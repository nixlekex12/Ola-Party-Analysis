package com.google.android.gms.internal.ads;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class zzbuj {
    private final zzchd zza;
    private final String zzb;

    public zzbuj(zzchd r1, String r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    public final void zzg(int r3, int r4, int r5, int r6) {
        JSONObject r7 = new JSONObject().put("x", r3).put("y", r4).put("width", r5).put("height", r6);     // Catch: JSONException -> L4
        this.zza.zze("onDefaultPositionReceived", r7);     // Catch: JSONException -> L4
        return;
    L4:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Error occurred while dispatching default position.", e);
    }

    public final void zzh(String r3) {
        JSONObject r4 = new JSONObject().put(CrashHianalyticsData.MESSAGE, r3).put("action", this.zzb);     // Catch: JSONException -> L6
        zzchd r0 = this.zza;     // Catch: JSONException -> L6
        if (r0 == null) goto L11;
        r0.zze("onError", r4);     // Catch: JSONException -> L6
        return;
    L11:
        return;
    L6:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Error occurred while dispatching error event.", e);
    }

    public final void zzi(String r3) {
        JSONObject r4 = new JSONObject().put("js", r3);     // Catch: JSONException -> L4
        this.zza.zze("onReadyEventReceived", r4);     // Catch: JSONException -> L4
        return;
    L4:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Error occurred while dispatching ready Event.", e);
    }

    public final void zzj(int r3, int r4, int r5, int r6, float r7, int r8) {
        this.zza.zze("onScreenInfoChanged", new JSONObject().put("width", r3).put("height", r4).put("maxSizeWidth", r5).put("maxSizeHeight", r6).put("density", r7).put("rotation", r8));     // Catch: JSONException -> L4
        return;
    L4:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Error occurred while obtaining screen information.", e);
    }

    public final void zzk(int r3, int r4, int r5, int r6) {
        JSONObject r7 = new JSONObject().put("x", r3).put("y", r4).put("width", r5).put("height", r6);     // Catch: JSONException -> L4
        this.zza.zze("onSizeChanged", r7);     // Catch: JSONException -> L4
        return;
    L4:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Error occurred while dispatching size change.", e);
    }

    public final void zzl(String r3) {
        JSONObject r4 = new JSONObject().put("state", r3);     // Catch: JSONException -> L4
        this.zza.zze("onStateChanged", r4);     // Catch: JSONException -> L4
        return;
    L4:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Error occurred while dispatching state change.", e);
    }
}
