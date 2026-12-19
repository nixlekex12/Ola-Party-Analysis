package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdyl implements com.google.android.gms.ads.internal.overlay.zzp, zzcit {
    private final Context zza;
    private final VersionInfoParcel zzb;
    private zzdya zzc;
    private zzchd zzd;
    private boolean zze;
    private boolean zzf;
    private long zzg;

    @Nullable
    private com.google.android.gms.ads.internal.client.zzda zzh;
    private boolean zzi;

    zzdyl(Context r1, VersionInfoParcel r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    private final synchronized boolean zzl(com.google.android.gms.ads.internal.client.zzda r9) {
        monitor-enter(this);
        zzbeg r0 = zzbep.zziU;     // Catch: Throwable -> L31
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L10;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Ad inspector had an internal error.");     // Catch: Throwable -> L31
        r9.zze(zzfiq.zzd(16, null, null));     // Catch: RemoteException -> L34 Throwable -> L31
    L7:
        monitor-exit(this);
        return false;
    L10:
        if (this.zzc != null) goto L16;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Ad inspector had an internal error.");     // Catch: Throwable -> L31
        com.google.android.gms.ads.internal.zzu.zzo().zzw(new NullPointerException("InspectorManager null"), "InspectorUi.shouldOpenUi");     // Catch: RemoteException -> L35 Throwable -> L31
        r9.zze(zzfiq.zzd(16, null, null));     // Catch: RemoteException -> L35 Throwable -> L31
    L13:
        monitor-exit(this);
        return false;
    L16:
        if (this.zze == false) goto L18;
    L26:
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Ad inspector cannot be opened because it is already open.");     // Catch: Throwable -> L31
        r9.zze(zzfiq.zzd(19, null, null));     // Catch: RemoteException -> L36 Throwable -> L31
    L29:
        monitor-exit(this);
        return false;
    L18:
        if (this.zzf == true) goto L26;
        long r1 = com.google.android.gms.ads.internal.zzu.zzB().currentTimeMillis();     // Catch: Throwable -> L31
        long r4 = this.zzg;     // Catch: Throwable -> L31
        zzbeg r6 = zzbep.zziX;     // Catch: Throwable -> L31
        if (r1 < (r4 + ((long) ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r6)).intValue()))) goto L26;
        monitor-exit(this);
        return true;
    L31:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzcit
    public final synchronized void zza(boolean r5, int r6, String r7, String r8) {
        monitor-enter(this);
        if (r5 == false) goto L8;
        com.google.android.gms.ads.internal.util.zze.zza("Ad inspector loaded.");     // Catch: Throwable -> L18
        this.zze = true;     // Catch: Throwable -> L18
        zzk("");     // Catch: Throwable -> L18
        monitor-exit(this);
        return;
    L8:
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Ad inspector failed to load.");     // Catch: Throwable -> L18
        com.google.android.gms.ads.internal.zzu.zzo().zzw(new Exception("Failed to load UI. Error code: " + r6 + ", Description: " + r7 + ", Failing URL: " + r8), "InspectorUi.onAdWebViewFinishedLoading 0");     // Catch: RemoteException -> L13 Throwable -> L18
        com.google.android.gms.ads.internal.client.zzda r9 = this.zzh;     // Catch: RemoteException -> L13 Throwable -> L18
        if (r9 == null) goto L15;
        r9.zze(zzfiq.zzd(17, null, null));     // Catch: RemoteException -> L13 Throwable -> L18
    L15:
        this.zzi = true;     // Catch: Throwable -> L18
        this.zzd.destroy();     // Catch: Throwable -> L18
        monitor-exit(this);
        return;
    L13:
        e = move-exception;
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "InspectorUi.onAdWebViewFinishedLoading 1");     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzp
    public final void zzdH() {
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzp
    public final void zzdk() {
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzp
    public final void zzdq() {
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzp
    public final synchronized void zzdr() {
        monitor-enter(this);
        this.zzf = true;     // Catch: Throwable -> L7
        zzk("");     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzp
    public final void zzdt() {
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzp
    public final synchronized void zzdu(int r4) {
        monitor-enter(this);
        this.zzd.destroy();     // Catch: Throwable -> L12
        if (this.zzi == true) goto L9;
        com.google.android.gms.ads.internal.util.zze.zza("Inspector closed.");     // Catch: Throwable -> L12
        com.google.android.gms.ads.internal.client.zzda r5 = this.zzh;     // Catch: Throwable -> L12
        if (r5 == null) goto L9;
        r5.zze(null);     // Catch: RemoteException -> L15 Throwable -> L12
    L9:
        this.zzf = false;     // Catch: Throwable -> L12
        this.zze = false;     // Catch: Throwable -> L12
        this.zzg = 0;     // Catch: Throwable -> L12
        this.zzi = false;     // Catch: Throwable -> L12
        this.zzh = null;     // Catch: Throwable -> L12
        monitor-exit(this);
        return;
    L12:
        th = move-exception;
        throw th;
    }

    @Nullable
    public final Activity zzg() {
        zzchd r0 = this.zzd;
        if (r0 != null) goto L5;
        return null;
    L5:
        if (r0.zzaE() == false) goto L8;
        return null;
    L8:
        return this.zzd.zzi();
    }

    public final void zzh(zzdya r1) {
        this.zzc = r1;
    }

    final /* synthetic */ void zzi(String r3) {
        JSONObject r0 = this.zzc.zze();
        if (TextUtils.isEmpty(r3) == false) goto L8;
    L5:
        this.zzd.zzb("window.inspectorInfo", r0.toString());
        return;
    L8:
        r0.put("redirectUrl", r3);     // Catch: JSONException -> L7
        goto L5
    }

    public final synchronized void zzj(com.google.android.gms.ads.internal.client.zzda r26, zzbmj r27, zzbmc r28, zzblq r29) {
        monitor-enter(this);
    L32:
        th = move-exception;
        throw th;
    L5:
        if (zzl(r26) == true) goto L35;
        monitor-exit(this);
        return;
    L35:
        com.google.android.gms.ads.internal.zzu.zzz();     // Catch: zzchp -> L23 Throwable -> L32
        Context r5 = this.zza;     // Catch: zzchp -> L23 Throwable -> L32
        VersionInfoParcel r12 = this.zzb;     // Catch: zzchp -> L23 Throwable -> L32
        zzchd r0 = zzchq.zza(r5, zzcix.zza(), "", false, false, null, null, r12, null, null, null, zzbdm.zza(), null, null, null, null);     // Catch: zzchp -> L23 Throwable -> L32
        this.zzd = r0;     // Catch: zzchp -> L23 Throwable -> L32
        zzciv r1 = r0.zzN();     // Catch: Throwable -> L32
        if (r1 != null) goto L20;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Failed to obtain a web view for the ad inspector");     // Catch: Throwable -> L32
        com.google.android.gms.ads.internal.zzu.zzo().zzw(new NullPointerException("Failed to obtain a web view for the ad inspector"), "InspectorUi.openInspector 2");     // Catch: RemoteException -> L16 Throwable -> L32
        r26.zze(zzfiq.zzd(17, "Failed to obtain a web view for the ad inspector", null));     // Catch: RemoteException -> L16 Throwable -> L32
        monitor-exit(this);
        return;
    L16:
        e = move-exception;
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "InspectorUi.openInspector 3");     // Catch: Throwable -> L32
        return;
    L20:
        this.zzh = r26;     // Catch: Throwable -> L32
        r1.zzR(null, null, null, null, null, false, null, null, null, null, null, null, null, r27, null, new zzbmi(this.zza), r28, r29, null);     // Catch: Throwable -> L32
        r1.zzB(this);     // Catch: Throwable -> L32
        zzchd r2 = this.zzd;     // Catch: Throwable -> L32
        zzbeg r3 = zzbep.zziV;     // Catch: Throwable -> L32
        r2.loadUrl((String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r3));     // Catch: Throwable -> L32
        com.google.android.gms.ads.internal.zzu.zzi();     // Catch: Throwable -> L32
        com.google.android.gms.ads.internal.overlay.zzn.zza(this.zza, new AdOverlayInfoParcel(this, this.zzd, 1, this.zzb), true);     // Catch: Throwable -> L32
        this.zzg = com.google.android.gms.ads.internal.zzu.zzB().currentTimeMillis();     // Catch: Throwable -> L32
        monitor-exit(this);
        return;
    L23:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("Failed to obtain a web view for the ad inspector", e);     // Catch: Throwable -> L32
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "InspectorUi.openInspector 0");     // Catch: RemoteException -> L28 Throwable -> L32
        r26.zze(zzfiq.zzd(17, "Failed to obtain a web view for the ad inspector", null));     // Catch: RemoteException -> L28 Throwable -> L32
    L27:
        return;
    L28:
        e = move-exception;
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "InspectorUi.openInspector 1");     // Catch: Throwable -> L32
    }

    public final synchronized void zzk(final String r3) {
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L4:
        if (this.zze == true) goto L6;
    L11:
        monitor-exit(this);
        return;
    L6:
        if (this.zzf == false) goto L11;
        zzcci.zze.execute(new zzdyk(this, r3));     // Catch: Throwable -> L13
        monitor-exit(this);
    }
}
