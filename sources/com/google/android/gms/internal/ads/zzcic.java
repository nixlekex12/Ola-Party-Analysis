package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.webkit.DownloadListener;
import android.webkit.ValueCallback;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.VisibleForTesting;
import androidx.webkit.WebViewFeature;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.common.util.Predicate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.annotation.ParametersAreNonnullByDefault;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@ParametersAreNonnullByDefault
@SuppressLint({"ViewConstructor"})
@VisibleForTesting
final class zzcic extends WebView implements DownloadListener, ViewTreeObserver.OnGlobalLayoutListener, zzchd {
    public static final /* synthetic */ int zza = 0;
    private final String zzA;
    private zzcif zzB;
    private boolean zzC;
    private boolean zzD;
    private zzbhj zzE;
    private zzbhh zzF;
    private zzbca zzG;
    private int zzH;
    private int zzI;
    private zzbfb zzJ;
    private final zzbfb zzK;
    private zzbfb zzL;
    private final zzbfc zzM;
    private int zzN;
    private com.google.android.gms.ads.internal.overlay.zzm zzO;
    private boolean zzP;
    private final com.google.android.gms.ads.internal.util.zzco zzQ;
    private int zzR;
    private int zzS;
    private int zzT;
    private int zzU;
    private Map zzV;
    private final WindowManager zzW;
    private final zzbdm zzX;
    private boolean zzY;
    private final zzciw zzb;
    private final zzaxd zzc;
    private final zzfhs zzd;
    private final zzbfs zze;
    private final VersionInfoParcel zzf;
    private com.google.android.gms.ads.internal.zzm zzg;
    private final com.google.android.gms.ads.internal.zza zzh;
    private final DisplayMetrics zzi;
    private final float zzj;
    private zzfgt zzk;
    private zzfgw zzl;
    private boolean zzm;
    private boolean zzn;
    private zzchl zzo;
    private com.google.android.gms.ads.internal.overlay.zzm zzp;
    private zzehg zzq;
    private zzehe zzr;
    private zzcix zzs;
    private final String zzt;
    private boolean zzu;
    private boolean zzv;
    private boolean zzw;
    private boolean zzx;
    private Boolean zzy;
    private boolean zzz;

    @VisibleForTesting
    protected zzcic(zzciw r1, zzcix r2, String r3, boolean r4, boolean r5, zzaxd r6, zzbfs r7, VersionInfoParcel r8, zzbfe r9, com.google.android.gms.ads.internal.zzm r10, com.google.android.gms.ads.internal.zza r11, zzbdm r12, zzfgt r13, zzfgw r14, zzfhs r15) {
        super(r1);
        this.zzz = true;
        this.zzA = "";
        this.zzR = -1;
        this.zzS = -1;
        this.zzT = -1;
        this.zzU = -1;
        this.zzb = r1;
        this.zzs = r2;
        this.zzt = r3;
        this.zzw = r4;
        this.zzc = r6;
        this.zzd = r15;
        this.zze = r7;
        this.zzf = r8;
        this.zzg = r10;
        this.zzh = r11;
        WindowManager r16 = (WindowManager) getContext().getSystemService("window");
        this.zzW = r16;
        com.google.android.gms.ads.internal.zzu.zzp();
        DisplayMetrics r17 = com.google.android.gms.ads.internal.util.zzt.zzt(r16);
        this.zzi = r17;
        this.zzj = r17.density;
        this.zzX = r12;
        this.zzk = r13;
        this.zzl = r14;
        this.zzQ = new com.google.android.gms.ads.internal.util.zzco(r1.zza(), this, this, null);
        this.zzY = false;
        setBackgroundColor(0);
        final WebSettings r18 = getSettings();
        r18.setAllowFileAccess(false);
        r18.setJavaScriptEnabled(true);     // Catch: NullPointerException -> L5
    L7:
        r18.setSavePassword(false);
        r18.setSupportMultipleWindows(true);
        r18.setJavaScriptCanOpenWindowsAutomatically(true);
        zzbeg r19 = zzbep.zzlF;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r19)).booleanValue() == false) goto L10;
        r18.setMixedContentMode(1);
    L11:
        r18.setUserAgentString(com.google.android.gms.ads.internal.zzu.zzp().zzc(r1, r8.afmaVersion));
        com.google.android.gms.ads.internal.zzu.zzp();
        final Context r20 = getContext();
        com.google.android.gms.ads.internal.util.zzch.zza(r20, new com.google.android.gms.ads.internal.util.zzk(r18, r20));
        r18.setAllowFileAccessFromFileURLs(false);
        r18.setAllowUniversalAccessFromFileURLs(false);
        r18.setMediaPlaybackRequiresUserGesture(false);
        setDownloadListener(this);
        zzba();
        addJavascriptInterface(new zzcij(this, new zzcii(this)), "googleAdsJsInterface");
        removeJavascriptInterface("accessibility");
        removeJavascriptInterface("accessibilityTraversal");
        zzbi();
        zzbfc r21 = new zzbfc(new zzbfe(true, "make_wv", this.zzt));
        this.zzM = r21;
        r21.zza().zzc(null);
        zzbeg r22 = zzbep.zzbR;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r22)).booleanValue() == false) goto L18;
        zzfgw r23 = this.zzl;
        if (r23 == null) goto L18;
        if (r23.zzb == null) goto L18;
        r21.zza().zzd("gqi", this.zzl.zzb);
    L18:
        r21.zza();
        zzbfb r24 = zzbfe.zzf();
        this.zzK = r24;
        r21.zzb("native:view_create", r24);
        this.zzL = null;
        this.zzJ = null;
        com.google.android.gms.ads.internal.util.zzck.zza().zzb(r1);
        com.google.android.gms.ads.internal.zzu.zzo().zzt();
        return;
    L10:
        r18.setMixedContentMode(2);
    L5:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Unable to enable Javascript.", e);
        goto L7
    }

    static /* bridge */ /* synthetic */ int zzaI(zzcic r0) {
        return r0.zzI;
    }

    static /* bridge */ /* synthetic */ void zzaQ(zzcic r0, int r1) {
        r0.zzI = r1;
    }

    static /* synthetic */ void zzaR(zzcic r0) {
        super.destroy();
    }

    private final synchronized void zzba() {
        monitor-enter(this);
        zzfgt r0 = this.zzk;     // Catch: Throwable -> L22
        if (r0 == null) goto L12;
        if (r0.zzan == false) goto L12;
        com.google.android.gms.ads.internal.util.client.zzm.zze("Disabling hardware acceleration on an overlay.");     // Catch: Throwable -> L22
        zzbc();     // Catch: Throwable -> L22
        monitor-exit(this);
        return;
    L12:
        if (this.zzw == false) goto L14;
    L19:
        com.google.android.gms.ads.internal.util.client.zzm.zze("Enabling hardware acceleration on an overlay.");     // Catch: Throwable -> L22
        zzbe();     // Catch: Throwable -> L22
        monitor-exit(this);
        return;
    L14:
        if (this.zzs.zzi() == true) goto L19;
        com.google.android.gms.ads.internal.util.client.zzm.zze("Enabling hardware acceleration on an AdView.");     // Catch: Throwable -> L22
        zzbe();     // Catch: Throwable -> L22
        monitor-exit(this);
        return;
    L22:
        th = move-exception;
        throw th;
    }

    private final synchronized void zzbb() {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (this.zzP == true) goto L8;
        this.zzP = true;     // Catch: Throwable -> L10
        com.google.android.gms.ads.internal.zzu.zzo().zzr();     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
    }

    private final synchronized void zzbc() {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.zzx == true) goto L6;
        setLayerType(1, null);     // Catch: Throwable -> L9
    L6:
        this.zzx = true;     // Catch: Throwable -> L9
        monitor-exit(this);
    }

    private final void zzbd(boolean r3) {
        HashMap r0 = new HashMap();
        if (true == r3) goto L5;
        String r4 = "0";
    L6:
        r0.put("isVisible", r4);
        zzd("onAdVisibilityChanged", r0);
        return;
    L5:
        r4 = "1";
        goto L6
    }

    private final synchronized void zzbe() {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.zzx == false) goto L6;
        setLayerType(0, null);     // Catch: Throwable -> L9
    L6:
        this.zzx = false;     // Catch: Throwable -> L9
        monitor-exit(this);
    }

    private final synchronized void zzbf(String r3) {
        monitor-enter(this);
        zzbeg r4 = zzbep.zzll;     // Catch: Throwable -> L12
        final String r0 = "about:blank";
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r4)).booleanValue() == false) goto L9;
        com.google.android.gms.ads.internal.util.zzt.zza.post(new zzchx(this, r0));     // Catch: Throwable -> L12
        monitor-exit(this);
        return;
    L9:
        super.loadUrl("about:blank");     // Catch: Throwable -> L12
        monitor-exit(this);
        return;
    L12:
        th = move-exception;
        com.google.android.gms.ads.internal.zzu.zzo().zzw(th, "AdWebViewImpl.loadUrlUnsafe");     // Catch: Throwable -> L16
        com.google.android.gms.ads.internal.util.client.zzm.zzk("Could not call loadUrl in destroy(). ", th);     // Catch: Throwable -> L16
        return;
    L16:
        th = move-exception;
        throw th;
    }

    private final void zzbg() {
        zzbfb r2 = this.zzK;
        zzbew.zza(this.zzM.zza(), r2, new String[]{"aeh2"});
    }

    private final synchronized void zzbh() {
        monitor-enter(this);
        Map r0 = this.zzV;     // Catch: Throwable -> L12
        if (r0 == null) goto L9;
        Iterator r1 = r0.values().iterator();     // Catch: Throwable -> L12
    L7:
        if (r1.hasNext() == false) goto L9;
        ((zzcfp) r1.next()).release();     // Catch: Throwable -> L12
    L9:
        this.zzV = null;     // Catch: Throwable -> L12
        monitor-exit(this);
        return;
    L12:
        th = move-exception;
        throw th;
    }

    private final void zzbi() {
        zzbfc r0 = this.zzM;
        if (r0 == null) goto L10;
        zzbfe r1 = r0.zza();
        zzbeu r2 = com.google.android.gms.ads.internal.zzu.zzo().zzg();
        if (r2 == null) goto L9;
        r2.zzf(r1);
        return;
    L9:
        return;
    }

    private final synchronized void zzbj() {
        monitor-enter(this);
        Boolean r0 = com.google.android.gms.ads.internal.zzu.zzo().zzl();     // Catch: Throwable -> L13
        this.zzy = r0;     // Catch: Throwable -> L13
        if (r0 == null) goto L17;
        monitor-exit(this);
        return;
    L17:
        evaluateJavascript("(function(){})()", null);     // Catch: IllegalStateException -> L8 Throwable -> L13
        zzaY(Boolean.TRUE);     // Catch: IllegalStateException -> L8 Throwable -> L13
        monitor-exit(this);
        return;
    L8:
        zzaY(Boolean.FALSE);     // Catch: Throwable -> L13
        return;
    L13:
        th = move-exception;
        throw th;
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.zzchd
    public final synchronized void destroy() {
        monitor-enter(this);
        zzbi();     // Catch: Throwable -> L18
        this.zzQ.zza();     // Catch: Throwable -> L18
        com.google.android.gms.ads.internal.overlay.zzm r0 = this.zzp;     // Catch: Throwable -> L18
        if (r0 == null) goto L6;
        r0.zzb();     // Catch: Throwable -> L18
        this.zzp.zzm();     // Catch: Throwable -> L18
        this.zzp = null;     // Catch: Throwable -> L18
    L6:
        this.zzq = null;     // Catch: Throwable -> L18
        this.zzr = null;     // Catch: Throwable -> L18
        this.zzo.zzh();     // Catch: Throwable -> L18
        this.zzG = null;     // Catch: Throwable -> L18
        this.zzg = null;     // Catch: Throwable -> L18
        setOnClickListener(null);     // Catch: Throwable -> L18
        setOnTouchListener(null);     // Catch: Throwable -> L18
        if (this.zzv == false) goto L10;
        monitor-exit(this);
        return;
    L10:
        com.google.android.gms.ads.internal.zzu.zzy().zzd(this);     // Catch: Throwable -> L18
        zzbh();     // Catch: Throwable -> L18
        this.zzv = true;     // Catch: Throwable -> L18
        zzbeg r1 = zzbep.zzkN;     // Catch: Throwable -> L18
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue() == false) goto L15;
        com.google.android.gms.ads.internal.util.zze.zza("Initiating WebView self destruct sequence in 3...");     // Catch: Throwable -> L18
        com.google.android.gms.ads.internal.util.zze.zza("Loading blank page in WebView, 2...");     // Catch: Throwable -> L18
        zzbf("about:blank");     // Catch: Throwable -> L18
        monitor-exit(this);
        return;
    L15:
        com.google.android.gms.ads.internal.util.zze.zza("Destroying the WebView immediately...");     // Catch: Throwable -> L18
        zzX();     // Catch: Throwable -> L18
        monitor-exit(this);
        return;
    L18:
        th = move-exception;
        throw th;
    }

    @Override // android.webkit.WebView
    public final synchronized void evaluateJavascript(final String r3, final ValueCallback r4) {
        monitor-enter(this);
    L22:
        th = move-exception;
        throw th;
    L4:
        if (zzaE() == false) goto L12;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#004 The webview is destroyed. Ignoring action.", null);     // Catch: Throwable -> L22
        if (r4 == null) goto L10;
        r4.onReceiveValue(null);     // Catch: Throwable -> L22
        monitor-exit(this);
        return;
    L10:
        monitor-exit(this);
        return;
    L12:
        zzbeg r0 = zzbep.zzkO;     // Catch: Throwable -> L22
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L15;
    L19:
        super.evaluateJavascript(r3, r4);     // Catch: Throwable -> L22
        monitor-exit(this);
        return;
    L15:
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) goto L19;
        zzcci.zze.zza(new zzchw(this, r3, r4));     // Catch: Throwable -> L22
        monitor-exit(this);
    }

    protected final void finalize() throws Throwable {
        monitor-enter(this);     // Catch: Throwable -> L12
    L9:
        th = move-exception;
        throw th;     // Catch: Throwable -> L12
    L4:
        if (this.zzv == true) goto L6;
        this.zzo.zzh();     // Catch: Throwable -> L9
        com.google.android.gms.ads.internal.zzu.zzy().zzd(this);     // Catch: Throwable -> L9
        zzbh();     // Catch: Throwable -> L9
        zzbb();     // Catch: Throwable -> L9
    L6:
        monitor-exit(this);     // Catch: Throwable -> L9
        super.finalize();
        return;
    L12:
        th = move-exception;
        super.finalize();
        throw th;
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.zzchd
    public final synchronized void loadData(String r2, String r3, String r4) {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (zzaE() == true) goto L8;
        super.loadData(r2, r3, r4);     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L8:
        com.google.android.gms.ads.internal.util.client.zzm.zzj("#004 The webview is destroyed. Ignoring action.");     // Catch: Throwable -> L11
        monitor-exit(this);
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.zzchd
    public final synchronized void loadDataWithBaseURL(String r2, String r3, String r4, String r5, String r6) {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (zzaE() == true) goto L8;
        super.loadDataWithBaseURL(r2, r3, r4, r5, r6);     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L8:
        com.google.android.gms.ads.internal.util.client.zzm.zzj("#004 The webview is destroyed. Ignoring action.");     // Catch: Throwable -> L11
        monitor-exit(this);
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.zzchd
    public final synchronized void loadUrl(final String r3) {
        monitor-enter(this);
    L20:
        th = move-exception;
        throw th;
    L4:
        if (zzaE() == false) goto L24;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("#004 The webview is destroyed. Ignoring action.");     // Catch: Throwable -> L20
        monitor-exit(this);
        return;
    L24:
        zzbeg r0 = zzbep.zzll;     // Catch: Throwable -> L13
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L10;
        com.google.android.gms.ads.internal.util.zzt.zza.post(new zzchz(this, r3));     // Catch: Throwable -> L13
        monitor-exit(this);
        return;
    L10:
        super.loadUrl(r3);     // Catch: Throwable -> L13
        monitor-exit(this);
        return;
    L13:
        th = move-exception;
        com.google.android.gms.ads.internal.zzu.zzo().zzw(th, "AdWebViewImpl.loadUrl");     // Catch: Throwable -> L20
        com.google.android.gms.ads.internal.util.client.zzm.zzk("Could not call loadUrl. ", th);     // Catch: Throwable -> L20
    }

    @Override // com.google.android.gms.ads.internal.client.zza
    public final void onAdClicked() {
        zzchl r0 = this.zzo;
        if (r0 == null) goto L6;
        r0.onAdClicked();
        return;
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    protected final synchronized void onAttachedToWindow() {
        monitor-enter(this);
        super.onAttachedToWindow();     // Catch: Throwable -> L20
        if (zzaE() == true) goto L7;
        this.zzQ.zzc();     // Catch: Throwable -> L20
    L7:
        if (this.zzY == false) goto L9;
        onResume();     // Catch: Throwable -> L20
        this.zzY = false;     // Catch: Throwable -> L20
    L9:
        boolean r0 = this.zzC;     // Catch: Throwable -> L20
        zzchl r1 = this.zzo;     // Catch: Throwable -> L20
        if (r1 != null) goto L12;
    L17:
        zzbd(r0);     // Catch: Throwable -> L20
        monitor-exit(this);
        return;
    L12:
        if (r1.zzQ() == false) goto L17;
        if (this.zzD == true) goto L16;
        this.zzo.zza();     // Catch: Throwable -> L20
        this.zzo.zzb();     // Catch: Throwable -> L20
        this.zzD = true;     // Catch: Throwable -> L20
    L16:
        zzaZ();     // Catch: Throwable -> L20
        r0 = true;
    L20:
        th = move-exception;
        throw th;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onDetachedFromWindow() {
        monitor-enter(this);
    L20:
        th = move-exception;
        throw th;
    L4:
        if (zzaE() == true) goto L6;
        this.zzQ.zzd();     // Catch: Throwable -> L20
    L6:
        super.onDetachedFromWindow();     // Catch: Throwable -> L20
        if (this.zzD == false) goto L17;
        zzchl r0 = this.zzo;     // Catch: Throwable -> L20
        if (r0 == null) goto L17;
        if (r0.zzQ() == false) goto L17;
        if (getViewTreeObserver() == null) goto L17;
        if (getViewTreeObserver().isAlive() == false) goto L17;
        this.zzo.zza();     // Catch: Throwable -> L20
        this.zzo.zzb();     // Catch: Throwable -> L20
        this.zzD = false;     // Catch: Throwable -> L20
    L17:
        monitor-exit(this);     // Catch: Throwable -> L20
        zzbd(false);
    }

    @Override // android.webkit.DownloadListener
    public final void onDownloadStart(String r1, String r2, String r3, String r4, long r5) {
        Intent r6 = new Intent("android.intent.action.VIEW");     // Catch: ActivityNotFoundException -> L9
        r6.setDataAndType(Uri.parse(r1), r4);     // Catch: ActivityNotFoundException -> L9
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzkZ)).booleanValue() == true) goto L5;
    L7:
        com.google.android.gms.ads.internal.zzu.zzp();     // Catch: ActivityNotFoundException -> L9
        com.google.android.gms.ads.internal.util.zzt.zzT(getContext(), r6);     // Catch: ActivityNotFoundException -> L9
        return;
    L5:
        if (getContext() == null) goto L7;
        r6.setPackage(getContext().getPackageName());     // Catch: ActivityNotFoundException -> L9
    L9:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zze("Couldn't find an Activity to view url/mimetype: " + r1 + " / " + r4);
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "AdWebViewImpl.onDownloadStart: ".concat(String.valueOf(r1)));
    }

    @Override // android.webkit.WebView, android.view.View
    protected final void onDraw(Canvas r3) {
        if (zzaE() == false) goto L6;
        return;
    L6:
        if (Build.VERSION.SDK_INT == 21) goto L8;
    L13:
        super.onDraw(r3);
        return;
    L8:
        if (r3.isHardwareAccelerated() == false) goto L13;
        if (isAttachedToWindow() == true) goto L13;
    }

    @Override // android.webkit.WebView, android.view.View
    public final boolean onGenericMotionEvent(MotionEvent r6) {
        float r0 = r6.getAxisValue(9);
        float r1 = r6.getAxisValue(10);
        if (r6.getActionMasked() != 8) goto L23;
        if (r0 <= 0.0f) goto L9;
        if (canScrollVertically(-1) == true) goto L9;
        return false;
    L9:
        if (r0 >= 0.0f) goto L13;
        if (canScrollVertically(1) == true) goto L13;
        return false;
    L13:
        if (r1 <= 0.0f) goto L17;
        if (canScrollHorizontally(-1) == true) goto L17;
        return false;
    L17:
        if (r1 >= 0.0f) goto L23;
        if (canScrollHorizontally(1) == true) goto L23;
        return false;
    L23:
        return super.onGenericMotionEvent(r6);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        boolean r0 = zzaZ();
        com.google.android.gms.ads.internal.overlay.zzm r1 = zzL();
        if (r1 == null) goto L7;
        if (r0 == false) goto L8;
        r1.zzn();
        return;
    L8:
        return;
    }

    @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    @SuppressLint({"DrawAllocation"})
    protected final synchronized void onMeasure(int r9, int r10) {
        monitor-enter(this);
        int r1 = 0;
        if (zzaE() == false) goto L9;
        setMeasuredDimension(0, 0);     // Catch: Throwable -> L118
        monitor-exit(this);
        return;
    L9:
        if (isInEditMode() == false) goto L11;
    L115:
        super.onMeasure(r9, r10);     // Catch: Throwable -> L118
        monitor-exit(this);
        return;
    L11:
        if (this.zzw == true) goto L115;
        if (this.zzs.zzf() == true) goto L115;
        if (this.zzs.zzh() == false) goto L21;
        super.onMeasure(r9, r10);     // Catch: Throwable -> L118
        monitor-exit(this);
        return;
    L21:
        if (this.zzs.zzj() == false) goto L51;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzdQ)).booleanValue() == false) goto L27;
        super.onMeasure(r9, r10);     // Catch: Throwable -> L118
        monitor-exit(this);
        return;
    L27:
        zzcif r0 = zzq();     // Catch: Throwable -> L118
        if (r0 == null) goto L30;
        float r2 = r0.zze();     // Catch: Throwable -> L118
    L32:
        if (r2 != 0.0f) goto L36;
        super.onMeasure(r9, r10);     // Catch: Throwable -> L118
        monitor-exit(this);
        return;
    L36:
        int r11 = View.MeasureSpec.getSize(r9);     // Catch: Throwable -> L118
        int r12 = View.MeasureSpec.getSize(r10);     // Catch: Throwable -> L118
        float r3 = r12 * r2;     // Catch: Throwable -> L118
        int r4 = (int) (r11 / r2);     // Catch: Throwable -> L118
        if (r12 != 0) goto L41;
        if (r4 == 0) goto L40;
        int r13 = (int) (r4 * r2);     // Catch: Throwable -> L118
        r1 = r11;
        int r14 = r4;
    L47:
        setMeasuredDimension(Math.min(r13, r1), Math.min(r4, r14));     // Catch: Throwable -> L118
        monitor-exit(this);
        return;
    L40:
        r12 = 0;
    L41:
        int r5 = (int) r3;     // Catch: Throwable -> L118
        if (r11 != 0) goto L45;
        if (r5 == 0) goto L46;
        r4 = (int) (r5 / r2);     // Catch: Throwable -> L118
        r14 = r12;
        r13 = r5;
        r1 = r13;
    L46:
        r14 = r12;
        r13 = r5;
        goto L47
    L45:
        r1 = r11;
        goto L46
    L30:
        r2 = 0.0f;
        goto L32
    L51:
        if (this.zzs.zzg() == false) goto L65;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzdV)).booleanValue() == false) goto L57;
        super.onMeasure(r9, r10);     // Catch: Throwable -> L118
        monitor-exit(this);
        return;
    L57:
        zzag("/contentHeight", new zzcia(this));     // Catch: Throwable -> L118
        zzaT("(function() {  var height = -1;  if (document.body) {    height = document.body.offsetHeight;  } else if (document.documentElement) {    height = document.documentElement.offsetHeight;  }  var url = 'gmsg://mobileads.google.com/contentHeight?';  url += 'height=' + height;  try {    window.googleAdsJsInterface.notify(url);  } catch (e) {    var frame = document.getElementById('afma-notify-fluid');    if (!frame) {      frame = document.createElement('IFRAME');      frame.id = 'afma-notify-fluid';      frame.style.display = 'none';      var body = document.body || document.documentElement;      body.appendChild(frame);    }    frame.src = url;  }})();");     // Catch: Throwable -> L118
        float r6 = this.zzi.density;     // Catch: Throwable -> L118
        int r15 = View.MeasureSpec.getSize(r9);     // Catch: Throwable -> L118
        int r7 = this.zzI;     // Catch: Throwable -> L118
        if (r7 == (-1)) goto L60;
        int r16 = (int) (r7 * r6);     // Catch: Throwable -> L118
    L61:
        setMeasuredDimension(r15, r16);     // Catch: Throwable -> L118
        monitor-exit(this);
        return;
    L60:
        r16 = View.MeasureSpec.getSize(r10);     // Catch: Throwable -> L118
        goto L61
    L65:
        if (this.zzs.zzi() == false) goto L69;
        DisplayMetrics r17 = this.zzi;     // Catch: Throwable -> L118
        setMeasuredDimension(r17.widthPixels, r17.heightPixels);     // Catch: Throwable -> L118
        monitor-exit(this);
        return;
    L69:
        int r8 = View.MeasureSpec.getMode(r9);     // Catch: Throwable -> L118
        int r18 = View.MeasureSpec.getSize(r9);     // Catch: Throwable -> L118
        int r19 = View.MeasureSpec.getMode(r10);     // Catch: Throwable -> L118
        int r110 = View.MeasureSpec.getSize(r10);     // Catch: Throwable -> L118
        int r20 = Integer.MAX_VALUE;
        if (r8 == Integer.MIN_VALUE) goto L74;
        if (r8 == 1073741824) goto L74;
        int r21 = Integer.MAX_VALUE;
    L75:
        if (r19 == Integer.MIN_VALUE) goto L77;
        if (r19 == 1073741824) goto L77;
    L78:
        zzcix r22 = this.zzs;     // Catch: Throwable -> L118
        if (r22.zzb <= r21) goto L81;
    L84:
        boolean r23 = true;
    L86:
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzfy)).booleanValue() == false) goto L95;
        zzcix r24 = this.zzs;     // Catch: Throwable -> L118
        float r25 = r24.zzb;     // Catch: Throwable -> L118
        float r26 = this.zzj;     // Catch: Throwable -> L118
        if ((r25 / r26) <= (r21 / r26)) goto L90;
    L92:
        boolean r27 = false;
    L93:
        r23 = r23 & r27;     // Catch: Throwable -> L118
        goto L95
    L90:
        if ((r24.zza / r26) > (r20 / r26)) goto L92;
        r27 = true;
    L95:
        if (r23 == false) goto L107;
        zzcix r28 = this.zzs;     // Catch: Throwable -> L118
        float r29 = r28.zzb;     // Catch: Throwable -> L118
        float r30 = this.zzj;     // Catch: Throwable -> L118
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Not enough space to show ad. Needs " + ((int) (r29 / r30)) + "x" + ((int) (r28.zza / r30)) + " dp, but only has " + ((int) (r18 / r30)) + "x" + ((int) (r110 / r30)) + " dp.");     // Catch: Throwable -> L118
        if (getVisibility() == 8) goto L99;
        setVisibility(4);     // Catch: Throwable -> L118
    L99:
        setMeasuredDimension(0, 0);     // Catch: Throwable -> L118
        if (this.zzm == true) goto L104;
        this.zzX.zzb(zzbdo.zzR);     // Catch: Throwable -> L118
        this.zzm = true;     // Catch: Throwable -> L118
        monitor-exit(this);
        return;
    L104:
        monitor-exit(this);
        return;
    L107:
        if (getVisibility() == 8) goto L110;
        setVisibility(0);     // Catch: Throwable -> L118
    L110:
        if (this.zzn == true) goto L112;
        this.zzX.zzb(zzbdo.zzS);     // Catch: Throwable -> L118
        this.zzn = true;     // Catch: Throwable -> L118
    L112:
        zzcix r31 = this.zzs;     // Catch: Throwable -> L118
        setMeasuredDimension(r31.zzb, r31.zza);     // Catch: Throwable -> L118
        monitor-exit(this);
        return;
    L81:
        if (r22.zza > r20) goto L84;
        r23 = false;
    L77:
        r20 = r110;
    L74:
        r21 = r18;
    L118:
        th = move-exception;
        throw th;
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.zzchd
    public final void onPause() {
        if (zzaE() == true) goto L21;
        super.onPause();     // Catch: Exception -> L11
        zzbeg r0 = zzbep.zzmz;     // Catch: Exception -> L11
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L8;
        return;
    L8:
        if (WebViewFeature.a("MUTE_AUDIO") == false) goto L19;
        com.google.android.gms.ads.internal.util.client.zzm.zze("Muting webview");     // Catch: Exception -> L11
        androidx.webkit.c.i(this, true);     // Catch: Exception -> L11
        return;
    L19:
        return;
    L11:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Could not pause webview.", e);
        zzbeg r1 = zzbep.zzmC;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue() == false) goto L20;
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "AdWebViewImpl.onPause");
        return;
    L20:
        return;
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.zzchd
    public final void onResume() {
        if (zzaE() == true) goto L21;
        super.onResume();     // Catch: Exception -> L11
        zzbeg r0 = zzbep.zzmz;     // Catch: Exception -> L11
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L8;
        return;
    L8:
        if (WebViewFeature.a("MUTE_AUDIO") == false) goto L19;
        com.google.android.gms.ads.internal.util.client.zzm.zze("Unmuting webview");     // Catch: Exception -> L11
        androidx.webkit.c.i(this, false);     // Catch: Exception -> L11
        return;
    L19:
        return;
    L11:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Could not resume webview.", e);
        zzbeg r1 = zzbep.zzmC;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue() == false) goto L20;
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "AdWebViewImpl.onResume");
        return;
    L20:
        return;
    }

    @Override // android.webkit.WebView, android.view.View
    public final boolean onTouchEvent(MotionEvent r2) {
        if (this.zzo.zzQ() == true) goto L5;
    L15:
        zzaxd r0 = this.zzc;
        if (r0 == null) goto L18;
        r0.zzd(r2);
    L18:
        zzbfs r1 = this.zze;
        if (r1 == null) goto L22;
        r1.zzb(r2);
    L22:
        if (zzaE() == false) goto L26;
        return false;
    L26:
        return super.onTouchEvent(r2);
    L5:
        if (this.zzo.zzO() == true) goto L15;
        monitor-enter(this);
        zzbhj r3 = this.zzE;     // Catch: Throwable -> L12
        if (r3 == null) goto L10;
        r3.zzd(r2);     // Catch: Throwable -> L12
    L10:
        monitor-exit(this);     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.zzchd
    public final void setWebViewClient(WebViewClient r2) {
        super.setWebViewClient(r2);
        if ((r2 instanceof zzchl) == false) goto L6;
        this.zzo = (zzchl) r2;
        return;
    }

    @Override // android.webkit.WebView
    public final void stopLoading() {
        if (zzaE() == false) goto L10;
        return;
    L10:
        super.stopLoading();     // Catch: Exception -> L7
        return;
    L7:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Could not stop loading webview.", e);
    }

    @Override // com.google.android.gms.internal.ads.zzcee
    public final synchronized void zzA(int r1) {
        monitor-enter(this);
        this.zzN = r1;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzcee
    public final void zzB(int r1) {
    }

    @Override // com.google.android.gms.internal.ads.zzchd, com.google.android.gms.internal.ads.zzcee
    public final synchronized void zzC(zzcif r2) {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (this.zzB == null) goto L8;
        com.google.android.gms.ads.internal.util.client.zzm.zzg("Attempt to create multiple AdWebViewVideoControllers.");     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L8:
        this.zzB = r2;     // Catch: Throwable -> L11
        monitor-exit(this);
    }

    @Override // com.google.android.gms.internal.ads.zzchd, com.google.android.gms.internal.ads.zzcgu
    public final zzfgt zzD() {
        return this.zzk;
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final Context zzE() {
        return this.zzb.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzchd, com.google.android.gms.internal.ads.zzcis
    public final View zzF() {
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final WebView zzG() {
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final WebViewClient zzH() {
        return this.zzo;
    }

    @Override // com.google.android.gms.internal.ads.zzchd, com.google.android.gms.internal.ads.zzciq
    public final zzaxd zzI() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final synchronized zzbca zzJ() {
        monitor-enter(this);
        zzbca r0 = this.zzG;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final synchronized zzbhj zzK() {
        monitor-enter(this);
        zzbhj r0 = this.zzE;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final synchronized com.google.android.gms.ads.internal.overlay.zzm zzL() {
        monitor-enter(this);
        com.google.android.gms.ads.internal.overlay.zzm r0 = this.zzp;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final synchronized com.google.android.gms.ads.internal.overlay.zzm zzM() {
        monitor-enter(this);
        com.google.android.gms.ads.internal.overlay.zzm r0 = this.zzO;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final /* synthetic */ zzciv zzN() {
        return this.zzo;
    }

    @Override // com.google.android.gms.internal.ads.zzchd, com.google.android.gms.internal.ads.zzcip
    public final synchronized zzcix zzO() {
        monitor-enter(this);
        zzcix r0 = this.zzs;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final synchronized zzehe zzP() {
        monitor-enter(this);
        zzehe r0 = this.zzr;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final synchronized zzehg zzQ() {
        monitor-enter(this);
        zzehg r0 = this.zzq;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzchd, com.google.android.gms.internal.ads.zzcig
    public final zzfgw zzR() {
        return this.zzl;
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final zzfhs zzS() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final com.google.common.util.concurrent.m zzT() {
        zzbfs r0 = this.zze;
        if (r0 != null) goto L7;
        return zzgft.zzh(null);
    L7:
        return r0.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final synchronized String zzU() {
        monitor-enter(this);
        String r0 = this.zzt;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final List zzV() {
        return new ArrayList();
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final void zzW(zzfgt r1, zzfgw r2) {
        this.zzk = r1;
        this.zzl = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final synchronized void zzX() {
        monitor-enter(this);
        com.google.android.gms.ads.internal.util.zze.zza("Destroying WebView!");     // Catch: Throwable -> L6
        zzbb();     // Catch: Throwable -> L6
        com.google.android.gms.ads.internal.util.zzt.zza.post(new zzcib(this));     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final void zzY() {
        zzbg();
        HashMap r0 = new HashMap(1);
        r0.put("version", this.zzf.afmaVersion);
        zzd("onhide", r0);
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final void zzZ(int r4) {
        if (r4 != 0) goto L4;
        zzbfc r0 = this.zzM;
        zzbfb r1 = this.zzK;
        zzbew.zza(r0.zza(), r1, new String[]{"aebb2"});
    L4:
        zzbg();
        this.zzM.zza();
        this.zzM.zza().zzd("close_type", String.valueOf(r4));
        HashMap r2 = new HashMap(2);
        r2.put("closetype", String.valueOf(r4));
        r2.put("version", this.zzf.afmaVersion);
        zzd("onhide", r2);
    }

    @Override // com.google.android.gms.internal.ads.zzbox
    public final void zza(String r1) {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final void zzaA(String r2, Predicate r3) {
        zzchl r0 = this.zzo;
        if (r0 == null) goto L6;
        r0.zzN(r2, r3);
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final synchronized boolean zzaB() {
        monitor-enter(this);
        boolean r0 = this.zzu;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final synchronized boolean zzaC() {
        monitor-enter(this);
        if (this.zzH <= 0) goto L8;
        boolean r0 = true;
    L6:
        monitor-exit(this);
        return r0;
    L8:
        r0 = false;
    L9:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final boolean zzaD(final boolean r2, final int r3) {
        destroy();
        zzbdl r0 = new zzchy(r2, r3);
        this.zzX.zzc(r0);
        this.zzX.zzb(zzbdo.zzT);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final synchronized boolean zzaE() {
        monitor-enter(this);
        boolean r0 = this.zzv;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final synchronized boolean zzaF() {
        monitor-enter(this);
        boolean r0 = this.zzw;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final boolean zzaG() {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final synchronized boolean zzaH() {
        monitor-enter(this);
        boolean r0 = this.zzz;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzcin
    public final void zzaJ(com.google.android.gms.ads.internal.overlay.zzc r2, boolean r3, boolean r4) {
        this.zzo.zzu(r2, r3, r4);
    }

    @Override // com.google.android.gms.internal.ads.zzcin
    public final void zzaK(String r2, String r3, int r4) {
        this.zzo.zzv(r2, r3, 14);
    }

    @Override // com.google.android.gms.internal.ads.zzcin
    public final void zzaL(boolean r2, int r3, boolean r4) {
        this.zzo.zzw(r2, r3, r4);
    }

    @Override // com.google.android.gms.internal.ads.zzcin
    public final void zzaM(boolean r7, int r8, String r9, String r10, boolean r11) {
        this.zzo.zzy(r7, r8, r9, r10, r11);
    }

    @Override // com.google.android.gms.internal.ads.zzcin
    public final void zzaN(boolean r7, int r8, String r9, boolean r10, boolean r11) {
        this.zzo.zzz(r7, r8, r9, r10, r11);
    }

    public final zzchl zzaO() {
        return this.zzo;
    }

    @VisibleForTesting
    final synchronized Boolean zzaP() {
        monitor-enter(this);
        Boolean r0 = this.zzy;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    protected final synchronized void zzaS(String r1, ValueCallback r2) {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (zzaE() == true) goto L8;
        evaluateJavascript(r1, null);     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L8:
        com.google.android.gms.ads.internal.util.client.zzm.zzj("#004 The webview is destroyed. Ignoring action.");     // Catch: Throwable -> L11
        monitor-exit(this);
    }

    protected final void zzaT(String r3) {
        if (PlatformVersion.isAtLeastKitKat() == true) goto L5;
        zzaX("javascript:".concat(r3));
        return;
    L5:
        if (zzaP() != null) goto L8;
        zzbj();
    L8:
        if (zzaP().booleanValue() == false) goto L11;
        zzaS(r3, null);
        return;
    L11:
        zzaX("javascript:".concat(r3));
    }

    final /* synthetic */ void zzaU(String r1, ValueCallback r2) {
        super.evaluateJavascript(r1, r2);
    }

    final /* synthetic */ void zzaV(String r1) {
        super.loadUrl(r1);
    }

    final /* synthetic */ void zzaW(String r1) {
        super.loadUrl("about:blank");
    }

    protected final synchronized void zzaX(String r2) {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (zzaE() == true) goto L8;
        loadUrl(r2);     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L8:
        com.google.android.gms.ads.internal.util.client.zzm.zzj("#004 The webview is destroyed. Ignoring action.");     // Catch: Throwable -> L11
        monitor-exit(this);
    }

    @VisibleForTesting
    final void zzaY(Boolean r2) {
        monitor-enter(this);
        this.zzy = r2;     // Catch: Throwable -> L7
        monitor-exit(this);     // Catch: Throwable -> L7
        com.google.android.gms.ads.internal.zzu.zzo().zzy(r2);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final boolean zzaZ() {
        boolean r1 = false;
        if (this.zzo.zzP() == false) goto L5;
    L6:
        com.google.android.gms.ads.internal.client.zzay.zzb();
        DisplayMetrics r0 = this.zzi;
        int r4 = com.google.android.gms.ads.internal.util.client.zzf.zzw(r0, r0.widthPixels);
        com.google.android.gms.ads.internal.client.zzay.zzb();
        DisplayMetrics r2 = this.zzi;
        int r5 = com.google.android.gms.ads.internal.util.client.zzf.zzw(r2, r2.heightPixels);
        Activity r3 = this.zzb.zza();
        if (r3 != null) goto L9;
    L12:
        int r6 = r4;
        int r7 = r5;
    L13:
        int r8 = this.zzS;
        if (r8 == r4) goto L16;
    L23:
        if (r8 == r4) goto L25;
    L26:
        r1 = true;
    L27:
        this.zzS = r4;
        this.zzR = r5;
        this.zzT = r6;
        this.zzU = r7;
        zzbuj r9 = new zzbuj(this, "");
        DisplayMetrics r10 = this.zzi;
        WindowManager r11 = this.zzW;
        r9.zzj(r4, r5, r6, r7, r10.density, r11.getDefaultDisplay().getRotation());
        return r1;
    L25:
        if (this.zzR == r5) goto L27;
    L16:
        if (this.zzR != r5) goto L23;
        if (this.zzT != r6) goto L23;
        if (this.zzU != r7) goto L23;
    L22:
        return false;
    L9:
        if (r3.getWindow() == null) goto L12;
        com.google.android.gms.ads.internal.zzu.zzp();
        int[] r12 = com.google.android.gms.ads.internal.util.zzt.zzQ(r3);
        com.google.android.gms.ads.internal.client.zzay.zzb();
        int r13 = com.google.android.gms.ads.internal.util.client.zzf.zzw(this.zzi, r12[0]);
        com.google.android.gms.ads.internal.client.zzay.zzb();
        r7 = com.google.android.gms.ads.internal.util.client.zzf.zzw(this.zzi, r12[1]);
        r6 = r13;
        goto L13
    L5:
        if (this.zzo.zzQ() == false) goto L22;
        goto L6
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final void zzaa() {
        if (this.zzJ != null) goto L5;
        zzbfc r0 = this.zzM;
        zzbfb r1 = this.zzK;
        zzbew.zza(r0.zza(), r1, new String[]{"aes2"});
        this.zzM.zza();
        zzbfb r2 = zzbfe.zzf();
        this.zzJ = r2;
        this.zzM.zzb("native:view_show", r2);
    L5:
        HashMap r3 = new HashMap(1);
        r3.put("version", this.zzf.afmaVersion);
        zzd("onshow", r3);
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final void zzab() {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final void zzac(boolean r2) {
        this.zzo.zzi(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final void zzad() {
        this.zzQ.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final synchronized void zzae(String r9, String r10, String r11) {
        monitor-enter(this);
    L16:
        th = move-exception;
        throw th;
    L4:
        if (zzaE() == true) goto L13;
        String[] r12 = new String[1];     // Catch: Throwable -> L16
        String r0 = (String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzO);     // Catch: Throwable -> L16
        JSONObject r1 = new JSONObject();     // Catch: Throwable -> L16
        r1.put("version", r0);     // Catch: JSONException -> L8 Throwable -> L16
        r1.put("sdk", "Google Mobile Ads");     // Catch: JSONException -> L8 Throwable -> L16
        r1.put("sdkVersion", "12.4.51-000");     // Catch: JSONException -> L8 Throwable -> L16
        String r2 = "<script>Object.defineProperty(window,'MRAID_ENV',{get:function(){return " + r1.toString() + "}});</script>";     // Catch: Throwable -> L16
    L10:
        r12[0] = r2;     // Catch: Throwable -> L16
        super.loadDataWithBaseURL(r9, zzcio.zzb(r10, r12), "text/html", "UTF-8", null);     // Catch: Throwable -> L16
        monitor-exit(this);
        return;
    L8:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("Unable to build MRAID_ENV", e);     // Catch: Throwable -> L16
        r2 = null;
        goto L10
    L13:
        com.google.android.gms.ads.internal.util.client.zzm.zzj("#004 The webview is destroyed. Ignoring action.");     // Catch: Throwable -> L16
        monitor-exit(this);
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final void zzaf() {
        if (this.zzL != null) goto L6;
        this.zzM.zza();
        zzbfb r0 = zzbfe.zzf();
        this.zzL = r0;
        this.zzM.zzb("native:view_load", r0);
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final void zzag(String r2, zzblp r3) {
        zzchl r0 = this.zzo;
        if (r0 == null) goto L6;
        r0.zzA(r2, r3);
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final void zzah() {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final synchronized void zzai(com.google.android.gms.ads.internal.overlay.zzm r1) {
        monitor-enter(this);
        this.zzp = r1;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final synchronized void zzaj(zzcix r1) {
        monitor-enter(this);
        this.zzs = r1;     // Catch: Throwable -> L6
        requestLayout();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final synchronized void zzak(zzbca r1) {
        monitor-enter(this);
        this.zzG = r1;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final synchronized void zzal(boolean r1) {
        monitor-enter(this);
        this.zzz = r1;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final void zzam() {
        setBackgroundColor(0);
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final void zzan(Context r2) {
        this.zzb.setBaseContext(r2);
        this.zzQ.zze(this.zzb.zza());
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final synchronized void zzao(boolean r3) {
        monitor-enter(this);
        com.google.android.gms.ads.internal.overlay.zzm r0 = this.zzp;     // Catch: Throwable -> L11
        if (r0 == null) goto L8;
        r0.zzy(this.zzo.zzP(), r3);     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L8:
        this.zzu = r3;     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L11:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final synchronized void zzap(zzbhh r1) {
        monitor-enter(this);
        this.zzF = r1;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final synchronized void zzaq(boolean r3) {
        monitor-enter(this);
        boolean r0 = this.zzw;     // Catch: Throwable -> L18
        this.zzw = r3;     // Catch: Throwable -> L18
        zzba();     // Catch: Throwable -> L18
        if (r3 == r0) goto L16;
        zzbeg r1 = zzbep.zzP;     // Catch: Throwable -> L18
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue() == true) goto L8;
    L9:
        zzbuj r2 = new zzbuj(this, "");     // Catch: Throwable -> L18
        if (true == r3) goto L12;
        String r4 = "default";
    L13:
        r2.zzl(r4);     // Catch: Throwable -> L18
        monitor-exit(this);
        return;
    L12:
        r4 = "expanded";
        goto L13
    L8:
        if (this.zzs.zzi() == false) goto L9;
    L16:
        monitor-exit(this);
        return;
    L18:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final synchronized void zzar(zzbhj r1) {
        monitor-enter(this);
        this.zzE = r1;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final synchronized void zzas(zzehe r1) {
        monitor-enter(this);
        this.zzr = r1;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final synchronized void zzat(zzehg r1) {
        monitor-enter(this);
        this.zzq = r1;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final synchronized void zzau(int r2) {
        monitor-enter(this);
        com.google.android.gms.ads.internal.overlay.zzm r0 = this.zzp;     // Catch: Throwable -> L10
        if (r0 == null) goto L8;
        r0.zzA(r2);     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final void zzav(boolean r1) {
        this.zzY = true;
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final synchronized void zzaw(com.google.android.gms.ads.internal.overlay.zzm r1) {
        monitor-enter(this);
        this.zzO = r1;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final synchronized void zzax(boolean r3) {
        monitor-enter(this);
        int r0 = this.zzH;     // Catch: Throwable -> L15
        int r1 = 1;
        if (true == r3) goto L6;
        r1 = -1;
    L6:
        int r2 = r0 + r1;     // Catch: Throwable -> L15
        this.zzH = r2;     // Catch: Throwable -> L15
        if (r2 > 0) goto L13;
        com.google.android.gms.ads.internal.overlay.zzm r4 = this.zzp;     // Catch: Throwable -> L15
        if (r4 == null) goto L13;
        r4.zzE();     // Catch: Throwable -> L15
        monitor-exit(this);
        return;
    L13:
        monitor-exit(this);
        return;
    L15:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final synchronized void zzay(boolean r2) {
        monitor-enter(this);
        if (r2 == true) goto L16;
    L6:
        com.google.android.gms.ads.internal.overlay.zzm r0 = this.zzp;     // Catch: Throwable -> L13
        if (r0 == null) goto L11;
        r0.zzB(r2);     // Catch: Throwable -> L13
        monitor-exit(this);
        return;
    L13:
        th = move-exception;
        throw th;
    L11:
        monitor-exit(this);
        return;
    L16:
        setBackgroundColor(0);     // Catch: Throwable -> L13
        goto L6
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final void zzaz(String r2, zzblp r3) {
        zzchl r0 = this.zzo;
        if (r0 == null) goto L6;
        r0.zzM(r2, r3);
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzbox
    public final void zzb(String r2, String r3) {
        zzaT(r2 + "(" + r3 + ");");
    }

    @Override // com.google.android.gms.internal.ads.zzbok
    public final void zzd(String r2, Map r3) {
        zze(r2, com.google.android.gms.ads.internal.client.zzay.zzb().zzj(r3));
        return;
    L5:
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Could not convert parameters to JSON.");
    }

    @Override // com.google.android.gms.internal.ads.zzdhi
    public final void zzdG() {
        zzchl r0 = this.zzo;
        if (r0 == null) goto L6;
        r0.zzdG();
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzdhi
    public final void zzdf() {
        zzchl r0 = this.zzo;
        if (r0 == null) goto L6;
        r0.zzdf();
        return;
    }

    @Override // com.google.android.gms.ads.internal.zzm
    public final synchronized void zzdg() {
        monitor-enter(this);
        com.google.android.gms.ads.internal.zzm r0 = this.zzg;     // Catch: Throwable -> L10
        if (r0 == null) goto L8;
        r0.zzdg();     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.zzm
    public final synchronized void zzdh() {
        monitor-enter(this);
        com.google.android.gms.ads.internal.zzm r0 = this.zzg;     // Catch: Throwable -> L10
        if (r0 == null) goto L8;
        r0.zzdh();     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzcee
    public final synchronized String zzdi() {
        monitor-enter(this);
        String r0 = this.zzA;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzban
    public final void zzdp(zzbam r1) {
        monitor-enter(this);
        boolean r2 = r1.zzj;     // Catch: Throwable -> L7
        this.zzC = r2;     // Catch: Throwable -> L7
        monitor-exit(this);     // Catch: Throwable -> L7
        zzbd(r2);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzbok
    public final void zze(String r3, JSONObject r4) {
        if (r4 != null) goto L4;
        r4 = new JSONObject();
    L4:
        String r5 = r4.toString();
        StringBuilder r0 = new StringBuilder();
        r0.append("(window.AFMA_ReceiveMessage || function() {})('");
        r0.append(r3);
        r0.append("',");
        r0.append(r5);
        r0.append(");");
        com.google.android.gms.ads.internal.util.client.zzm.zze("Dispatching AFMA event: ".concat(r0.toString()));
        zzaT(r0.toString());
    }

    @Override // com.google.android.gms.internal.ads.zzcee
    public final synchronized int zzf() {
        monitor-enter(this);
        int r0 = this.zzN;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzcee
    public final int zzg() {
        return getMeasuredHeight();
    }

    @Override // com.google.android.gms.internal.ads.zzcee
    public final int zzh() {
        return getMeasuredWidth();
    }

    @Override // com.google.android.gms.internal.ads.zzchd, com.google.android.gms.internal.ads.zzcik, com.google.android.gms.internal.ads.zzcee
    public final Activity zzi() {
        return this.zzb.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzchd, com.google.android.gms.internal.ads.zzcee
    public final com.google.android.gms.ads.internal.zza zzj() {
        return this.zzh;
    }

    @Override // com.google.android.gms.internal.ads.zzcee
    public final zzbfb zzk() {
        return this.zzK;
    }

    @Override // com.google.android.gms.internal.ads.zzbox
    public final void zzl(String r1, JSONObject r2) {
        zzb(r1, r2.toString());
    }

    @Override // com.google.android.gms.internal.ads.zzchd, com.google.android.gms.internal.ads.zzcee
    public final zzbfc zzm() {
        return this.zzM;
    }

    @Override // com.google.android.gms.internal.ads.zzchd, com.google.android.gms.internal.ads.zzcir, com.google.android.gms.internal.ads.zzcee
    public final VersionInfoParcel zzn() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.ads.zzcee
    public final zzcdt zzo() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzcee
    public final synchronized zzcfp zzp(String r2) {
        monitor-enter(this);
        Map r0 = this.zzV;     // Catch: Throwable -> L11
        if (r0 == null) goto L6;
        zzcfp r3 = (zzcfp) r0.get(r2);     // Catch: Throwable -> L11
        monitor-exit(this);
        return r3;
    L6:
        monitor-exit(this);
        return null;
    L11:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzchd, com.google.android.gms.internal.ads.zzcee
    public final synchronized zzcif zzq() {
        monitor-enter(this);
        zzcif r0 = this.zzB;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzcee
    public final synchronized String zzr() {
        monitor-enter(this);
        zzfgw r0 = this.zzl;     // Catch: Throwable -> L11
        if (r0 == null) goto L9;
        String r1 = r0.zzb;     // Catch: Throwable -> L11
        monitor-exit(this);
        return r1;
    L9:
        monitor-exit(this);
        return null;
    L11:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzchd, com.google.android.gms.internal.ads.zzcee
    public final synchronized void zzt(String r2, zzcfp r3) {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.zzV != null) goto L6;
        this.zzV = new HashMap();     // Catch: Throwable -> L9
    L6:
        this.zzV.put(r2, r3);     // Catch: Throwable -> L9
        monitor-exit(this);
    }

    @Override // com.google.android.gms.internal.ads.zzcee
    public final void zzu() {
        com.google.android.gms.ads.internal.overlay.zzm r0 = zzL();
        if (r0 == null) goto L6;
        r0.zzd();
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzcee
    public final void zzv(boolean r3, long r4) {
        HashMap r0 = new HashMap(2);
        if (true == r3) goto L5;
        String r5 = "0";
    L6:
        r0.put("success", r5);
        r0.put("duration", Long.toString(r4));
        zzd("onCacheAccessComplete", r0);
        return;
    L5:
        r5 = "1";
        goto L6
    }

    @Override // com.google.android.gms.internal.ads.zzcee
    public final synchronized void zzw() {
        monitor-enter(this);
        zzbhh r0 = this.zzF;     // Catch: Throwable -> L10
        if (r0 == null) goto L8;
        final zzdpt r1 = (zzdpt) r0;     // Catch: Throwable -> L10
        com.google.android.gms.ads.internal.util.zzt.zza.post(new zzdpr(r1));     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzcee
    public final void zzx(int r1) {
    }

    @Override // com.google.android.gms.internal.ads.zzcee
    public final void zzy(int r1) {
    }

    @Override // com.google.android.gms.internal.ads.zzcee
    public final void zzz(boolean r2) {
        this.zzo.zzD(false);
    }
}
