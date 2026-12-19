package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import android.util.Pair;
import androidx.annotation.WorkerThread;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: loaded from: classes3.dex */
final class zzfn extends zzhc {

    @VisibleForTesting
    static final Pair zza = null;
    public zzfl zzb;
    public final zzfj zzc;
    public final zzfj zzd;
    public final zzfm zze;
    public final zzfj zzf;
    public final zzfh zzg;
    public final zzfm zzh;
    public final zzfh zzi;
    public final zzfj zzj;
    public boolean zzk;
    public final zzfh zzl;
    public final zzfh zzm;
    public final zzfj zzn;
    public final zzfm zzo;
    public final zzfm zzp;
    public final zzfj zzq;
    public final zzfi zzr;
    private SharedPreferences zzt;
    private String zzu;
    private boolean zzv;
    private long zzw;

    static {
        zza = new Pair("", 0L);
    }

    zzfn(zzgi r6) {
        super(r6);
        this.zzf = new zzfj(this, "session_timeout", 1800000);
        this.zzg = new zzfh(this, "start_new_session", true);
        this.zzj = new zzfj(this, "last_pause_time", 0);
        this.zzh = new zzfm(this, "non_personalized_ads", null);
        this.zzi = new zzfh(this, "allow_remote_dynamite", false);
        this.zzc = new zzfj(this, "first_open_time", 0);
        this.zzd = new zzfj(this, "app_install_time", 0);
        this.zze = new zzfm(this, "app_instance_id", null);
        this.zzl = new zzfh(this, "app_backgrounded", false);
        this.zzm = new zzfh(this, "deep_link_retrieval_complete", false);
        this.zzn = new zzfj(this, "deep_link_retrieval_attempts", 0);
        this.zzo = new zzfm(this, "firebase_feature_rollouts", null);
        this.zzp = new zzfm(this, "deferred_attribution_cache", null);
        this.zzq = new zzfj(this, "deferred_attribution_cache_timestamp", 0);
        this.zzr = new zzfi(this, "default_event_parameters", null);
    }

    @VisibleForTesting
    @WorkerThread
    protected final SharedPreferences zza() {
        zzg();
        zzu();
        Preconditions.checkNotNull(this.zzt);
        return this.zzt;
    }

    @Override // com.google.android.gms.measurement.internal.zzhc
    @EnsuresNonNull.List
    @WorkerThread
    protected final void zzaB() {
        SharedPreferences r0 = this.zzs.zzav().getSharedPreferences("com.google.android.gms.measurement.prefs", 0);
        this.zzt = r0;
        boolean r1 = r0.getBoolean("has_been_opened", false);
        this.zzk = r1;
        if (r1 == true) goto L5;
        SharedPreferences.Editor r2 = this.zzt.edit();
        r2.putBoolean("has_been_opened", true);
        r2.apply();
    L5:
        this.zzs.zzf();
        String r5 = "health_monitor";
        this.zzb = new zzfl(this, r5, Math.max(0, ((Long) zzel.zzb.zza(null)).longValue()), null);
    }

    @WorkerThread
    final Pair zzb(String r8) {
        zzg();
        long r1 = this.zzs.zzaw().elapsedRealtime();
        String r3 = this.zzu;
        if (r3 != null) goto L5;
    L9:
        this.zzw = r1 + this.zzs.zzf().zzi(r8, zzel.zza);
        AdvertisingIdClient.setShouldSkipGmsCoreVersionCheck(true);
        AdvertisingIdClient.Info r9 = AdvertisingIdClient.getAdvertisingIdInfo(this.zzs.zzav());     // Catch: Exception -> L15
        this.zzu = "";     // Catch: Exception -> L15
        String r2 = r9.getId();     // Catch: Exception -> L15
        if (r2 == null) goto L13;
        this.zzu = r2;     // Catch: Exception -> L15
    L13:
        this.zzv = r9.isLimitAdTrackingEnabled();     // Catch: Exception -> L15
    L17:
        AdvertisingIdClient.setShouldSkipGmsCoreVersionCheck(false);
        return new Pair(this.zzu, Boolean.valueOf(this.zzv));
    L15:
        e = move-exception;
        this.zzs.zzaz().zzc().zzb("Unable to get advertising id", e);
        this.zzu = "";
        goto L17
    L5:
        if (r1 >= this.zzw) goto L9;
        return new Pair(r3, Boolean.valueOf(this.zzv));
    }

    @WorkerThread
    final zzah zzc() {
        zzg();
        return zzah.zzb(zza().getString("consent_settings", "G1"));
    }

    @WorkerThread
    final Boolean zzd() {
        zzg();
        if (zza().contains("measurement_enabled") == true) goto L5;
        return null;
    L5:
        return Boolean.valueOf(zza().getBoolean("measurement_enabled", true));
    }

    @Override // com.google.android.gms.measurement.internal.zzhc
    protected final boolean zzf() {
        return true;
    }

    @WorkerThread
    final void zzh(Boolean r3) {
        zzg();
        SharedPreferences.Editor r0 = zza().edit();
        if (r3 == null) goto L5;
        r0.putBoolean("measurement_enabled", r3.booleanValue());
    L6:
        r0.apply();
        return;
    L5:
        r0.remove("measurement_enabled");
        goto L6
    }

    @WorkerThread
    final void zzi(boolean r4) {
        zzg();
        this.zzs.zzaz().zzj().zzb("App measurement setting deferred collection", Boolean.valueOf(r4));
        SharedPreferences.Editor r0 = zza().edit();
        r0.putBoolean("deferred_analytics_collection", r4);
        r0.apply();
    }

    @WorkerThread
    final boolean zzj() {
        SharedPreferences r0 = this.zzt;
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.contains("deferred_analytics_collection");
    }

    final boolean zzk(long r4) {
        if ((r4 - this.zzf.zza()) <= this.zzj.zza()) goto L6;
        return true;
    L6:
        return false;
    }

    @WorkerThread
    final boolean zzl(int r4) {
        return zzah.zzj(r4, zza().getInt("consent_source", 100));
    }
}
