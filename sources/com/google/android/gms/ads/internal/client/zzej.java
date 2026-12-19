package com.google.android.gms.ads.internal.client;

import android.content.Context;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.AdInspectorError;
import com.google.android.gms.ads.OnAdInspectorClosedListener;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.ads.initialization.AdapterStatus;
import com.google.android.gms.ads.initialization.InitializationStatus;
import com.google.android.gms.ads.initialization.OnInitializationCompleteListener;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzbeg;
import com.google.android.gms.internal.ads.zzbep;
import com.google.android.gms.internal.ads.zzbgi;
import com.google.android.gms.internal.ads.zzbnn;
import com.google.android.gms.internal.ads.zzbnv;
import com.google.android.gms.internal.ads.zzbnw;
import com.google.android.gms.internal.ads.zzbqx;
import com.google.android.gms.internal.ads.zzbrb;
import com.google.android.gms.internal.ads.zzfyv;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes2.dex */
public final class zzej {
    private static zzej zza;
    private final Object zzb;
    private final ArrayList zzc;
    private boolean zzd;
    private boolean zze;
    private final Object zzf;
    private zzco zzg;

    @Nullable
    private OnAdInspectorClosedListener zzh;

    @NonNull
    private RequestConfiguration zzi;

    private zzej() {
        this.zzb = new Object();
        this.zzd = false;
        this.zze = false;
        this.zzf = new Object();
        this.zzh = null;
        this.zzi = new RequestConfiguration.Builder().build();
        this.zzc = new ArrayList();
    }

    private final void zzA(Context r3) {
        if (this.zzg != null) goto L6;
        this.zzg = (zzco) new zzaq(zzay.zza(), r3).zzd(r3, false);
        return;
    }

    private final void zzB(@NonNull RequestConfiguration r3) {
        this.zzg.zzu(new zzff(r3));     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Unable to set request configuration parcel.", e);
    }

    static /* bridge */ /* synthetic */ OnAdInspectorClosedListener zzb(zzej r0) {
        return r0.zzh;
    }

    static /* bridge */ /* synthetic */ InitializationStatus zzd(List r0) {
        return zzy(r0);
    }

    public static zzej zzf() {
        monitor-enter(zzej.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (zza != null) goto L7;
        zza = new zzej();     // Catch: Throwable -> L10
    L7:
        zzej r1 = zza;     // Catch: Throwable -> L10
        monitor-exit(zzej.class);     // Catch: Throwable -> L10
        return r1;
    }

    static /* bridge */ /* synthetic */ Object zzg(zzej r0) {
        return r0.zzb;
    }

    static /* bridge */ /* synthetic */ ArrayList zzi(zzej r0) {
        return r0.zzc;
    }

    static /* bridge */ /* synthetic */ void zzj(zzej r0, boolean r1) {
        r0.zze = true;
    }

    static /* bridge */ /* synthetic */ void zzk(zzej r0, boolean r1) {
        r0.zzd = false;
    }

    private static InitializationStatus zzy(List r6) {
        HashMap r0 = new HashMap();
        Iterator r7 = r6.iterator();
    L4:
        if (r7.hasNext() == false) goto L11;
        zzbnn r1 = (zzbnn) r7.next();
        String r2 = r1.zza;
        if (r1.zzb == false) goto L8;
        AdapterStatus.State r4 = AdapterStatus.State.READY;
    L9:
        r0.put(r2, new zzbnv(r4, r1.zzd, r1.zzc));
        goto L4
    L8:
        r4 = AdapterStatus.State.NOT_READY;
        goto L9
    L11:
        return new zzbnw(r0);
    }

    private final void zzz(Context r2, @Nullable String r3) {
        zzbqx.zza().zzb(r2, null);     // Catch: RemoteException -> L4
        this.zzg.zzk();     // Catch: RemoteException -> L4
        this.zzg.zzl(null, ObjectWrapper.wrap(null));     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("MobileAdsSettingManager initialization failed", e);
    }

    public final float zza() {
        Object r0 = this.zzf;
        monitor-enter(r0);
        zzco r1 = this.zzg;     // Catch: Throwable -> L14
        float r2 = 1.0f;
        if (r1 != null) goto L17;
        monitor-exit(r0);     // Catch: Throwable -> L14
        return 1.0f;
    L17:
        r2 = r1.zze();     // Catch: RemoteException -> L10 Throwable -> L14
    L12:
        monitor-exit(r0);     // Catch: Throwable -> L14
        return r2;
    L10:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Unable to get app volume.", e);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    }

    @NonNull
    public final RequestConfiguration zzc() {
        return this.zzi;
    }

    public final InitializationStatus zze() {
        Object r0 = this.zzf;
        monitor-enter(r0);
    L15:
        th = move-exception;
        throw th;
    L5:
        if (this.zzg == null) goto L7;
        boolean r1 = true;
    L8:
        Preconditions.checkState(r1, "MobileAds.initialize() must be called prior to getting initialization status.");     // Catch: Throwable -> L15
        InitializationStatus r2 = zzy(this.zzg.zzg());     // Catch: RemoteException -> L12 Throwable -> L15
        monitor-exit(r0);     // Catch: Throwable -> L15
        return r2;
    L12:
        com.google.android.gms.ads.internal.util.client.zzm.zzg("Unable to get Initialization status.");     // Catch: Throwable -> L15
        return new zzeb(this);
    L7:
        r1 = false;
        goto L8
    }

    public final String zzh() {
        Object r0 = this.zzf;
        monitor-enter(r0);
    L16:
        th = move-exception;
        throw th;
    L5:
        if (this.zzg == null) goto L7;
        boolean r1 = true;
    L8:
        Preconditions.checkState(r1, "MobileAds.initialize() must be called prior to getting version string.");     // Catch: Throwable -> L16
        String r2 = zzfyv.zzc(this.zzg.zzf());     // Catch: RemoteException -> L12 Throwable -> L16
        monitor-exit(r0);     // Catch: Throwable -> L16
        return r2;
    L12:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Unable to get internal version.", e);     // Catch: Throwable -> L16
        return "";
    L7:
        r1 = false;
        goto L8
    }

    public final void zzl(Context r2) {
        Object r0 = this.zzf;
        monitor-enter(r0);
        zzA(r2);     // Catch: Throwable -> L10
        this.zzg.zzi();     // Catch: RemoteException -> L7 Throwable -> L10
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    L7:
        com.google.android.gms.ads.internal.util.client.zzm.zzg("Unable to disable mediation adapter initialization.");     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zzm(final Context r3, @Nullable String r4, @Nullable OnInitializationCompleteListener r5) {
        Object r6 = this.zzb;
        monitor-enter(r6);
    L51:
        th = move-exception;
        throw th;
    L5:
        if (this.zzd == false) goto L11;
        if (r5 == null) goto L8;
        this.zzc.add(r5);     // Catch: Throwable -> L51
    L8:
        monitor-exit(r6);     // Catch: Throwable -> L51
        return;
    L11:
        if (this.zze == false) goto L16;
        if (r5 == null) goto L14;
        r5.onInitializationComplete(zze());     // Catch: Throwable -> L51
    L14:
        monitor-exit(r6);     // Catch: Throwable -> L51
        return;
    L16:
        this.zzd = true;     // Catch: Throwable -> L51
        if (r5 == null) goto L19;
        this.zzc.add(r5);     // Catch: Throwable -> L51
    L19:
        monitor-exit(r6);     // Catch: Throwable -> L51
        if (r3 == null) goto L50;
        Object r7 = this.zzf;
        monitor-enter(r7);
        zzeh r8 = null;
        Object[] r9 = 0;
        Object[] r10 = 0;
        zzA(r3);     // Catch: Throwable -> L30 RemoteException -> L32
        this.zzg.zzs(new zzei(this, r8));     // Catch: Throwable -> L30 RemoteException -> L32
        this.zzg.zzo(new zzbrb());     // Catch: Throwable -> L30 RemoteException -> L32
        if (this.zzi.getTagForChildDirectedTreatment() == (-1)) goto L27;
    L28:
        zzB(this.zzi);     // Catch: Throwable -> L30 RemoteException -> L32
    L34:
        zzbep.zza(r3);     // Catch: Throwable -> L30
        if (((Boolean) zzbgi.zza.zze()).booleanValue() == false) goto L40;
        zzbeg r0 = zzbep.zzlf;     // Catch: Throwable -> L30
        if (((Boolean) zzba.zzc().zza(r0)).booleanValue() == false) goto L40;
        com.google.android.gms.ads.internal.util.client.zzm.zze("Initializing on bg thread");     // Catch: Throwable -> L30
        ThreadPoolExecutor r1 = com.google.android.gms.ads.internal.util.client.zzb.zza;     // Catch: Throwable -> L30
        final Object[] r11 = r10 == true ? 1 : 0;
        r1.execute(new zzec(this, r3, r11));     // Catch: Throwable -> L30
    L45:
        monitor-exit(r7);     // Catch: Throwable -> L30
        return;
    L40:
        if (((Boolean) zzbgi.zzb.zze()).booleanValue() == false) goto L44;
        zzbeg r2 = zzbep.zzlf;     // Catch: Throwable -> L30
        if (((Boolean) zzba.zzc().zza(r2)).booleanValue() == false) goto L44;
        ExecutorService r12 = com.google.android.gms.ads.internal.util.client.zzb.zzb;     // Catch: Throwable -> L30
        final Object[] r13 = r9 == true ? 1 : 0;
        r12.execute(new zzed(this, r3, r13));     // Catch: Throwable -> L30
    L44:
        com.google.android.gms.ads.internal.util.client.zzm.zze("Initializing on calling thread");     // Catch: Throwable -> L30
        zzz(r3, null);     // Catch: Throwable -> L30
        goto L45
    L27:
        if (this.zzi.getTagForUnderAgeOfConsent() == (-1)) goto L34;
    L32:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("MobileAdsSettingManager initialization failed", e);     // Catch: Throwable -> L30
    L30:
        th = move-exception;
        throw th;
    L50:
        throw new IllegalArgumentException("Context cannot be null.");
    }

    final /* synthetic */ void zzn(Context r2, String r3) {
        Object r4 = this.zzf;
        monitor-enter(r4);
        zzz(r2, null);     // Catch: Throwable -> L8
        monitor-exit(r4);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    final /* synthetic */ void zzo(Context r2, String r3) {
        Object r4 = this.zzf;
        monitor-enter(r4);
        zzz(r2, null);     // Catch: Throwable -> L8
        monitor-exit(r4);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public final void zzp(Context r5, OnAdInspectorClosedListener r6) {
        Object r0 = this.zzf;
        monitor-enter(r0);
        zzA(r5);     // Catch: Throwable -> L12
        this.zzh = r6;     // Catch: Throwable -> L12
        this.zzg.zzm(new zzeg(null));     // Catch: RemoteException -> L7 Throwable -> L12
    L10:
        monitor-exit(r0);     // Catch: Throwable -> L12
        return;
    L7:
        com.google.android.gms.ads.internal.util.client.zzm.zzg("Unable to open the ad inspector.");     // Catch: Throwable -> L12
        if (r6 == null) goto L10;
        r6.onAdInspectorClosed(new AdInspectorError(0, "Ad inspector had an internal error.", "com.google.android.gms.ads"));     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    }

    public final void zzq(Context r4, String r5) {
        Object r0 = this.zzf;
        monitor-enter(r0);
    L15:
        th = move-exception;
        throw th;
    L5:
        if (this.zzg == null) goto L7;
        boolean r1 = true;
    L8:
        Preconditions.checkState(r1, "MobileAds.initialize() must be called prior to opening debug menu.");     // Catch: Throwable -> L15
        this.zzg.zzn(ObjectWrapper.wrap(r4), r5);     // Catch: RemoteException -> L11 Throwable -> L15
    L13:
        monitor-exit(r0);     // Catch: Throwable -> L15
        return;
    L11:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Unable to open debug menu.", e);     // Catch: Throwable -> L15
        goto L13
    L7:
        r1 = false;
        goto L8
    }

    public final void zzr(Class r3) {
        Object r0 = this.zzf;
        monitor-enter(r0);
        this.zzg.zzh(r3.getCanonicalName());     // Catch: Throwable -> L6 RemoteException -> L8
    L10:
        monitor-exit(r0);     // Catch: Throwable -> L6
        return;
    L8:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Unable to register RtbAdapter", e);     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        throw th;
    }

    public final void zzs(boolean r4) {
        Object r0 = this.zzf;
        monitor-enter(r0);
    L15:
        th = move-exception;
        throw th;
    L5:
        if (this.zzg == null) goto L7;
        boolean r1 = true;
    L8:
        Preconditions.checkState(r1, "MobileAds.initialize() must be called prior to setting app muted state.");     // Catch: Throwable -> L15
        this.zzg.zzp(r4);     // Catch: RemoteException -> L11 Throwable -> L15
    L13:
        monitor-exit(r0);     // Catch: Throwable -> L15
        return;
    L11:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Unable to set app mute state.", e);     // Catch: Throwable -> L15
        goto L13
    L7:
        r1 = false;
        goto L8
    }

    public final void zzt(float r5) {
        boolean r0 = true;
        if (r5 >= 0.0f) goto L5;
    L7:
        boolean r2 = false;
    L8:
        Preconditions.checkArgument(r2, "The app volume must be a value between 0 and 1 inclusive.");
        Object r3 = this.zzf;
        monitor-enter(r3);
    L21:
        th = move-exception;
        throw th;
    L11:
        if (this.zzg != null) goto L14;
        r0 = false;
    L14:
        Preconditions.checkState(r0, "MobileAds.initialize() must be called prior to setting the app volume.");     // Catch: Throwable -> L21
        this.zzg.zzq(r5);     // Catch: RemoteException -> L17 Throwable -> L21
    L19:
        monitor-exit(r3);     // Catch: Throwable -> L21
        return;
    L17:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Unable to set app volume.", e);     // Catch: Throwable -> L21
        goto L19
    L5:
        if (r5 > 1.0f) goto L7;
        r2 = true;
        goto L8
    }

    public final void zzu(String r4) {
        Object r0 = this.zzf;
        monitor-enter(r0);
    L15:
        th = move-exception;
        throw th;
    L5:
        if (this.zzg == null) goto L7;
        boolean r1 = true;
    L8:
        Preconditions.checkState(r1, "MobileAds.initialize() must be called prior to setting the plugin.");     // Catch: Throwable -> L15
        this.zzg.zzt(r4);     // Catch: RemoteException -> L11 Throwable -> L15
    L13:
        monitor-exit(r0);     // Catch: Throwable -> L15
        return;
    L11:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Unable to set plugin.", e);     // Catch: Throwable -> L15
        goto L13
    L7:
        r1 = false;
        goto L8
    }

    public final void zzv(@NonNull RequestConfiguration r5) {
        if (r5 == null) goto L4;
        boolean r0 = true;
    L5:
        Preconditions.checkArgument(r0, "Null passed to setRequestConfiguration.");
        Object r1 = this.zzf;
        monitor-enter(r1);
        RequestConfiguration r2 = this.zzi;     // Catch: Throwable -> L18
        this.zzi = r5;     // Catch: Throwable -> L18
        if (this.zzg != null) goto L12;
        monitor-exit(r1);     // Catch: Throwable -> L18
        return;
    L12:
        if (r2.getTagForChildDirectedTreatment() == r5.getTagForChildDirectedTreatment()) goto L14;
    L15:
        zzB(r5);     // Catch: Throwable -> L18
    L16:
        monitor-exit(r1);     // Catch: Throwable -> L18
        return;
    L14:
        if (r2.getTagForUnderAgeOfConsent() == r5.getTagForUnderAgeOfConsent()) goto L16;
    L18:
        th = move-exception;
        throw th;
    L4:
        r0 = false;
        goto L5
    }

    public final boolean zzw() {
        Object r0 = this.zzf;
        monitor-enter(r0);
        zzco r1 = this.zzg;     // Catch: Throwable -> L14
        boolean r2 = false;
        if (r1 != null) goto L17;
        monitor-exit(r0);     // Catch: Throwable -> L14
        return false;
    L17:
        r2 = r1.zzv();     // Catch: RemoteException -> L10 Throwable -> L14
    L12:
        monitor-exit(r0);     // Catch: Throwable -> L14
        return r2;
    L10:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Unable to get app mute state.", e);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    }

    public final boolean zzx(boolean r6) {
        Object r0 = this.zzf;
        monitor-enter(r0);
    L19:
        th = move-exception;
        throw th;
    L5:
        if (this.zzg == null) goto L7;
        boolean r1 = true;
    L8:
        Preconditions.checkState(r1, "MobileAds.initialize() must be called prior to enable/disable the publisher first-party ID.");     // Catch: Throwable -> L19
        this.zzg.zzj(r6);     // Catch: RemoteException -> L12 Throwable -> L19
        monitor-exit(r0);     // Catch: Throwable -> L19
        return true;
    L12:
        e = move-exception;
        if (r6 == false) goto L15;
        String r7 = "enable";
    L16:
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Unable to " + r7 + " the publisher first-party ID.", e);     // Catch: Throwable -> L19
        return false;
    L15:
        r7 = "disable";
        goto L16
    L7:
        r1 = false;
        goto L8
    }
}
