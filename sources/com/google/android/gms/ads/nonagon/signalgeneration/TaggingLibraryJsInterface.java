package com.google.android.gms.ads.nonagon.signalgeneration;

import android.annotation.TargetApi;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.view.MotionEvent;
import android.webkit.CookieManager;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.query.QueryInfo;
import com.google.android.gms.ads.query.QueryInfoGenerationCallback;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.internal.ads.zzaxd;
import com.google.android.gms.internal.ads.zzaxe;
import com.google.android.gms.internal.ads.zzbeg;
import com.google.android.gms.internal.ads.zzbep;
import com.google.android.gms.internal.ads.zzbgp;
import com.google.android.gms.internal.ads.zzcci;
import com.google.android.gms.internal.ads.zzdvh;
import com.google.android.gms.internal.ads.zzfhs;
import com.google.android.gms.internal.ads.zzfoe;
import com.google.android.gms.internal.ads.zzgge;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
final class TaggingLibraryJsInterface {
    private final Context zza;
    private final WebView zzb;
    private final zzaxd zzc;
    private final zzfhs zzd;
    private final int zze;
    private final zzdvh zzf;
    private final boolean zzg;
    private final zzgge zzh;
    private final zzfoe zzi;
    private final zze zzj;

    TaggingLibraryJsInterface(WebView r2, zzaxd r3, zzdvh r4, zzfoe r5, zzfhs r6, zze r7) {
        this.zzh = zzcci.zze;
        this.zzb = r2;
        Context r8 = r2.getContext();
        this.zza = r8;
        this.zzc = r3;
        this.zzf = r4;
        zzbep.zza(r8);
        zzbeg r9 = zzbep.zzjC;
        this.zze = ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r9)).intValue();
        zzbeg r10 = zzbep.zzjD;
        this.zzg = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r10)).booleanValue();
        this.zzi = r5;
        this.zzd = r6;
        this.zzj = r7;
    }

    static /* bridge */ /* synthetic */ WebView zza(TaggingLibraryJsInterface r0) {
        return r0.zzb;
    }

    static /* bridge */ /* synthetic */ zzgge zzb(TaggingLibraryJsInterface r0) {
        return r0.zzh;
    }

    @JavascriptInterface
    @KeepForSdk
    @TargetApi(21)
    public String getClickSignals(String r10) {
        long r0 = com.google.android.gms.ads.internal.zzu.zzB().currentTimeMillis();     // Catch: RuntimeException -> L6
        String r11 = this.zzc.zzc().zze(this.zza, r10, this.zzb);     // Catch: RuntimeException -> L6
        if (this.zzg == false) goto L5;
        long r2 = com.google.android.gms.ads.internal.zzu.zzB().currentTimeMillis() - r0;     // Catch: RuntimeException -> L6
        zzp.zzd(this.zzf, null, "csg", new Pair[]{new Pair("clat", String.valueOf(r2))});     // Catch: RuntimeException -> L6
    L5:
        return r11;
    L6:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Exception getting click signals. ", e);
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "TaggingLibraryJsInterface.getClickSignals");
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JavascriptInterface
    @KeepForSdk
    @TargetApi(21)
    public String getClickSignalsWithTimeout(final String r4, int r5) {
        if (r5 > 0) goto L6;
        com.google.android.gms.ads.internal.util.client.zzm.zzg("Invalid timeout for getting click signals. Timeout=" + r5);
        return "";
    L6:
        int r6 = Math.min(r5, this.zze);
        return (String) zzcci.zza.zzb(new zzba(this, r4)).get(r6, TimeUnit.MILLISECONDS);
    L13:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Exception getting click signals with timeout. ", e);
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "TaggingLibraryJsInterface.getClickSignalsWithTimeout");
        if ((e instanceof TimeoutException) == false) goto L18;
        return "17";
    L18:
        return "";
    }

    @JavascriptInterface
    @KeepForSdk
    @TargetApi(21)
    public String getQueryInfo() {
        com.google.android.gms.ads.internal.zzu.zzp();
        String r0 = UUID.randomUUID().toString();
        final Bundle r1 = new Bundle();
        r1.putString("query_info_type", "requester_type_6");
        final zzbe r2 = new zzbe(this, r0);
        if (((Boolean) zzbgp.zza.zze()).booleanValue() == false) goto L5;
        this.zzj.zzg(this.zzb, r2);
    L9:
        return r0;
    L5:
        zzbeg r3 = zzbep.zzjF;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r3)).booleanValue() == false) goto L8;
        this.zzh.execute(new zzbb(this, r1, r2));
        goto L9
    L8:
        QueryInfo.generate(this.zza, AdFormat.BANNER, new AdRequest.Builder().addNetworkExtrasBundle(AdMobAdapter.class, r1).build(), r2);
        goto L9
    }

    @JavascriptInterface
    @KeepForSdk
    @TargetApi(21)
    public String getViewSignals() {
        long r0 = com.google.android.gms.ads.internal.zzu.zzB().currentTimeMillis();     // Catch: RuntimeException -> L6
        String r2 = this.zzc.zzc().zzh(this.zza, this.zzb, null);     // Catch: RuntimeException -> L6
        if (this.zzg == false) goto L5;
        long r3 = com.google.android.gms.ads.internal.zzu.zzB().currentTimeMillis() - r0;     // Catch: RuntimeException -> L6
        zzp.zzd(this.zzf, null, "vsg", new Pair[]{new Pair("vlat", String.valueOf(r3))});     // Catch: RuntimeException -> L6
    L5:
        return r2;
    L6:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Exception getting view signals. ", e);
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "TaggingLibraryJsInterface.getViewSignals");
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JavascriptInterface
    @KeepForSdk
    @TargetApi(21)
    public String getViewSignalsWithTimeout(int r5) {
        if (r5 > 0) goto L6;
        com.google.android.gms.ads.internal.util.client.zzm.zzg("Invalid timeout for getting view signals. Timeout=" + r5);
        return "";
    L6:
        int r6 = Math.min(r5, this.zze);
        return (String) zzcci.zza.zzb(new zzay(this)).get(r6, TimeUnit.MILLISECONDS);
    L13:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Exception getting view signals with timeout. ", e);
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "TaggingLibraryJsInterface.getViewSignalsWithTimeout");
        if ((e instanceof TimeoutException) == false) goto L18;
        return "17";
    L18:
        return "";
    }

    @JavascriptInterface
    @KeepForSdk
    @TargetApi(21)
    public void recordClick(final String r3) {
        zzbeg r0 = zzbep.zzjH;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r3) == true) goto L10;
        zzcci.zza.execute(new zzaz(this, r3));
        return;
    }

    @JavascriptInterface
    @KeepForSdk
    @TargetApi(21)
    public void reportTouchEvent(String r21) {
        JSONObject r0 = new JSONObject(r21);     // Catch: JSONException -> L20 Throwable -> L22
        int r1 = r0.getInt("x");     // Catch: JSONException -> L20 Throwable -> L22
        int r2 = r0.getInt("y");     // Catch: JSONException -> L20 Throwable -> L22
        int r3 = r0.getInt("duration_ms");     // Catch: JSONException -> L20 Throwable -> L22
        float r13 = (float) r0.getDouble("force");     // Catch: JSONException -> L20 Throwable -> L22
        int r4 = r0.getInt("type");     // Catch: JSONException -> L20 Throwable -> L22
        if (r4 == 0) goto L11;
        if (r4 == 1) goto L10;
        if (r4 == 2) goto L9;
        if (r4 == 3) goto L8;
        int r10 = -1;
    L12:
        this.zzc.zzd(MotionEvent.obtain(0, r3, r10, r1, r2, r13, 1.0f, 0, 1.0f, 1.0f, 0, 0));     // Catch: JSONException -> L16 RuntimeException -> L18
        return;
    L18:
        e = e;
    L24:
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Failed to parse the touch string. ", e);
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "TaggingLibraryJsInterface.reportTouchEvent");
        return;
    L16:
        e = e;
        goto L24
    L8:
        r10 = 3;
        goto L12
    L9:
        r10 = 2;
        goto L12
    L10:
        r10 = 1;
        goto L12
    L11:
        r10 = 0;
    L22:
        e = e;
        goto L24
    }

    final /* synthetic */ void zzc(Bundle r5, QueryInfoGenerationCallback r6) {
        CookieManager r0 = com.google.android.gms.ads.internal.zzu.zzq().zza(this.zza);
        if (r0 == null) goto L5;
        boolean r1 = r0.acceptThirdPartyCookies(this.zzb);
    L6:
        r5.putBoolean("accept_3p_cookie", r1);
        QueryInfo.generate(this.zza, AdFormat.BANNER, new AdRequest.Builder().addNetworkExtrasBundle(AdMobAdapter.class, r5).build(), r6);
        return;
    L5:
        r1 = false;
        goto L6
    }

    final /* synthetic */ void zzd(String r5) {
        Uri r6 = Uri.parse(r5);
        zzbeg r1 = zzbep.zzlW;     // Catch: zzaxe -> L10
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue() == false) goto L8;
        zzfhs r2 = this.zzd;     // Catch: zzaxe -> L10
        if (r2 == null) goto L8;
        r6 = r2.zza(r6, this.zza, this.zzb, null);     // Catch: zzaxe -> L10
    L14:
    L12:
        this.zzi.zzc(r6.toString(), null);
        return;
    L8:
        r6 = this.zzc.zza(r6, this.zza, this.zzb, null);     // Catch: zzaxe -> L10
    L10:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzf("Failed to append the click signal to URL: ", e);
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "TaggingLibraryJsInterface.recordClick");
        goto L12
    }
}
