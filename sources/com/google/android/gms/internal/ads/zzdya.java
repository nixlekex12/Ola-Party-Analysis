package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.RemoteException;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdya implements zzdzb, zzdxl {
    private final zzdyl zza;
    private final zzdzc zzb;
    private final zzdxm zzc;
    private final zzdxv zzd;
    private final zzdxk zze;
    private final zzdyx zzf;
    private final zzdyh zzg;
    private final zzdyh zzh;
    private final String zzi;
    private final Context zzj;

    @Nullable
    private final String zzk;
    private final Map zzl;
    private final Map zzm;
    private final Map zzn;
    private String zzo;
    private JSONObject zzp;
    private long zzq;
    private zzdxw zzr;
    private boolean zzs;
    private int zzt;
    private boolean zzu;
    private zzdxz zzv;
    private long zzw;
    private String zzx;

    zzdya(zzdyl r3, zzdzc r4, zzdxm r5, Context r6, VersionInfoParcel r7, zzdxv r8, zzdyx r9, zzdyh r10, zzdyh r11, @Nullable String r12) {
        this.zzl = new HashMap();
        this.zzm = new HashMap();
        this.zzn = new HashMap();
        this.zzo = "{}";
        this.zzq = Long.MAX_VALUE;
        this.zzr = zzdxw.zza;
        this.zzv = zzdxz.zza;
        this.zzw = 0;
        this.zzx = "";
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r5;
        this.zze = new zzdxk(r6);
        this.zzi = r7.afmaVersion;
        this.zzk = r12;
        this.zzd = r8;
        this.zzf = r9;
        this.zzg = r10;
        this.zzh = r11;
        this.zzj = r6;
        com.google.android.gms.ads.internal.zzu.zzs().zzg(this);
    }

    private final synchronized void zzA(String r4) {
        monitor-enter(this);
    L12:
        th = move-exception;
        throw th;
    L4:
        if (TextUtils.isEmpty(r4) == false) goto L15;
        monitor-exit(this);
        return;
    L15:
        JSONObject r0 = new JSONObject(r4);     // Catch: JSONException -> L10 Throwable -> L12
        zzx(r0.optBoolean("isTestMode", false), false);     // Catch: JSONException -> L10 Throwable -> L12
        zzw((zzdxw) Enum.valueOf(zzdxw.class, r0.optString("gesture", "NONE")), false);     // Catch: JSONException -> L10 Throwable -> L12
        this.zzo = r0.optString("networkExtras", "{}");     // Catch: JSONException -> L10 Throwable -> L12
        this.zzq = r0.optLong("networkExtrasExpirationSecs", Long.MAX_VALUE);     // Catch: JSONException -> L10 Throwable -> L12
        monitor-exit(this);
        return;
    }

    private final synchronized JSONObject zzt() throws JSONException {
        monitor-enter(this);
        JSONObject r0 = new JSONObject();     // Catch: Throwable -> L18
        Iterator r1 = this.zzl.entrySet().iterator();     // Catch: Throwable -> L18
    L4:
        if (r1.hasNext() == false) goto L16;
        Map.Entry r2 = (Map.Entry) r1.next();     // Catch: Throwable -> L18
        JSONArray r3 = new JSONArray();     // Catch: Throwable -> L18
        Iterator r4 = ((List) r2.getValue()).iterator();     // Catch: Throwable -> L18
    L8:
        if (r4.hasNext() == false) goto L13;
        zzdxo r5 = (zzdxo) r4.next();     // Catch: Throwable -> L18
        if (r5.zzg() == false) goto L8;
        r3.put(r5.zzd());     // Catch: Throwable -> L18
        goto L8
    L13:
        if (r3.length() <= 0) goto L4;
        r0.put((String) r2.getKey(), r3);     // Catch: Throwable -> L18
        goto L4
    L16:
        monitor-exit(this);
        return r0;
    L18:
        th = move-exception;
        throw th;
    }

    private final void zzu() {
        this.zzu = true;
        this.zzd.zzc();
        this.zza.zzh(this);
        this.zzb.zzd(this);
        this.zzc.zzd(this);
        this.zzf.zzf(this);
        zzbeg r0 = zzbep.zzjx;
        if (TextUtils.isEmpty((CharSequence) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)) == true) goto L5;
        SharedPreferences r1 = PreferenceManager.getDefaultSharedPreferences(this.zzj);
        List r2 = Arrays.asList(((String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).split(","));
        this.zzg.zzb(r1, r2);
    L5:
        zzbeg r3 = zzbep.zzjy;
        if (TextUtils.isEmpty((CharSequence) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r3)) == true) goto L8;
        SharedPreferences r4 = this.zzj.getSharedPreferences("admob", 0);
        List r5 = Arrays.asList(((String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r3)).split(","));
        this.zzh.zzb(r4, r5);
    L8:
        zzA(com.google.android.gms.ads.internal.zzu.zzo().zzi().zzn());
        this.zzx = com.google.android.gms.ads.internal.zzu.zzo().zzi().zzo();
    }

    private final void zzv() {
        com.google.android.gms.ads.internal.zzu.zzo().zzi().zzG(zzd());
    }

    private final synchronized void zzw(zzdxw r2, boolean r3) {
        monitor-enter(this);
    L18:
        th = move-exception;
        throw th;
    L4:
        if (this.zzr != r2) goto L7;
    L16:
        monitor-exit(this);
        return;
    L7:
        if (zzq() == false) goto L9;
        zzy();     // Catch: Throwable -> L18
    L9:
        this.zzr = r2;     // Catch: Throwable -> L18
        if (zzq() == false) goto L12;
        zzz();     // Catch: Throwable -> L18
    L12:
        if (r3 == false) goto L16;
        zzv();     // Catch: Throwable -> L18
        monitor-exit(this);
    }

    private final synchronized void zzx(boolean r2, boolean r3) {
        monitor-enter(this);
    L22:
        th = move-exception;
        throw th;
    L4:
        if (this.zzs == r2) goto L20;
        this.zzs = r2;     // Catch: Throwable -> L22
        if (r2 == false) goto L14;
        zzbeg r4 = zzbep.zzjj;     // Catch: Throwable -> L22
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r4)).booleanValue() == true) goto L11;
    L12:
        zzz();     // Catch: Throwable -> L22
    L16:
        if (r3 == false) goto L20;
        zzv();     // Catch: Throwable -> L22
        monitor-exit(this);
        return;
    L11:
        if (com.google.android.gms.ads.internal.zzu.zzs().zzl() == false) goto L12;
    L14:
        if (zzq() == true) goto L16;
        zzy();     // Catch: Throwable -> L22
    L20:
        monitor-exit(this);
    }

    private final synchronized void zzy() {
        monitor-enter(this);
        zzdxw r0 = zzdxw.zza;     // Catch: Throwable -> L16
        int r1 = this.zzr.ordinal();     // Catch: Throwable -> L16
        if (r1 != 1) goto L7;
        this.zzb.zzb();     // Catch: Throwable -> L16
        monitor-exit(this);
        return;
    L7:
        if (r1 == 2) goto L10;
        monitor-exit(this);
        return;
    L10:
        this.zzc.zzb();     // Catch: Throwable -> L16
        monitor-exit(this);
        return;
    L16:
        th = move-exception;
        throw th;
    }

    private final synchronized void zzz() {
        monitor-enter(this);
        zzdxw r0 = zzdxw.zza;     // Catch: Throwable -> L16
        int r1 = this.zzr.ordinal();     // Catch: Throwable -> L16
        if (r1 != 1) goto L7;
        this.zzb.zzc();     // Catch: Throwable -> L16
        monitor-exit(this);
        return;
    L7:
        if (r1 == 2) goto L10;
        monitor-exit(this);
        return;
    L10:
        this.zzc.zzc();     // Catch: Throwable -> L16
        monitor-exit(this);
        return;
    L16:
        th = move-exception;
        throw th;
    }

    public final zzdxw zza() {
        return this.zzr;
    }

    public final synchronized com.google.common.util.concurrent.m zzb(String r4) {
        monitor-enter(this);
        zzccn r0 = new zzccn();     // Catch: Throwable -> L12
        if (this.zzm.containsKey(r4) == false) goto L7;
        r0.zzc((zzdxo) this.zzm.get(r4));     // Catch: Throwable -> L12
    L10:
        monitor-exit(this);
        return r0;
    L7:
        if (this.zzn.containsKey(r4) == true) goto L9;
        this.zzn.put(r4, new ArrayList());     // Catch: Throwable -> L12
    L9:
        ((List) this.zzn.get(r4)).add(r0);     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    }

    public final synchronized String zzc() {
        monitor-enter(this);
        zzbeg r0 = zzbep.zziU;     // Catch: Throwable -> L21
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L19;
        if (zzq() == false) goto L19;
        if (this.zzq >= (com.google.android.gms.ads.internal.zzu.zzB().currentTimeMillis() / 1000)) goto L14;
        this.zzo = "{}";     // Catch: Throwable -> L21
        this.zzq = Long.MAX_VALUE;     // Catch: Throwable -> L21
        monitor-exit(this);
        return "";
    L14:
        if (this.zzo.equals("{}") == true) goto L19;
        String r1 = this.zzo;     // Catch: Throwable -> L21
        monitor-exit(this);
        return r1;
    L19:
        monitor-exit(this);
        return "";
    L21:
        th = move-exception;
        throw th;
    }

    public final synchronized String zzd() {
        monitor-enter(this);
        JSONObject r0 = new JSONObject();     // Catch: Throwable -> L10
        r0.put("isTestMode", this.zzs);     // Catch: JSONException -> L13 Throwable -> L10
        r0.put("gesture", this.zzr);     // Catch: JSONException -> L13 Throwable -> L10
        if (this.zzq <= (com.google.android.gms.ads.internal.zzu.zzB().currentTimeMillis() / 1000)) goto L7;
        r0.put("networkExtras", this.zzo);     // Catch: JSONException -> L13 Throwable -> L10
        r0.put("networkExtrasExpirationSecs", this.zzq);     // Catch: JSONException -> L13 Throwable -> L10
    L7:
        String r1 = r0.toString();     // Catch: Throwable -> L10
        monitor-exit(this);
        return r1;
    L10:
        th = move-exception;
        throw th;
    }

    public final synchronized JSONObject zze() {
        monitor-enter(this);
        JSONObject r0 = new JSONObject();     // Catch: Throwable -> L40
        r0.put("platform", "ANDROID");     // Catch: JSONException -> L36 Throwable -> L40
        if (TextUtils.isEmpty(this.zzk) == true) goto L7;
        r0.put("sdkVersion", "afma-sdk-a-v" + this.zzk);     // Catch: JSONException -> L36 Throwable -> L40
    L7:
        r0.put("internalSdkVersion", this.zzi);     // Catch: JSONException -> L36 Throwable -> L40
        r0.put("osVersion", Build.VERSION.RELEASE);     // Catch: JSONException -> L36 Throwable -> L40
        r0.put("adapters", this.zzd.zza());     // Catch: JSONException -> L36 Throwable -> L40
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzju)).booleanValue() == false) goto L13;
        String r1 = com.google.android.gms.ads.internal.zzu.zzo().zzn();     // Catch: JSONException -> L36 Throwable -> L40
        if (TextUtils.isEmpty(r1) == true) goto L13;
        r0.put("plugin", r1);     // Catch: JSONException -> L36 Throwable -> L40
    L13:
        if (this.zzq >= (com.google.android.gms.ads.internal.zzu.zzB().currentTimeMillis() / 1000)) goto L15;
        this.zzo = "{}";     // Catch: JSONException -> L36 Throwable -> L40
    L15:
        r0.put("networkExtras", this.zzo);     // Catch: JSONException -> L36 Throwable -> L40
        r0.put("adSlots", zzt());     // Catch: JSONException -> L36 Throwable -> L40
        r0.put("appInfo", this.zze.zza());     // Catch: JSONException -> L36 Throwable -> L40
        String r2 = com.google.android.gms.ads.internal.zzu.zzo().zzi().zzh().zzc();     // Catch: JSONException -> L36 Throwable -> L40
        if (TextUtils.isEmpty(r2) == true) goto L19;
        r0.put("cld", new JSONObject(r2));     // Catch: JSONException -> L36 Throwable -> L40
    L19:
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzjk)).booleanValue() == false) goto L24;
        JSONObject r3 = this.zzp;     // Catch: JSONException -> L36 Throwable -> L40
        if (r3 == null) goto L24;
        com.google.android.gms.ads.internal.util.client.zzm.zze("Server data: " + r3.toString());     // Catch: JSONException -> L36 Throwable -> L40
        r0.put("serverData", this.zzp);     // Catch: JSONException -> L36 Throwable -> L40
    L24:
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzjj)).booleanValue() == false) goto L26;
        r0.put("openAction", this.zzv);     // Catch: JSONException -> L36 Throwable -> L40
        r0.put("gesture", this.zzr);     // Catch: JSONException -> L36 Throwable -> L40
    L26:
        r0.put("isGamRegisteredTestDevice", com.google.android.gms.ads.internal.zzu.zzs().zzl());     // Catch: JSONException -> L36 Throwable -> L40
        com.google.android.gms.ads.internal.zzu.zzp();     // Catch: JSONException -> L36 Throwable -> L40
        com.google.android.gms.ads.internal.client.zzay.zzb();     // Catch: JSONException -> L36 Throwable -> L40
        r0.put("isSimulator", com.google.android.gms.ads.internal.util.client.zzf.zzs());     // Catch: JSONException -> L36 Throwable -> L40
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzjw)).booleanValue() == false) goto L30;
        r0.put("uiStorage", new JSONObject(this.zzx));     // Catch: JSONException -> L36 Throwable -> L40
    L30:
        if (TextUtils.isEmpty((CharSequence) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzjy)) == true) goto L33;
        r0.put("gmaDisk", this.zzh.zza());     // Catch: JSONException -> L36 Throwable -> L40
    L33:
        if (TextUtils.isEmpty((CharSequence) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzjx)) == true) goto L38;
        r0.put("userDisk", this.zzg.zza());     // Catch: JSONException -> L36 Throwable -> L40
    L38:
        monitor-exit(this);
        return r0;
    L36:
        e = move-exception;
        com.google.android.gms.ads.internal.zzu.zzo().zzv(e, "Inspector.toJson");     // Catch: Throwable -> L40
        com.google.android.gms.ads.internal.util.client.zzm.zzk("Ad inspector encountered an error", e);     // Catch: Throwable -> L40
    L40:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzf(String r4, zzdxo r5) {
        monitor-enter(this);
    L29:
        th = move-exception;
        throw th;
    L4:
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zziU)).booleanValue() == true) goto L6;
    L27:
        monitor-exit(this);
        return;
    L6:
        if (zzq() == false) goto L27;
        if (this.zzt < ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zziW)).intValue()) goto L14;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Maximum number of ad requests stored reached. Dropping the current request.");     // Catch: Throwable -> L29
        monitor-exit(this);
        return;
    L14:
        if (this.zzl.containsKey(r4) == true) goto L16;
        this.zzl.put(r4, new ArrayList());     // Catch: Throwable -> L29
    L16:
        this.zzt++;     // Catch: Throwable -> L29
        ((List) this.zzl.get(r4)).add(r5);     // Catch: Throwable -> L29
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzjs)).booleanValue() == false) goto L27;
        String r6 = r5.zzc();     // Catch: Throwable -> L29
        this.zzm.put(r6, r5);     // Catch: Throwable -> L29
        if (this.zzn.containsKey(r6) == false) goto L27;
        List r7 = (List) this.zzn.get(r6);     // Catch: Throwable -> L29
        Iterator r0 = r7.iterator();     // Catch: Throwable -> L29
    L22:
        if (r0.hasNext() == false) goto L24;
        ((zzccn) r0.next()).zzc(r5);     // Catch: Throwable -> L29
        goto L22
    L24:
        r7.clear();     // Catch: Throwable -> L29
        monitor-exit(this);
    }

    public final void zzg() {
        zzbeg r0 = zzbep.zziU;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L23;
        zzbeg r1 = zzbep.zzjj;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue() == true) goto L8;
    L12:
        String r2 = com.google.android.gms.ads.internal.zzu.zzo().zzi().zzn();
        if (TextUtils.isEmpty(r2) == true) goto L21;
        if (new JSONObject(r2).optBoolean("isTestMode", false) == false) goto L22;
        zzu();     // Catch: JSONException -> L18
        return;
    L22:
        return;
    L24:
        return;
    L21:
        return;
    L8:
        if (com.google.android.gms.ads.internal.zzu.zzo().zzi().zzR() == false) goto L12;
        zzu();
        return;
    }

    public final synchronized void zzh(com.google.android.gms.ads.internal.client.zzda r4, zzdxz r5) {
        monitor-enter(this);
    L25:
        th = move-exception;
        throw th;
    L5:
        if (zzq() == false) goto L28;
        zzbeg r0 = zzbep.zziU;     // Catch: Throwable -> L25
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L31;
        this.zzv = r5;     // Catch: Throwable -> L25
        this.zza.zzj(r4, new zzbmj(this), new zzbmc(this.zzf), new zzblq(this));     // Catch: Throwable -> L25
        monitor-exit(this);
        return;
    L31:
        r4.zze(zzfiq.zzd(1, null, null));     // Catch: RemoteException -> L19 Throwable -> L25
        monitor-exit(this);
        return;
    L19:
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Ad inspector had an internal error.");     // Catch: Throwable -> L25
        return;
    L28:
        r4.zze(zzfiq.zzd(18, null, null));     // Catch: RemoteException -> L10 Throwable -> L25
        monitor-exit(this);
        return;
    L10:
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Ad inspector cannot be opened because the device is not in test mode. See https://developers.google.com/admob/android/test-ads#enable_test_devices for more information.");     // Catch: Throwable -> L25
    }

    public final synchronized void zzi(String r1, long r2) {
        monitor-enter(this);
        this.zzo = r1;     // Catch: Throwable -> L6
        this.zzq = r2;     // Catch: Throwable -> L6
        zzv();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzj(String r2) {
        monitor-enter(this);
        this.zzx = r2;     // Catch: Throwable -> L6
        com.google.android.gms.ads.internal.zzu.zzo().zzi().zzH(this.zzx);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzk(long r3) {
        monitor-enter(this);
        this.zzw += r3;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final void zzl(boolean r2) {
        if (this.zzu == true) goto L6;
        if (r2 == false) goto L13;
        zzu();
    L8:
        if (this.zzs == true) goto L13;
        zzz();
        return;
    L13:
        if (zzq() == true) goto L16;
        zzy();
        return;
    L16:
        return;
    L6:
        if (r2 == false) goto L13;
        goto L8
    }

    public final void zzm(zzdxw r2) {
        zzw(r2, true);
    }

    public final synchronized void zzn(JSONObject r1) {
        monitor-enter(this);
        this.zzp = r1;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final void zzo(boolean r2) {
        if (this.zzu == true) goto L6;
        if (r2 == false) goto L6;
        zzu();
    L6:
        zzx(r2, true);
    }

    public final boolean zzp() {
        if (this.zzp == null) goto L6;
        return true;
    L6:
        return false;
    }

    public final synchronized boolean zzq() {
        monitor-enter(this);
        zzbeg r0 = zzbep.zzjj;     // Catch: Throwable -> L17
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L6;
        boolean r1 = this.zzs;     // Catch: Throwable -> L17
        monitor-exit(this);
        return r1;
    L6:
        if (this.zzs == false) goto L8;
    L13:
        boolean r2 = true;
    L11:
        monitor-exit(this);
        return r2;
    L8:
        if (com.google.android.gms.ads.internal.zzu.zzs().zzl() == true) goto L13;
        r2 = false;
    L17:
        th = move-exception;
        throw th;
    }

    public final synchronized boolean zzr() {
        monitor-enter(this);
        boolean r0 = this.zzs;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public final boolean zzs() {
        long r0 = this.zzw;
        zzbeg r2 = zzbep.zzjp;
        if (r0 >= ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r2)).longValue()) goto L6;
        return true;
    L6:
        return false;
    }
}
