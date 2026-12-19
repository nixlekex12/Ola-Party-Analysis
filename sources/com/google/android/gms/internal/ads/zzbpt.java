package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.TimeoutException;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes3.dex */
@ParametersAreNonnullByDefault
public final class zzbpt {
    private final Object zza;
    private final Context zzb;
    private final String zzc;
    private final VersionInfoParcel zzd;

    @Nullable
    private final zzfmq zze;
    private final com.google.android.gms.ads.internal.util.zzbd zzf;
    private final com.google.android.gms.ads.internal.util.zzbd zzg;

    @Nullable
    private zzbps zzh;
    private int zzi;

    public zzbpt(Context r2, VersionInfoParcel r3, String r4, com.google.android.gms.ads.internal.util.zzbd r5, com.google.android.gms.ads.internal.util.zzbd r6, @Nullable zzfmq r7) {
        this.zza = new Object();
        this.zzi = 1;
        this.zzc = r4;
        this.zzb = r2.getApplicationContext();
        this.zzd = r3;
        this.zze = r7;
        this.zzf = r5;
        this.zzg = r6;
    }

    static /* bridge */ /* synthetic */ int zza(zzbpt r0) {
        return r0.zzi;
    }

    static /* bridge */ /* synthetic */ zzbps zzc(zzbpt r0) {
        return r0.zzh;
    }

    static /* bridge */ /* synthetic */ zzfmq zze(zzbpt r0) {
        return r0.zze;
    }

    static /* bridge */ /* synthetic */ Object zzf(zzbpt r0) {
        return r0.zza;
    }

    static /* bridge */ /* synthetic */ void zzg(zzbpt r0, zzbps r1) {
        r0.zzh = r1;
    }

    static /* bridge */ /* synthetic */ void zzh(zzbpt r0, int r1) {
        r0.zzi = r1;
    }

    public final zzbpn zzb(@Nullable zzaxd r5) {
        com.google.android.gms.ads.internal.util.zze.zza("getEngine: Trying to acquire lock");
        Object r6 = this.zza;
        monitor-enter(r6);
        com.google.android.gms.ads.internal.util.zze.zza("getEngine: Lock acquired");     // Catch: Throwable -> L36
        com.google.android.gms.ads.internal.util.zze.zza("refreshIfDestroyed: Trying to acquire lock");     // Catch: Throwable -> L36
        Object r0 = this.zza;     // Catch: Throwable -> L36
        monitor-enter(r0);     // Catch: Throwable -> L36
        com.google.android.gms.ads.internal.util.zze.zza("refreshIfDestroyed: Lock acquired");     // Catch: Throwable -> L33
        zzbps r1 = this.zzh;     // Catch: Throwable -> L33
        if (r1 != null) goto L9;
    L11:
        monitor-exit(r0);     // Catch: Throwable -> L33
        com.google.android.gms.ads.internal.util.zze.zza("refreshIfDestroyed: Lock released");     // Catch: Throwable -> L36
        zzbps r2 = this.zzh;     // Catch: Throwable -> L36
        if (r2 != null) goto L15;
    L30:
        this.zzi = 2;     // Catch: Throwable -> L36
        this.zzh = zzd(null);     // Catch: Throwable -> L36
        com.google.android.gms.ads.internal.util.zze.zza("getEngine (NULL or REJECTED): Lock released");     // Catch: Throwable -> L36
        zzbpn r3 = this.zzh.zza();     // Catch: Throwable -> L36
        monitor-exit(r6);     // Catch: Throwable -> L36
        return r3;
    L15:
        if (r2.zze() == (-1)) goto L30;
        int r4 = this.zzi;     // Catch: Throwable -> L36
        if (r4 != 0) goto L23;
        com.google.android.gms.ads.internal.util.zze.zza("getEngine (NO_UPDATE): Lock released");     // Catch: Throwable -> L36
        zzbpn r7 = this.zzh.zza();     // Catch: Throwable -> L36
        monitor-exit(r6);     // Catch: Throwable -> L36
        return r7;
    L23:
        if (r4 != 1) goto L27;
        this.zzi = 2;     // Catch: Throwable -> L36
        zzd(null);     // Catch: Throwable -> L36
        com.google.android.gms.ads.internal.util.zze.zza("getEngine (PENDING_UPDATE): Lock released");     // Catch: Throwable -> L36
        zzbpn r8 = this.zzh.zza();     // Catch: Throwable -> L36
        monitor-exit(r6);     // Catch: Throwable -> L36
        return r8;
    L27:
        com.google.android.gms.ads.internal.util.zze.zza("getEngine (UPDATING): Lock released");     // Catch: Throwable -> L36
        zzbpn r9 = this.zzh.zza();     // Catch: Throwable -> L36
        monitor-exit(r6);     // Catch: Throwable -> L36
        return r9;
    L9:
        if (this.zzi != 0) goto L11;
        r1.zzj(new zzboz(this), new zzbpa());     // Catch: Throwable -> L33
    L33:
        th = move-exception;
        throw th;     // Catch: Throwable -> L36
    L36:
        th = move-exception;
        throw th;
    }

    protected final zzbps zzd(@Nullable zzaxd r5) {
        zzfmc r6 = zzfmb.zza(this.zzb, zzfmu.zzg);
        r6.zzj();
        final zzbps r0 = new zzbps(this.zzg);
        com.google.android.gms.ads.internal.util.zze.zza("loadJavascriptEngine > Before UI_THREAD_EXECUTOR");
        final zzaxd r3 = null;
        zzcci.zze.execute(new zzbpd(this, r3, r0));
        com.google.android.gms.ads.internal.util.zze.zza("loadNewJavascriptEngine: Promise created");
        r0.zzj(new zzbpi(this, r0, r6), new zzbpj(this, r0, r6));
        return r0;
    }

    final /* synthetic */ void zzi(zzbps r5, final zzboo r6, ArrayList r7, long r8) {
        com.google.android.gms.ads.internal.util.zze.zza("loadJavascriptEngine > newEngine.setLoadedListener(postDelayed): Trying to acquire lock");
        Object r0 = this.zza;
        monitor-enter(r0);
        com.google.android.gms.ads.internal.util.zze.zza("loadJavascriptEngine > newEngine.setLoadedListener(postDelayed): Lock acquired");     // Catch: Throwable -> L20
        if (r5.zze() != (-1)) goto L7;
    L17:
        com.google.android.gms.ads.internal.util.zze.zza("loadJavascriptEngine > newEngine.setLoadedListener(postDelayed): Lock released, the promise is already settled");     // Catch: Throwable -> L20
        monitor-exit(r0);     // Catch: Throwable -> L20
        return;
    L7:
        if (r5.zze() == 1) goto L17;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzhO)).booleanValue() == false) goto L12;
        r5.zzh(new TimeoutException("Unable to receive /jsLoaded GMSG."), "SdkJavascriptFactory.loadJavascriptEngine.setLoadedListener");     // Catch: Throwable -> L20
    L13:
        zzgge r1 = zzcci.zze;     // Catch: Throwable -> L20
        Objects.requireNonNull(r6);     // Catch: Throwable -> L20
        r1.execute(new zzbpb(r6));     // Catch: Throwable -> L20
        com.google.android.gms.ads.internal.util.zze.zza("Could not receive /jsLoaded in " + String.valueOf(com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzc)) + " ms. JS engine session reference status(onEngLoadedTimeout) is " + r5.zze() + ". Update status(onEngLoadedTimeout) is " + this.zzi + ". LoadNewJavascriptEngine(onEngLoadedTimeout) latency is " + String.valueOf(r7.get(0)) + " ms. Total latency(onEngLoadedTimeout) is " + (com.google.android.gms.ads.internal.zzu.zzB().currentTimeMillis() - r8) + " ms. Rejecting.");     // Catch: Throwable -> L20
        monitor-exit(r0);     // Catch: Throwable -> L20
        com.google.android.gms.ads.internal.util.zze.zza("loadJavascriptEngine > newEngine.setLoadedListener(postDelayed): Lock released");
        return;
    L12:
        r5.zzg();     // Catch: Throwable -> L20
    L20:
        th = move-exception;
        throw th;
    }

    final /* synthetic */ void zzj(zzaxd r13, zzbps r14) {
        long r7 = com.google.android.gms.ads.internal.zzu.zzB().currentTimeMillis();
        ArrayList r15 = new ArrayList();
        com.google.android.gms.ads.internal.util.zze.zza("loadJavascriptEngine > Before createJavascriptEngine");     // Catch: Throwable -> L14
        zzbow r9 = new zzbow(this.zzb, this.zzd, null, null);     // Catch: Throwable -> L14
        com.google.android.gms.ads.internal.util.zze.zza("loadJavascriptEngine > After createJavascriptEngine");     // Catch: Throwable -> L14
        com.google.android.gms.ads.internal.util.zze.zza("loadJavascriptEngine > Before setting new engine loaded listener");
        r9.zzk(new zzbpc(this, r15, r7, r14, r9));
        com.google.android.gms.ads.internal.util.zze.zza("loadJavascriptEngine > Before registering GmsgHandler for /jsLoaded");
        r9.zzq("/jsLoaded", new zzbpe(this, r7, r14, r9));
        com.google.android.gms.ads.internal.util.zzcc r0 = new com.google.android.gms.ads.internal.util.zzcc();
        zzbpf r1 = new zzbpf(this, null, r9, r0);
        r0.zzb(r1);
        com.google.android.gms.ads.internal.util.zze.zza("loadJavascriptEngine > Before registering GmsgHandler for /requestReload");
        r9.zzq("/requestReload", r1);
        com.google.android.gms.ads.internal.util.zze.zza("loadJavascriptEngine > javascriptPath: ".concat(String.valueOf(this.zzc)));
        if (this.zzc.endsWith(".js") == false) goto L9;
        com.google.android.gms.ads.internal.util.zze.zza("loadJavascriptEngine > Before newEngine.loadJavascript");
        r9.zzh(this.zzc);
        String r2 = "loadJavascriptEngine > After newEngine.loadJavascript";
    L7:
        com.google.android.gms.ads.internal.util.zze.zza(r2);
        com.google.android.gms.ads.internal.util.zze.zza("loadJavascriptEngine > Before calling ADMOB_UI_HANDLER.postDelayed");
        com.google.android.gms.ads.internal.util.zzt.zza.postDelayed(new zzbph(this, r14, r9, r15, r7), ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzd)).intValue());
        return;
    L9:
        if (this.zzc.startsWith("<html>") == false) goto L11;
        com.google.android.gms.ads.internal.util.zze.zza("loadJavascriptEngine > Before newEngine.loadHtml");
        r9.zzf(this.zzc);
        r2 = "loadJavascriptEngine > After newEngine.loadHtml";
        goto L7
    L11:
        com.google.android.gms.ads.internal.util.zze.zza("loadJavascriptEngine > Before newEngine.loadHtmlWrapper");
        r9.zzg(this.zzc);
        r2 = "loadJavascriptEngine > After newEngine.loadHtmlWrapper";
    L14:
        th = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Error creating webview.", th);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzhO)).booleanValue() == false) goto L19;
        r14.zzh(th, "SdkJavascriptFactory.loadJavascriptEngine.createJavascriptEngine");
        return;
    L19:
        com.google.android.gms.ads.internal.zzu.zzo().zzw(th, "SdkJavascriptFactory.loadJavascriptEngine");
        r14.zzg();
    }

    final /* synthetic */ void zzk(zzboo r1) {
        if (r1.zzi() == false) goto L6;
        this.zzi = 1;
        return;
    }
}
