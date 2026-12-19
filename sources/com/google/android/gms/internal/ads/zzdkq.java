package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.PlatformVersion;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import javax.annotation.ParametersAreNonnullByDefault;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@ParametersAreNonnullByDefault
public final class zzdkq implements zzdmb {
    private long zzA;
    private long zzB;
    private com.google.android.gms.ads.internal.client.zzcs zzC;
    private final Context zza;
    private final zzdme zzb;
    private final JSONObject zzc;
    private final zzdqs zzd;
    private final zzdlt zze;
    private final zzaxd zzf;
    private final zzdad zzg;
    private final zzczj zzh;
    private final zzdhg zzi;
    private final zzfgt zzj;
    private final VersionInfoParcel zzk;
    private final zzfho zzl;
    private final zzcra zzm;
    private final zzdmx zzn;
    private final Clock zzo;
    private final zzdhc zzp;
    private final zzfoe zzq;
    private final zzdsi zzr;
    private final zzfmn zzs;
    private final zzegk zzt;
    private boolean zzu;
    private boolean zzv;
    private boolean zzw;
    private boolean zzx;
    private Point zzy;
    private Point zzz;

    public zzdkq(Context r4, zzdme r5, JSONObject r6, zzdqs r7, zzdlt r8, zzaxd r9, zzdad r10, zzczj r11, zzdhg r12, zzfgt r13, VersionInfoParcel r14, zzfho r15, zzcra r16, zzdmx r17, Clock r18, zzdhc r19, zzfoe r20, zzfmn r21, zzegk r22, zzdsi r23) {
        this.zzy = new Point();
        this.zzz = new Point();
        this.zzA = 0;
        this.zzB = 0;
        this.zza = r4;
        this.zzb = r5;
        this.zzc = r6;
        this.zzd = r7;
        this.zze = r8;
        this.zzf = r9;
        this.zzg = r10;
        this.zzh = r11;
        this.zzi = r12;
        this.zzj = r13;
        this.zzk = r14;
        this.zzl = r15;
        this.zzm = r16;
        this.zzn = r17;
        this.zzo = r18;
        this.zzp = r19;
        this.zzq = r20;
        this.zzs = r21;
        this.zzt = r22;
        this.zzr = r23;
    }

    @Nullable
    private final String zzD(View r4) {
        zzbeg r0 = zzbep.zzdx;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L9;
        return null;
    L9:
        return this.zzf.zzc().zzh(this.zza, r4, null);
    L7:
        com.google.android.gms.ads.internal.util.client.zzm.zzg("Exception getting data.");
        return null;
    }

    @Nullable
    private final String zzE(@Nullable View r3, @Nullable Map r4) {
        if (r4 == null) goto L11;
        if (r3 == null) goto L11;
        Iterator r5 = r4.entrySet().iterator();
    L6:
        if (r5.hasNext() == false) goto L11;
        Map.Entry r0 = (Map.Entry) r5.next();
        if (r3.equals((View) ((WeakReference) r0.getValue()).get()) == false) goto L6;
        return (String) r0.getKey();
    L11:
        int r6 = this.zze.zzc();
        if (r6 != 1) goto L14;
        return "1099";
    L14:
        if (r6 != 2) goto L16;
        return "2099";
    L16:
        if (r6 == 6) goto L19;
        return null;
    L19:
        return "3099";
    }

    private final boolean zzF(String r3) {
        JSONObject r0 = this.zzc.optJSONObject("allow_pub_event_reporting");
        if (r0 != null) goto L5;
    L8:
        return false;
    L5:
        if (r0.optBoolean(r3, false) == false) goto L8;
        return true;
    }

    private final boolean zzG() {
        return this.zzc.optBoolean("allow_custom_click_gesture", false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean zzH(@Nullable JSONObject r4, @Nullable JSONObject r5, @Nullable JSONObject r6, @Nullable JSONObject r7, @Nullable String r8, @Nullable JSONObject r9, boolean r10) {
        JSONObject r0 = new JSONObject();     // Catch: JSONException -> L21
        r0.put("ad", this.zzc);     // Catch: JSONException -> L21
        r0.put("asset_view_signal", r5);     // Catch: JSONException -> L21
        r0.put("ad_view_signal", r4);     // Catch: JSONException -> L21
        r0.put("scroll_view_signal", r6);     // Catch: JSONException -> L21
        r0.put("lock_screen_signal", r7);     // Catch: JSONException -> L21
        r0.put("provided_signals", r9);     // Catch: JSONException -> L21
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzdx)).booleanValue() == false) goto L5;
        r0.put("view_signals", r8);     // Catch: JSONException -> L21
    L5:
        r0.put("policy_validator_enabled", r10);     // Catch: JSONException -> L21
        Context r11 = this.zza;     // Catch: JSONException -> L21
        JSONObject r12 = new JSONObject();     // Catch: JSONException -> L21
        com.google.android.gms.ads.internal.zzu.zzp();     // Catch: JSONException -> L21
        DisplayMetrics r13 = com.google.android.gms.ads.internal.util.zzt.zzt((WindowManager) r11.getSystemService("window"));     // Catch: JSONException -> L21
        zzdkm r14 = null;
        Object[] r15 = 0;
        Object[] r16 = 0;
        r12.put("width", com.google.android.gms.ads.internal.client.zzay.zzb().zzb(r11, r13.widthPixels));     // Catch: JSONException -> L9
        r12.put("height", com.google.android.gms.ads.internal.client.zzay.zzb().zzb(r11, r13.heightPixels));     // Catch: JSONException -> L9
    L10:
        r0.put("screen", r12);     // Catch: JSONException -> L21
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zziE)).booleanValue() == false) goto L14;
        zzdqs r17 = this.zzd;     // Catch: JSONException -> L21
        String r18 = "/clickRecorded";
        zzblp r19 = new zzdkn(this, r14);     // Catch: JSONException -> L21
    L13:
        r17.zzl(r18, r19);     // Catch: JSONException -> L21
        this.zzd.zzl("/nativeImpression", new zzdkp(this, r16 == true ? 1 : 0));     // Catch: JSONException -> L21
        zzccl.zza(this.zzd.zzg("google.afma.nativeAds.handleImpression", r0), "Error during performing handleImpression");     // Catch: JSONException -> L21
        if (this.zzu == true) goto L28;
        this.zzu = com.google.android.gms.ads.internal.zzu.zzs().zzn(this.zza, this.zzk.afmaVersion, this.zzj.zzD.toString(), this.zzl.zzf);
        return true;
    L28:
        return true;
    L14:
        r17 = this.zzd;     // Catch: JSONException -> L21
        r18 = "/logScionEvent";
        r19 = new zzdkl(this, r15 == true ? 1 : 0);     // Catch: JSONException -> L21
    L9:
        r12 = null;
    L21:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Unable to create impression JSON.", e);
        return false;
    }

    static /* bridge */ /* synthetic */ zzczj zzb(zzdkq r0) {
        return r0.zzh;
    }

    static /* bridge */ /* synthetic */ zzdad zzc(zzdkq r0) {
        return r0.zzg;
    }

    static /* bridge */ /* synthetic */ zzdhg zzd(zzdkq r0) {
        return r0.zzi;
    }

    @Override // com.google.android.gms.internal.ads.zzdmb
    public final boolean zzA() {
        if (zza() == 0) goto L9;
        zzbeg r0 = zzbep.zzlA;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L8;
        return true;
    L8:
        return this.zzl.zzi.zzj;
    L9:
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzdmb
    public final boolean zzB() {
        return zzG();
    }

    @Override // com.google.android.gms.internal.ads.zzdmb
    public final boolean zzC(Bundle r11) {
        if (zzF("impression_reporting") == true) goto L6;
        com.google.android.gms.ads.internal.util.client.zzm.zzg("The ad slot cannot handle external impression events. You must be in the allow list to be able to report your impression events.");
        return false;
    L6:
        String r1 = null;
        JSONObject r8 = com.google.android.gms.ads.internal.client.zzay.zzb().zzk(r11, null);
        zzbeg r12 = zzbep.zzlv;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r12)).booleanValue() == false) goto L10;
        r1 = zzD(null);
    L10:
        return zzH(null, null, null, null, r1, r8, false);
    }

    @Override // com.google.android.gms.internal.ads.zzdmb
    public final int zza() {
        if (this.zzl.zzi == null) goto L9;
        zzbeg r0 = zzbep.zzlA;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L8;
        return 0;
    L8:
        return this.zzl.zzi.zzi;
    L9:
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzdmb
    @Nullable
    public final JSONObject zze(@Nullable View r3, @Nullable Map r4, @Nullable Map r5, @Nullable ImageView.ScaleType r6) {
        Context r0 = this.zza;
        JSONObject r7 = com.google.android.gms.ads.internal.util.zzbz.zzd(r0, r4, r5, r3, r6);
        JSONObject r8 = com.google.android.gms.ads.internal.util.zzbz.zzg(r0, r3);
        JSONObject r9 = com.google.android.gms.ads.internal.util.zzbz.zzf(r3);
        JSONObject r10 = com.google.android.gms.ads.internal.util.zzbz.zze(r0, r3);
        JSONObject r1 = new JSONObject();     // Catch: JSONException -> L5
        r1.put("asset_view_signal", r7);     // Catch: JSONException -> L5
        r1.put("ad_view_signal", r8);     // Catch: JSONException -> L5
        r1.put("scroll_view_signal", r9);     // Catch: JSONException -> L5
        r1.put("lock_screen_signal", r10);     // Catch: JSONException -> L5
        return r1;
    L5:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Unable to create native ad view signals JSON.", e);
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzdmb
    @Nullable
    public final JSONObject zzf(@Nullable View r1, @Nullable Map r2, @Nullable Map r3, @Nullable ImageView.ScaleType r4) {
        JSONObject r5 = zze(r1, r2, r3, r4);
        JSONObject r6 = new JSONObject();
    L11:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Unable to create native click meta data JSON.", e);
    L13:
        return r6;
    L4:
        if (this.zzx == true) goto L6;
    L8:
        if (r5 == null) goto L13;
        r6.put("nas", r5);     // Catch: JSONException -> L11
        goto L13
    L6:
        if (zzG() == false) goto L8;
        r6.put("custom_click_gesture_eligible", true);     // Catch: JSONException -> L11
        goto L8
    }

    @Override // com.google.android.gms.internal.ads.zzdmb
    public final void zzg() {
        com.google.android.gms.ads.internal.client.zzcs r0 = this.zzC;     // Catch: RemoteException -> L6
        if (r0 == null) goto L11;
        r0.zze();     // Catch: RemoteException -> L6
        return;
    L11:
        return;
    L6:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
    }

    @Override // com.google.android.gms.internal.ads.zzdmb
    public final void zzh() {
        if (this.zzc.optBoolean("custom_one_point_five_click_enabled", false) == true) goto L5;
        return;
    L5:
        this.zzn.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzdmb
    public final void zzi() {
        this.zzd.zzi();
    }

    @Override // com.google.android.gms.internal.ads.zzdmb
    public final void zzj(@Nullable com.google.android.gms.ads.internal.client.zzcw r4) {
    L13:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
        return;
    L3:
        if (this.zzw == false) goto L6;
        return;
    L6:
        if (r4 != null) goto L11;
        zzdlt r1 = this.zze;     // Catch: RemoteException -> L13
        if (r1.zzk() == null) goto L11;
        this.zzw = true;     // Catch: RemoteException -> L13
        this.zzq.zzc(r1.zzk().zzf(), this.zzs);     // Catch: RemoteException -> L13
        zzg();     // Catch: RemoteException -> L13
        return;
    L11:
        this.zzw = true;     // Catch: RemoteException -> L13
        this.zzq.zzc(r4.zzf(), this.zzs);     // Catch: RemoteException -> L13
        zzg();     // Catch: RemoteException -> L13
    }

    @Override // com.google.android.gms.internal.ads.zzdmb
    public final void zzk(View r14, @Nullable View r15, @Nullable Map r16, @Nullable Map r17, boolean r18, @Nullable ImageView.ScaleType r19) {
        Context r2 = this.zza;
        JSONObject r3 = com.google.android.gms.ads.internal.util.zzbz.zzd(r2, r16, r17, r15, r19);
        JSONObject r4 = com.google.android.gms.ads.internal.util.zzbz.zzg(r2, r15);
        JSONObject r5 = com.google.android.gms.ads.internal.util.zzbz.zzf(r15);
        JSONObject r6 = com.google.android.gms.ads.internal.util.zzbz.zze(r2, r15);
        String r8 = zzE(r14, r16);
        JSONObject r9 = com.google.android.gms.ads.internal.util.zzbz.zzc(r8, r2, this.zzz, this.zzy);
        zzbeg r1 = zzbep.zzdE;
        if (true != ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue()) goto L5;
        View r7 = r15;
    L6:
        zzn(r7, r4, r3, r5, r6, r8, r9, null, r18, false);
        return;
    L5:
        r7 = r14;
        goto L6
    }

    @Override // com.google.android.gms.internal.ads.zzdmb
    public final void zzl(String r12) {
        zzn(null, null, null, null, null, r12, null, null, false, false);
    }

    @Override // com.google.android.gms.internal.ads.zzdmb
    public final void zzm(@Nullable Bundle r14) {
        if (r14 != null) goto L6;
        com.google.android.gms.ads.internal.util.client.zzm.zze("Click data is null. No click is reported.");
        return;
    L6:
        if (zzF("click_reporting") == true) goto L9;
        com.google.android.gms.ads.internal.util.client.zzm.zzg("The ad slot cannot handle external click events. You must be part of the allow list to be able to report your click events.");
        return;
    L9:
        Bundle r0 = r14.getBundle("click_signal");
        if (r0 == null) goto L12;
        String r8 = r0.getString("asset_id");
    L13:
        zzn(null, null, null, null, null, r8, null, com.google.android.gms.ads.internal.client.zzay.zzb().zzk(r14, null), false, false);
        return;
    L12:
        r8 = null;
        goto L13
    }

    @VisibleForTesting
    protected final void zzn(@Nullable View r6, @Nullable JSONObject r7, @Nullable JSONObject r8, @Nullable JSONObject r9, @Nullable JSONObject r10, @Nullable String r11, @Nullable JSONObject r12, @Nullable JSONObject r13, boolean r14, boolean r15) {
        JSONObject r2 = new JSONObject();     // Catch: JSONException -> L65
        r2.put("ad", this.zzc);     // Catch: JSONException -> L65
        r2.put("asset_view_signal", r8);     // Catch: JSONException -> L65
        r2.put("ad_view_signal", r7);     // Catch: JSONException -> L65
        r2.put("click_signal", r12);     // Catch: JSONException -> L65
        r2.put("scroll_view_signal", r9);     // Catch: JSONException -> L65
        r2.put("lock_screen_signal", r10);     // Catch: JSONException -> L65
        boolean r16 = false;
        if (this.zzb.zzc(this.zze.zzA()) == null) goto L6;
        boolean r17 = true;
    L7:
        r2.put("has_custom_click_handler", r17);     // Catch: JSONException -> L65
        r2.put("provided_signals", r13);     // Catch: JSONException -> L65
        JSONObject r18 = new JSONObject();     // Catch: JSONException -> L65
        r18.put("asset_id", r11);     // Catch: JSONException -> L65
        r18.put("template", this.zze.zzc());     // Catch: JSONException -> L65
        r18.put("view_aware_api_used", r14);     // Catch: JSONException -> L65
        zzbhk r19 = this.zzl.zzi;     // Catch: JSONException -> L65
        if (r19 != null) goto L10;
    L12:
        boolean r110 = false;
    L13:
        r18.put("custom_mute_requested", r110);     // Catch: JSONException -> L65
        if (this.zze.zzH().isEmpty() == false) goto L16;
    L18:
        boolean r111 = false;
    L19:
        r18.put("custom_mute_enabled", r111);     // Catch: JSONException -> L65
        if (this.zzn.zza() != null) goto L22;
    L24:
        r18.put("timestamp", this.zzo.currentTimeMillis());     // Catch: JSONException -> L65
        if (this.zzx == true) goto L27;
    L29:
        if (r15 == false) goto L32;
        r18.put("is_custom_click_gesture", true);     // Catch: JSONException -> L65
    L32:
        if (this.zzb.zzc(this.zze.zzA()) == null) goto L34;
        r16 = true;
    L34:
        r18.put("has_custom_click_handler", r16);     // Catch: JSONException -> L65
        String r112 = null;
        JSONObject r113 = this.zzc.optJSONObject("tracking_urls_and_actions");     // Catch: Exception -> L41
        if (r113 != null) goto L39;
        r113 = new JSONObject();     // Catch: Exception -> L41
    L39:
        String r20 = this.zzf.zzc().zze(this.zza, r113.optString("click_string"), r6);     // Catch: Exception -> L41
    L43:
        r18.put("click_signals", r20);     // Catch: JSONException -> L65
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzeE)).booleanValue() == false) goto L47;
        r18.put("open_chrome_custom_tab", true);     // Catch: JSONException -> L65
    L47:
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zziI)).booleanValue() == false) goto L52;
        if (PlatformVersion.isAtLeastR() == false) goto L52;
        r18.put("try_fallback_for_deep_link", true);     // Catch: JSONException -> L65
    L52:
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zziJ)).booleanValue() == true) goto L54;
    L56:
        r2.put("click", r18);     // Catch: JSONException -> L65
        JSONObject r21 = new JSONObject();     // Catch: JSONException -> L65
        long r22 = this.zzo.currentTimeMillis();     // Catch: JSONException -> L65
        r21.put("time_from_last_touch_down", r22 - this.zzA);     // Catch: JSONException -> L65
        r21.put("time_from_last_touch", r22 - this.zzB);     // Catch: JSONException -> L65
        r2.put("touch_signal", r21);     // Catch: JSONException -> L65
        if (this.zzj.zzaj == false) goto L63;
        JSONObject r23 = (JSONObject) this.zzc.get("tracking_urls_and_actions");     // Catch: JSONException -> L65
        if (r23 == null) goto L61;
        r112 = r23.getString("gws_query_id");     // Catch: JSONException -> L65
    L61:
        if (r112 == null) goto L63;
        this.zzt.zzp(r112, this.zze);     // Catch: JSONException -> L65
    L63:
        zzccl.zza(this.zzd.zzg("google.afma.nativeAds.handleClick", r2), "Error during performing handleClick");     // Catch: JSONException -> L65
        return;
    L54:
        if (PlatformVersion.isAtLeastR() == false) goto L56;
        r18.put("in_app_link_handling_for_android_11_enabled", true);     // Catch: JSONException -> L65
        goto L56
    L41:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Exception obtaining click signals", e);     // Catch: JSONException -> L65
        r20 = null;
        goto L43
    L27:
        if (zzG() == false) goto L29;
        r18.put("custom_click_gesture_eligible", true);     // Catch: JSONException -> L65
        goto L29
    L22:
        if (this.zzc.optBoolean("custom_one_point_five_click_enabled", false) == false) goto L24;
        r18.put("custom_one_point_five_click_eligible", true);     // Catch: JSONException -> L65
        goto L24
    L16:
        if (this.zze.zzk() == null) goto L18;
        r111 = true;
        goto L19
    L10:
        if (r19.zzg == false) goto L12;
        r110 = true;
        goto L13
    L6:
        r17 = false;
    L65:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Unable to create click JSON.", e);
    }

    @Override // com.google.android.gms.internal.ads.zzdmb
    public final void zzo(@Nullable View r17, @Nullable View r18, @Nullable Map r19, @Nullable Map r20, boolean r21, @Nullable ImageView.ScaleType r22, int r23) {
        boolean r4 = false;
        if (this.zzc.optBoolean("allow_sdk_custom_click_gesture", false) == true) goto L5;
    L7:
        if (r4 == false) goto L9;
    L17:
        JSONObject r5 = com.google.android.gms.ads.internal.util.zzbz.zzd(this.zza, r19, r20, r18, r22);
        JSONObject r3 = com.google.android.gms.ads.internal.util.zzbz.zzg(this.zza, r18);
        JSONObject r6 = com.google.android.gms.ads.internal.util.zzbz.zzf(r18);
        JSONObject r7 = com.google.android.gms.ads.internal.util.zzbz.zze(this.zza, r18);
        String r8 = zzE(r17, r19);
        JSONObject r9 = com.google.android.gms.ads.internal.util.zzbz.zzc(r8, this.zza, this.zzz, this.zzy);
        if (r4 == true) goto L44;
    L38:
        zzn(r18, r3, r5, r6, r7, r8, r9, null, r21, true);
        return;
    L44:
        JSONObject r1 = this.zzc;     // Catch: JSONException -> L36
        Point r0 = this.zzz;     // Catch: JSONException -> L36
        Point r10 = this.zzy;     // Catch: JSONException -> L36
        JSONObject r11 = new JSONObject();     // Catch: Exception -> L31
        JSONObject r13 = new JSONObject();     // Catch: Exception -> L29
        JSONObject r14 = new JSONObject();     // Catch: Exception -> L29
        if (r0 == null) goto L25;
        r13.put("x", r0.x);     // Catch: Exception -> L29
        r13.put("y", r0.y);     // Catch: Exception -> L29
    L25:
        if (r10 == null) goto L27;
        r14.put("x", r10.x);     // Catch: Exception -> L29
        r14.put("y", r10.y);     // Catch: Exception -> L29
    L27:
        r11.put("start_point", r13);     // Catch: Exception -> L29
        r11.put("end_point", r14);     // Catch: Exception -> L29
        r11.put("duration_ms", r23);     // Catch: Exception -> L29
    L34:
        r1.put("custom_click_gesture_signal", r11);     // Catch: JSONException -> L36
    L29:
        e = e;
    L33:
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Error occurred while grabbing custom click gesture signals.", e);     // Catch: JSONException -> L36
    L31:
        e = e;
        r11 = null;
    L36:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Error occurred while adding CustomClickGestureSignals to adJson.", e);
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "FirstPartyNativeAdCore.performCustomClickGesture");
        goto L38
    L9:
        if (this.zzx == true) goto L13;
        com.google.android.gms.ads.internal.util.client.zzm.zze("Custom click reporting failed. enableCustomClickGesture is not set.");
        return;
    L13:
        if (zzG() == true) goto L17;
        com.google.android.gms.ads.internal.util.client.zzm.zze("Custom click reporting failed. Ad unit id not in the allow list.");
        return;
    L5:
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzlA)).booleanValue() == false) goto L7;
        r4 = true;
        goto L7
    }

    @Override // com.google.android.gms.internal.ads.zzdmb
    public final void zzp() {
        JSONObject r0 = new JSONObject();     // Catch: JSONException -> L4
        r0.put("ad", this.zzc);     // Catch: JSONException -> L4
        zzccl.zza(this.zzd.zzg("google.afma.nativeAds.handleDownloadedImpression", r0), "Error during performing handleDownloadedImpression");     // Catch: JSONException -> L4
        return;
    L4:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
    }

    @Override // com.google.android.gms.internal.ads.zzdmb
    public final void zzq(@Nullable View r10, @Nullable Map r11, @Nullable Map r12, @Nullable ImageView.ScaleType r13) {
        Context r0 = this.zza;
        JSONObject r3 = com.google.android.gms.ads.internal.util.zzbz.zzd(r0, r11, r12, r10, r13);
        zzH(com.google.android.gms.ads.internal.util.zzbz.zzg(r0, r10), r3, com.google.android.gms.ads.internal.util.zzbz.zzf(r10), com.google.android.gms.ads.internal.util.zzbz.zze(r0, r10), zzD(r10), null, com.google.android.gms.ads.internal.util.zzbz.zzh(r0, this.zzj));
    }

    @Override // com.google.android.gms.internal.ads.zzdmb
    public final void zzr() {
        zzH(null, null, null, null, null, null, false);
    }

    @Override // com.google.android.gms.internal.ads.zzdmb
    public final void zzs(@Nullable View r3, MotionEvent r4, @Nullable View r5) {
        this.zzy = com.google.android.gms.ads.internal.util.zzbz.zza(r4, r5);
        long r0 = this.zzo.currentTimeMillis();
        this.zzB = r0;
        if (r4.getAction() != 0) goto L5;
        this.zzr.zzb(r4);
        this.zzA = r0;
        this.zzz = this.zzy;
    L5:
        MotionEvent r6 = MotionEvent.obtain(r4);
        Point r7 = this.zzy;
        r6.setLocation(r7.x, r7.y);
        this.zzf.zzd(r6);
        r6.recycle();
    }

    @Override // com.google.android.gms.internal.ads.zzdmb
    public final void zzt(@Nullable Bundle r4) {
        if (r4 != null) goto L6;
        com.google.android.gms.ads.internal.util.client.zzm.zze("Touch event data is null. No touch event is reported.");
        return;
    L6:
        if (zzF("touch_reporting") == true) goto L9;
        com.google.android.gms.ads.internal.util.client.zzm.zzg("The ad slot cannot handle external touch events. You must be in the allow list to be able to report your touch events.");
        return;
    L9:
        int r0 = (int) r4.getFloat("x");
        int r1 = (int) r4.getFloat("y");
        int r5 = r4.getInt("duration_ms");
        this.zzf.zzc().zzl(r0, r1, r5);
    }

    @Override // com.google.android.gms.internal.ads.zzdmb
    public final void zzu(View r4) {
        if (this.zzc.optBoolean("custom_one_point_five_click_enabled", false) == true) goto L6;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("setClickConfirmingView: Your account need to be in the allow list to use this feature.\nContact your account manager for more information.");
        return;
    L6:
        zzdmx r0 = this.zzn;
        if (r4 != null) goto L9;
        return;
    L9:
        r4.setOnClickListener(r0);
        r4.setClickable(true);
        r0.zzc = new WeakReference(r4);
    }

    @Override // com.google.android.gms.internal.ads.zzdmb
    public final void zzv() {
        this.zzx = true;
    }

    @Override // com.google.android.gms.internal.ads.zzdmb
    public final void zzw(com.google.android.gms.ads.internal.client.zzcs r1) {
        this.zzC = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzdmb
    public final void zzx(zzbjp r4) {
        if (this.zzc.optBoolean("custom_one_point_five_click_enabled", false) == true) goto L6;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("setUnconfirmedClickListener: Your account need to be in the allow list to use this feature.\nContact your account manager for more information.");
        return;
    L6:
        this.zzn.zzc(r4);
    }

    @Override // com.google.android.gms.internal.ads.zzdmb
    public final void zzy(View r3, @Nullable Map r4, @Nullable Map r5, View.OnTouchListener r6, View.OnClickListener r7) {
        this.zzy = new Point();
        this.zzz = new Point();
        if (this.zzv == true) goto L5;
        this.zzp.zza(r3);
        this.zzv = true;
    L5:
        r3.setOnTouchListener(r6);
        r3.setClickable(true);
        r3.setOnClickListener(r7);
        this.zzm.zzi(this);
        boolean r8 = com.google.android.gms.ads.internal.util.zzbz.zzi(this.zzk.clientJarVersion);
        if (r4 == null) goto L15;
        Iterator r9 = r4.entrySet().iterator();
    L9:
        if (r9.hasNext() == false) goto L15;
        View r0 = (View) ((WeakReference) ((Map.Entry) r9.next()).getValue()).get();
        if (r0 == null) goto L9;
        if (r8 == false) goto L14;
        r0.setOnTouchListener(r6);
    L14:
        r0.setClickable(true);
        r0.setOnClickListener(r7);
    L15:
        if (r5 == null) goto L24;
        Iterator r10 = r5.entrySet().iterator();
    L18:
        if (r10.hasNext() == false) goto L35;
        View r11 = (View) ((WeakReference) ((Map.Entry) r10.next()).getValue()).get();
        if (r11 == null) goto L18;
        if (r8 == false) goto L23;
        r11.setOnTouchListener(r6);
    L23:
        r11.setClickable(false);
        goto L18
    L35:
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzdmb
    public final void zzz(@Nullable View r1, @Nullable Map r2) {
        this.zzy = new Point();
        this.zzz = new Point();
        if (r1 == null) goto L5;
        this.zzp.zzb(r1);
    L5:
        this.zzv = false;
    }
}
