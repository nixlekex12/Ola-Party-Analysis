package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.Application;
import android.app.KeyguardManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.PowerManager;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbao implements View.OnAttachStateChangeListener, ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, Application.ActivityLifecycleCallbacks {
    private static final long zzc = 0;

    @Nullable
    @VisibleForTesting
    BroadcastReceiver zza;
    final WeakReference zzb;
    private final Context zzd;
    private Application zze;
    private final WindowManager zzf;
    private final PowerManager zzg;
    private final KeyguardManager zzh;
    private WeakReference zzi;
    private zzbba zzj;
    private final com.google.android.gms.ads.internal.util.zzcb zzk;
    private boolean zzl;
    private int zzm;
    private final HashSet zzn;
    private final DisplayMetrics zzo;
    private final Rect zzp;

    static {
        zzbeg r0 = zzbep.zzbn;
        zzc = ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).longValue();
    }

    public zzbao(Context r4, View r5) {
        this.zzk = new com.google.android.gms.ads.internal.util.zzcb(zzc);
        this.zzl = false;
        this.zzm = -1;
        this.zzn = new HashSet();
        Context r0 = r4.getApplicationContext();
        this.zzd = r0;
        WindowManager r1 = (WindowManager) r4.getSystemService("window");
        this.zzf = r1;
        this.zzg = (PowerManager) r0.getSystemService("power");
        this.zzh = (KeyguardManager) r4.getSystemService("keyguard");
        if ((r0 instanceof Application) == false) goto L5;
        Application r2 = (Application) r0;
        this.zze = r2;
        this.zzj = new zzbba(r2, this);
    L5:
        this.zzo = r4.getResources().getDisplayMetrics();
        Rect r6 = new Rect();
        this.zzp = r6;
        r6.right = r1.getDefaultDisplay().getWidth();
        r6.bottom = r1.getDefaultDisplay().getHeight();
        WeakReference r7 = this.zzb;
        if (r7 == null) goto L8;
        View r8 = (View) r7.get();
    L9:
        if (r8 == null) goto L11;
        r8.removeOnAttachStateChangeListener(this);
        zzm(r8);
    L11:
        this.zzb = new WeakReference(r5);
        if (r5 != null) goto L14;
        return;
    L14:
        if (r5.isAttachedToWindow() == false) goto L16;
        zzl(r5);
    L16:
        r5.addOnAttachStateChangeListener(this);
        return;
    L8:
        r8 = null;
        goto L9
    }

    static /* bridge */ /* synthetic */ void zzb(zzbao r0, int r1) {
        r0.zzj(3);
    }

    private final int zzh(int r2) {
        return (int) (r2 / this.zzo.density);
    }

    private final void zzi(Activity r2, int r3) {
        if (this.zzb == null) goto L18;
        Window r4 = r2.getWindow();
        if (r4 == null) goto L14;
        WeakReference r0 = this.zzb;
        View r5 = r4.peekDecorView();
        View r1 = (View) r0.get();
        if (r1 == null) goto L15;
        if (r5 != null) goto L11;
        return;
    L11:
        if (r1.getRootView() != r5.getRootView()) goto L17;
        this.zzm = r3;
        return;
    L17:
        return;
    L15:
        return;
    L14:
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void zzj(int r35) {
        if (this.zzn.isEmpty() == true) goto L123;
        WeakReference r0 = this.zzb;
        if (r0 == null) goto L120;
        View r3 = (View) r0.get();
        Rect r4 = new Rect();
        Rect r5 = new Rect();
        Rect r6 = new Rect();
        Rect r7 = new Rect();
        int[] r8 = new int[2];
        int[] r9 = new int[2];
        if (r3 == null) goto L19;
        boolean r13 = r3.getGlobalVisibleRect(r5);
        boolean r14 = r3.getLocalVisibleRect(r6);
        r3.getHitRect(r7);
        r3.getLocationOnScreen(r8);     // Catch: Exception -> L12
        r3.getLocationInWindow(r9);     // Catch: Exception -> L12
    L15:
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzeR)).booleanValue() == false) goto L17;
        r4.left = r9[0];
        int r1 = r9[1];
    L18:
        r4.top = r1;
        r4.right = r4.left + r3.getWidth();
        r4.bottom = r4.top + r3.getHeight();
        View r10 = r3;
    L21:
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzbq)).booleanValue() == false) goto L35;
        if (r10 == null) goto L35;
        List r2 = new ArrayList();     // Catch: Exception -> L33
        ViewParent r11 = r10.getParent();     // Catch: Exception -> L33
    L24:
        if ((r11 instanceof View) == false) goto L36;
        View r15 = (View) r11;     // Catch: Exception -> L33
        Rect r12 = new Rect();     // Catch: Exception -> L33
        if (r15.isScrollContainer() == true) goto L29;
    L31:
        r11 = r11.getParent();     // Catch: Exception -> L33
        goto L24
    L29:
        if (r15.getGlobalVisibleRect(r12) == false) goto L31;
        r2.add(zza(r12));     // Catch: Exception -> L33
    L36:
        List r33 = r2;
        if (r10 == null) goto L39;
        int r16 = r10.getWindowVisibility();
    L40:
        int r17 = this.zzm;
        if (r17 == (-1)) goto L43;
        r16 = r17;
    L43:
        com.google.android.gms.ads.internal.zzu.zzp();
        long r28 = com.google.android.gms.ads.internal.util.zzt.zzw(r10);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzkC)).booleanValue() == false) goto L54;
        if (r3 == null) goto L65;
        PowerManager r18 = this.zzg;
        KeyguardManager r19 = this.zzh;
        com.google.android.gms.ads.internal.zzu.zzp();
        if (com.google.android.gms.ads.internal.util.zzt.zzS(r10, r18, r19) == false) goto L65;
        if (r13 == false) goto L64;
        if (r14 == true) goto L51;
    L63:
        boolean r20 = 0;
        r13 = true;
        r14 = false;
    L67:
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzkH)).booleanValue() == false) goto L87;
        PowerManager r110 = this.zzg;
        KeyguardManager r111 = this.zzh;
        com.google.android.gms.ads.internal.zzu.zzp();
        if (true == com.google.android.gms.ads.internal.util.zzt.zzS(r10, r110, r111)) goto L71;
        int r112 = 0;
    L72:
        if (true == r13) goto L74;
        int r113 = 0;
    L75:
        if (true == r14) goto L77;
        int r114 = 0;
    L78:
        if (r16 != 0) goto L80;
        int r21 = TJ.FLAG_FORCESSE3;
    L82:
        if (r28 < ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzkF)).intValue()) goto L84;
        int r22 = 32;
    L85:
        com.google.android.gms.ads.internal.zzu.zzp();
        com.google.android.gms.ads.internal.util.zzt.zzJ(r10, (r22 | (r21 | ((r112 | r113) | r114))) | r20, null);
        goto L87
    L84:
        r22 = 0;
        goto L85
    L80:
        r21 = 0;
        goto L82
    L77:
        r114 = 16;
        goto L78
    L74:
        r113 = 8;
        goto L75
    L71:
        r112 = 64;
    L87:
        if (r35 == 1) goto L89;
    L92:
        if (r20 != 0) goto L99;
        if (this.zzl == true) goto L99;
        if (r35 != 1) goto L99;
        return;
    L99:
        long r115 = com.google.android.gms.ads.internal.zzu.zzB().elapsedRealtime();
        boolean r116 = this.zzg.isScreenOn();
        if (r10 != null) goto L102;
    L104:
        boolean r23 = false;
    L105:
        if (r10 == null) goto L107;
        int r24 = r10.getWindowVisibility();
    L108:
        zzbam r25 = new zzbam(r115, r116, r23, r24, zza(this.zzp), zza(r4), zza(r5), r13, zza(r6), r14, r28, zza(r7), this.zzo.density, r20, r33);
        Iterator r26 = this.zzn.iterator();
    L110:
        if (r26.hasNext() == false) goto L112;
        ((zzban) r26.next()).zzdp(r25);
        goto L110
    L112:
        this.zzl = r20;
        return;
    L107:
        r24 = 8;
        goto L108
    L102:
        if (r10.isAttachedToWindow() == false) goto L104;
        r23 = true;
        goto L105
    L89:
        if (this.zzk.zzb() == true) goto L92;
        if (r20 != this.zzl) goto L92;
        return;
    L51:
        if (r28 < ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzkF)).intValue()) goto L61;
        if (r16 != 0) goto L61;
    L60:
        boolean r27 = true;
        r16 = 0;
    L62:
        r13 = true;
        r14 = true;
        r20 = r27;
    L61:
        r27 = false;
    L64:
        r20 = 0;
        r13 = false;
    L65:
        r20 = 0;
        goto L67
    L54:
        if (r3 == null) goto L65;
        PowerManager r29 = this.zzg;
        KeyguardManager r117 = this.zzh;
        com.google.android.gms.ads.internal.zzu.zzp();
        if (com.google.android.gms.ads.internal.util.zzt.zzS(r10, r29, r117) == false) goto L65;
        if (r13 == false) goto L64;
        if (r14 == false) goto L63;
        if (r16 != 0) goto L61;
    L39:
        r16 = 8;
    L33:
        e = move-exception;
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "PositionWatcher.getParentScrollViewRects");
    L35:
        r2 = Collections.emptyList();
        goto L36
    L17:
        r4.left = r8[0];
        r1 = r8[1];
    L12:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Failure getting view location.", e);
        goto L15
    L19:
        r10 = null;
        r13 = false;
        r14 = false;
        goto L21
    L120:
        return;
    }

    private final void zzk() {
        com.google.android.gms.ads.internal.util.zzt.zza.post(new zzbak(this));
    }

    private final void zzl(View r4) {
        ViewTreeObserver r5 = r4.getViewTreeObserver();
        if (r5.isAlive() == false) goto L6;
        this.zzi = new WeakReference(r5);
        r5.addOnScrollChangedListener(this);
        r5.addOnGlobalLayoutListener(this);
    L6:
        if (this.zza != null) goto L8;
        IntentFilter r6 = new IntentFilter();
        r6.addAction("android.intent.action.SCREEN_ON");
        r6.addAction("android.intent.action.SCREEN_OFF");
        r6.addAction("android.intent.action.USER_PRESENT");
        this.zza = new zzbal(this);
        Context r0 = this.zzd;
        com.google.android.gms.ads.internal.zzu.zzv().zzc(r0, this.zza, r6);
    L8:
        Application r7 = this.zze;
        if (r7 == null) goto L17;
        r7.registerActivityLifecycleCallbacks(this.zzj);     // Catch: Exception -> L12
        return;
    L12:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Error registering activity lifecycle callbacks.", e);
        return;
    }

    private final void zzm(View r4) {
        WeakReference r1 = this.zzi;     // Catch: Exception -> L12
        if (r1 == null) goto L40;
        ViewTreeObserver r2 = (ViewTreeObserver) r1.get();     // Catch: Exception -> L12
        if (r2 != null) goto L8;
    L10:
        this.zzi = null;     // Catch: Exception -> L12
        goto L40
    L8:
        if (r2.isAlive() == false) goto L10;
        r2.removeOnScrollChangedListener(this);     // Catch: Exception -> L12
        r2.removeGlobalOnLayoutListener(this);     // Catch: Exception -> L12
    L40:
        ViewTreeObserver r5 = r4.getViewTreeObserver();     // Catch: Exception -> L18
        if (r5.isAlive() == false) goto L21;
        r5.removeOnScrollChangedListener(this);     // Catch: Exception -> L18
        r5.removeGlobalOnLayoutListener(this);     // Catch: Exception -> L18
    L21:
        if (this.zza != null) goto L42;
    L29:
        Application r6 = this.zze;
        if (r6 == null) goto L44;
        r6.unregisterActivityLifecycleCallbacks(this.zzj);     // Catch: Exception -> L33
        return;
    L33:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Error registering activity lifecycle callbacks.", e);
        return;
    L44:
        return;
    L42:
        com.google.android.gms.ads.internal.zzu.zzv().zzd(this.zzd, this.zza);     // Catch: Exception -> L24 IllegalStateException -> L26
    L28:
        this.zza = null;
        goto L29
    L26:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Failed trying to unregister the receiver", e);
    L24:
        e = move-exception;
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "ActiveViewUnit.stopScreenStatusMonitoring");
    L18:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Error while unregistering listeners from the ViewTreeObserver.", e);
    L12:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Error while unregistering listeners from the last ViewTreeObserver.", e);
        goto L40
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity r1, Bundle r2) {
        zzi(r1, 0);
        zzj(3);
        zzk();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity r1) {
        zzj(3);
        zzk();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity r2) {
        zzi(r2, 4);
        zzj(3);
        zzk();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity r2) {
        zzi(r2, 0);
        zzj(3);
        zzk();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity r1, Bundle r2) {
        zzj(3);
        zzk();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity r2) {
        zzi(r2, 0);
        zzj(3);
        zzk();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity r1) {
        zzj(3);
        zzk();
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        zzj(2);
        zzk();
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        zzj(1);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View r2) {
        this.zzm = -1;
        zzl(r2);
        zzj(3);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View r2) {
        this.zzm = -1;
        zzj(3);
        zzk();
        zzm(r2);
    }

    final Rect zza(Rect r5) {
        return new Rect(zzh(r5.left), zzh(r5.top), zzh(r5.right), zzh(r5.bottom));
    }

    public final void zzc(zzban r2) {
        this.zzn.add(r2);
        zzj(3);
    }

    final /* synthetic */ void zzd() {
        zzj(3);
    }

    public final void zze(zzban r2) {
        this.zzn.remove(r2);
    }

    public final void zzf() {
        this.zzk.zza(zzc);
    }

    public final void zzg(long r2) {
        this.zzk.zza(r2);
    }
}
