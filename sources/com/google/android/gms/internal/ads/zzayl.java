package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.Application;
import android.app.KeyguardManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.IntentFilter;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.Nullable;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public final class zzayl implements View.OnAttachStateChangeListener, ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, Application.ActivityLifecycleCallbacks {
    private static final Handler zza = null;
    private final Context zzb;
    private Application zzc;

    @Nullable
    private final PowerManager zzd;

    @Nullable
    private final KeyguardManager zze;
    private BroadcastReceiver zzf;
    private final zzaxx zzg;
    private WeakReference zzh;

    @Nullable
    private WeakReference zzi;
    private zzaxt zzj;
    private byte zzk;
    private int zzl;
    private long zzm;

    static {
        zza = new Handler(Looper.getMainLooper());
    }

    public zzayl(Context r3, zzaxx r4) {
        this.zzk = -1;
        this.zzl = -1;
        this.zzm = -3;
        Context r5 = r3.getApplicationContext();
        this.zzb = r5;
        this.zzg = r4;
        this.zzd = (PowerManager) r5.getSystemService("power");
        this.zze = (KeyguardManager) r5.getSystemService("keyguard");
        if ((r5 instanceof Application) == false) goto L5;
        Application r6 = (Application) r5;
        this.zzc = r6;
        this.zzj = new zzaxt(r6, this);
    L5:
        zzd(null);
    }

    static /* bridge */ /* synthetic */ void zzc(zzayl r0) {
        r0.zzf();
    }

    private final void zze(Activity r2, int r3) {
        if (this.zzi == null) goto L18;
        Window r4 = r2.getWindow();
        if (r4 == null) goto L14;
        View r5 = r4.peekDecorView();
        View r0 = zzb();
        if (r0 == null) goto L15;
        if (r5 != null) goto L11;
        return;
    L11:
        if (r0.getRootView() != r5.getRootView()) goto L17;
        this.zzl = r3;
        return;
    L17:
        return;
    L15:
        return;
    L14:
        return;
    }

    private final void zzf() {
        if (this.zzi == null) goto L73;
        View r0 = zzb();
        if (r0 != null) goto L9;
        this.zzm = -3;
        this.zzk = -1;
        return;
    L9:
        int r5 = 0;
        if (r0.getVisibility() == 0) goto L12;
        int r4 = 1;
    L14:
        if (r0.isShown() == true) goto L16;
        r4 = r4 | 2;
    L16:
        PowerManager r6 = this.zzd;
        if (r6 == null) goto L22;
        if (r6.isScreenOn() == true) goto L22;
        r4 = r4 | 4;
    L22:
        if (this.zzg.zza() == true) goto L51;
        KeyguardManager r7 = this.zze;
        if (r7 != null) goto L26;
    L49:
        r4 = r4 | 8;
        goto L51
    L26:
        if (r7.inKeyguardRestrictedInputMode() == false) goto L49;
        int r8 = zzayh.zza;
        View r9 = r0.getRootView();
        if (r9 != null) goto L30;
        r9 = r0;
    L30:
        Context r10 = r9.getContext();
    L31:
        WindowManager.LayoutParams r11 = null;
        if ((r10 instanceof ContextWrapper) == false) goto L39;
        if (r5 >= 10) goto L39;
        if ((r10 instanceof Activity) == true) goto L37;
        r10 = ((ContextWrapper) r10).getBaseContext();
        r5 = r5 + 1;
        goto L31
    L37:
        Activity r12 = (Activity) r10;
    L40:
        if (r12 == null) goto L49;
        Window r13 = r12.getWindow();
        if (r13 == null) goto L46;
        r11 = r13.getAttributes();
    L46:
        if (r11 == null) goto L49;
        if ((r11.flags & 524288) != 0) goto L51;
    L39:
        r12 = null;
    L51:
        if (r0.getGlobalVisibleRect(new Rect()) == true) goto L54;
        r4 = r4 | 16;
    L54:
        if (r0.getLocalVisibleRect(new Rect()) == true) goto L56;
        r4 = r4 | 32;
    L56:
        int r1 = r0.getWindowVisibility();
        int r14 = this.zzl;
        if (r14 == (-1)) goto L59;
        r1 = r14;
    L59:
        if (r1 == 0) goto L62;
        r4 = r4 | 64;
    L62:
        if (this.zzk == r4) goto L72;
        this.zzk = (byte) r4;
        if (r4 != 0) goto L66;
        long r2 = SystemClock.elapsedRealtime();
    L67:
        this.zzm = r2;
        return;
    L66:
        r2 = (-3) - ((long) r4);
        goto L67
    L72:
        return;
    L12:
        r4 = 0;
        goto L14
    }

    private final void zzg() {
        zza.post(new zzayj(this));
    }

    private final void zzh(View r3) {
        ViewTreeObserver r4 = r3.getViewTreeObserver();
        if (r4.isAlive() == false) goto L6;
        this.zzh = new WeakReference(r4);
        r4.addOnScrollChangedListener(this);
        r4.addOnGlobalLayoutListener(this);
    L6:
        if (this.zzf != null) goto L8;
        IntentFilter r5 = new IntentFilter();
        r5.addAction("android.intent.action.SCREEN_ON");
        r5.addAction("android.intent.action.SCREEN_OFF");
        r5.addAction("android.intent.action.USER_PRESENT");
        zzayk r0 = new zzayk(this);
        this.zzf = r0;
        this.zzb.registerReceiver(r0, r5);
    L8:
        Application r6 = this.zzc;
        if (r6 == null) goto L15;
        r6.registerActivityLifecycleCallbacks(this.zzj);     // Catch: Exception -> L12
        return;
    L16:
        return;
    }

    private final void zzi(View r4) {
        WeakReference r1 = this.zzh;     // Catch: Exception -> L24
        if (r1 == null) goto L27;
        ViewTreeObserver r2 = (ViewTreeObserver) r1.get();     // Catch: Exception -> L24
        if (r2 != null) goto L8;
    L10:
        this.zzh = null;     // Catch: Exception -> L24
        goto L27
    L8:
        if (r2.isAlive() == false) goto L10;
        r2.removeOnScrollChangedListener(this);     // Catch: Exception -> L24
        r2.removeGlobalOnLayoutListener(this);     // Catch: Exception -> L24
    L27:
        ViewTreeObserver r5 = r4.getViewTreeObserver();     // Catch: Exception -> L15
        if (r5.isAlive() == false) goto L16;
        r5.removeOnScrollChangedListener(this);     // Catch: Exception -> L15
        r5.removeGlobalOnLayoutListener(this);     // Catch: Exception -> L15
    L16:
        BroadcastReceiver r6 = this.zzf;
        if (r6 != null) goto L31;
    L20:
        Application r7 = this.zzc;
        if (r7 == null) goto L35;
        r7.unregisterActivityLifecycleCallbacks(this.zzj);     // Catch: Exception -> L25
        return;
    L36:
        return;
    L35:
        return;
    L31:
        this.zzb.unregisterReceiver(r6);     // Catch: Exception -> L26
    L19:
        this.zzf = null;
        goto L20
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity r1, Bundle r2) {
        zze(r1, 0);
        zzf();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity r1) {
        zzf();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity r2) {
        zze(r2, 4);
        zzf();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity r2) {
        zze(r2, 0);
        zzf();
        zzg();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity r1, Bundle r2) {
        zzf();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity r2) {
        zze(r2, 0);
        zzf();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity r1) {
        zzf();
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        zzf();
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        zzf();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View r2) {
        this.zzl = -1;
        zzh(r2);
        zzf();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View r2) {
        this.zzl = -1;
        zzf();
        zzg();
        zzi(r2);
    }

    public final long zza() {
        if (this.zzm > (-2)) goto L8;
        if (zzb() != null) goto L8;
        this.zzm = -3;
    L8:
        return this.zzm;
    }

    @Nullable
    final View zzb() {
        WeakReference r0 = this.zzi;
        if (r0 != null) goto L5;
        return null;
    L5:
        return (View) r0.get();
    }

    final void zzd(View r3) {
        View r0 = zzb();
        if (r0 == null) goto L5;
        r0.removeOnAttachStateChangeListener(this);
        zzi(r0);
    L5:
        this.zzi = new WeakReference(r3);
        if (r3 != null) goto L8;
        long r1 = -3;
    L13:
        this.zzm = r1;
        return;
    L8:
        if (r3.getWindowToken() == null) goto L10;
    L11:
        zzh(r3);
    L12:
        r3.addOnAttachStateChangeListener(this);
        r1 = -2;
        goto L13
    L10:
        if (r3.getWindowVisibility() == 8) goto L12;
        goto L11
    }
}
