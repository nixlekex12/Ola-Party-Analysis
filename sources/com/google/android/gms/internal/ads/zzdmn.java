package com.google.android.gms.internal.ads;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.annotation.ParametersAreNonnullByDefault;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@ParametersAreNonnullByDefault
public final class zzdmn extends zzbie implements ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, zzdnp {
    private final WeakReference zza;
    private final Map zzb;
    private final Map zzc;
    private final Map zzd;
    private zzdlo zze;
    private zzbao zzf;

    public zzdmn(View r5, HashMap r6, HashMap r7) {
        this.zzb = new HashMap();
        this.zzc = new HashMap();
        this.zzd = new HashMap();
        r5.setOnTouchListener(this);
        r5.setOnClickListener(this);
        com.google.android.gms.ads.internal.zzu.zzx();
        zzccv.zza(r5, this);
        com.google.android.gms.ads.internal.zzu.zzx();
        zzccv.zzb(r5, this);
        this.zza = new WeakReference(r5);
        Iterator r8 = r6.entrySet().iterator();
    L4:
        if (r8.hasNext() == false) goto L12;
        Map.Entry r0 = (Map.Entry) r8.next();
        String r1 = (String) r0.getKey();
        View r2 = (View) r0.getValue();
        if (r2 == null) goto L4;
        this.zzb.put(r1, new WeakReference(r2));
        if ("1098".equals(r1) == true) goto L4;
        if ("3011".equals(r1) == true) goto L4;
        r2.setOnTouchListener(this);
        r2.setClickable(true);
        r2.setOnClickListener(this);
        goto L4
    L12:
        this.zzd.putAll(this.zzb);
        Iterator r9 = r7.entrySet().iterator();
    L14:
        if (r9.hasNext() == false) goto L18;
        Map.Entry r10 = (Map.Entry) r9.next();
        View r3 = (View) r10.getValue();
        if (r3 == null) goto L14;
        this.zzc.put((String) r10.getKey(), new WeakReference(r3));
        r3.setOnTouchListener(this);
        r3.setClickable(false);
        goto L14
    L18:
        this.zzd.putAll(this.zzc);
        this.zzf = new zzbao(r5.getContext(), r5);
    }

    @Override // android.view.View.OnClickListener
    public final synchronized void onClick(View r7) {
        monitor-enter(this);
        zzdlo r0 = this.zze;     // Catch: Throwable -> L10
        if (r0 == null) goto L8;
        r0.zzD(r7, zzf(), zzl(), zzm(), true);     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final synchronized void onGlobalLayout() {
        monitor-enter(this);
        zzdlo r0 = this.zze;     // Catch: Throwable -> L10
        if (r0 == null) goto L8;
        r0.zzB(zzf(), zzl(), zzm(), zzdlo.zzX(zzf()));     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final synchronized void onScrollChanged() {
        monitor-enter(this);
        zzdlo r0 = this.zze;     // Catch: Throwable -> L10
        if (r0 == null) goto L8;
        r0.zzB(zzf(), zzl(), zzm(), zzdlo.zzX(zzf()));     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // android.view.View.OnTouchListener
    public final synchronized boolean onTouch(View r3, MotionEvent r4) {
        monitor-enter(this);
        zzdlo r0 = this.zze;     // Catch: Throwable -> L9
        if (r0 == null) goto L7;
        r0.zzK(r3, r4, zzf());     // Catch: Throwable -> L9
    L7:
        monitor-exit(this);
        return false;
    L9:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzbif
    public final synchronized void zzb(IObjectWrapper r2) {
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L4:
        if (this.zze == null) goto L11;
        Object r3 = ObjectWrapper.unwrap(r2);     // Catch: Throwable -> L13
        if ((r3 instanceof View) == true) goto L8;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Calling NativeAdViewHolderNonagonDelegate.setClickConfirmingView with wrong wrapped object");     // Catch: Throwable -> L13
    L8:
        this.zze.zzM((View) r3);     // Catch: Throwable -> L13
        monitor-exit(this);
        return;
    L11:
        monitor-exit(this);
    }

    @Override // com.google.android.gms.internal.ads.zzbif
    public final synchronized void zzc(IObjectWrapper r2) {
        monitor-enter(this);
        Object r3 = ObjectWrapper.unwrap(r2);     // Catch: Throwable -> L19
        if ((r3 instanceof zzdlo) == true) goto L8;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Not an instance of InternalNativeAd. This is most likely a transient error");     // Catch: Throwable -> L19
        monitor-exit(this);
        return;
    L8:
        zzdlo r0 = this.zze;     // Catch: Throwable -> L19
        if (r0 == null) goto L11;
        r0.zzS(this);     // Catch: Throwable -> L19
    L11:
        zzdlo r4 = (zzdlo) r3;     // Catch: Throwable -> L19
        if (r4.zzT() == false) goto L16;
        this.zze = r4;     // Catch: Throwable -> L19
        r4.zzR(this);     // Catch: Throwable -> L19
        this.zze.zzJ(zzf());     // Catch: Throwable -> L19
        monitor-exit(this);
        return;
    L16:
        com.google.android.gms.ads.internal.util.client.zzm.zzg("Your account must be enabled to use this feature. Talk to your account manager to request this feature for your account.");     // Catch: Throwable -> L19
        monitor-exit(this);
        return;
    L19:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzbif
    public final synchronized void zzd() {
        monitor-enter(this);
        zzdlo r0 = this.zze;     // Catch: Throwable -> L10
        if (r0 == null) goto L8;
        r0.zzS(this);     // Catch: Throwable -> L10
        this.zze = null;     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzdnp
    @Nullable
    public final View zzf() {
        return (View) this.zza.get();
    }

    @Override // com.google.android.gms.internal.ads.zzdnp
    @Nullable
    public final synchronized View zzg(String r2) {
        monitor-enter(this);
        WeakReference r3 = (WeakReference) this.zzd.get(r2);     // Catch: Throwable -> L11
        if (r3 == null) goto L6;
        View r4 = (View) r3.get();     // Catch: Throwable -> L11
        monitor-exit(this);
        return r4;
    L6:
        monitor-exit(this);
        return null;
    L11:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzdnp
    @Nullable
    public final FrameLayout zzh() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzdnp
    public final zzbao zzi() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.ads.zzdnp
    @Nullable
    public final synchronized IObjectWrapper zzj() {
        monitor-enter(this);
        monitor-exit(this);
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzdnp
    public final synchronized String zzk() {
        monitor-enter(this);
        monitor-exit(this);
        return "1007";
    }

    @Override // com.google.android.gms.internal.ads.zzdnp
    public final synchronized Map zzl() {
        monitor-enter(this);
        Map r0 = this.zzd;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzdnp
    public final synchronized Map zzm() {
        monitor-enter(this);
        Map r0 = this.zzb;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzdnp
    @Nullable
    public final synchronized Map zzn() {
        monitor-enter(this);
        Map r0 = this.zzc;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzdnp
    @Nullable
    public final synchronized JSONObject zzo() {
        monitor-enter(this);
        monitor-exit(this);
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzdnp
    @Nullable
    public final synchronized JSONObject zzp() {
        monitor-enter(this);
        zzdlo r0 = this.zze;     // Catch: Throwable -> L11
        if (r0 == null) goto L9;
        JSONObject r1 = r0.zzk(zzf(), zzl(), zzm());     // Catch: Throwable -> L11
        monitor-exit(this);
        return r1;
    L9:
        monitor-exit(this);
        return null;
    L11:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzdnp
    public final synchronized void zzq(String r2, View r3, boolean r4) {
        monitor-enter(this);
        WeakReference r5 = new WeakReference(r3);     // Catch: Throwable -> L13
        this.zzd.put(r2, r5);     // Catch: Throwable -> L13
        if ("1098".equals(r2) == false) goto L6;
    L11:
        monitor-exit(this);
        return;
    L6:
        if ("3011".equals(r2) == true) goto L11;
        this.zzb.put(r2, new WeakReference(r3));     // Catch: Throwable -> L13
        r3.setClickable(true);     // Catch: Throwable -> L13
        r3.setOnClickListener(this);     // Catch: Throwable -> L13
        r3.setOnTouchListener(this);     // Catch: Throwable -> L13
        monitor-exit(this);
        return;
    L13:
        th = move-exception;
        throw th;
    }
}
