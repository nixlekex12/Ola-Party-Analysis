package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.GuardedBy;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeny {

    @GuardedBy
    private final Map zza;

    @GuardedBy
    private final Map zzb;

    @GuardedBy
    private final Map zzc;
    private final Map zzd;
    private final Map zze;
    private final Executor zzf;
    private JSONObject zzg;

    zzeny(Executor r2) {
        this.zza = new HashMap();
        this.zzb = new HashMap();
        this.zzc = new HashMap();
        this.zzd = new HashMap();
        this.zze = new HashMap();
        this.zzf = r2;
    }

    public static /* synthetic */ void zzd(zzeny r0) {
        r0.zzj();
    }

    private final synchronized zzgbf zzh(String r4) {
        monitor-enter(this);
    L19:
        th = move-exception;
        throw th;
    L4:
        if (TextUtils.isEmpty(r4) == false) goto L6;
    L16:
        zzgbf r5 = zzgbf.zzd();     // Catch: Throwable -> L19
        monitor-exit(this);
        return r5;
    L6:
        if (TextUtils.isEmpty(com.google.android.gms.ads.internal.zzu.zzo().zzi().zzh().zzc()) == true) goto L16;
        zzbeg r0 = zzbep.zzde;     // Catch: Throwable -> L19
        boolean r1 = Pattern.matches((String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0), r4);     // Catch: Throwable -> L19
        zzbeg r2 = zzbep.zzdf;     // Catch: Throwable -> L19
        boolean r6 = Pattern.matches((String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r2), r4);     // Catch: Throwable -> L19
        if (r1 == false) goto L11;
        HashMap r3 = new HashMap(this.zze);     // Catch: Throwable -> L19
    L13:
        zzgbf r7 = zzgbf.zzc(r3);     // Catch: Throwable -> L19
        monitor-exit(this);
        return r7;
    L11:
        if (r6 == false) goto L16;
        r3 = new HashMap(this.zzd);     // Catch: Throwable -> L19
        goto L13
    }

    private final synchronized List zzi(JSONObject r8, String r9) {
        monitor-enter(this);
        ArrayList r0 = new ArrayList();     // Catch: Throwable -> L23
        if (r8 == null) goto L21;
        Bundle r1 = zzo(r8.optJSONObject(RemoteMessageConst.DATA));     // Catch: Throwable -> L23
        JSONArray r10 = r8.optJSONArray("rtb_adapters");     // Catch: Throwable -> L23
        if (r10 == null) goto L21;
        ArrayList r2 = new ArrayList();     // Catch: Throwable -> L23
        int r3 = 0;
        int r4 = 0;
    L10:
        if (r4 >= r10.length()) goto L15;
        String r5 = r10.optString(r4, "");     // Catch: Throwable -> L23
        if (TextUtils.isEmpty(r5) == true) goto L14;
        r2.add(r5);     // Catch: Throwable -> L23
    L14:
        r4 = r4 + 1;     // Catch: Throwable -> L23
        goto L10
    L15:
        int r11 = r2.size();     // Catch: Throwable -> L23
    L16:
        if (r3 >= r11) goto L21;
        String r6 = (String) r2.get(r3);     // Catch: Throwable -> L23
        zzg(r6);     // Catch: Throwable -> L23
        if (((zzeoa) this.zza.get(r6)) == null) goto L20;
        r0.add(new zzeoa(r6, r9, r1));     // Catch: Throwable -> L23
    L20:
        r3 = r3 + 1;
    L21:
        monitor-exit(this);
        return r0;
    L23:
        th = move-exception;
        throw th;
    }

    private final synchronized void zzj() {
        monitor-enter(this);
        this.zzb.clear();     // Catch: Throwable -> L6
        this.zza.clear();     // Catch: Throwable -> L6
        this.zze.clear();     // Catch: Throwable -> L6
        this.zzd.clear();     // Catch: Throwable -> L6
        zzm();     // Catch: Throwable -> L6
        zzn();     // Catch: Throwable -> L6
        zzk();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    private final synchronized void zzk() {
        monitor-enter(this);
    L34:
        th = move-exception;
        throw th;
    L4:
        if (((Boolean) zzbgq.zzb.zze()).booleanValue() == true) goto L32;
        zzbeg r0 = zzbep.zzbN;     // Catch: Throwable -> L34
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L32;
        JSONObject r1 = com.google.android.gms.ads.internal.zzu.zzo().zzi().zzh().zzf();     // Catch: Throwable -> L34
        if (r1 == null) goto L32;
        JSONArray r2 = r1.getJSONArray("adapter_settings");     // Catch: JSONException -> L28 Throwable -> L34
        int r3 = 0;
    L11:
        if (r3 >= r2.length()) goto L32;
        JSONObject r4 = r2.getJSONObject(r3);     // Catch: JSONException -> L28 Throwable -> L34
        String r5 = r4.optString("adapter_class_name");     // Catch: JSONException -> L28 Throwable -> L34
        JSONArray r6 = r4.optJSONArray("permission_set");     // Catch: JSONException -> L28 Throwable -> L34
        if (TextUtils.isEmpty(r5) == true) goto L27;
        int r11 = 0;
    L17:
        if (r11 >= r6.length()) goto L27;
        JSONObject r7 = r6.getJSONObject(r11);     // Catch: JSONException -> L28 Throwable -> L34
        boolean r8 = r7.optBoolean("enable_rendering", false);     // Catch: JSONException -> L28 Throwable -> L34
        boolean r9 = r7.optBoolean("collect_secure_signals", false);     // Catch: JSONException -> L28 Throwable -> L34
        boolean r10 = r7.optBoolean("collect_secure_signals_on_full_app", false);     // Catch: JSONException -> L28 Throwable -> L34
        String r12 = r7.optString("platform");     // Catch: JSONException -> L28 Throwable -> L34
        zzeoc r13 = new zzeoc(r5, r9, r8, r10, new Bundle());     // Catch: JSONException -> L28 Throwable -> L34
        if (r12.equals("ADMOB") == false) goto L23;
        Map r14 = this.zzd;     // Catch: JSONException -> L28 Throwable -> L34
    L21:
        r14.put(r5, r13);     // Catch: JSONException -> L28 Throwable -> L34
    L26:
        r11 = r11 + 1;
        goto L17
    L23:
        if (r12.equals("AD_MANAGER") == false) goto L26;
        r14 = this.zze;     // Catch: JSONException -> L28 Throwable -> L34
    L27:
        r3 = r3 + 1;
        goto L11
    L28:
        e = move-exception;
        com.google.android.gms.ads.internal.util.zze.zzb("Malformed config loading JSON.", e);     // Catch: Throwable -> L34
        return;
    L32:
        monitor-exit(this);
    }

    private final synchronized void zzl(String r3, String r4, List r5) {
        monitor-enter(this);
    L18:
        th = move-exception;
        throw th;
    L4:
        if (TextUtils.isEmpty(r3) == false) goto L6;
    L16:
        monitor-exit(this);
        return;
    L6:
        if (TextUtils.isEmpty(r4) == true) goto L16;
        Map r0 = (Map) this.zzc.get(r3);     // Catch: Throwable -> L18
        if (r0 != null) goto L10;
        r0 = new HashMap();     // Catch: Throwable -> L18
    L10:
        this.zzc.put(r3, r0);     // Catch: Throwable -> L18
        List r6 = (List) r0.get(r4);     // Catch: Throwable -> L18
        if (r6 != null) goto L13;
        r6 = new ArrayList();     // Catch: Throwable -> L18
    L13:
        r6.addAll(r5);     // Catch: Throwable -> L18
        r0.put(r4, r6);     // Catch: Throwable -> L18
        monitor-exit(this);
    }

    private final synchronized void zzm() {
        monitor-enter(this);
        JSONObject r0 = com.google.android.gms.ads.internal.zzu.zzo().zzi().zzh().zzf();     // Catch: Throwable -> L32
        if (r0 != null) goto L35;
    L26:
        monitor-exit(this);
        return;
    L35:
        JSONArray r1 = r0.optJSONArray("ad_unit_id_settings");     // Catch: JSONException -> L28 Throwable -> L32
        this.zzg = r0.optJSONObject("ad_unit_patterns");     // Catch: JSONException -> L28 Throwable -> L32
        if (r1 == null) goto L26;
        int r2 = 0;
    L9:
        if (r2 >= r1.length()) goto L26;
        JSONObject r3 = r1.getJSONObject(r2);     // Catch: JSONException -> L28 Throwable -> L32
        zzbeg r4 = zzbep.zzkR;     // Catch: JSONException -> L28 Throwable -> L32
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r4)).booleanValue() == false) goto L14;
        String r5 = r3.optString("ad_unit_id", "").toLowerCase(Locale.ROOT);     // Catch: JSONException -> L28 Throwable -> L32
    L15:
        String r6 = r3.optString("format", "");     // Catch: JSONException -> L28 Throwable -> L32
        ArrayList r7 = new ArrayList();     // Catch: JSONException -> L28 Throwable -> L32
        JSONObject r8 = r3.optJSONObject("mediation_config");     // Catch: JSONException -> L28 Throwable -> L32
        if (r8 == null) goto L24;
        JSONArray r9 = r8.optJSONArray("ad_networks");     // Catch: JSONException -> L28 Throwable -> L32
        if (r9 == null) goto L24;
        int r10 = 0;
    L22:
        if (r10 >= r9.length()) goto L24;
        r7.addAll(zzi(r9.getJSONObject(r10), r6));     // Catch: JSONException -> L28 Throwable -> L32
        r10 = r10 + 1;     // Catch: JSONException -> L28 Throwable -> L32
    L24:
        zzl(r6, r5, r7);     // Catch: JSONException -> L28 Throwable -> L32
        r2 = r2 + 1;
        goto L9
    L14:
        r5 = r3.optString("ad_unit_id", "");     // Catch: JSONException -> L28 Throwable -> L32
        goto L15
    L28:
        e = move-exception;
        com.google.android.gms.ads.internal.util.zze.zzb("Malformed config loading JSON.", e);     // Catch: Throwable -> L32
        return;
    L32:
        th = move-exception;
        throw th;
    }

    private final synchronized void zzn() {
        monitor-enter(this);
    L23:
        th = move-exception;
        throw th;
    L4:
        if (((Boolean) zzbgq.zzg.zze()).booleanValue() == true) goto L21;
        zzbeg r0 = zzbep.zzbM;     // Catch: Throwable -> L23
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L21;
        JSONObject r1 = com.google.android.gms.ads.internal.zzu.zzo().zzi().zzh().zzf();     // Catch: Throwable -> L23
        if (r1 == null) goto L21;
        JSONArray r2 = r1.getJSONArray("signal_adapters");     // Catch: JSONException -> L17 Throwable -> L23
        int r3 = 0;
    L12:
        if (r3 >= r2.length()) goto L21;
        JSONObject r4 = r2.getJSONObject(r3);     // Catch: JSONException -> L17 Throwable -> L23
        Bundle r10 = zzo(r4.optJSONObject(RemoteMessageConst.DATA));     // Catch: JSONException -> L17 Throwable -> L23
        String r5 = r4.optString("adapter_class_name");     // Catch: JSONException -> L17 Throwable -> L23
        boolean r8 = r4.optBoolean("render", false);     // Catch: JSONException -> L17 Throwable -> L23
        boolean r7 = r4.optBoolean("collect_signals", false);     // Catch: JSONException -> L17 Throwable -> L23
        if (TextUtils.isEmpty(r5) == true) goto L16;
        this.zzb.put(r5, new zzeoc(r5, r7, r8, true, r10));     // Catch: JSONException -> L17 Throwable -> L23
    L16:
        r3 = r3 + 1;
    L17:
        e = move-exception;
        com.google.android.gms.ads.internal.util.zze.zzb("Malformed config loading JSON.", e);     // Catch: Throwable -> L23
        return;
    L21:
        monitor-exit(this);
    }

    private static final Bundle zzo(JSONObject r4) {
        Bundle r0 = new Bundle();
        if (r4 == null) goto L8;
        Iterator<String> r1 = r4.keys();
    L6:
        if (r1.hasNext() == false) goto L8;
        String r2 = r1.next();
        r0.putString(r2, r4.optString(r2, ""));
    L8:
        return r0;
    }

    public final synchronized Map zza(String r11, String r12) {
        monitor-enter(this);
        Map r13 = zzb(r11, r12);     // Catch: Throwable -> L26
        zzgbf r14 = zzh(r12);     // Catch: Throwable -> L26
        HashMap r0 = new HashMap();     // Catch: Throwable -> L26
        Iterator<E> r15 = ((zzgbf) r13).zzh().iterator();     // Catch: Throwable -> L26
    L5:
        if (r15.hasNext() == false) goto L15;
        Map.Entry r1 = (Map.Entry) r15.next();     // Catch: Throwable -> L26
        String r2 = (String) r1.getKey();     // Catch: Throwable -> L26
        if (r14.containsKey(r2) == false) goto L5;
        zzeoc r3 = (zzeoc) r14.get(r2);     // Catch: Throwable -> L26
        List r4 = (List) r1.getValue();     // Catch: Throwable -> L26
        boolean r5 = r3.zzb;     // Catch: Throwable -> L26
        boolean r6 = r3.zzc;     // Catch: Throwable -> L26
        boolean r7 = r3.zzd;     // Catch: Throwable -> L26
        if (r4 != null) goto L11;
    L13:
        Bundle r8 = new Bundle();     // Catch: Throwable -> L26
    L14:
        r0.put(r2, new zzeoc(r2, r5, r6, r7, r8));     // Catch: Throwable -> L26
        goto L5
    L11:
        if (r4.isEmpty() == true) goto L13;
        r8 = (Bundle) r4.get(0);     // Catch: Throwable -> L26
        goto L14
    L15:
        zzgdi r16 = r14.zzh().zze();     // Catch: Throwable -> L26
    L16:
        if (r16.hasNext() == false) goto L24;
        Map.Entry r17 = (Map.Entry) r16.next();     // Catch: Throwable -> L26
        String r9 = (String) r17.getKey();     // Catch: Throwable -> L26
        if (r0.containsKey(r9) == true) goto L16;
        if (((zzeoc) r17.getValue()).zzd == false) goto L16;
        r0.put(r9, (zzeoc) r17.getValue());     // Catch: Throwable -> L26
        goto L16
    L24:
        monitor-exit(this);
        return r0;
    L26:
        th = move-exception;
        throw th;
    }

    public final synchronized Map zzb(String r4, String r5) {
        monitor-enter(this);
    L32:
        th = move-exception;
        throw th;
    L4:
        if (TextUtils.isEmpty(r4) == false) goto L6;
    L29:
        zzgbf r6 = zzgbf.zzd();     // Catch: Throwable -> L32
        monitor-exit(this);
        return r6;
    L6:
        if (TextUtils.isEmpty(r5) == true) goto L29;
        if (TextUtils.isEmpty(com.google.android.gms.ads.internal.zzu.zzo().zzi().zzh().zzc()) == true) goto L29;
        Map r0 = (Map) this.zzc.get(r4);     // Catch: Throwable -> L32
        if (r0 == null) goto L29;
        List r1 = (List) r0.get(r5);     // Catch: Throwable -> L32
        if (r1 != null) goto L18;
        String r7 = zzdta.zza(this.zzg, r5, r4);     // Catch: Throwable -> L32
        zzbeg r8 = zzbep.zzkR;     // Catch: Throwable -> L32
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r8)).booleanValue() == false) goto L17;
        r7 = r7.toLowerCase(Locale.ROOT);     // Catch: Throwable -> L32
    L17:
        r1 = (List) r0.get(r7);     // Catch: Throwable -> L32
    L18:
        if (r1 == null) goto L29;
        HashMap r9 = new HashMap();     // Catch: Throwable -> L32
        Iterator r10 = r1.iterator();     // Catch: Throwable -> L32
    L21:
        if (r10.hasNext() == false) goto L26;
        zzeoa r2 = (zzeoa) r10.next();     // Catch: Throwable -> L32
        String r3 = r2.zza;     // Catch: Throwable -> L32
        if (r9.containsKey(r3) == true) goto L25;
        r9.put(r3, new ArrayList());     // Catch: Throwable -> L32
    L25:
        ((List) r9.get(r3)).add(r2.zzc);     // Catch: Throwable -> L32
        goto L21
    L26:
        zzgbf r11 = zzgbf.zzc(r9);     // Catch: Throwable -> L32
        monitor-exit(this);
        return r11;
    }

    public final synchronized Map zzc() {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (TextUtils.isEmpty(com.google.android.gms.ads.internal.zzu.zzo().zzi().zzh().zzc()) == false) goto L8;
        zzgbf r0 = zzgbf.zzd();     // Catch: Throwable -> L11
        monitor-exit(this);
        return r0;
    L8:
        zzgbf r1 = zzgbf.zzc(this.zzb);     // Catch: Throwable -> L11
        monitor-exit(this);
        return r1;
    }

    public final void zze() {
        com.google.android.gms.ads.internal.zzu.zzo().zzi().zzr(new zzenx(this));
        zzenw r0 = new zzenw(this);
        this.zzf.execute(r0);
    }

    final /* synthetic */ void zzf() {
        zzenw r0 = new zzenw(this);
        this.zzf.execute(r0);
    }

    public final synchronized void zzg(String r5) {
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L4:
        if (TextUtils.isEmpty(r5) == false) goto L7;
    L11:
        monitor-exit(this);
        return;
    L7:
        if (this.zza.containsKey(r5) == true) goto L11;
        this.zza.put(r5, new zzeoa(r5, "", new Bundle()));     // Catch: Throwable -> L13
        monitor-exit(this);
    }
}
