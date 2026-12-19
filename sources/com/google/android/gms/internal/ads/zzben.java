package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.ConditionVariable;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.GooglePlayServicesUtilLight;
import com.google.android.gms.common.wrappers.Wrappers;
import javax.annotation.ParametersAreNonnullByDefault;
import org.json.JSONException;
import org.json.JSONObject;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
@ParametersAreNonnullByDefault
public final class zzben implements SharedPreferences.OnSharedPreferenceChangeListener {

    @VisibleForTesting
    volatile boolean zza;
    private final Object zzb;
    private final ConditionVariable zzc;
    private volatile boolean zzd;

    @Nullable
    private SharedPreferences zze;
    private Bundle zzf;
    private Context zzg;
    private JSONObject zzh;
    private boolean zzi;
    private boolean zzj;

    public zzben() {
        this.zzb = new Object();
        this.zzc = new ConditionVariable();
        this.zzd = false;
        this.zza = false;
        this.zze = null;
        this.zzf = new Bundle();
        this.zzh = new JSONObject();
        this.zzi = false;
        this.zzj = false;
    }

    private final void zzg(final SharedPreferences r2) {
        if (r2 != null) goto L7;
        return;
    L7:
        this.zzh = new JSONObject((String) zzber.zza(new zzbek(r2)));     // Catch: JSONException -> L6
        return;
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences r2, String r3) {
        if ("flag_configuration".equals(r3) == false) goto L6;
        zzg(r2);
        return;
    }

    public final Object zza(final zzbeg r4) {
        if (this.zzc.block(5000) == true) goto L16;
        Object r0 = this.zzb;
        monitor-enter(r0);
    L12:
        th = move-exception;
        throw th;
    L7:
        if (this.zza == false) goto L11;
        monitor-exit(r0);     // Catch: Throwable -> L12
        goto L16
    L11:
        throw new IllegalStateException("Flags.initialize() was not called!");     // Catch: Throwable -> L12
    L16:
        if (this.zzd == true) goto L18;
    L21:
        Object r1 = this.zzb;
        monitor-enter(r1);
    L50:
        th = move-exception;
        throw th;
    L24:
        if (this.zzd == true) goto L26;
    L47:
        Object r5 = r4.zzm();     // Catch: Throwable -> L50
        monitor-exit(r1);     // Catch: Throwable -> L50
        return r5;
    L26:
        if (this.zze == null) goto L47;
        if (this.zzj == true) goto L47;
        monitor-exit(r1);     // Catch: Throwable -> L50
    L32:
        if (r4.zze() != 2) goto L40;
        Bundle r2 = this.zzf;
        if (r2 != null) goto L38;
        return r4.zzm();
    L38:
        return r4.zzb(r2);
    L40:
        if (r4.zze() != 1) goto L46;
        if (this.zzh.has(r4.zzn()) == false) goto L46;
        return r4.zza(this.zzh);
    L46:
        return zzber.zza(new zzbel(this, r4));
    L18:
        if (this.zze == null) goto L21;
        if (this.zzj == false) goto L32;
        goto L21
    }

    public final Object zzb(zzbeg r2) {
        if (this.zzd == true) goto L9;
        if (this.zza == true) goto L9;
        return r2.zzm();
    L9:
        return zza(r2);
    }

    final /* synthetic */ Object zzc(zzbeg r2) {
        return r2.zzc(this.zze);
    }

    public final void zzd(Context r11) {
        if (this.zzd == false) goto L5;
        return;
    L5:
        Object r0 = this.zzb;
        monitor-enter(r0);
    L80:
        th = move-exception;
        throw th;
    L8:
        if (this.zzd == false) goto L12;
        monitor-exit(r0);     // Catch: Throwable -> L80
        return;
    L12:
        if (this.zza == true) goto L14;
        this.zza = true;     // Catch: Throwable -> L80
    L14:
        this.zzi = TextUtils.equals(r11.getPackageName(), "com.google.android.gms");     // Catch: Throwable -> L80
        if (r11.getApplicationContext() == null) goto L17;
        r11 = r11.getApplicationContext();     // Catch: Throwable -> L80
    L17:
        this.zzg = r11;     // Catch: Throwable -> L80
        this.zzf = Wrappers.packageManager(r11).getApplicationInfo(this.zzg.getPackageName(), TJ.FLAG_FORCESSE3).metaData;     // Catch: Throwable -> L83 Throwable -> L80
    L84:
        Context r1 = this.zzg;     // Catch: Throwable -> L77
        Context r3 = GooglePlayServicesUtilLight.getRemoteContext(r1);     // Catch: Throwable -> L77
        if (r3 != null) goto L25;
        if (r1 == null) goto L25;
        r3 = r1.getApplicationContext();     // Catch: Throwable -> L77
        if (r3 != null) goto L25;
    L26:
        if (r1 == null) goto L28;
        com.google.android.gms.ads.internal.client.zzba.zzb();     // Catch: Throwable -> L77
        SharedPreferences r4 = zzbei.zza(r1);     // Catch: Throwable -> L77
    L29:
        if (r4 == null) goto L32;
        zzbhb.zzc(new zzbem(this, r4));     // Catch: Throwable -> L77
    L32:
        if (this.zzi == true) goto L42;
        zzbfv r5 = zzbgc.zzd;     // Catch: Throwable -> L77
        if (((Long) r5.zze()).longValue() <= 0) goto L42;
        if (zzbdz.zza(this.zzg) < ((Long) r5.zze()).longValue()) goto L42;
        this.zzj = true;     // Catch: Throwable -> L77
        this.zzd = true;     // Catch: Throwable -> L77
        this.zza = false;     // Catch: Throwable -> L80
        this.zzc.open();     // Catch: Throwable -> L80
        monitor-exit(r0);     // Catch: Throwable -> L80
        return;
    L42:
        if (this.zzi == true) goto L51;
        zzbfv r6 = zzbgc.zzf;     // Catch: Throwable -> L77
        if (((Long) r6.zze()).longValue() <= 0) goto L51;
        if (zzbdz.zzb(this.zzg) < ((Long) r6.zze()).longValue()) goto L51;
        this.zzj = true;     // Catch: Throwable -> L77
        this.zzd = true;     // Catch: Throwable -> L77
        this.zza = false;     // Catch: Throwable -> L80
        this.zzc.open();     // Catch: Throwable -> L80
        monitor-exit(r0);     // Catch: Throwable -> L80
        return;
    L51:
        Context r7 = this.zzg;     // Catch: Throwable -> L77
        if (((Boolean) zzbgk.zzh.zze()).booleanValue() == false) goto L55;
    L61:
        r1 = this.zzg;     // Catch: Throwable -> L77
    L64:
        if (r1 != null) goto L68;
        this.zza = false;     // Catch: Throwable -> L80
        this.zzc.open();     // Catch: Throwable -> L80
        monitor-exit(r0);     // Catch: Throwable -> L80
        return;
    L68:
        com.google.android.gms.ads.internal.client.zzba.zzb();     // Catch: Throwable -> L77
        this.zze = zzbei.zza(r1);     // Catch: Throwable -> L77
        if (((Boolean) zzbgk.zza.zze()).booleanValue() == true) goto L73;
        SharedPreferences r2 = this.zze;     // Catch: Throwable -> L77
        if (r2 == null) goto L73;
        r2.registerOnSharedPreferenceChangeListener(this);     // Catch: Throwable -> L77
    L73:
        zzg(this.zze);     // Catch: Throwable -> L77
        this.zzd = true;     // Catch: Throwable -> L77
        this.zza = false;     // Catch: Throwable -> L80
        this.zzc.open();     // Catch: Throwable -> L80
        monitor-exit(r0);     // Catch: Throwable -> L80
        return;
    L55:
        if (((Boolean) zzbgk.zzi.zze()).booleanValue() == false) goto L64;
        final SharedPreferences r8 = r7.getSharedPreferences("admob", 0);     // Catch: Throwable -> L77
        if (r8 == null) goto L64;
        if (new JSONObject((String) zzber.zza(new zzbej(r8))).optBoolean("local_flags_enabled") == false) goto L64;
    L28:
        r4 = null;
    L25:
        r1 = r3;
    L77:
        th = move-exception;
        this.zza = false;     // Catch: Throwable -> L80
        this.zzc.open();     // Catch: Throwable -> L80
        throw th;     // Catch: Throwable -> L80
    }

    public final boolean zze() {
        return this.zzj;
    }

    final boolean zzf() {
        return this.zzi;
    }
}
