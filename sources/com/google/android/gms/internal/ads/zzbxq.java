package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbxq extends zzbxo {
    private final Object zza;
    private final Context zzb;

    @Nullable
    private SharedPreferences zzc;
    private final zzbpx zzd;
    private final VersionInfoParcel zze;

    public zzbxq(Context r2, zzbpx r3, VersionInfoParcel r4) {
        this.zza = new Object();
        this.zzb = r2.getApplicationContext();
        this.zze = r4;
        this.zzd = r3;
    }

    public static JSONObject zzc(Context r3, VersionInfoParcel r4) {
        JSONObject r0 = new JSONObject();
        if (((Boolean) zzbgk.zzb.zze()).booleanValue() == false) goto L6;
        r0.put("package_name", r3.getPackageName());     // Catch: JSONException -> L8
    L6:
        r0.put("js", r4.afmaVersion);     // Catch: JSONException -> L8
        r0.put("mf", zzbgk.zzc.zze());     // Catch: JSONException -> L8
        r0.put("cl", "636244245");     // Catch: JSONException -> L8
        r0.put("rapid_rc", "dev");     // Catch: JSONException -> L8
        r0.put("rapid_rollup", "HEAD");     // Catch: JSONException -> L8
        r0.put("admob_module_version", 12451000);     // Catch: JSONException -> L8
        r0.put("dynamite_local_version", ModuleDescriptor.MODULE_VERSION);     // Catch: JSONException -> L8
        r0.put("dynamite_version", DynamiteModule.getRemoteVersion(r3, ModuleDescriptor.MODULE_ID));     // Catch: JSONException -> L8
        r0.put("container_version", 12451000);     // Catch: JSONException -> L8
    L7:
        return r0;
    }

    @Override // com.google.android.gms.internal.ads.zzbxo
    public final com.google.common.util.concurrent.m zza() {
        Object r0 = this.zza;
        monitor-enter(r0);
    L20:
        th = move-exception;
        throw th;
    L5:
        if (this.zzc == null) goto L8;
    L6:
        monitor-exit(r0);     // Catch: Throwable -> L20
        SharedPreferences r1 = this.zzc;
        long r2 = 0;
        if (r1 == null) goto L15;
        r2 = r1.getLong("js_last_update", 0);
    L15:
        if ((com.google.android.gms.ads.internal.zzu.zzB().currentTimeMillis() - r2) < ((Long) zzbgk.zzd.zze()).longValue()) goto L17;
        Context r3 = this.zzb;
        VersionInfoParcel r4 = this.zze;
        return zzgft.zzm(this.zzd.zzb(zzc(r3, r4)), new zzbxp(this), zzcci.zzf);
    L17:
        return zzgft.zzh(null);
    L8:
        this.zzc = this.zzb.getSharedPreferences("google_ads_flags_meta", 0);     // Catch: Throwable -> L20
        goto L6
    }

    final /* synthetic */ Void zzb(JSONObject r4) {
        zzbeg r0 = zzbep.zza;
        com.google.android.gms.ads.internal.client.zzba.zzb();
        SharedPreferences r1 = zzbei.zza(this.zzb);
        if (r1 == null) goto L11;
        SharedPreferences.Editor r2 = r1.edit();
        com.google.android.gms.ads.internal.client.zzba.zza();
        zzbfv r3 = zzbga.zza;
        com.google.android.gms.ads.internal.client.zzba.zza().zze(r2, 1, r4);
        com.google.android.gms.ads.internal.client.zzba.zzb();
        r2.commit();
        SharedPreferences r5 = this.zzc;
        if (r5 == null) goto L10;
        r5.edit().putLong("js_last_update", com.google.android.gms.ads.internal.zzu.zzB().currentTimeMillis()).apply();
        return null;
    L10:
        return null;
    L11:
        return null;
    }
}
