package com.google.android.gms.internal.ads;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.net.TrafficStats;
import android.net.Uri;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.view.ViewCompat;
import com.applovin.impl.sdk.d2;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.util.Predicate;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.huawei.hms.android.HwBuildEx;
import com.huawei.hms.framework.common.ContainerUtils;
import com.inmobi.commons.core.configs.CrashConfig;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes3.dex */
@ParametersAreNonnullByDefault
@VisibleForTesting
public class zzchl extends WebViewClient implements zzciv {
    public static final /* synthetic */ int zzb = 0;
    private boolean zzA;
    private int zzB;
    private boolean zzC;
    private final HashSet zzD;

    @Nullable
    private final zzegk zzE;
    private View.OnAttachStateChangeListener zzF;

    @Nullable
    protected zzcaf zza;
    private final zzchd zzc;

    @Nullable
    private final zzbdm zzd;
    private final HashMap zze;
    private final Object zzf;
    private com.google.android.gms.ads.internal.client.zza zzg;
    private com.google.android.gms.ads.internal.overlay.zzp zzh;
    private zzcit zzi;
    private zzciu zzj;
    private zzbkf zzk;
    private zzbkh zzl;
    private zzdhi zzm;
    private boolean zzn;
    private boolean zzo;
    private int zzp;
    private String zzq;
    private String zzr;
    private boolean zzs;
    private boolean zzt;
    private boolean zzu;
    private com.google.android.gms.ads.internal.overlay.zzaa zzv;

    @Nullable
    private zzbui zzw;
    private com.google.android.gms.ads.internal.zzb zzx;
    private zzbud zzy;
    private boolean zzz;

    @VisibleForTesting
    public zzchl(zzchd r1, @Nullable zzbdm r2, boolean r3, zzbui r4, @Nullable zzbud r5, @Nullable zzegk r6) {
        this.zze = new HashMap();
        this.zzf = new Object();
        this.zzp = 0;
        this.zzq = "";
        this.zzr = "";
        this.zzd = r2;
        this.zzc = r1;
        this.zzs = r3;
        this.zzw = r4;
        this.zzy = null;
        zzbeg r7 = zzbep.zzfM;
        this.zzD = new HashSet(Arrays.asList(((String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r7)).split(",")));
        this.zzE = r6;
    }

    @Nullable
    private static WebResourceResponse zzS() {
        zzbeg r0 = zzbep.zzaK;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L5;
        return null;
    L5:
        return new WebResourceResponse("", "", new ByteArrayInputStream(new byte[0]));
    }

    @Nullable
    private final WebResourceResponse zzT(String r13, Map r14) throws IOException {
        URL r0 = new URL(r13);
        TrafficStats.setThreadStatsTag(264);     // Catch: Throwable -> L70
        int r1 = 0;
    L4:
        r1 = r1 + 1;     // Catch: Throwable -> L70
        if (r1 > 20) goto L68;
        URLConnection r3 = r0.openConnection();     // Catch: Throwable -> L70
        r3.setConnectTimeout(HwBuildEx.VersionCodes.CUR_DEVELOPMENT);     // Catch: Throwable -> L70
        r3.setReadTimeout(HwBuildEx.VersionCodes.CUR_DEVELOPMENT);     // Catch: Throwable -> L70
        Iterator r4 = r14.entrySet().iterator();     // Catch: Throwable -> L70
    L8:
        if (r4.hasNext() == false) goto L11;
        Map.Entry r5 = (Map.Entry) r4.next();     // Catch: Throwable -> L70
        r3.addRequestProperty((String) r5.getKey(), (String) r5.getValue());     // Catch: Throwable -> L70
        goto L8
    L11:
        if ((r3 instanceof HttpURLConnection) == false) goto L67;
        HttpURLConnection r6 = (HttpURLConnection) r3;     // Catch: Throwable -> L70
        com.google.android.gms.ads.internal.zzu.zzp().zzf(this.zzc.getContext(), this.zzc.zzn().afmaVersion, false, r6, false, 60000);     // Catch: Throwable -> L70
        WebResourceResponse r7 = null;
        com.google.android.gms.ads.internal.util.client.zzl r8 = new com.google.android.gms.ads.internal.util.client.zzl(null);     // Catch: Throwable -> L70
        r8.zzc(r6, null);     // Catch: Throwable -> L70
        int r9 = r6.getResponseCode();     // Catch: Throwable -> L70
        r8.zze(r6, r9);     // Catch: Throwable -> L70
        if (r9 < 300) goto L33;
        if (r9 >= 400) goto L33;
        String r2 = r6.getHeaderField("Location");     // Catch: Throwable -> L70
        if (r2 == null) goto L32;
        if (r2.startsWith("tel:") == true) goto L64;
        URL r10 = new URL(r0, r2);     // Catch: Throwable -> L70
        String r11 = r10.getProtocol();     // Catch: Throwable -> L70
        if (r11 == null) goto L23;
        if (r11.equals("http") == true) goto L30;
        if (r11.equals("https") == true) goto L30;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Unsupported scheme: " + r11);     // Catch: Throwable -> L70
    L24:
        r7 = zzS();     // Catch: Throwable -> L70
    L30:
        com.google.android.gms.ads.internal.util.client.zzm.zze("Redirecting to " + r2);     // Catch: Throwable -> L70
        r6.disconnect();     // Catch: Throwable -> L70
        r0 = r10;
        goto L4
    L23:
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Protocol is null");     // Catch: Throwable -> L70
    L64:
        TrafficStats.clearThreadStatsTag();
        return r7;
    L32:
        throw new IOException("Missing Location header in redirect");     // Catch: Throwable -> L70
    L33:
        com.google.android.gms.ads.internal.zzu.zzp();     // Catch: Throwable -> L70
        com.google.android.gms.ads.internal.zzu.zzp();     // Catch: Throwable -> L70
        String r15 = r6.getContentType();     // Catch: Throwable -> L70
        String r12 = "";
        if (TextUtils.isEmpty(r15) == false) goto L37;
        String r16 = "";
    L38:
        com.google.android.gms.ads.internal.zzu.zzp();     // Catch: Throwable -> L70
        String r17 = r6.getContentType();     // Catch: Throwable -> L70
        if (TextUtils.isEmpty(r17) == false) goto L41;
    L40:
        String r18 = r12;
        Map<String, List<String>> r19 = r6.getHeaderFields();     // Catch: Throwable -> L70
        HashMap r110 = new HashMap(r19.size());     // Catch: Throwable -> L70
        Iterator<Map.Entry<String, List<String>>> r111 = r19.entrySet().iterator();     // Catch: Throwable -> L70
    L55:
        if (r111.hasNext() == false) goto L63;
        Map.Entry<String, List<String>> r20 = r111.next();     // Catch: Throwable -> L70
        if (r20.getKey() == null) goto L55;
        if (r20.getValue() == null) goto L55;
        if (r20.getValue().isEmpty() == true) goto L55;
        r110.put(r20.getKey(), r20.getValue().get(0));     // Catch: Throwable -> L70
        goto L55
    L63:
        r7 = com.google.android.gms.ads.internal.zzu.zzq().zzb(r16, r18, r6.getResponseCode(), r6.getResponseMessage(), r110, r6.getInputStream());     // Catch: Throwable -> L70
        goto L64
    L41:
        String[] r112 = r17.split(";");     // Catch: Throwable -> L70
        if (r112.length == 1) goto L40;
        int r21 = 1;
    L46:
        if (r21 >= r112.length) goto L40;
        if (r112[r21].trim().startsWith("charset") == false) goto L52;
        String[] r22 = r112[r21].trim().split(ContainerUtils.KEY_VALUE_DELIMITER);     // Catch: Throwable -> L70
        if (r22.length <= 1) goto L52;
        r12 = r22[1].trim();     // Catch: Throwable -> L70
    L52:
        r21 = r21 + 1;     // Catch: Throwable -> L70
        goto L46
    L37:
        r16 = r15.split(";")[0].trim();     // Catch: Throwable -> L70
        goto L38
    L67:
        throw new IOException("Invalid protocol.");     // Catch: Throwable -> L70
    L68:
        TrafficStats.clearThreadStatsTag();
        throw new IOException("Too many redirects (20)");
    L70:
        th = move-exception;
        TrafficStats.clearThreadStatsTag();
        throw th;
    }

    private final void zzU(Map r5, List r6, String r7) {
        if (com.google.android.gms.ads.internal.util.zze.zzc() == false) goto L8;
        com.google.android.gms.ads.internal.util.zze.zza("Received GMSG: ".concat(r7));
        Iterator r8 = r5.keySet().iterator();
    L6:
        if (r8.hasNext() == false) goto L8;
        String r0 = (String) r8.next();
        com.google.android.gms.ads.internal.util.zze.zza("  " + r0 + ": " + ((String) r5.get(r0)));
    L8:
        Iterator r9 = r6.iterator();
    L10:
        if (r9.hasNext() == false) goto L12;
        ((zzblp) r9.next()).zza(this.zzc, r5);
        goto L10
    }

    private final void zzV() {
        View.OnAttachStateChangeListener r0 = this.zzF;
        if (r0 != null) goto L5;
        return;
    L5:
        ((View) this.zzc).removeOnAttachStateChangeListener(r0);
    }

    private final void zzW(final View r3, final zzcaf r4, final int r5) {
        if (r4.zzi() == false) goto L9;
        if (r5 <= 0) goto L10;
        r4.zzg(r3);
        if (r4.zzi() == false) goto L11;
        com.google.android.gms.ads.internal.util.zzt.zza.postDelayed(new zzche(this, r3, r4, r5), 100);
        return;
    L11:
        return;
    L10:
        return;
    }

    private static final boolean zzX(zzchd r1) {
        if (r1.zzD() != null) goto L5;
        return false;
    L5:
        return r1.zzD().zzaj;
    }

    private static final boolean zzY(boolean r0, zzchd r1) {
        if (r0 == true) goto L4;
        return false;
    L4:
        if (r1.zzO().zzi() == false) goto L6;
        return false;
    L6:
        if (r1.zzU().equals("interstitial_mb") == true) goto L12;
        return true;
    L12:
        return false;
    }

    static /* bridge */ /* synthetic */ void zze(zzchl r0, Map r1, List r2, String r3) {
        r0.zzU(r1, r2, r3);
    }

    static /* bridge */ /* synthetic */ void zzf(zzchl r0, View r1, zzcaf r2, int r3) {
        r0.zzW(r1, r2, 10);
    }

    @Override // com.google.android.gms.ads.internal.client.zza
    public final void onAdClicked() {
        com.google.android.gms.ads.internal.client.zza r0 = this.zzg;
        if (r0 == null) goto L6;
        r0.onAdClicked();
        return;
    }

    @Override // android.webkit.WebViewClient
    public final void onLoadResource(WebView r2, String r3) {
        com.google.android.gms.ads.internal.util.zze.zza("Loading resource: ".concat(String.valueOf(r3)));
        Uri r4 = Uri.parse(r3);
        if ("gmsg".equalsIgnoreCase(r4.getScheme()) == true) goto L5;
        return;
    L5:
        if ("mobileads.google.com".equalsIgnoreCase(r4.getHost()) == false) goto L9;
        zzj(r4);
        return;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView r2, String r3) {
        Object r4 = this.zzf;
        monitor-enter(r4);
    L19:
        th = move-exception;
        throw th;
    L5:
        if (this.zzc.zzaE() == false) goto L9;
        com.google.android.gms.ads.internal.util.zze.zza("Blank page loaded, 1...");     // Catch: Throwable -> L19
        this.zzc.zzX();     // Catch: Throwable -> L19
        monitor-exit(r4);     // Catch: Throwable -> L19
        return;
    L9:
        monitor-exit(r4);     // Catch: Throwable -> L19
        this.zzz = true;
        zzciu r5 = this.zzj;
        if (r5 == null) goto L13;
        r5.zza();
        this.zzj = null;
    L13:
        zzg();
        if (this.zzc.zzL() == null) goto L23;
        zzbeg r6 = zzbep.zzlR;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r6)).booleanValue() == false) goto L24;
        this.zzc.zzL().zzG(r3);
        return;
    L24:
        return;
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView r1, int r2, String r3, String r4) {
        this.zzo = true;
        this.zzp = r2;
        this.zzq = r3;
        this.zzr = r4;
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(AvailableCode.ERROR_NO_ACTIVITY)
    public final boolean onRenderProcessGone(WebView r2, RenderProcessGoneDetail r3) {
        return this.zzc.zzaD(com.applovin.impl.adview.f0.a(r3), d2.a(r3));
    }

    @Override // android.webkit.WebViewClient
    @Nullable
    public final WebResourceResponse shouldInterceptRequest(WebView r1, String r2) {
        return zzc(r2, Collections.emptyMap());
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideKeyEvent(WebView r1, KeyEvent r2) {
        int r3 = r2.getKeyCode();
        if (r3 != 79) goto L5;
        return true;
    L5:
        if (r3 == 222) goto L12;
        switch(r3) {
            case 85: goto L13;
            case 86: goto L13;
            case 87: goto L13;
            case 88: goto L13;
            case 89: goto L13;
            case 90: goto L13;
            case 91: goto L13;
            default: goto L7;
        };
    L7:
        switch(r3) {
            case 126: goto L14;
            case 127: goto L14;
            case 128: goto L14;
            case 129: goto L14;
            case 130: goto L14;
            default: goto L8;
        };
    L8:
        return false;
    L14:
        return true;
    L13:
        return true;
    L12:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView r13, String r14) {
        com.google.android.gms.ads.internal.util.zze.zza("AdWebView shouldOverrideUrlLoading: ".concat(String.valueOf(r14)));
        Uri r0 = Uri.parse(r14);
        if ("gmsg".equalsIgnoreCase(r0.getScheme()) == false) goto L8;
        if ("mobileads.google.com".equalsIgnoreCase(r0.getHost()) == false) goto L8;
        zzj(r0);
    L49:
        return true;
    L8:
        if (this.zzn == false) goto L27;
        if (r13 != this.zzc.zzG()) goto L27;
        String r1 = r0.getScheme();
        if ("http".equalsIgnoreCase(r1) == false) goto L14;
    L15:
        com.google.android.gms.ads.internal.client.zza r2 = this.zzg;
        if (r2 == null) goto L21;
        r2.onAdClicked();
        zzcaf r3 = this.zza;
        if (r3 == null) goto L20;
        r3.zzh(r14);
    L20:
        this.zzg = null;
    L21:
        zzdhi r4 = this.zzm;
        if (r4 == null) goto L25;
        r4.zzdG();
        this.zzm = null;
    L25:
        return super.shouldOverrideUrlLoading(r13, r14);
    L14:
        if ("https".equalsIgnoreCase(r1) == true) goto L15;
    L27:
        if (this.zzc.zzG().willNotDraw() == false) goto L51;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("AdWebView unable to handle URL: ".concat(String.valueOf(r14)));
        goto L49
    L51:
        zzaxd r15 = this.zzc.zzI();     // Catch: zzaxe -> L40
        zzfhs r5 = this.zzc.zzS();     // Catch: zzaxe -> L40
        zzbeg r6 = zzbep.zzlW;     // Catch: zzaxe -> L40
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r6)).booleanValue() == false) goto L35;
        if (r5 == null) goto L35;
        if (r15 != null) goto L33;
    L50:
    L41:
        com.google.android.gms.ads.internal.zzb r16 = this.zzx;
        if (r16 != null) goto L44;
    L47:
        zzu(new com.google.android.gms.ads.internal.overlay.zzc("android.intent.action.VIEW", r0.toString(), null, null, null, null, null, null), true, false);
        goto L49
    L44:
        if (r16.zzc() == true) goto L47;
        this.zzx.zzb(r14);
        goto L49
    L33:
        if (r15.zzf(r0) == false) goto L50;
        Context r17 = this.zzc.getContext();     // Catch: zzaxe -> L40
        zzchd r7 = this.zzc;     // Catch: zzaxe -> L40
        Activity r8 = r7.zzi();     // Catch: zzaxe -> L40
        r0 = r5.zza(r0, r17, (View) r7, r8);     // Catch: zzaxe -> L40
    L35:
        if (r15 == null) goto L50;
        if (r15.zzf(r0) == false) goto L50;
        Context r9 = this.zzc.getContext();     // Catch: zzaxe -> L40
        zzchd r10 = this.zzc;     // Catch: zzaxe -> L40
        Activity r11 = r10.zzi();     // Catch: zzaxe -> L40
        r0 = r15.zza(r0, r9, (View) r10, r11);     // Catch: zzaxe -> L40
    L40:
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Unable to append parameter to URL: ".concat(String.valueOf(r14)));
        goto L41
    }

    public final void zzA(String r4, zzblp r5) {
        Object r0 = this.zzf;
        monitor-enter(r0);
        List r1 = (List) this.zze.get(r4);     // Catch: Throwable -> L10
        if (r1 != null) goto L7;
        r1 = new CopyOnWriteArrayList();     // Catch: Throwable -> L10
        this.zze.put(r4, r1);     // Catch: Throwable -> L10
    L7:
        r1.add(r5);     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzciv
    public final void zzB(zzcit r1) {
        this.zzi = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzciv
    public final void zzC(int r2, int r3) {
        zzbud r0 = this.zzy;
        if (r0 == null) goto L6;
        r0.zze(r2, r3);
        return;
    }

    public final void zzD(boolean r1) {
        this.zzn = false;
    }

    @Override // com.google.android.gms.internal.ads.zzciv
    public final void zzE(boolean r2) {
        Object r0 = this.zzf;
        monitor-enter(r0);
        this.zzu = r2;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzciv
    public final void zzF() {
        Object r0 = this.zzf;
        monitor-enter(r0);
        this.zzn = false;     // Catch: Throwable -> L8
        this.zzs = true;     // Catch: Throwable -> L8
        zzcci.zze.execute(new zzchf(this));     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzciv
    public final void zzG(boolean r2) {
        Object r3 = this.zzf;
        monitor-enter(r3);
        this.zzt = true;     // Catch: Throwable -> L8
        monitor-exit(r3);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzciv
    public final void zzH(zzciu r1) {
        this.zzj = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzciv
    public final void zzI(zzcqd r4, @Nullable zzefz r5, @Nullable zzfoe r6) {
        zzL("/click");
        if (r5 == null) goto L7;
        if (r6 == null) goto L7;
        zzA("/click", new zzfhw(this.zzm, r4, r6, r5));
        return;
    L7:
        zzA("/click", new zzbkn(this.zzm, r4));
    }

    @Override // com.google.android.gms.internal.ads.zzciv
    public final void zzJ(zzcqd r4) {
        zzL("/click");
        zzA("/click", new zzbkn(this.zzm, r4));
    }

    @Override // com.google.android.gms.internal.ads.zzciv
    public final void zzK(zzcqd r9, @Nullable zzefz r10, @Nullable zzdvc r11) {
        zzL("/open");
        zzA("/open", new zzbmb(this.zzx, this.zzy, r10, r11, r9));
    }

    public final void zzL(String r3) {
        Object r0 = this.zzf;
        monitor-enter(r0);
        List r4 = (List) this.zze.get(r3);     // Catch: Throwable -> L11
        if (r4 != null) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    L8:
        r4.clear();     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        throw th;
    }

    public final void zzM(String r3, zzblp r4) {
        Object r0 = this.zzf;
        monitor-enter(r0);
        List r5 = (List) this.zze.get(r3);     // Catch: Throwable -> L11
        if (r5 != null) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    L8:
        r5.remove(r4);     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        throw th;
    }

    public final void zzN(String r6, Predicate r7) {
        Object r0 = this.zzf;
        monitor-enter(r0);
        List r8 = (List) this.zze.get(r6);     // Catch: Throwable -> L17
        if (r8 != null) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L17
        return;
    L8:
        ArrayList r1 = new ArrayList();     // Catch: Throwable -> L17
        Iterator r2 = r8.iterator();     // Catch: Throwable -> L17
    L10:
        if (r2.hasNext() == false) goto L14;
        zzblp r3 = (zzblp) r2.next();     // Catch: Throwable -> L17
        if (r7.apply(r3) == false) goto L10;
        r1.add(r3);     // Catch: Throwable -> L17
        goto L10
    L14:
        r8.removeAll(r1);     // Catch: Throwable -> L17
        monitor-exit(r0);     // Catch: Throwable -> L17
        return;
    L17:
        th = move-exception;
        throw th;
    }

    public final boolean zzO() {
        Object r0 = this.zzf;
        monitor-enter(r0);
        boolean r1 = this.zzu;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzciv
    public final boolean zzP() {
        Object r0 = this.zzf;
        monitor-enter(r0);
        boolean r1 = this.zzs;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    public final boolean zzQ() {
        Object r0 = this.zzf;
        monitor-enter(r0);
        boolean r1 = this.zzt;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzciv
    public final void zzR(@Nullable com.google.android.gms.ads.internal.client.zza r18, @Nullable zzbkf r19, @Nullable com.google.android.gms.ads.internal.overlay.zzp r20, @Nullable zzbkh r21, @Nullable com.google.android.gms.ads.internal.overlay.zzaa r22, boolean r23, @Nullable zzbls r24, @Nullable com.google.android.gms.ads.internal.zzb r25, @Nullable zzbuk r26, @Nullable zzcaf r27, @Nullable final zzefz r28, @Nullable final zzfoe r29, @Nullable zzdvc r30, @Nullable zzbmj r31, @Nullable zzdhi r32, @Nullable zzbmi r33, @Nullable zzbmc r34, @Nullable zzblq r35, @Nullable zzcqd r36) {
        if (r25 != null) goto L5;
        com.google.android.gms.ads.internal.zzb r8 = new com.google.android.gms.ads.internal.zzb(this.zzc.getContext(), r27, null);
    L6:
        this.zzy = new zzbud(this.zzc, r26);
        this.zza = r27;
        zzbeg r5 = zzbep.zzaS;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r5)).booleanValue() == false) goto L9;
        zzA("/adMetadata", new zzbke(r19));
    L9:
        if (r21 == null) goto L11;
        zzA("/appEvent", new zzbkg(r21));
    L11:
        zzA("/backButton", zzblo.zzj);
        zzA("/refresh", zzblo.zzk);
        zzA("/canOpenApp", zzblo.zzb);
        zzA("/canOpenURLs", zzblo.zza);
        zzA("/canOpenIntents", zzblo.zzc);
        zzA("/close", zzblo.zzd);
        zzA("/customClose", zzblo.zze);
        zzA("/instrument", zzblo.zzn);
        zzA("/delayPageLoaded", zzblo.zzp);
        zzA("/delayPageClosed", zzblo.zzq);
        zzA("/getLocationInfo", zzblo.zzr);
        zzA("/log", zzblo.zzg);
        zzA("/mraid", new zzblw(r8, this.zzy, r26));
        zzbui r4 = this.zzw;
        if (r4 == null) goto L14;
        zzA("/mraidLoaded", r4);
    L14:
        com.google.android.gms.ads.internal.zzb r6 = r8;
        com.google.android.gms.ads.internal.zzb r16 = r8;
        zzA("/open", new zzbmb(r6, this.zzy, r28, r30, r36));
        zzA("/precache", new zzcfq());
        zzA("/touch", zzblo.zzi);
        zzA("/video", zzblo.zzl);
        zzA("/videoMeta", zzblo.zzm);
        if (r28 == null) goto L18;
        if (r29 == null) goto L18;
        zzA("/click", new zzfhw(r32, r36, r29, r28));
        zzblp r1 = new zzfhx(r29, r28);
    L19:
        zzA("/httpTrack", r1);
        zzchd r2 = this.zzc;
        if (com.google.android.gms.ads.internal.zzu.zzn().zzp(r2.getContext()) == false) goto L25;
        Map r3 = new HashMap();
        if (this.zzc.zzD() == null) goto L24;
        r3 = this.zzc.zzD().zzax;
    L24:
        zzA("/logScionEvent", new zzblv(this.zzc.getContext(), r3));
    L25:
        if (r24 == null) goto L27;
        zzA("/setInterstitialProperties", new zzblr(r24));
    L27:
        if (r31 == null) goto L31;
        zzbeg r7 = zzbep.zziU;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r7)).booleanValue() == false) goto L31;
        zzA("/inspectorNetworkExtras", r31);
    L31:
        zzbeg r9 = zzbep.zzjn;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r9)).booleanValue() == false) goto L35;
        if (r33 == null) goto L35;
        zzA("/shareSheet", r33);
    L35:
        zzbeg r10 = zzbep.zzjs;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r10)).booleanValue() == false) goto L39;
        if (r34 == null) goto L39;
        zzA("/inspectorOutOfContextTest", r34);
    L39:
        zzbeg r11 = zzbep.zzjw;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r11)).booleanValue() == true) goto L42;
    L44:
        zzbeg r12 = zzbep.zzlz;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r12)).booleanValue() == false) goto L47;
        zzA("/bindPlayStoreOverlay", zzblo.zzu);
        zzA("/presentPlayStoreOverlay", zzblo.zzv);
        zzA("/expandPlayStoreOverlay", zzblo.zzw);
        zzA("/collapsePlayStoreOverlay", zzblo.zzx);
        zzA("/closePlayStoreOverlay", zzblo.zzy);
    L47:
        zzbeg r13 = zzbep.zzdi;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r13)).booleanValue() == false) goto L50;
        zzA("/setPAIDPersonalizationEnabled", zzblo.zzA);
        zzA("/resetPAID", zzblo.zzz);
    L50:
        zzbeg r14 = zzbep.zzlQ;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r14)).booleanValue() == false) goto L57;
        zzchd r15 = this.zzc;
        if (r15.zzD() == null) goto L57;
        if (r15.zzD().zzas == false) goto L57;
        zzA("/writeToLocalStorage", zzblo.zzB);
        zzA("/clearLocalStorageKeys", zzblo.zzC);
    L57:
        this.zzg = r18;
        this.zzh = r20;
        this.zzk = r19;
        this.zzl = r21;
        this.zzv = r22;
        this.zzx = r16;
        this.zzm = r32;
        this.zzn = r23;
        return;
    L42:
        if (r35 == null) goto L44;
        zzA("/inspectorStorage", r35);
    L18:
        zzA("/click", new zzbkn(r32, r36));
        r1 = zzblo.zzf;
        goto L19
    L5:
        r8 = r25;
        goto L6
    }

    public final ViewTreeObserver.OnGlobalLayoutListener zza() {
        Object r0 = this.zzf;
        monitor-enter(r0);
        monitor-exit(r0);     // Catch: Throwable -> L7
        return null;
    L7:
        th = move-exception;
        throw th;
    }

    public final ViewTreeObserver.OnScrollChangedListener zzb() {
        Object r0 = this.zzf;
        monitor-enter(r0);
        monitor-exit(r0);     // Catch: Throwable -> L7
        return null;
    L7:
        th = move-exception;
        throw th;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v9 */
    @Nullable
    protected final WebResourceResponse zzc(String r19, Map r20) {
        Map r5 = new HashMap();     // Catch: Throwable -> L81 Exception -> L83
        if (this.zzc.zzD() == null) goto L6;
        r5 = this.zzc.zzD().zzax;     // Catch: Throwable -> L81 Exception -> L83
    L6:
        String r6 = zzcaw.zzc(r19, this.zzc.getContext(), this.zzC, r5);     // Catch: Throwable -> L81 Exception -> L83
        if (r6.equals(r19) == false) goto L9;
        zzbcy r7 = zzbcy.zza(Uri.parse(r19));     // Catch: Throwable -> L81 Exception -> L83
        if (r7 == null) goto L74;
        HashMap r13 = new HashMap();     // Catch: Throwable -> L81 Exception -> L83
        r13.put("Access-Control-Allow-Origin", "*");     // Catch: Throwable -> L81 Exception -> L83
        Uri r8 = Uri.parse(r19);     // Catch: Throwable -> L81 Exception -> L83
        if (r8.getQueryParameterNames().contains("range") == false) goto L20;
        List r2 = zzfyt.zzc(zzfxr.zzc('-')).zzf(r8.getQueryParameter("range"));     // Catch: Throwable -> L81 Exception -> L83
        if (r2.size() != 2) goto L20;
        int r9 = Integer.parseInt((String) r2.get(0));     // Catch: Throwable -> L81 Exception -> L83
        int r3 = Integer.parseInt((String) r2.get(1)) + 1;     // Catch: Throwable -> L81 Exception -> L83
        if (r9 <= 0) goto L19;
        r7.zzh = r9;     // Catch: Throwable -> L81 Exception -> L83
    L19:
        int r4 = r3 - r9;     // Catch: Throwable -> L81 Exception -> L83
    L22:
        final ?? r10 = "X-Afma-Gcache-HasAdditionalMetadataFromReadV2";
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzeo)).booleanValue() == false) goto L61;
        r7.zzi = zzfyv.zzc(this.zzc.zzr());     // Catch: Throwable -> L81 Exception -> L83
        r7.zzj = this.zzc.zzf();     // Catch: Throwable -> L81 Exception -> L83
        if (r7.zzg == false) goto L28;
        Object r11 = com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzeq);     // Catch: Throwable -> L81 Exception -> L83
    L89:
        long r12 = ((Long) r11).longValue();     // Catch: Throwable -> L81 Exception -> L83
        long r16 = com.google.android.gms.ads.internal.zzu.zzB().elapsedRealtime();     // Catch: Throwable -> L81 Exception -> L83
        com.google.android.gms.ads.internal.zzu.zzd();     // Catch: Throwable -> L81 Exception -> L83
        Future r14 = zzbdj.zza(this.zzc.getContext(), r7);     // Catch: Throwable -> L81 Exception -> L83
        zzbdk r15 = (zzbdk) r14.get(r12, TimeUnit.MILLISECONDS);     // Catch: Throwable -> L46 InterruptedException -> L48 Throwable -> L55
        r13.put("X-Afma-Gcache-HasAdditionalMetadataFromReadV2", Boolean.toString(r15.zzd()));     // Catch: Throwable -> L40 InterruptedException -> L42 Throwable -> L44
        r13.put("X-Afma-Gcache-IsGcacheHit", Boolean.toString(r15.zzf()));     // Catch: Throwable -> L40 InterruptedException -> L42 Throwable -> L44
        r13.put("X-Afma-Gcache-IsDownloaded", Boolean.toString(r15.zze()));     // Catch: Throwable -> L40 InterruptedException -> L42 Throwable -> L44
        r13.put("X-Afma-Gcache-CachedBytes", Long.toString(r15.zza()));     // Catch: Throwable -> L40 InterruptedException -> L42 Throwable -> L44
        InputStream r17 = r15.zzc();     // Catch: Throwable -> L40 InterruptedException -> L42 Throwable -> L44
        if (r4 != (-1)) goto L94;
    L38:
        final long r18 = com.google.android.gms.ads.internal.zzu.zzB().elapsedRealtime() - r16;     // Catch: Throwable -> L81 Exception -> L83
        final boolean r110 = true;
        com.google.android.gms.ads.internal.util.zzt.zza.post(new zzchh(this, r110, r18));     // Catch: Throwable -> L81 Exception -> L83
        String r21 = "Cache connection took " + r18 + "ms";     // Catch: Throwable -> L81 Exception -> L83
    L51:
        com.google.android.gms.ads.internal.util.zze.zza(r21);     // Catch: Throwable -> L81 Exception -> L83
        InputStream r111 = r17;
    L70:
        if (r111 == null) goto L74;
        return new WebResourceResponse("", "", CrashConfig.DEFAULT_MAX_NO_OF_LINES, "OK", r13, r111);
    L94:
        r17 = zzgdm.zza(r17, r4);     // Catch: InterruptedException -> L36 Throwable -> L37 Throwable -> L40
    L36:
        boolean r22 = true;
    L43:
        final boolean r112 = true;
    L49:
        r14.cancel(r22);     // Catch: Throwable -> L53
        Thread.currentThread().interrupt();     // Catch: Throwable -> L53
        final long r23 = com.google.android.gms.ads.internal.zzu.zzB().elapsedRealtime() - r16;     // Catch: Throwable -> L81 Exception -> L83
        com.google.android.gms.ads.internal.util.zzt.zza.post(new zzchh(this, r112, r23));     // Catch: Throwable -> L81 Exception -> L83
        r21 = "Cache connection took " + r23 + "ms";     // Catch: Throwable -> L81 Exception -> L83
        r10 = r112;
    L88:
    L37:
        boolean r24 = true;
    L45:
        final boolean r113 = true;
    L56:
        r14.cancel(r24);     // Catch: Throwable -> L53
        final long r25 = com.google.android.gms.ads.internal.zzu.zzB().elapsedRealtime() - r16;     // Catch: Throwable -> L81 Exception -> L83
        com.google.android.gms.ads.internal.util.zzt.zza.post(new zzchh(this, r113, r25));     // Catch: Throwable -> L81 Exception -> L83
        r21 = "Cache connection took " + r25 + "ms";     // Catch: Throwable -> L81 Exception -> L83
        r10 = r113;
        goto L88
    L40:
        th = th;
        r10 = 1;
    L59:
        final long r26 = com.google.android.gms.ads.internal.zzu.zzB().elapsedRealtime() - r16;     // Catch: Throwable -> L81 Exception -> L83
        com.google.android.gms.ads.internal.util.zzt.zza.post(new zzchh(this, r10, r26));     // Catch: Throwable -> L81 Exception -> L83
        com.google.android.gms.ads.internal.util.zze.zza("Cache connection took " + r26 + "ms");     // Catch: Throwable -> L81 Exception -> L83
        throw th;     // Catch: Throwable -> L81 Exception -> L83
    L42:
        r22 = true;
        r17 = null;
    L44:
        r24 = true;
        r17 = null;
        goto L45
    L48:
        r22 = true;
        r17 = null;
        r112 = false;
    L55:
        r24 = true;
        r17 = null;
        r113 = false;
    L46:
        th = th;
        r10 = 0;
    L53:
        th = th;
        goto L59
    L28:
        r11 = com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzep);     // Catch: Throwable -> L81 Exception -> L83
        goto L89
    L61:
        zzbcv r27 = com.google.android.gms.ads.internal.zzu.zzc().zzb(r7);     // Catch: Throwable -> L81 Exception -> L83
        if (r27 != null) goto L64;
    L69:
        r111 = null;
        goto L70
    L64:
        if (r27.zze() == false) goto L69;
        r13.put("X-Afma-Gcache-HasAdditionalMetadataFromReadV2", Boolean.toString(r27.zzd()));     // Catch: Throwable -> L81 Exception -> L83
        r13.put("X-Afma-Gcache-IsGcacheHit", Boolean.toString(r27.zzg()));     // Catch: Throwable -> L81 Exception -> L83
        r13.put("X-Afma-Gcache-IsDownloaded", Boolean.toString(r27.zzf()));     // Catch: Throwable -> L81 Exception -> L83
        r13.put("X-Afma-Gcache-CachedBytes", Long.toString(r27.zza()));     // Catch: Throwable -> L81 Exception -> L83
        InputStream r28 = r27.zzc();     // Catch: Throwable -> L81 Exception -> L83
        if (r4 == (-1)) goto L68;
        r111 = zzgdm.zza(r28, r4);     // Catch: Throwable -> L81 Exception -> L83
        goto L70
    L68:
        r111 = r28;
    L20:
        r4 = -1;
    L74:
        if (com.google.android.gms.ads.internal.util.client.zzl.zzk() == true) goto L76;
        return null;
    L76:
        if (((Boolean) zzbgg.zzb.zze()).booleanValue() == true) goto L78;
        return null;
    L78:
        return zzT(r19, r20);
    L9:
        return zzT(r6, r20);
    L81:
        e = move-exception;
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "AdWebViewClient.interceptRequest");
        return zzS();
    }

    @Override // com.google.android.gms.internal.ads.zzciv
    public final com.google.android.gms.ads.internal.zzb zzd() {
        return this.zzx;
    }

    @Override // com.google.android.gms.internal.ads.zzdhi
    public final void zzdG() {
        zzdhi r0 = this.zzm;
        if (r0 == null) goto L6;
        r0.zzdG();
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzdhi
    public final void zzdf() {
        zzdhi r0 = this.zzm;
        if (r0 == null) goto L6;
        r0.zzdf();
        return;
    }

    public final void zzg() {
        if (this.zzi != null) goto L5;
    L23:
        this.zzc.zzaf();
        return;
    L5:
        if (this.zzz == false) goto L9;
        if (this.zzB > 0) goto L9;
    L12:
        zzbeg r0 = zzbep.zzbR;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L15;
    L17:
        zzcit r1 = this.zzi;
        boolean r2 = false;
        if (this.zzA == false) goto L20;
    L22:
        r1.zza(r2, this.zzp, this.zzq, this.zzr);
        this.zzi = null;
        goto L23
    L20:
        if (this.zzo == true) goto L22;
        r2 = true;
        goto L22
    L15:
        if (this.zzc.zzm() == null) goto L17;
        zzbew.zza(this.zzc.zzm().zza(), this.zzc.zzk(), new String[]{"awfllc"});
    L9:
        if (this.zzA == true) goto L12;
        if (this.zzo == false) goto L23;
        goto L12
    }

    public final void zzh() {
        zzcaf r0 = this.zza;
        if (r0 == null) goto L5;
        r0.zze();
        this.zza = null;
    L5:
        zzV();
        Object r1 = this.zzf;
        monitor-enter(r1);
        this.zze.clear();     // Catch: Throwable -> L12
        this.zzg = null;     // Catch: Throwable -> L12
        this.zzh = null;     // Catch: Throwable -> L12
        this.zzi = null;     // Catch: Throwable -> L12
        this.zzj = null;     // Catch: Throwable -> L12
        this.zzk = null;     // Catch: Throwable -> L12
        this.zzl = null;     // Catch: Throwable -> L12
        this.zzn = false;     // Catch: Throwable -> L12
        this.zzs = false;     // Catch: Throwable -> L12
        this.zzt = false;     // Catch: Throwable -> L12
        this.zzv = null;     // Catch: Throwable -> L12
        this.zzx = null;     // Catch: Throwable -> L12
        this.zzw = null;     // Catch: Throwable -> L12
        zzbud r2 = this.zzy;     // Catch: Throwable -> L12
        if (r2 == null) goto L10;
        r2.zza(true);     // Catch: Throwable -> L12
        this.zzy = null;     // Catch: Throwable -> L12
    L10:
        monitor-exit(r1);     // Catch: Throwable -> L12
        return;
    L12:
        th = move-exception;
        throw th;
    }

    public final void zzi(boolean r1) {
        this.zzC = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzciv
    public final void zzj(Uri r6) {
        com.google.android.gms.ads.internal.util.zze.zza("Received GMSG: ".concat(String.valueOf(r6)));
        HashMap r0 = this.zze;
        String r1 = r6.getPath();
        List r2 = (List) r0.get(r1);
        if (r1 == null) goto L17;
        if (r2 == null) goto L17;
        String r3 = r6.getEncodedQuery();
        zzbeg r4 = zzbep.zzfL;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r4)).booleanValue() == true) goto L9;
    L15:
        com.google.android.gms.ads.internal.zzu.zzp();
        zzU(com.google.android.gms.ads.internal.util.zzt.zzP(r6), r2, r1);
        return;
    L9:
        if (this.zzD.contains(r1) == false) goto L15;
        if (r3 == null) goto L15;
        zzbeg r5 = zzbep.zzfN;
        int r7 = ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r5)).intValue();
        if (r3.length() < r7) goto L15;
        com.google.android.gms.ads.internal.util.zze.zza("Parsing gmsg query params on BG thread: ".concat(r1));
        zzgft.zzr(com.google.android.gms.ads.internal.zzu.zzp().zzb(r6), new zzchj(this, r2, r1, r6), zzcci.zze);
        return;
    L17:
        com.google.android.gms.ads.internal.util.zze.zza("No GMSG handler found for GMSG: ".concat(String.valueOf(r6)));
        zzbeg r8 = zzbep.zzgV;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r8)).booleanValue() == true) goto L20;
        return;
    L20:
        if (com.google.android.gms.ads.internal.zzu.zzo().zzg() == null) goto L31;
        if (r1 != null) goto L24;
    L27:
        final String r9 = "null";
    L28:
        zzcci.zza.execute(new zzchg(r9));
        return;
    L24:
        if (r1.length() < 2) goto L27;
        r9 = r1.substring(1);
        goto L28
    }

    @Override // com.google.android.gms.internal.ads.zzciv
    public final void zzk() {
        zzbdm r0 = this.zzd;
        if (r0 == null) goto L5;
        r0.zzb(zzbdo.zzV);
    L5:
        this.zzA = true;
        this.zzp = zzbdo.zzV.zza();
        this.zzq = "Page loaded delay cancel.";
        zzg();
        this.zzc.destroy();
    }

    @Override // com.google.android.gms.internal.ads.zzciv
    public final void zzl() {
        Object r0 = this.zzf;
        monitor-enter(r0);
        monitor-exit(r0);     // Catch: Throwable -> L7
        this.zzB++;
        zzg();
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzciv
    public final void zzm() {
        this.zzB--;
        zzg();
    }

    final /* synthetic */ void zzn() {
        this.zzc.zzad();
        com.google.android.gms.ads.internal.overlay.zzm r0 = this.zzc.zzL();
        if (r0 == null) goto L6;
        r0.zzz();
        return;
    }

    final /* synthetic */ void zzo(boolean r2, long r3) {
        this.zzc.zzv(r2, r3);
    }

    final /* synthetic */ void zzp(View r1, zzcaf r2, int r3) {
        zzW(r1, r2, r3 - 1);
    }

    @Override // com.google.android.gms.internal.ads.zzciv
    public final void zzq(int r2, int r3, boolean r4) {
        zzbui r5 = this.zzw;
        if (r5 == null) goto L5;
        r5.zzb(r2, r3);
    L5:
        zzbud r6 = this.zzy;
        if (r6 == null) goto L9;
        r6.zzd(r2, r3, false);
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzciv
    public final void zzr() {
        zzcaf r0 = this.zza;
        if (r0 == null) goto L10;
        WebView r1 = this.zzc.zzG();
        if (ViewCompat.a0(r1) == false) goto L8;
        zzW(r1, r0, 10);
        return;
    L8:
        zzV();
        zzchi r2 = new zzchi(this, r0);
        this.zzF = r2;
        ((View) this.zzc).addOnAttachStateChangeListener(r2);
        return;
    }

    public final void zzu(com.google.android.gms.ads.internal.overlay.zzc r12, boolean r13, boolean r14) {
        zzchd r0 = this.zzc;
        boolean r1 = r0.zzaF();
        boolean r2 = false;
        if (zzY(r1, r0) == true) goto L7;
        if (r14 == true) goto L7;
        boolean r15 = false;
    L8:
        if (r15 == true) goto L10;
        if (r13 == false) goto L10;
    L12:
        if (r15 == false) goto L14;
        com.google.android.gms.ads.internal.client.zza r5 = null;
    L15:
        if (r1 == false) goto L17;
        com.google.android.gms.ads.internal.overlay.zzp r6 = null;
    L18:
        com.google.android.gms.ads.internal.overlay.zzaa r7 = this.zzv;
        zzchd r9 = this.zzc;
        VersionInfoParcel r8 = r9.zzn();
        if (r2 == false) goto L21;
        zzdhi r10 = null;
    L22:
        zzx(new AdOverlayInfoParcel(r12, r5, r6, r7, r8, r9, r10));
        return;
    L21:
        r10 = this.zzm;
        goto L22
    L17:
        r6 = this.zzh;
        goto L18
    L14:
        r5 = this.zzg;
    L10:
        r2 = true;
    L7:
        r15 = true;
        goto L8
    }

    public final void zzv(String r8, String r9, int r10) {
        zzegk r6 = this.zzE;
        zzchd r1 = this.zzc;
        zzx(new AdOverlayInfoParcel(r1, r1.zzn(), r8, r9, 14, r6));
    }

    public final void zzw(boolean r13, int r14, boolean r15) {
        zzchd r0 = this.zzc;
        boolean r1 = zzY(r0.zzaF(), r0);
        boolean r2 = true;
        if (r1 == true) goto L8;
        if (r15 == false) goto L8;
        r2 = false;
    L8:
        if (r1 == false) goto L10;
        com.google.android.gms.ads.internal.client.zza r3 = null;
    L11:
        com.google.android.gms.ads.internal.overlay.zzp r4 = this.zzh;
        com.google.android.gms.ads.internal.overlay.zzaa r5 = this.zzv;
        zzchd r6 = this.zzc;
        VersionInfoParcel r9 = r6.zzn();
        if (r2 == false) goto L14;
        zzdhi r10 = null;
    L16:
        if (zzX(this.zzc) == false) goto L18;
        zzegk r11 = this.zzE;
    L19:
        zzx(new AdOverlayInfoParcel(r3, r4, r5, r6, r13, r14, r9, r10, r11));
        return;
    L18:
        r11 = null;
        goto L19
    L14:
        r10 = this.zzm;
        goto L16
    L10:
        r3 = this.zzg;
        goto L11
    }

    public final void zzx(AdOverlayInfoParcel r3) {
        zzbud r0 = this.zzy;
        if (r0 == null) goto L5;
        boolean r1 = r0.zzf();
    L6:
        com.google.android.gms.ads.internal.zzu.zzi();
        com.google.android.gms.ads.internal.overlay.zzn.zza(this.zzc.getContext(), r3, !r1);
        zzcaf r2 = this.zza;
        if (r2 == null) goto L15;
        String r4 = r3.zzl;
        if (r4 != null) goto L13;
        com.google.android.gms.ads.internal.overlay.zzc r5 = r3.zza;
        if (r5 == null) goto L13;
        r4 = r5.zzb;
    L13:
        r2.zzh(r4);
        return;
    L15:
        return;
    L5:
        r1 = false;
        goto L6
    }

    public final void zzy(boolean r19, int r20, String r21, String r22, boolean r23) {
        zzchd r1 = this.zzc;
        boolean r2 = r1.zzaF();
        boolean r3 = zzY(r2, r1);
        boolean r4 = true;
        if (r3 == true) goto L8;
        if (r23 == false) goto L8;
        r4 = false;
    L8:
        if (r3 == false) goto L10;
        com.google.android.gms.ads.internal.client.zza r5 = null;
    L11:
        if (r2 == false) goto L13;
        zzchk r6 = null;
    L14:
        zzbkf r7 = this.zzk;
        zzbkh r8 = this.zzl;
        com.google.android.gms.ads.internal.overlay.zzaa r9 = this.zzv;
        zzchd r10 = this.zzc;
        VersionInfoParcel r11 = r10.zzn();
        if (r4 == false) goto L17;
        zzdhi r16 = null;
    L19:
        if (zzX(this.zzc) == false) goto L21;
        zzegk r17 = this.zzE;
    L22:
        zzx(new AdOverlayInfoParcel(r5, r6, r7, r8, r9, r10, r19, r20, r21, r22, r11, r16, r17));
        return;
    L21:
        r17 = null;
        goto L22
    L17:
        r16 = this.zzm;
        goto L19
    L13:
        r6 = new zzchk(this.zzc, this.zzh);
        goto L14
    L10:
        r5 = this.zzg;
        goto L11
    }

    public final void zzz(boolean r19, int r20, String r21, boolean r22, boolean r23) {
        zzchd r1 = this.zzc;
        boolean r2 = r1.zzaF();
        boolean r3 = zzY(r2, r1);
        boolean r4 = true;
        if (r3 == true) goto L8;
        if (r22 == false) goto L8;
        r4 = false;
    L8:
        if (r3 == false) goto L10;
        com.google.android.gms.ads.internal.client.zza r5 = null;
    L11:
        if (r2 == false) goto L13;
        zzchk r6 = null;
    L14:
        zzbkf r7 = this.zzk;
        zzbkh r8 = this.zzl;
        com.google.android.gms.ads.internal.overlay.zzaa r9 = this.zzv;
        zzchd r10 = this.zzc;
        VersionInfoParcel r14 = r10.zzn();
        if (r4 == false) goto L17;
        zzdhi r11 = null;
    L19:
        if (zzX(this.zzc) == false) goto L21;
        zzegk r16 = this.zzE;
    L22:
        zzx(new AdOverlayInfoParcel(r5, r6, r7, r8, r9, r10, r19, r20, r21, r14, r11, r16, r23));
        return;
    L21:
        r16 = null;
        goto L22
    L17:
        r11 = this.zzm;
        goto L19
    L13:
        r6 = new zzchk(this.zzc, this.zzh);
        goto L14
    L10:
        r5 = this.zzg;
        goto L11
    }
}
