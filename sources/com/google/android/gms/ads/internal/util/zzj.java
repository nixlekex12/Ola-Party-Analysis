package com.google.android.gms.ads.internal.util;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.internal.ads.zzbbm;
import com.google.android.gms.internal.ads.zzbeg;
import com.google.android.gms.internal.ads.zzbep;
import com.google.android.gms.internal.ads.zzbgb;
import com.google.android.gms.internal.ads.zzbgc;
import com.google.android.gms.internal.ads.zzcbs;
import com.google.android.gms.internal.ads.zzcci;
import com.google.common.util.concurrent.m;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzj implements zzg {
    private String zzA;
    private int zzB;
    private int zzC;
    private long zzD;
    private final Object zza;
    private boolean zzb;
    private final List zzc;
    private m zzd;

    @Nullable
    private zzbbm zze;

    @Nullable
    private SharedPreferences zzf;

    @Nullable
    private SharedPreferences.Editor zzg;
    private boolean zzh;

    @Nullable
    private String zzi;

    @Nullable
    private String zzj;
    private boolean zzk;
    private String zzl;
    private int zzm;
    private zzcbs zzn;
    private long zzo;
    private long zzp;
    private int zzq;
    private int zzr;
    private Set zzs;
    private JSONObject zzt;
    private boolean zzu;
    private boolean zzv;
    private String zzw;
    private String zzx;
    private boolean zzy;
    private String zzz;

    public zzj() {
        this.zza = new Object();
        this.zzc = new ArrayList();
        this.zze = null;
        this.zzh = true;
        this.zzk = true;
        this.zzl = "-1";
        this.zzm = -1;
        this.zzn = new zzcbs("", 0);
        this.zzo = 0;
        this.zzp = 0;
        this.zzq = -1;
        this.zzr = 0;
        this.zzs = Collections.emptySet();
        this.zzt = new JSONObject();
        this.zzu = true;
        this.zzv = true;
        this.zzw = null;
        this.zzx = "";
        this.zzy = false;
        this.zzz = "";
        this.zzA = "{}";
        this.zzB = -1;
        this.zzC = -1;
        this.zzD = 0;
    }

    private final void zzV() {
        m r0 = this.zzd;
        if (r0 != null) goto L6;
        return;
    L6:
        if (r0.isDone() == true) goto L21;
        this.zzd.get(1, TimeUnit.SECONDS);     // Catch: TimeoutException -> L9 ExecutionException -> L11 CancellationException -> L13 InterruptedException -> L16
        return;
    L16:
        e = move-exception;
        Thread.currentThread().interrupt();
        com.google.android.gms.ads.internal.util.client.zzm.zzk("Interrupted while waiting for preferences loaded.", e);
        return;
    L13:
        e = e;
    L14:
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Fail to initialize AdSharedPreferenceManager.", e);
        return;
    L11:
        e = e;
    L9:
        e = e;
        goto L14
    }

    private final void zzW() {
        zzcci.zza.execute(new zzh(this));
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    public final void zzA(boolean r4) {
        zzV();
        Object r0 = this.zza;
        monitor-enter(r0);
    L14:
        th = move-exception;
        throw th;
    L5:
        if (this.zzv != r4) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L14
        return;
    L8:
        this.zzv = r4;     // Catch: Throwable -> L14
        SharedPreferences.Editor r1 = this.zzg;     // Catch: Throwable -> L14
        if (r1 == null) goto L11;
        r1.putBoolean("content_vertical_opted_out", r4);     // Catch: Throwable -> L14
        this.zzg.apply();     // Catch: Throwable -> L14
    L11:
        zzW();     // Catch: Throwable -> L14
        monitor-exit(r0);     // Catch: Throwable -> L14
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    public final void zzB(String r4) {
        zzbeg r0 = zzbep.zzjj;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L5;
        return;
    L5:
        zzV();
        Object r1 = this.zza;
        monitor-enter(r1);
    L17:
        th = move-exception;
        throw th;
    L8:
        if (this.zzz.equals(r4) == false) goto L11;
        monitor-exit(r1);     // Catch: Throwable -> L17
        return;
    L11:
        this.zzz = r4;     // Catch: Throwable -> L17
        SharedPreferences.Editor r2 = this.zzg;     // Catch: Throwable -> L17
        if (r2 == null) goto L14;
        r2.putString("linked_ad_unit", r4);     // Catch: Throwable -> L17
        this.zzg.apply();     // Catch: Throwable -> L17
    L14:
        zzW();     // Catch: Throwable -> L17
        monitor-exit(r1);     // Catch: Throwable -> L17
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    public final void zzC(boolean r4) {
        zzbeg r0 = zzbep.zzjj;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L5;
        return;
    L5:
        zzV();
        Object r1 = this.zza;
        monitor-enter(r1);
    L17:
        th = move-exception;
        throw th;
    L8:
        if (this.zzy != r4) goto L11;
        monitor-exit(r1);     // Catch: Throwable -> L17
        return;
    L11:
        this.zzy = r4;     // Catch: Throwable -> L17
        SharedPreferences.Editor r2 = this.zzg;     // Catch: Throwable -> L17
        if (r2 == null) goto L14;
        r2.putBoolean("linked_device", r4);     // Catch: Throwable -> L17
        this.zzg.apply();     // Catch: Throwable -> L17
    L14:
        zzW();     // Catch: Throwable -> L17
        monitor-exit(r1);     // Catch: Throwable -> L17
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    public final void zzD(String r4) {
        zzV();
        Object r0 = this.zza;
        monitor-enter(r0);
    L14:
        th = move-exception;
        throw th;
    L5:
        if (TextUtils.equals(this.zzw, r4) == false) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L14
        return;
    L8:
        this.zzw = r4;     // Catch: Throwable -> L14
        SharedPreferences.Editor r1 = this.zzg;     // Catch: Throwable -> L14
        if (r1 == null) goto L11;
        r1.putString("display_cutout", r4);     // Catch: Throwable -> L14
        this.zzg.apply();     // Catch: Throwable -> L14
    L11:
        zzW();     // Catch: Throwable -> L14
        monitor-exit(r0);     // Catch: Throwable -> L14
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    public final void zzE(long r5) {
        zzV();
        Object r0 = this.zza;
        monitor-enter(r0);
    L14:
        th = move-exception;
        throw th;
    L5:
        if (this.zzp != r5) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L14
        return;
    L8:
        this.zzp = r5;     // Catch: Throwable -> L14
        SharedPreferences.Editor r1 = this.zzg;     // Catch: Throwable -> L14
        if (r1 == null) goto L11;
        r1.putLong("first_ad_req_time_ms", r5);     // Catch: Throwable -> L14
        this.zzg.apply();     // Catch: Throwable -> L14
    L11:
        zzW();     // Catch: Throwable -> L14
        monitor-exit(r0);     // Catch: Throwable -> L14
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    public final void zzF(int r4) {
        zzV();
        Object r0 = this.zza;
        monitor-enter(r0);
        this.zzm = r4;     // Catch: Throwable -> L14
        SharedPreferences.Editor r1 = this.zzg;     // Catch: Throwable -> L14
        if (r1 != null) goto L7;
    L11:
        zzW();     // Catch: Throwable -> L14
        monitor-exit(r0);     // Catch: Throwable -> L14
        return;
    L7:
        if (r4 != (-1)) goto L9;
        r1.remove("gad_has_consent_for_cookies");     // Catch: Throwable -> L14
    L10:
        this.zzg.apply();     // Catch: Throwable -> L14
        goto L11
    L9:
        r1.putInt("gad_has_consent_for_cookies", r4);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    public final void zzG(String r4) {
        zzbeg r0 = zzbep.zziU;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L5;
        return;
    L5:
        zzV();
        Object r1 = this.zza;
        monitor-enter(r1);
    L17:
        th = move-exception;
        throw th;
    L8:
        if (this.zzx.equals(r4) == false) goto L11;
        monitor-exit(r1);     // Catch: Throwable -> L17
        return;
    L11:
        this.zzx = r4;     // Catch: Throwable -> L17
        SharedPreferences.Editor r2 = this.zzg;     // Catch: Throwable -> L17
        if (r2 == null) goto L14;
        r2.putString("inspector_info", r4);     // Catch: Throwable -> L17
        this.zzg.apply();     // Catch: Throwable -> L17
    L14:
        zzW();     // Catch: Throwable -> L17
        monitor-exit(r1);     // Catch: Throwable -> L17
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    public final void zzH(String r4) {
        zzbeg r0 = zzbep.zzjw;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L5;
        return;
    L5:
        zzV();
        Object r1 = this.zza;
        monitor-enter(r1);
    L17:
        th = move-exception;
        throw th;
    L8:
        if (this.zzA.equals(r4) == false) goto L11;
        monitor-exit(r1);     // Catch: Throwable -> L17
        return;
    L11:
        this.zzA = r4;     // Catch: Throwable -> L17
        SharedPreferences.Editor r2 = this.zzg;     // Catch: Throwable -> L17
        if (r2 == null) goto L14;
        r2.putString("inspector_ui_storage", r4);     // Catch: Throwable -> L17
        this.zzg.apply();     // Catch: Throwable -> L17
    L14:
        zzW();     // Catch: Throwable -> L17
        monitor-exit(r1);     // Catch: Throwable -> L17
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    public final void zzI(boolean r4) {
        zzV();
        Object r0 = this.zza;
        monitor-enter(r0);
    L14:
        th = move-exception;
        throw th;
    L5:
        if (r4 != this.zzk) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L14
        return;
    L8:
        this.zzk = r4;     // Catch: Throwable -> L14
        SharedPreferences.Editor r1 = this.zzg;     // Catch: Throwable -> L14
        if (r1 == null) goto L11;
        r1.putBoolean("gad_idless", r4);     // Catch: Throwable -> L14
        this.zzg.apply();     // Catch: Throwable -> L14
    L11:
        zzW();     // Catch: Throwable -> L14
        monitor-exit(r0);     // Catch: Throwable -> L14
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    public final void zzJ(boolean r6) {
        zzV();
        Object r0 = this.zza;
        monitor-enter(r0);
        long r1 = System.currentTimeMillis();     // Catch: Throwable -> L10
        zzbeg r3 = zzbep.zzkw;     // Catch: Throwable -> L10
        long r2 = r1 + ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r3)).longValue();     // Catch: Throwable -> L10
        SharedPreferences.Editor r4 = this.zzg;     // Catch: Throwable -> L10
        if (r4 == null) goto L7;
        r4.putBoolean("is_topics_ad_personalization_allowed", r6);     // Catch: Throwable -> L10
        this.zzg.putLong("topics_consent_expiry_time_ms", r2);     // Catch: Throwable -> L10
        this.zzg.apply();     // Catch: Throwable -> L10
    L7:
        zzW();     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    public final void zzK(String r8, String r9, boolean r10) {
        zzV();
        Object r0 = this.zza;
        monitor-enter(r0);
        JSONArray r1 = this.zzt.optJSONArray(r8);     // Catch: Throwable -> L33
        if (r1 != null) goto L7;
        r1 = new JSONArray();     // Catch: Throwable -> L33
    L7:
        int r2 = r1.length();     // Catch: Throwable -> L33
        int r4 = 0;
    L9:
        if (r4 >= r1.length()) goto L36;
        JSONObject r5 = r1.optJSONObject(r4);     // Catch: Throwable -> L33
        if (r5 == null) goto L12;
        if (r9.equals(r5.optString("template_id")) == true) goto L16;
        r4 = r4 + 1;
        goto L9
    L16:
        if (r10 == true) goto L18;
    L21:
        r2 = r4;
        goto L36
    L18:
        if (r5.optBoolean("uses_media_view", false) == false) goto L21;
        monitor-exit(r0);     // Catch: Throwable -> L33
        return;
    L12:
        monitor-exit(r0);     // Catch: Throwable -> L33
        return;
    L36:
        JSONObject r3 = new JSONObject();     // Catch: JSONException -> L25 Throwable -> L33
        r3.put("template_id", r9);     // Catch: JSONException -> L25 Throwable -> L33
        r3.put("uses_media_view", r10);     // Catch: JSONException -> L25 Throwable -> L33
        r3.put("timestamp_ms", com.google.android.gms.ads.internal.zzu.zzB().currentTimeMillis());     // Catch: JSONException -> L25 Throwable -> L33
        r1.put(r2, r3);     // Catch: JSONException -> L25 Throwable -> L33
        this.zzt.put(r8, r1);     // Catch: JSONException -> L25 Throwable -> L33
    L27:
        SharedPreferences.Editor r11 = this.zzg;     // Catch: Throwable -> L33
        if (r11 == null) goto L30;
        r11.putString("native_advanced_settings", this.zzt.toString());     // Catch: Throwable -> L33
        this.zzg.apply();     // Catch: Throwable -> L33
    L30:
        zzW();     // Catch: Throwable -> L33
        monitor-exit(r0);     // Catch: Throwable -> L33
        return;
    L25:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("Could not update native advanced settings", e);     // Catch: Throwable -> L33
    L33:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    public final void zzL(int r4) {
        zzV();
        Object r0 = this.zza;
        monitor-enter(r0);
    L14:
        th = move-exception;
        throw th;
    L5:
        if (this.zzq != r4) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L14
        return;
    L8:
        this.zzq = r4;     // Catch: Throwable -> L14
        SharedPreferences.Editor r1 = this.zzg;     // Catch: Throwable -> L14
        if (r1 == null) goto L11;
        r1.putInt("request_in_session_count", r4);     // Catch: Throwable -> L14
        this.zzg.apply();     // Catch: Throwable -> L14
    L11:
        zzW();     // Catch: Throwable -> L14
        monitor-exit(r0);     // Catch: Throwable -> L14
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    public final void zzM(int r4) {
        zzV();
        Object r0 = this.zza;
        monitor-enter(r0);
    L14:
        th = move-exception;
        throw th;
    L5:
        if (this.zzC != r4) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L14
        return;
    L8:
        this.zzC = r4;     // Catch: Throwable -> L14
        SharedPreferences.Editor r1 = this.zzg;     // Catch: Throwable -> L14
        if (r1 == null) goto L11;
        r1.putInt("sd_app_measure_npa", r4);     // Catch: Throwable -> L14
        this.zzg.apply();     // Catch: Throwable -> L14
    L11:
        zzW();     // Catch: Throwable -> L14
        monitor-exit(r0);     // Catch: Throwable -> L14
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    public final void zzN(long r5) {
        zzV();
        Object r0 = this.zza;
        monitor-enter(r0);
    L14:
        th = move-exception;
        throw th;
    L5:
        if (this.zzD != r5) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L14
        return;
    L8:
        this.zzD = r5;     // Catch: Throwable -> L14
        SharedPreferences.Editor r1 = this.zzg;     // Catch: Throwable -> L14
        if (r1 == null) goto L11;
        r1.putLong("sd_app_measure_npa_ts", r5);     // Catch: Throwable -> L14
        this.zzg.apply();     // Catch: Throwable -> L14
    L11:
        zzW();     // Catch: Throwable -> L14
        monitor-exit(r0);     // Catch: Throwable -> L14
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    public final void zzO(@NonNull String r4) {
        zzV();
        Object r0 = this.zza;
        monitor-enter(r0);
        this.zzl = r4;     // Catch: Throwable -> L14
        if (this.zzg != null) goto L7;
    L11:
        zzW();     // Catch: Throwable -> L14
        monitor-exit(r0);     // Catch: Throwable -> L14
        return;
    L7:
        if (r4.equals("-1") == false) goto L9;
        this.zzg.remove("IABTCF_TCString");     // Catch: Throwable -> L14
    L10:
        this.zzg.apply();     // Catch: Throwable -> L14
        goto L11
    L9:
        this.zzg.putString("IABTCF_TCString", r4);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    public final boolean zzP() {
        zzV();
        Object r0 = this.zza;
        monitor-enter(r0);
        boolean r1 = this.zzu;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    public final boolean zzQ() {
        zzV();
        Object r0 = this.zza;
        monitor-enter(r0);
        boolean r1 = this.zzv;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    public final boolean zzR() {
        zzV();
        Object r0 = this.zza;
        monitor-enter(r0);
        boolean r1 = this.zzy;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    public final boolean zzS() {
        zzbeg r0 = zzbep.zzav;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L6;
        return false;
    L6:
        zzV();
        Object r1 = this.zza;
        monitor-enter(r1);
        boolean r2 = this.zzk;     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
        return r2;
    L11:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    public final boolean zzT() {
        zzV();
        Object r0 = this.zza;
        monitor-enter(r0);
        SharedPreferences r1 = this.zzf;     // Catch: Throwable -> L19
        boolean r2 = false;
        if (r1 != null) goto L9;
        monitor-exit(r0);     // Catch: Throwable -> L19
        return false;
    L9:
        if (r1.getLong("topics_consent_expiry_time_ms", 0) >= System.currentTimeMillis()) goto L13;
        monitor-exit(r0);     // Catch: Throwable -> L19
        return false;
    L13:
        if (this.zzf.getBoolean("is_topics_ad_personalization_allowed", false) == true) goto L15;
    L17:
        monitor-exit(r0);     // Catch: Throwable -> L19
        return r2;
    L15:
        if (this.zzk == true) goto L17;
        r2 = true;
    L19:
        th = move-exception;
        throw th;
    }

    final /* synthetic */ void zzU(Context r5, String r6) {
        SharedPreferences r7 = r5.getSharedPreferences("admob", 0);
        SharedPreferences.Editor r8 = r7.edit();
        Object r0 = this.zza;     // Catch: Throwable -> L25
        monitor-enter(r0);     // Catch: Throwable -> L25
        this.zzf = r7;     // Catch: Throwable -> L22
        this.zzg = r8;     // Catch: Throwable -> L22
        if (PlatformVersion.isAtLeastM() == false) goto L8;
        c.a(b.a());     // Catch: Throwable -> L22
    L8:
        this.zzh = this.zzf.getBoolean("use_https", this.zzh);     // Catch: Throwable -> L22
        this.zzu = this.zzf.getBoolean("content_url_opted_out", this.zzu);     // Catch: Throwable -> L22
        this.zzi = this.zzf.getString("content_url_hashes", this.zzi);     // Catch: Throwable -> L22
        this.zzk = this.zzf.getBoolean("gad_idless", this.zzk);     // Catch: Throwable -> L22
        this.zzv = this.zzf.getBoolean("content_vertical_opted_out", this.zzv);     // Catch: Throwable -> L22
        this.zzj = this.zzf.getString("content_vertical_hashes", this.zzj);     // Catch: Throwable -> L22
        this.zzr = this.zzf.getInt("version_code", this.zzr);     // Catch: Throwable -> L22
        if (((Boolean) zzbgc.zzg.zze()).booleanValue() == true) goto L11;
    L13:
        this.zzn = new zzcbs(this.zzf.getString("app_settings_json", this.zzn.zzc()), this.zzf.getLong("app_settings_last_update_ms", this.zzn.zza()));     // Catch: Throwable -> L22
    L14:
        this.zzo = this.zzf.getLong("app_last_background_time_ms", this.zzo);     // Catch: Throwable -> L22
        this.zzq = this.zzf.getInt("request_in_session_count", this.zzq);     // Catch: Throwable -> L22
        this.zzp = this.zzf.getLong("first_ad_req_time_ms", this.zzp);     // Catch: Throwable -> L22
        this.zzs = this.zzf.getStringSet("never_pool_slots", this.zzs);     // Catch: Throwable -> L22
        this.zzw = this.zzf.getString("display_cutout", this.zzw);     // Catch: Throwable -> L22
        this.zzB = this.zzf.getInt("app_measurement_npa", this.zzB);     // Catch: Throwable -> L22
        this.zzC = this.zzf.getInt("sd_app_measure_npa", this.zzC);     // Catch: Throwable -> L22
        this.zzD = this.zzf.getLong("sd_app_measure_npa_ts", this.zzD);     // Catch: Throwable -> L22
        this.zzx = this.zzf.getString("inspector_info", this.zzx);     // Catch: Throwable -> L22
        this.zzy = this.zzf.getBoolean("linked_device", this.zzy);     // Catch: Throwable -> L22
        this.zzz = this.zzf.getString("linked_ad_unit", this.zzz);     // Catch: Throwable -> L22
        this.zzA = this.zzf.getString("inspector_ui_storage", this.zzA);     // Catch: Throwable -> L22
        this.zzl = this.zzf.getString("IABTCF_TCString", this.zzl);     // Catch: Throwable -> L22
        this.zzm = this.zzf.getInt("gad_has_consent_for_cookies", this.zzm);     // Catch: Throwable -> L22
        this.zzt = new JSONObject(this.zzf.getString("native_advanced_settings", "{}"));     // Catch: JSONException -> L17 Throwable -> L22
    L19:
        zzW();     // Catch: Throwable -> L22
        monitor-exit(r0);     // Catch: Throwable -> L22
        return;
    L17:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("Could not convert native advanced settings to json object", e);     // Catch: Throwable -> L22
        goto L19
    L11:
        if (com.google.android.gms.ads.internal.client.zzba.zzc().zze() == false) goto L13;
        this.zzn = new zzcbs("", 0);     // Catch: Throwable -> L22
    L22:
        th = move-exception;
        throw th;     // Catch: Throwable -> L25
    L25:
        th = move-exception;
        com.google.android.gms.ads.internal.zzu.zzo().zzw(th, "AdSharedPreferenceManagerImpl.initializeOnBackgroundThread");
        zze.zzb("AdSharedPreferenceManagerImpl.initializeOnBackgroundThread, errorMessage = ", th);
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    public final int zza() {
        zzV();
        Object r0 = this.zza;
        monitor-enter(r0);
        int r1 = this.zzr;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    public final int zzb() {
        zzV();
        return this.zzm;
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    public final int zzc() {
        zzV();
        Object r0 = this.zza;
        monitor-enter(r0);
        int r1 = this.zzq;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    public final long zzd() {
        zzV();
        Object r0 = this.zza;
        monitor-enter(r0);
        long r1 = this.zzo;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    public final long zze() {
        zzV();
        Object r0 = this.zza;
        monitor-enter(r0);
        long r1 = this.zzp;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    public final long zzf() {
        zzV();
        Object r0 = this.zza;
        monitor-enter(r0);
        long r1 = this.zzD;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    @Nullable
    public final zzbbm zzg() {
        if (this.zzb == true) goto L6;
        return null;
    L6:
        if (zzP() == false) goto L12;
        if (zzQ() == false) goto L12;
        return null;
    L12:
        if (((Boolean) zzbgb.zzb.zze()).booleanValue() == true) goto L14;
        return null;
    L14:
        Object r0 = this.zza;
        monitor-enter(r0);
    L26:
        th = move-exception;
        throw th;
    L17:
        if (Looper.getMainLooper() != null) goto L21;
        monitor-exit(r0);     // Catch: Throwable -> L26
        return null;
    L21:
        if (this.zze != null) goto L23;
        this.zze = new zzbbm();     // Catch: Throwable -> L26
    L23:
        this.zze.zze();     // Catch: Throwable -> L26
        com.google.android.gms.ads.internal.util.client.zzm.zzi("start fetching content...");     // Catch: Throwable -> L26
        zzbbm r1 = this.zze;     // Catch: Throwable -> L26
        monitor-exit(r0);     // Catch: Throwable -> L26
        return r1;
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    public final zzcbs zzh() {
        zzV();
        Object r0 = this.zza;
        monitor-enter(r0);
        zzbeg r1 = zzbep.zzlJ;     // Catch: Throwable -> L15
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue() == true) goto L7;
    L12:
        zzcbs r2 = this.zzn;     // Catch: Throwable -> L15
        monitor-exit(r0);     // Catch: Throwable -> L15
        return r2;
    L7:
        if (this.zzn.zzj() == false) goto L12;
        Iterator r3 = this.zzc.iterator();     // Catch: Throwable -> L15
    L10:
        if (r3.hasNext() == false) goto L12;
        ((Runnable) r3.next()).run();     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    public final zzcbs zzi() {
        Object r0 = this.zza;
        monitor-enter(r0);
        zzcbs r1 = this.zzn;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    @Nullable
    public final String zzj() {
        zzV();
        Object r0 = this.zza;
        monitor-enter(r0);
        String r1 = this.zzi;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    @Nullable
    public final String zzk() {
        zzV();
        Object r0 = this.zza;
        monitor-enter(r0);
        String r1 = this.zzj;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    public final String zzl() {
        zzV();
        Object r0 = this.zza;
        monitor-enter(r0);
        String r1 = this.zzz;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    public final String zzm() {
        zzV();
        Object r0 = this.zza;
        monitor-enter(r0);
        String r1 = this.zzw;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    public final String zzn() {
        zzV();
        Object r0 = this.zza;
        monitor-enter(r0);
        String r1 = this.zzx;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    public final String zzo() {
        zzV();
        Object r0 = this.zza;
        monitor-enter(r0);
        String r1 = this.zzA;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    @Nullable
    public final String zzp() {
        zzV();
        return this.zzl;
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    public final JSONObject zzq() {
        zzV();
        Object r0 = this.zza;
        monitor-enter(r0);
        JSONObject r1 = this.zzt;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    public final void zzr(Runnable r2) {
        this.zzc.add(r2);
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    public final void zzs(final Context r4) {
        Object r0 = this.zza;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (this.zzf == null) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L11
        final String r2 = "admob";
        this.zzd = zzcci.zza.zza(new zzi(this, r4, r2));
        this.zzb = true;
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    public final void zzt() {
        zzV();
        Object r0 = this.zza;
        monitor-enter(r0);
        this.zzt = new JSONObject();     // Catch: Throwable -> L10
        SharedPreferences.Editor r1 = this.zzg;     // Catch: Throwable -> L10
        if (r1 == null) goto L7;
        r1.remove("native_advanced_settings");     // Catch: Throwable -> L10
        this.zzg.apply();     // Catch: Throwable -> L10
    L7:
        zzW();     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    public final void zzu(long r5) {
        zzV();
        Object r0 = this.zza;
        monitor-enter(r0);
    L14:
        th = move-exception;
        throw th;
    L5:
        if (this.zzo != r5) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L14
        return;
    L8:
        this.zzo = r5;     // Catch: Throwable -> L14
        SharedPreferences.Editor r1 = this.zzg;     // Catch: Throwable -> L14
        if (r1 == null) goto L11;
        r1.putLong("app_last_background_time_ms", r5);     // Catch: Throwable -> L14
        this.zzg.apply();     // Catch: Throwable -> L14
    L11:
        zzW();     // Catch: Throwable -> L14
        monitor-exit(r0);     // Catch: Throwable -> L14
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    public final void zzv(String r6) {
        zzV();
        Object r0 = this.zza;
        monitor-enter(r0);
        long r1 = com.google.android.gms.ads.internal.zzu.zzB().currentTimeMillis();     // Catch: Throwable -> L21
        if (r6 != null) goto L7;
    L18:
        this.zzn.zzg(r1);     // Catch: Throwable -> L21
        monitor-exit(r0);     // Catch: Throwable -> L21
        return;
    L7:
        if (r6.equals(this.zzn.zzc()) == true) goto L18;
        this.zzn = new zzcbs(r6, r1);     // Catch: Throwable -> L21
        SharedPreferences.Editor r3 = this.zzg;     // Catch: Throwable -> L21
        if (r3 == null) goto L12;
        r3.putString("app_settings_json", r6);     // Catch: Throwable -> L21
        this.zzg.putLong("app_settings_last_update_ms", r1);     // Catch: Throwable -> L21
        this.zzg.apply();     // Catch: Throwable -> L21
    L12:
        zzW();     // Catch: Throwable -> L21
        Iterator r7 = this.zzc.iterator();     // Catch: Throwable -> L21
    L14:
        if (r7.hasNext() == false) goto L16;
        ((Runnable) r7.next()).run();     // Catch: Throwable -> L21
        goto L14
    L16:
        monitor-exit(r0);     // Catch: Throwable -> L21
        return;
    L21:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    public final void zzw(int r4) {
        zzV();
        Object r0 = this.zza;
        monitor-enter(r0);
    L14:
        th = move-exception;
        throw th;
    L5:
        if (this.zzr != r4) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L14
        return;
    L8:
        this.zzr = r4;     // Catch: Throwable -> L14
        SharedPreferences.Editor r1 = this.zzg;     // Catch: Throwable -> L14
        if (r1 == null) goto L11;
        r1.putInt("version_code", r4);     // Catch: Throwable -> L14
        this.zzg.apply();     // Catch: Throwable -> L14
    L11:
        zzW();     // Catch: Throwable -> L14
        monitor-exit(r0);     // Catch: Throwable -> L14
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    public final void zzx(@Nullable String r4) {
        zzV();
        Object r0 = this.zza;
        monitor-enter(r0);
    L14:
        th = move-exception;
        throw th;
    L5:
        if (r4.equals(this.zzi) == false) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L14
        return;
    L8:
        this.zzi = r4;     // Catch: Throwable -> L14
        SharedPreferences.Editor r1 = this.zzg;     // Catch: Throwable -> L14
        if (r1 == null) goto L11;
        r1.putString("content_url_hashes", r4);     // Catch: Throwable -> L14
        this.zzg.apply();     // Catch: Throwable -> L14
    L11:
        zzW();     // Catch: Throwable -> L14
        monitor-exit(r0);     // Catch: Throwable -> L14
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    public final void zzy(boolean r4) {
        zzV();
        Object r0 = this.zza;
        monitor-enter(r0);
    L14:
        th = move-exception;
        throw th;
    L5:
        if (this.zzu != r4) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L14
        return;
    L8:
        this.zzu = r4;     // Catch: Throwable -> L14
        SharedPreferences.Editor r1 = this.zzg;     // Catch: Throwable -> L14
        if (r1 == null) goto L11;
        r1.putBoolean("content_url_opted_out", r4);     // Catch: Throwable -> L14
        this.zzg.apply();     // Catch: Throwable -> L14
    L11:
        zzW();     // Catch: Throwable -> L14
        monitor-exit(r0);     // Catch: Throwable -> L14
    }

    @Override // com.google.android.gms.ads.internal.util.zzg
    public final void zzz(@Nullable String r4) {
        zzV();
        Object r0 = this.zza;
        monitor-enter(r0);
    L14:
        th = move-exception;
        throw th;
    L5:
        if (r4.equals(this.zzj) == false) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L14
        return;
    L8:
        this.zzj = r4;     // Catch: Throwable -> L14
        SharedPreferences.Editor r1 = this.zzg;     // Catch: Throwable -> L14
        if (r1 == null) goto L11;
        r1.putString("content_vertical_hashes", r4);     // Catch: Throwable -> L14
        this.zzg.apply();     // Catch: Throwable -> L14
    L11:
        zzW();     // Catch: Throwable -> L14
        monitor-exit(r0);     // Catch: Throwable -> L14
    }
}
