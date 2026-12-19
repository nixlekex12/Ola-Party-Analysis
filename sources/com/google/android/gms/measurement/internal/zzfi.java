package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfi {
    final /* synthetic */ zzfn zza;
    private final String zzb;
    private final Bundle zzc;
    private Bundle zzd;

    public zzfi(zzfn r1, String r2, Bundle r3) {
        this.zza = r1;
        Preconditions.checkNotEmpty("default_event_parameters");
        this.zzb = "default_event_parameters";
        this.zzc = new Bundle();
    }

    @WorkerThread
    public final Bundle zza() {
        if (this.zzd != null) goto L46;
        String r0 = this.zza.zza().getString(this.zzb, null);
        if (r0 == null) goto L43;
        Bundle r1 = new Bundle();     // Catch: JSONException -> L41
        JSONArray r2 = new JSONArray(r0);     // Catch: JSONException -> L41
        int r3 = 0;
    L9:
        if (r3 >= r2.length()) goto L39;
        JSONObject r4 = r2.getJSONObject(r3);     // Catch: Throwable -> L37
        String r5 = r4.getString("n");     // Catch: Throwable -> L37
        String r6 = r4.getString("t");     // Catch: Throwable -> L37
        int r7 = r6.hashCode();     // Catch: Throwable -> L37
    L12:
        if (r7 == 100) goto L25;
        if (r7 == 108) goto L22;
        if (r7 == 115) goto L19;
    L27:
        byte r8 = -1;
    L29:
        if (r8 == 0) goto L35;
        if (r8 == 1) goto L34;
        if (r8 == 2) goto L33;
        this.zza.zzs.zzaz().zzd().zzb("Unrecognized persisted bundle type. Type", r6);     // Catch: Throwable -> L37 Throwable -> L37
    L38:
        r3 = r3 + 1;     // Catch: JSONException -> L41
        goto L9
    L33:
        r1.putLong(r5, Long.parseLong(r4.getString("v")));     // Catch: Throwable -> L37 Throwable -> L37
        goto L38
    L34:
        r1.putDouble(r5, Double.parseDouble(r4.getString("v")));     // Catch: Throwable -> L37 Throwable -> L37
        goto L38
    L35:
        r1.putString(r5, r4.getString("v"));     // Catch: Throwable -> L37 Throwable -> L37
        goto L38
    L19:
        if (r6.equals("s") == false) goto L27;
        r8 = 0;
        goto L29
    L22:
        if (r6.equals("l") == false) goto L27;
        r8 = 2;
        goto L29
    L25:
        if (r6.equals("d") == false) goto L27;
        r8 = 1;
    L37:
        this.zza.zzs.zzaz().zzd().zza("Error reading value from SharedPreferences. Value dropped");     // Catch: JSONException -> L41
        goto L38
    L39:
        this.zzd = r1;     // Catch: JSONException -> L41
    L41:
        this.zza.zzs.zzaz().zzd().zza("Error loading bundle from SharedPreferences. Values will be lost");
    L43:
        if (this.zzd != null) goto L46;
        this.zzd = this.zzc;
    L46:
        return this.zzd;
    }

    @WorkerThread
    public final void zzb(Bundle r9) {
        if (r9 != null) goto L4;
        r9 = new Bundle();
    L4:
        SharedPreferences.Editor r0 = this.zza.zza().edit();
        if (r9.size() != 0) goto L7;
        r0.remove(this.zzb);
    L29:
        r0.apply();
        this.zzd = r9;
        return;
    L7:
        String r1 = this.zzb;
        JSONArray r2 = new JSONArray();
        Iterator<String> r3 = r9.keySet().iterator();
    L9:
        if (r3.hasNext() == false) goto L28;
        String r4 = r3.next();
        Object r5 = r9.get(r4);
        if (r5 == null) goto L9;
        JSONObject r6 = new JSONObject();     // Catch: JSONException -> L26
        r6.put("n", r4);     // Catch: JSONException -> L26
        r6.put("v", r5.toString());     // Catch: JSONException -> L26
        if ((r5 instanceof String) == true) goto L15;
        if ((r5 instanceof Long) == true) goto L19;
        if ((r5 instanceof Double) == true) goto L22;
        this.zza.zzs.zzaz().zzd().zzb("Cannot serialize bundle value to SharedPreferences. Type", r5.getClass());     // Catch: JSONException -> L26
        goto L9
    L22:
        String r7 = "d";
    L16:
        r6.put("t", r7);     // Catch: JSONException -> L26
        r2.put(r6);     // Catch: JSONException -> L26
        goto L9
    L19:
        r7 = "l";
        goto L16
    L15:
        r7 = "s";
    L26:
        e = move-exception;
        this.zza.zzs.zzaz().zzd().zzb("Cannot serialize bundle value to SharedPreferences", e);
        goto L9
    L28:
        r0.putString(r1, r2.toString());
        goto L29
    }
}
