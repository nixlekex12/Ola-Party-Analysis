package com.google.android.gms.ads.internal.overlay;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.internal.ads.zzbeg;
import com.google.android.gms.internal.ads.zzbep;
import com.google.android.gms.internal.ads.zzcci;
import com.google.android.gms.internal.ads.zzchd;
import com.google.android.gms.internal.ads.zzfwd;
import com.google.android.gms.internal.ads.zzfwe;
import com.google.android.gms.internal.ads.zzfwf;
import com.google.android.gms.internal.ads.zzfwg;
import com.google.android.gms.internal.ads.zzfwp;
import com.google.android.gms.internal.ads.zzfwr;
import com.google.android.gms.internal.ads.zzfws;
import com.google.android.gms.internal.ads.zzfwt;
import com.google.android.gms.internal.ads.zzfwu;
import com.google.android.gms.internal.ads.zzfxj;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzx {

    @Nullable
    private String zza;

    @Nullable
    private String zzb;

    @Nullable
    private zzchd zzc;

    @Nullable
    private zzfwf zzd;
    private boolean zze;
    private zzfws zzf;

    public zzx() {
    }

    private final zzfwu zzl() {
        zzfwt r0 = zzfwu.zzc();
        zzbeg r1 = zzbep.zzlx;
        if (((Boolean) zzba.zzc().zza(r1)).booleanValue() == true) goto L5;
    L7:
        String r2 = this.zza;
        if (r2 == null) goto L10;
        r0.zzb(r2);
    L12:
        return r0.zzc();
    L10:
        zzf("Missing session token and/or appId", "onLMDupdate");
        goto L12
    L5:
        if (TextUtils.isEmpty(this.zzb) == true) goto L7;
        r0.zza(this.zzb);
        goto L12
    }

    private final void zzm() {
        if (this.zzf != null) goto L6;
        this.zzf = new zzw(this);
        return;
    }

    public final synchronized void zza(@Nullable zzchd r2, Context r3) {
        monitor-enter(this);
        this.zzc = r2;     // Catch: Throwable -> L11
        if (zzk(r3) == true) goto L8;
        zzf("Unable to bind", "on_play_store_bind");     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L8:
        HashMap r4 = new HashMap();     // Catch: Throwable -> L11
        r4.put("action", "fetch_completed");     // Catch: Throwable -> L11
        zze("on_play_store_bind", r4);     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L11:
        th = move-exception;
        throw th;
    }

    public final void zzb() {
        if (this.zze == false) goto L9;
        zzfwf r0 = this.zzd;
        if (r0 == null) goto L9;
        r0.zza(zzl(), this.zzf);
        zzd("onLMDOverlayCollapse");
        return;
    L9:
        com.google.android.gms.ads.internal.util.zze.zza("LastMileDelivery not connected");
    }

    public final void zzc() {
        if (this.zze == false) goto L18;
        zzfwf r0 = this.zzd;
        if (r0 == null) goto L18;
        zzfwd r1 = zzfwe.zzc();
        zzbeg r2 = zzbep.zzlx;
        if (((Boolean) zzba.zzc().zza(r2)).booleanValue() == true) goto L10;
    L12:
        String r3 = this.zza;
        if (r3 == null) goto L15;
        r1.zzb(r3);
    L16:
        r0.zzb(r1.zzc(), this.zzf);
        return;
    L15:
        zzf("Missing session token and/or appId", "onLMDupdate");
        goto L16
    L10:
        if (TextUtils.isEmpty(this.zzb) == true) goto L12;
        r1.zza(this.zzb);
    L18:
        com.google.android.gms.ads.internal.util.zze.zza("LastMileDelivery not connected");
    }

    @VisibleForTesting
    final void zzd(String r2) {
        zze(r2, new HashMap());
    }

    @VisibleForTesting
    final void zze(final String r3, final Map r4) {
        zzcci.zze.execute(new zzv(this, r3, r4));
    }

    @VisibleForTesting
    final void zzf(String r3, String r4) {
        com.google.android.gms.ads.internal.util.zze.zza(r3);
        if (this.zzc == null) goto L6;
        HashMap r0 = new HashMap();
        r0.put(CrashHianalyticsData.MESSAGE, r3);
        r0.put("action", r4);
        zze("onError", r0);
        return;
    }

    public final void zzg() {
        if (this.zze == false) goto L9;
        zzfwf r0 = this.zzd;
        if (r0 == null) goto L9;
        r0.zzc(zzl(), this.zzf);
        zzd("onLMDOverlayExpand");
        return;
    L9:
        com.google.android.gms.ads.internal.util.zze.zza("LastMileDelivery not connected");
    }

    final /* synthetic */ void zzh(String r2, Map r3) {
        zzchd r0 = this.zzc;
        if (r0 == null) goto L6;
        r0.zzd(r2, r3);
        return;
    }

    @VisibleForTesting
    final void zzi(zzfwr r3) {
        if (TextUtils.isEmpty(r3.zzb()) == true) goto L8;
        zzbeg r0 = zzbep.zzlx;
        if (((Boolean) zzba.zzc().zza(r0)).booleanValue() == true) goto L8;
        this.zza = r3.zzb();
    L8:
        switch(r3.zza()) {
            case 8152: goto L18;
            case 8153: goto L16;
            case 8154: goto L9;
            case 8155: goto L14;
            case 8156: goto L9;
            case 8157: goto L12;
            case 8158: goto L9;
            case 8159: goto L9;
            case 8160: goto L10;
            case 8161: goto L10;
            case 8162: goto L10;
            default: goto L9;
        };
    L9:
        return;
    L10:
        HashMap r1 = new HashMap();
        r1.put("error", String.valueOf(r3.zza()));
        zze("onLMDOverlayFailedToOpen", r1);
        return;
    L12:
        this.zza = null;
        this.zzb = null;
        this.zze = false;
        return;
    L14:
        zzd("onLMDOverlayClose");
        return;
    L16:
        zzd("onLMDOverlayClicked");
        return;
    L18:
        zzd("onLMDOverlayOpened");
    }

    public final void zzj(@Nullable zzchd r2, @Nullable zzfwp r3) {
        if (r2 != null) goto L5;
        zzf("adWebview missing", "onLMDShow");
        return;
    L5:
        this.zzc = r2;
        if (this.zze == false) goto L8;
    L12:
        zzbeg r4 = zzbep.zzlx;
        if (((Boolean) zzba.zzc().zza(r4)).booleanValue() == false) goto L15;
        this.zzb = r3.zzh();
    L15:
        zzm();
        zzfwf r5 = this.zzd;
        if (r5 == null) goto L19;
        r5.zzd(r3, this.zzf);
        return;
    L19:
        return;
    L8:
        if (zzk(r2.getContext()) == true) goto L12;
        zzf("LMDOverlay not bound", "on_play_store_bind");
    }

    public final synchronized boolean zzk(Context r4) {
        monitor-enter(this);
    L20:
        th = move-exception;
        throw th;
    L5:
        if (zzfxj.zza(r4) == true) goto L24;
        monitor-exit(this);
        return false;
    L24:
        this.zzd = zzfwg.zza(r4);     // Catch: NullPointerException -> L10 Throwable -> L20
    L13:
        if (this.zzd != null) goto L17;
        this.zze = false;     // Catch: Throwable -> L20
        monitor-exit(this);
        return false;
    L17:
        zzm();     // Catch: Throwable -> L20
        this.zze = true;     // Catch: Throwable -> L20
        monitor-exit(this);
        return true;
    L10:
        e = move-exception;
        com.google.android.gms.ads.internal.util.zze.zza("Error connecting LMD Overlay service");     // Catch: Throwable -> L20
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "LastMileDeliveryOverlay.bindLastMileDeliveryService");     // Catch: Throwable -> L20
        goto L13
    }
}
