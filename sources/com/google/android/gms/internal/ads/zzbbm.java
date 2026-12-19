package com.google.android.gms.internal.ads;

import android.R;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.PowerManager;
import android.os.Process;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.util.PlatformVersion;
import java.util.Iterator;
import java.util.List;
import javax.annotation.ParametersAreNonnullByDefault;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@ParametersAreNonnullByDefault
public final class zzbbm extends Thread {
    private boolean zza;
    private boolean zzb;
    private final Object zzc;
    private final zzbbd zzd;
    private final int zze;
    private final int zzf;
    private final int zzg;
    private final int zzh;
    private final int zzi;
    private final int zzj;
    private final int zzk;
    private final int zzl;
    private final String zzm;
    private final boolean zzn;
    private final boolean zzo;
    private final boolean zzp;

    public zzbbm() {
        zzbbd r0 = new zzbbd();
        super("\u200bcom.google.android.gms.internal.ads.zzbbm");
        this.zza = false;
        this.zzb = false;
        this.zzd = r0;
        this.zzc = new Object();
        this.zzf = ((Long) zzbgb.zzd.zze()).intValue();
        this.zzg = ((Long) zzbgb.zza.zze()).intValue();
        this.zzh = ((Long) zzbgb.zze.zze()).intValue();
        this.zzi = ((Long) zzbgb.zzc.zze()).intValue();
        zzbeg r1 = zzbep.zzR;
        this.zzj = ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).intValue();
        zzbeg r2 = zzbep.zzS;
        this.zzk = ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r2)).intValue();
        zzbeg r3 = zzbep.zzT;
        this.zzl = ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r3)).intValue();
        this.zze = ((Long) zzbgb.zzf.zze()).intValue();
        zzbeg r4 = zzbep.zzV;
        this.zzm = (String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r4);
        zzbeg r5 = zzbep.zzW;
        this.zzn = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r5)).booleanValue();
        zzbeg r6 = zzbep.zzX;
        this.zzo = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r6)).booleanValue();
        zzbeg r7 = zzbep.zzY;
        this.zzp = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r7)).booleanValue();
        setName(com.yy.base.taskexecutor.hook.f.f("ContentFetchTask", "\u200bcom.google.android.gms.internal.ads.zzbbm"));
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
    L62:
        Context r0 = com.google.android.gms.ads.internal.zzu.zzb().zzb();     // Catch: Throwable -> L39
        if (r0 == null) goto L68;
        ActivityManager r1 = (ActivityManager) r0.getSystemService("activity");     // Catch: Throwable -> L39
        KeyguardManager r2 = (KeyguardManager) r0.getSystemService("keyguard");     // Catch: Throwable -> L39
        if (r1 == null) goto L68;
        if (r2 == null) goto L68;
        List<ActivityManager.RunningAppProcessInfo> r3 = r1.getRunningAppProcesses();     // Catch: Throwable -> L39
        if (r3 == null) goto L68;
        Iterator<ActivityManager.RunningAppProcessInfo> r4 = r3.iterator();     // Catch: Throwable -> L39
    L12:
        if (r4.hasNext() == false) goto L68;
        ActivityManager.RunningAppProcessInfo r5 = r4.next();     // Catch: Throwable -> L39
        if (Process.myPid() != r5.pid) goto L12;
        if (r5.importance != 100) goto L68;
        if (r2.inKeyguardRestrictedInputMode() == true) goto L68;
        PowerManager r6 = (PowerManager) r0.getSystemService("power");     // Catch: Throwable -> L39
        if (r6 == null) goto L68;
        if (r6.isScreenOn() == false) goto L68;
        Activity r7 = com.google.android.gms.ads.internal.zzu.zzb().zza();     // Catch: Exception -> L44 InterruptedException -> L46
        if (r7 != null) goto L28;
        com.google.android.gms.ads.internal.util.client.zzm.zze("ContentFetchThread: no activity. Sleeping.");     // Catch: Exception -> L44 InterruptedException -> L46
    L26:
        zzf();     // Catch: Exception -> L44 InterruptedException -> L46
    L42:
        Thread.sleep(this.zze * 1000);     // Catch: Exception -> L44 InterruptedException -> L46
    L48:
        Object r8 = this.zzc;
        monitor-enter(r8);
    L66:
        if (this.zzb == false) goto L54;
        com.google.android.gms.ads.internal.util.client.zzm.zze("ContentFetchTask: waiting");     // Catch: InterruptedException -> L59 Throwable -> L56
        this.zzc.wait();     // Catch: InterruptedException -> L59 Throwable -> L56
        goto L66
    L54:
        monitor-exit(r8);     // Catch: Throwable -> L56
    L56:
        th = move-exception;
        throw th;
    L28:
        View r9 = null;
    L35:
        e = move-exception;
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "ContentFetchTask.extractContent");     // Catch: Exception -> L44 InterruptedException -> L46
        com.google.android.gms.ads.internal.util.client.zzm.zze("Failed getting root view of activity. Content not extracted.");     // Catch: Exception -> L44 InterruptedException -> L46
    L37:
        if (r9 == null) goto L42;
        r9.post(new zzbbi(this, r9));     // Catch: Exception -> L44 InterruptedException -> L46
        goto L42
    L30:
        if (r7.getWindow() == null) goto L37;
        if (r7.getWindow().getDecorView() == null) goto L37;
        r9 = r7.getWindow().getDecorView().findViewById(R.id.content);     // Catch: Exception -> L35
    L68:
        com.google.android.gms.ads.internal.util.client.zzm.zze("ContentFetchTask: sleeping");     // Catch: Exception -> L44 InterruptedException -> L46
    L46:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Error in ContentFetchTask", e);
    L44:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Error in ContentFetchTask", e);
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "ContentFetchTask.run");
    L39:
        th = move-exception;
        com.google.android.gms.ads.internal.zzu.zzo().zzw(th, "ContentFetchTask.isInForeground");     // Catch: Exception -> L44 InterruptedException -> L46
        goto L68
    }

    public final zzbbc zza() {
        return this.zzd.zza(this.zzp);
    }

    @VisibleForTesting
    final zzbbl zzb(@Nullable View r11, zzbbc r12) {
        int r0 = 0;
        if (r11 == null) goto L30;
        boolean r4 = r11.getGlobalVisibleRect(new Rect());
        if ((r11 instanceof TextView) == false) goto L14;
        if ((r11 instanceof EditText) == true) goto L14;
        CharSequence r1 = ((TextView) r11).getText();
        if (TextUtils.isEmpty(r1) == true) goto L30;
        r12.zzk(r1.toString(), r4, r11.getX(), r11.getY(), r11.getWidth(), r11.getHeight());
        return new zzbbl(this, 1, 0);
    L14:
        if ((r11 instanceof WebView) == false) goto L22;
        if ((r11 instanceof zzchd) == true) goto L22;
        WebView r13 = (WebView) r11;
        if (PlatformVersion.isAtLeastKitKat() == false) goto L30;
        r12.zzh();
        r13.post(new zzbbk(this, r12, r13, r4));
        return new zzbbl(this, 0, 1);
    L22:
        if ((r11 instanceof ViewGroup) == false) goto L30;
        ViewGroup r14 = (ViewGroup) r11;
        int r2 = 0;
        int r3 = 0;
    L25:
        if (r0 >= r14.getChildCount()) goto L28;
        zzbbl r5 = zzb(r14.getChildAt(r0), r12);
        r2 = r2 + r5.zza;
        r3 = r3 + r5.zzb;
        r0 = r0 + 1;
        goto L25
    L28:
        return new zzbbl(this, r2, r3);
    L30:
        return new zzbbl(this, 0, 0);
    }

    @VisibleForTesting
    final void zzc(View r11) {
        zzbbc r9 = new zzbbc(this.zzf, this.zzg, this.zzh, this.zzi, this.zzj, this.zzk, this.zzl, this.zzo);     // Catch: Exception -> L26
        Context r0 = com.google.android.gms.ads.internal.zzu.zzb().zzb();     // Catch: Exception -> L26
        if (r0 != null) goto L5;
    L10:
        zzbbl r12 = zzb(r11, r9);     // Catch: Exception -> L26
        r9.zzm();     // Catch: Exception -> L26
        if (r12.zza == 0) goto L13;
    L14:
        int r13 = r12.zzb;     // Catch: Exception -> L26
        if (r13 == 0) goto L17;
        if (r13 == 0) goto L21;
    L24:
        this.zzd.zzb(r9);     // Catch: Exception -> L26
        return;
    L21:
        if (this.zzd.zzd(r9) == false) goto L24;
        return;
    L17:
        if (r9.zzc() != 0) goto L21;
        return;
    L13:
        if (r12.zzb != 0) goto L14;
        return;
    L5:
        if (TextUtils.isEmpty(this.zzm) == true) goto L10;
        Resources r1 = r0.getResources();     // Catch: Exception -> L26
        zzbeg r2 = zzbep.zzU;     // Catch: Exception -> L26
        String r3 = (String) r11.getTag(r1.getIdentifier((String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r2), "id", r0.getPackageName()));     // Catch: Exception -> L26
        if (r3 == null) goto L10;
        if (r3.equals(this.zzm) == false) goto L10;
        return;
    L26:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Exception in fetchContentOnUIThread", e);
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "ContentFetchTask.fetchContent");
    }

    @VisibleForTesting
    final void zzd(zzbbc r11, WebView r12, String r13, boolean r14) {
        r11.zzg();
    L18:
        com.google.android.gms.ads.internal.util.client.zzm.zze("Json string may be malformed.");
        return;
    L15:
        th = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzf("Failed to get webview content.", th);
        com.google.android.gms.ads.internal.zzu.zzo().zzw(th, "ContentFetchTask.processWebViewContent");
        return;
    L4:
        if (TextUtils.isEmpty(r13) == true) goto L12;
        String r2 = new JSONObject(r13).optString("text");     // Catch: Throwable -> L15 JSONException -> L18
        if (this.zzn == false) goto L8;
    L10:
        r11.zzl(r2, r14, r12.getX(), r12.getY(), r12.getWidth(), r12.getHeight());     // Catch: Throwable -> L15 JSONException -> L18
        goto L12
    L8:
        if (TextUtils.isEmpty(r12.getTitle()) == true) goto L10;
        r11.zzl(r12.getTitle() + "\n" + r2, r14, r12.getX(), r12.getY(), r12.getWidth(), r12.getHeight());     // Catch: Throwable -> L15 JSONException -> L18
    L12:
        if (r11.zzo() == false) goto L22;
        this.zzd.zzc(r11);     // Catch: Throwable -> L15 JSONException -> L18
        return;
    }

    public final void zze() {
        Object r0 = this.zzc;
        monitor-enter(r0);
    L13:
        th = move-exception;
        throw th;
    L5:
        if (this.zza == false) goto L9;
        com.google.android.gms.ads.internal.util.client.zzm.zze("Content hash thread already started, quitting...");     // Catch: Throwable -> L13
        monitor-exit(r0);     // Catch: Throwable -> L13
        return;
    L9:
        this.zza = true;     // Catch: Throwable -> L13
        monitor-exit(r0);     // Catch: Throwable -> L13
        com.yy.base.taskexecutor.hook.f.h(this, "\u200bcom.google.android.gms.internal.ads.zzbbm").start();
    }

    public final void zzf() {
        Object r0 = this.zzc;
        monitor-enter(r0);
        this.zzb = true;     // Catch: Throwable -> L8
        com.google.android.gms.ads.internal.util.client.zzm.zze("ContentFetchThread: paused, pause = true");     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public final void zzg() {
        Object r0 = this.zzc;
        monitor-enter(r0);
        this.zzb = false;     // Catch: Throwable -> L8
        this.zzc.notifyAll();     // Catch: Throwable -> L8
        com.google.android.gms.ads.internal.util.client.zzm.zze("ContentFetchThread: wakeup");     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public final boolean zzh() {
        return this.zzb;
    }
}
