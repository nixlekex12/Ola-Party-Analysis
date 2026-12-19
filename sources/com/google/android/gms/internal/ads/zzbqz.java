package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbqz {
    public final List zza;
    public final List zzb;
    public final List zzc;
    public final List zzd;
    public final List zze;
    public final List zzf;
    public final String zzg;
    public final String zzh;

    public zzbqz(JSONObject r10) throws JSONException {
        if (com.google.android.gms.ads.internal.util.client.zzm.zzm(2) == false) goto L5;
        com.google.android.gms.ads.internal.util.zze.zza("Mediation Response JSON: ".concat(String.valueOf(r10.toString(2))));
    L5:
        JSONArray r0 = r10.getJSONArray("ad_networks");
        ArrayList r1 = new ArrayList(r0.length());
        int r4 = 0;
        int r5 = -1;
    L7:
        if (r4 >= r0.length()) goto L18;
        zzbqy r6 = new zzbqy(r0.getJSONObject(r4));     // Catch: JSONException -> L28
        "banner".equalsIgnoreCase(r6.zzv);
        r1.add(r6);
        if (r5 >= 0) goto L17;
        Iterator r7 = r6.zzc.iterator();
    L13:
        if (r7.hasNext() == false) goto L17;
        if (((String) r7.next()).equals("com.google.ads.mediation.admob.AdMobAdapter") == false) goto L13;
        r5 = r4;
    L17:
        r4 = r4 + 1;
        goto L7
    L18:
        r0.length();
        this.zza = Collections.unmodifiableList(r1);
        this.zzg = r10.optString("qdata");
        r10.optInt("fs_model_type", -1);
        r10.optLong("timeout_ms", -1);
        JSONObject r11 = r10.optJSONObject("settings");
        String r2 = null;
        if (r11 == null) goto L26;
        r11.optLong("ad_network_timeout_millis", -1);
        com.google.android.gms.ads.internal.zzu.zzg();
        this.zzb = zzbra.zza(r11, "click_urls");
        com.google.android.gms.ads.internal.zzu.zzg();
        this.zzc = zzbra.zza(r11, "imp_urls");
        com.google.android.gms.ads.internal.zzu.zzg();
        this.zzd = zzbra.zza(r11, "downloaded_imp_urls");
        com.google.android.gms.ads.internal.zzu.zzg();
        this.zze = zzbra.zza(r11, "nofill_urls");
        com.google.android.gms.ads.internal.zzu.zzg();
        this.zzf = zzbra.zza(r11, "remote_ping_urls");
        r11.optBoolean("render_in_browser", false);
        r11.optLong("refresh", -1);
        zzbyt r3 = zzbyt.zza(r11.optJSONArray("rewards"));
        if (r3 == null) goto L24;
        r2 = r3.zza;
    L24:
        this.zzh = r2;
        r11.optBoolean("use_displayed_impression", false);
        r11.optBoolean("allow_pub_rendered_attribution", false);
        r11.optBoolean("allow_pub_owned_ad_view", false);
        r11.optBoolean("allow_custom_click_gesture", false);
        return;
    L26:
        this.zzb = null;
        this.zzc = null;
        this.zzd = null;
        this.zze = null;
        this.zzf = null;
        this.zzh = null;
    }
}
