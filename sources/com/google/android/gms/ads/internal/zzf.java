package com.google.android.gms.ads.internal;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.android.gms.internal.ads.zzbeg;
import com.google.android.gms.internal.ads.zzbep;
import com.google.android.gms.internal.ads.zzbpx;
import com.google.android.gms.internal.ads.zzbqb;
import com.google.android.gms.internal.ads.zzbqe;
import com.google.android.gms.internal.ads.zzbqh;
import com.google.android.gms.internal.ads.zzcbs;
import com.google.android.gms.internal.ads.zzcci;
import com.google.android.gms.internal.ads.zzccl;
import com.google.android.gms.internal.ads.zzdvb;
import com.google.android.gms.internal.ads.zzdvc;
import com.google.android.gms.internal.ads.zzfmb;
import com.google.android.gms.internal.ads.zzfmc;
import com.google.android.gms.internal.ads.zzfmq;
import com.google.android.gms.internal.ads.zzfmu;
import com.google.android.gms.internal.ads.zzgfa;
import com.google.android.gms.internal.ads.zzgft;
import com.google.android.gms.internal.ads.zzgge;
import com.google.common.util.concurrent.m;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import javax.annotation.ParametersAreNonnullByDefault;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@ParametersAreNonnullByDefault
public final class zzf {
    private Context zza;
    private long zzb;

    public zzf() {
    }

    static final /* synthetic */ m zzd(Long r5, zzdvc r6, zzfmq r7, zzfmc r8, JSONObject r9) throws Exception {
        boolean r0 = r9.optBoolean("isSuccessful", false);
        if (r0 == false) goto L7;
        String r10 = r9.getString("appSettingsJson");
        zzu.zzo().zzi().zzv(r10);
        if (r5 == null) goto L7;
        zzf(r6, "cld_s", zzu.zzB().elapsedRealtime() - r5.longValue());
    L7:
        r8.zzh(r0);
        r7.zzb(r8.zzn());
        return zzgft.zzh(null);
    }

    static final /* synthetic */ void zze(zzdvc r4, Long r5) {
        zzf(r4, "cld_r", zzu.zzB().elapsedRealtime() - r5.longValue());
    }

    private static final void zzf(zzdvc r2, String r3, long r4) {
        if (r2 == null) goto L7;
        zzbeg r0 = zzbep.zzmD;
        if (((Boolean) zzba.zzc().zza(r0)).booleanValue() == false) goto L8;
        zzdvb r5 = r2.zza();
        r5.zzb("action", "lat_init");
        r5.zzb(r3, Long.toString(r4));
        r5.zzf();
        return;
    L8:
        return;
    }

    public final void zza(Context r12, VersionInfoParcel r13, String r14, @Nullable Runnable r15, zzfmq r16, @Nullable zzdvc r17, @Nullable Long r18) {
        zzb(r12, r13, true, null, r14, null, r15, r16, r17, r18);
    }

    @VisibleForTesting
    final void zzb(Context r14, VersionInfoParcel r15, boolean r16, @Nullable zzcbs r17, String r18, @Nullable String r19, @Nullable Runnable r20, final zzfmq r21, @Nullable final zzdvc r22, @Nullable final Long r23) {
        if ((zzu.zzB().elapsedRealtime() - this.zzb) >= 5000) goto L6;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Not retrying to fetch app settings");
        return;
    L6:
        this.zzb = zzu.zzB().elapsedRealtime();
        if (r17 != null) goto L9;
    L16:
        if (r14 != null) goto L20;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Context not provided to fetch application settings");
        return;
    L20:
        if (TextUtils.isEmpty(r18) == true) goto L22;
    L26:
        Context r6 = r14.getApplicationContext();
        if (r6 != null) goto L29;
        r6 = r14;
    L29:
        this.zza = r6;
        final zzfmc r7 = zzfmb.zza(r14, zzfmu.zze);
        r7.zzj();
        zzbqh r8 = zzu.zzf().zza(this.zza, r15, r21);
        zzbqb r9 = zzbqe.zza;
        zzbpx r10 = r8.zza("google.afma.config.fetchAppSettings", r9, r9);
        JSONObject r11 = new JSONObject();     // Catch: Exception -> L57
        if (TextUtils.isEmpty(r18) == true) goto L35;
        String r12 = HiAnalyticsConstant.BI_KEY_APP_ID;
        String r13 = r18;
    L33:
        r11.put(r12, r13);     // Catch: Exception -> L57
    L37:
        r11.put("is_init", r16);     // Catch: Exception -> L57
        r11.put("pn", r14.getPackageName());     // Catch: Exception -> L57
        zzbeg r110 = zzbep.zza;     // Catch: Exception -> L57
        r11.put("experiment_ids", TextUtils.join(",", zzba.zza().zza()));     // Catch: Exception -> L57
        r11.put("js", r15.afmaVersion);     // Catch: Exception -> L57
        ApplicationInfo r2 = this.zza.getApplicationInfo();     // Catch: PackageManager.NameNotFoundException -> L44 Exception -> L57
        if (r2 == null) goto L45;
        PackageInfo r0 = Wrappers.packageManager(r14).getPackageInfo(r2.packageName, 0);     // Catch: PackageManager.NameNotFoundException -> L44 Exception -> L57
        if (r0 == null) goto L45;
        r11.put("version", r0.versionCode);     // Catch: PackageManager.NameNotFoundException -> L44 Exception -> L57
    L45:
        m r1 = r10.zzb(r11);     // Catch: Exception -> L57
        zzgfa r3 = new zzd(this, r23, r22, r21, r7);     // Catch: Exception -> L57
        zzgge r24 = zzcci.zzf;     // Catch: Exception -> L57
        m r4 = zzgft.zzn(r1, r3, r24);     // Catch: Exception -> L57
        if (r20 == null) goto L48;
        r1.addListener(r20, r24);     // Catch: Exception -> L57
    L48:
        if (r23 == null) goto L50;
        r1.addListener(new zze(this, r22, r23), r24);     // Catch: Exception -> L57
    L50:
        zzbeg r5 = zzbep.zzhP;     // Catch: Exception -> L57
        if (((Boolean) zzba.zzc().zza(r5)).booleanValue() == false) goto L55;
        zzccl.zzb(r4, "ConfigLoader.maybeFetchNewAppSettings");     // Catch: Exception -> L57
        return;
    L55:
        zzccl.zza(r4, "ConfigLoader.maybeFetchNewAppSettings");     // Catch: Exception -> L57
        return;
    L44:
        com.google.android.gms.ads.internal.util.zze.zza("Error fetching PackageInfo.");     // Catch: Exception -> L57
        goto L45
    L35:
        if (TextUtils.isEmpty(r19) == true) goto L37;
        r12 = "ad_unit_id";
        r13 = r19;
    L57:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Error requesting application settings", e);
        r7.zzi(e);
        r7.zzh(false);
        r21.zzb(r7.zzn());
        return;
    L22:
        if (TextUtils.isEmpty(r19) == false) goto L26;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("App settings could not be fetched. Required parameters missing");
        return;
    L9:
        if (TextUtils.isEmpty(r17.zzc()) == true) goto L16;
        long r25 = r17.zza();
        long r26 = zzu.zzB().currentTimeMillis() - r25;
        zzbeg r27 = zzbep.zzed;
        if (r26 > ((Long) zzba.zzc().zza(r27)).longValue()) goto L16;
        if (r17.zzi() == false) goto L16;
    }

    public final void zzc(Context r12, VersionInfoParcel r13, String r14, zzcbs r15, zzfmq r16) {
        if (r15 == null) goto L4;
        String r0 = r15.zzb();
    L5:
        zzb(r12, r13, false, r15, r0, r14, null, r16, null, null);
        return;
    L4:
        r0 = null;
        goto L5
    }
}
