package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcbs {
    private final List zza;
    private final List zzb;
    private final Map zzc;
    private String zzd;
    private String zze;
    private long zzf;
    private JSONObject zzg;
    private boolean zzh;
    private final List zzi;
    private boolean zzj;

    public zzcbs(String r5, long r6) {
        this.zza = new ArrayList();
        this.zzb = new ArrayList();
        this.zzc = new HashMap();
        this.zzd = "";
        this.zzh = false;
        this.zzi = new ArrayList();
        this.zzj = false;
        this.zze = r5;
        this.zzf = r6;
        if (TextUtils.isEmpty(r5) == true) goto L73;
        this.zzg = new JSONObject(r5);     // Catch: JSONException -> L57
        zzbeg r7 = zzbep.zzlI;     // Catch: JSONException -> L57
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r7)).booleanValue() == false) goto L10;
        if (zzj() == false) goto L10;
        return;
    L10:
        if (this.zzg.optInt("status", -1) == 1) goto L13;
        this.zzh = false;     // Catch: JSONException -> L57
        com.google.android.gms.ads.internal.util.client.zzm.zzj("App settings could not be fetched successfully.");     // Catch: JSONException -> L57
        return;
    L13:
        this.zzh = true;     // Catch: JSONException -> L57
        this.zzd = this.zzg.optString(HiAnalyticsConstant.BI_KEY_APP_ID);     // Catch: JSONException -> L57
        JSONArray r8 = this.zzg.optJSONArray("ad_unit_id_settings");     // Catch: JSONException -> L57
        if (r8 == null) goto L34;
        int r9 = 0;
    L17:
        if (r9 >= r8.length()) goto L34;
        JSONObject r10 = r8.getJSONObject(r9);     // Catch: JSONException -> L57
        String r1 = r10.optString("format");     // Catch: JSONException -> L57
        String r2 = r10.optString("ad_unit_id");     // Catch: JSONException -> L57
        if (TextUtils.isEmpty(r1) == true) goto L33;
        if (TextUtils.isEmpty(r2) == true) goto L33;
        if ("interstitial".equalsIgnoreCase(r1) == false) goto L27;
        this.zzb.add(r2);     // Catch: JSONException -> L57
        goto L33
    L27:
        if ("rewarded".equalsIgnoreCase(r1) == false) goto L29;
    L30:
        JSONObject r11 = r10.optJSONObject("mediation_config");     // Catch: JSONException -> L57
        if (r11 == null) goto L33;
        zzbqz r3 = new zzbqz(r11);     // Catch: JSONException -> L57
        this.zzc.put(r2, r3);     // Catch: JSONException -> L57
        goto L33
    L29:
        if ("rewarded_interstitial".equals(r1) == true) goto L30;
    L33:
        r9 = r9 + 1;     // Catch: JSONException -> L57
    L34:
        JSONArray r12 = this.zzg.optJSONArray("persistable_banner_ad_unit_ids");     // Catch: JSONException -> L57
        if (r12 == null) goto L40;
        int r13 = 0;
    L38:
        if (r13 >= r12.length()) goto L40;
        String r14 = r12.optString(r13);     // Catch: JSONException -> L57
        this.zza.add(r14);     // Catch: JSONException -> L57
        r13 = r13 + 1;     // Catch: JSONException -> L57
    L40:
        zzbeg r15 = zzbep.zzhd;     // Catch: JSONException -> L57
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r15)).booleanValue() == false) goto L51;
        JSONObject r16 = this.zzg.optJSONObject("common_settings");     // Catch: JSONException -> L57
        if (r16 == null) goto L51;
        JSONArray r17 = r16.optJSONArray("loeid");     // Catch: JSONException -> L57
        if (r17 == null) goto L51;
        int r18 = 0;
    L49:
        if (r18 >= r17.length()) goto L51;
        this.zzi.add(r17.get(r18).toString());     // Catch: JSONException -> L57
        r18 = r18 + 1;     // Catch: JSONException -> L57
    L51:
        zzbeg r19 = zzbep.zzgy;     // Catch: JSONException -> L57
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r19)).booleanValue() == false) goto L71;
        JSONObject r20 = this.zzg.optJSONObject("common_settings");     // Catch: JSONException -> L57
        if (r20 == null) goto L72;
        this.zzj = r20.optBoolean("is_prefetching_enabled", false);     // Catch: JSONException -> L57
        return;
    L72:
        return;
    L71:
        return;
    L57:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("Exception occurred while processing app setting json", e);
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "AppSettings.parseAppSettingsJson");
        return;
    }

    public final long zza() {
        return this.zzf;
    }

    public final String zzb() {
        return this.zzd;
    }

    public final String zzc() {
        return this.zze;
    }

    public final List zzd() {
        return this.zzi;
    }

    public final Map zze() {
        return this.zzc;
    }

    public final JSONObject zzf() {
        return this.zzg;
    }

    public final void zzg(long r1) {
        this.zzf = r1;
    }

    public final boolean zzh() {
        return this.zzj;
    }

    public final boolean zzi() {
        return this.zzh;
    }

    public final boolean zzj() {
        if (TextUtils.isEmpty(this.zze) == false) goto L5;
    L20:
        return false;
    L5:
        if (this.zzg == null) goto L20;
        zzbeg r0 = zzbep.zzlL;
        long r2 = ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).longValue();
        zzbeg r4 = zzbep.zzlK;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r4)).booleanValue() == true) goto L10;
    L12:
        long r5 = com.google.android.gms.ads.internal.zzu.zzB().currentTimeMillis();
        if (r2 < 0) goto L20;
        long r6 = this.zzf;
        if (r6 <= r5) goto L17;
    L18:
        this.zza.clear();
        this.zzb.clear();
        this.zzc.clear();
        this.zzd = "";
        this.zze = "";
        this.zzg = null;
        this.zzh = false;
        this.zzi.clear();
        this.zzj = false;
        return true;
    L17:
        if (TimeUnit.MILLISECONDS.toSeconds(r5 - r6) <= r2) goto L20;
    L10:
        if (TextUtils.isEmpty(this.zze) == true) goto L12;
        r2 = this.zzg.optLong("cache_ttl_sec", ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).longValue());
        goto L12
    }
}
