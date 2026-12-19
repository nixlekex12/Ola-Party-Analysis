package com.google.android.gms.ads.internal.overlay;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.webkit.CookieManager;
import android.webkit.WebChromeClient;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.Toolbar;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzbdm;
import com.google.android.gms.internal.ads.zzbeg;
import com.google.android.gms.internal.ads.zzbep;
import com.google.android.gms.internal.ads.zzbkf;
import com.google.android.gms.internal.ads.zzbkh;
import com.google.android.gms.internal.ads.zzbuj;
import com.google.android.gms.internal.ads.zzbuz;
import com.google.android.gms.internal.ads.zzbvf;
import com.google.android.gms.internal.ads.zzchd;
import com.google.android.gms.internal.ads.zzchq;
import com.google.android.gms.internal.ads.zzciv;
import com.google.android.gms.internal.ads.zzcix;
import com.google.android.gms.internal.ads.zzczy;
import com.google.android.gms.internal.ads.zzdhi;
import com.google.android.gms.internal.ads.zzegl;
import com.google.android.gms.internal.ads.zzegm;
import com.google.android.gms.internal.ads.zzehe;
import com.google.android.gms.internal.ads.zzehg;
import com.google.android.gms.internal.ads.zzfuv;
import com.live.party.R;
import java.util.Collections;
import okio.Segment;

/* JADX INFO: loaded from: classes2.dex */
public class zzm extends zzbvf implements zzae {

    @VisibleForTesting
    static final int zza = 0;
    protected final Activity zzb;

    @Nullable
    @VisibleForTesting
    AdOverlayInfoParcel zzc;

    @VisibleForTesting
    zzchd zzd;

    @VisibleForTesting
    zzi zze;

    @VisibleForTesting
    zzs zzf;

    @VisibleForTesting
    boolean zzg;

    @VisibleForTesting
    FrameLayout zzh;

    @VisibleForTesting
    WebChromeClient.CustomViewCallback zzi;

    @VisibleForTesting
    boolean zzj;

    @VisibleForTesting
    boolean zzk;

    @VisibleForTesting
    zzh zzl;

    @VisibleForTesting
    boolean zzm;

    @VisibleForTesting
    int zzn;
    private final Object zzo;
    private final View.OnClickListener zzp;
    private Runnable zzq;
    private boolean zzr;
    private boolean zzs;
    private boolean zzt;
    private boolean zzu;
    private boolean zzv;
    private Toolbar zzw;

    static {
        zza = Color.argb(0, 0, 0, 0);
    }

    public zzm(Activity r3) {
        this.zzn = 1;
        this.zzo = new Object();
        this.zzp = new zzf(this);
        this.zzt = false;
        this.zzu = false;
        this.zzv = true;
        this.zzb = r3;
    }

    private final void zzJ(View r3) {
        zzbeg r0 = zzbep.zzfc;
        if (((Boolean) zzba.zzc().zza(r0)).booleanValue() == false) goto L9;
        zzehe r1 = this.zzd.zzP();
        if (r1 == null) goto L9;
        r1.zza(r3);
        return;
    L9:
        zzbeg r2 = zzbep.zzfb;
        if (((Boolean) zzba.zzc().zza(r2)).booleanValue() == false) goto L20;
        zzehg r4 = this.zzd.zzQ();
        if (r4 != null) goto L15;
        return;
    L15:
        if (r4.zzb() == false) goto L19;
        com.google.android.gms.ads.internal.zzu.zzA().zzg(r4.zza(), r3);
        return;
    L19:
        return;
    }

    private final void zzK(Configuration r6) {
        AdOverlayInfoParcel r0 = this.zzc;
        boolean r1 = true;
        boolean r2 = false;
        if (r0 == null) goto L9;
        com.google.android.gms.ads.internal.zzk r3 = r0.zzo;
        if (r3 == null) goto L9;
        if (r3.zzb == false) goto L9;
        boolean r4 = true;
    L10:
        Activity r5 = this.zzb;
        boolean r7 = com.google.android.gms.ads.internal.zzu.zzq().zzd(r5, r6);
        if (this.zzk == false) goto L15;
        if (r4 == true) goto L15;
        zzbeg r8 = zzbep.zzaG;
        if (((Boolean) zzba.zzc().zza(r8)).booleanValue() == true) goto L15;
    L19:
        r1 = false;
    L27:
        Window r9 = this.zzb.getWindow();
        zzbeg r10 = zzbep.zzbf;
        if (((Boolean) zzba.zzc().zza(r10)).booleanValue() == false) goto L38;
        View r11 = r9.getDecorView();
        if (r1 == false) goto L34;
        if (r2 == false) goto L33;
        int r12 = 5894;
    L35:
        r11.setSystemUiVisibility(r12);
        return;
    L33:
        r12 = 5380;
        goto L35
    L34:
        r12 = 256;
        goto L35
    L38:
        if (r1 == false) goto L43;
        r9.addFlags(Segment.SHARE_MINIMUM);
        r9.clearFlags(2048);
        if (r2 == false) goto L45;
        r9.getDecorView().setSystemUiVisibility(4098);
        return;
    L45:
        return;
    L43:
        r9.addFlags(2048);
        r9.clearFlags(Segment.SHARE_MINIMUM);
        return;
    L15:
        if (r7 == false) goto L20;
        zzbeg r13 = zzbep.zzaF;
        if (((Boolean) zzba.zzc().zza(r13)).booleanValue() == false) goto L19;
    L20:
        AdOverlayInfoParcel r14 = this.zzc;
        if (r14 == null) goto L27;
        com.google.android.gms.ads.internal.zzk r15 = r14.zzo;
        if (r15 == null) goto L27;
        if (r15.zzg == false) goto L27;
        r2 = true;
    L9:
        r4 = false;
        goto L10
    }

    private static final void zzL(@Nullable zzehg r2, @Nullable View r3) {
        if (r2 == null) goto L11;
        if (r3 == null) goto L13;
        zzbeg r0 = zzbep.zzfb;
        if (((Boolean) zzba.zzc().zza(r0)).booleanValue() == true) goto L8;
    L9:
        com.google.android.gms.ads.internal.zzu.zzA().zzj(r2.zza(), r3);
        return;
    L8:
        if (r2.zzb() == false) goto L9;
        return;
    L13:
        return;
    }

    public final void zzA(int r4) {
        int r0 = this.zzb.getApplicationInfo().targetSdkVersion;
        zzbeg r1 = zzbep.zzgh;
        if (r0 < ((Integer) zzba.zzc().zza(r1)).intValue()) goto L17;
        int r2 = this.zzb.getApplicationInfo().targetSdkVersion;
        zzbeg r3 = zzbep.zzgi;
        if (r2 > ((Integer) zzba.zzc().zza(r3)).intValue()) goto L17;
        int r5 = Build.VERSION.SDK_INT;
        zzbeg r6 = zzbep.zzgj;
        if (r5 < ((Integer) zzba.zzc().zza(r6)).intValue()) goto L17;
        zzbeg r7 = zzbep.zzgk;
        if (r5 > ((Integer) zzba.zzc().zza(r7)).intValue()) goto L17;
        return;
    L17:
        this.zzb.setRequestedOrientation(r4);     // Catch: Throwable -> L14
        return;
    L14:
        th = move-exception;
        com.google.android.gms.ads.internal.zzu.zzo().zzv(th, "AdOverlay.setRequestedOrientation");
    }

    public final void zzB(boolean r2) {
        if (r2 == false) goto L6;
        zzh r3 = this.zzl;
        int r0 = 0;
    L4:
        r3.setBackgroundColor(r0);
        return;
    L6:
        r3 = this.zzl;
        r0 = -16777216;
        goto L4
    }

    public final void zzC(View r3, WebChromeClient.CustomViewCallback r4) {
        FrameLayout r0 = new FrameLayout(this.zzb);
        this.zzh = r0;
        r0.setBackgroundColor(-16777216);
        this.zzh.addView(r3, -1, -1);
        this.zzb.setContentView(this.zzh);
        this.zzs = true;
        this.zzi = r4;
        this.zzg = true;
    }

    protected final void zzD(boolean r27) throws zzg {
        if (this.zzs == true) goto L5;
        this.zzb.requestWindowFeature(1);
    L5:
        Window r0 = this.zzb.getWindow();
        if (r0 == null) goto L110;
        zzchd r3 = this.zzc.zzd;
        com.google.android.gms.ads.internal.zzb r4 = null;
        if (r3 == null) goto L10;
        zzciv r5 = r3.zzN();
    L12:
        if (r5 != null) goto L14;
    L16:
        boolean r6 = false;
    L17:
        this.zzm = false;
        if (r6 == false) goto L31;
        int r7 = this.zzc.zzj;
        if (r7 != 6) goto L27;
        if (this.zzb.getResources().getConfiguration().orientation != 1) goto L24;
    L23:
        boolean r8 = true;
    L25:
        this.zzm = r8;
    L32:
        com.google.android.gms.ads.internal.util.client.zzm.zze("Delay onShow to next orientation change: " + r8);
        zzA(this.zzc.zzj);
        r0.setFlags(16777216, 16777216);
        com.google.android.gms.ads.internal.util.client.zzm.zze("Hardware acceleration on the AdActivity window enabled.");
        if (this.zzk == true) goto L35;
        zzh r1 = this.zzl;
        int r9 = -16777216;
    L36:
        r1.setBackgroundColor(r9);
        this.zzb.setContentView(this.zzl);
        this.zzs = true;
        if (r27 == true) goto L111;
        zzchd r2 = this.zzc.zzd;
        this.zzd = r2;
        r2.zzan(this.zzb);
    L70:
        if (this.zzc.zzw == false) goto L72;
        CookieManager.getInstance().setAcceptThirdPartyCookies(this.zzd.zzG(), false);
    L72:
        this.zzd.zzai(this);
        zzchd r10 = this.zzc.zzd;
        if (r10 == null) goto L76;
        zzL(r10.zzQ(), this.zzl);
    L76:
        if (this.zzc.zzk == 5) goto L91;
        ViewParent r11 = this.zzd.getParent();
        if (r11 == null) goto L83;
        if ((r11 instanceof ViewGroup) == false) goto L83;
        ((ViewGroup) r11).removeView(this.zzd.zzF());
    L83:
        if (this.zzk == false) goto L86;
        this.zzd.zzam();
    L86:
        if (this.zzc.zzw == true) goto L88;
    L90:
        this.zzl.addView(this.zzd.zzF(), -1, -1);
        goto L91
    L88:
        if (Build.VERSION.SDK_INT < 24) goto L90;
        Toolbar r12 = new Toolbar(this.zzb);
        this.zzw = r12;
        r12.setId(View.generateViewId());
        this.zzd.zzF().setId(View.generateViewId());
        this.zzw.setBackgroundColor(-12303292);
        this.zzw.setVisibility(0);
        this.zzw.setNavigationIcon(com.google.android.gms.ads.internal.zzu.zzo().zze().getDrawable(R.drawable.admob_close_button_white_cross));
        this.zzw.setNavigationOnClickListener(this.zzp);
        a.a(this.zzw, 0);
        RelativeLayout.LayoutParams r13 = new RelativeLayout.LayoutParams(-1, -2);
        r13.addRule(10);
        this.zzl.addView(this.zzw, r13);
        RelativeLayout.LayoutParams r14 = new RelativeLayout.LayoutParams(-1, -2);
        r14.addRule(3, this.zzw.getId());
        r14.addRule(12);
        this.zzl.addView(this.zzd.zzF(), r14);
        zzJ(this.zzw);
    L91:
        if (r27 == true) goto L96;
        if (this.zzm == true) goto L96;
        zze();
    L96:
        if (this.zzc.zzk == 5) goto L101;
        zzw(r6);
        if (this.zzd.zzaB() == false) goto L115;
        zzy(r6, true);
        return;
    L115:
        return;
    L101:
        Activity r15 = this.zzb;
        zzegl r16 = zzegm.zze();
        r16.zza(r15);
        r16.zzb(this);
        r16.zzc(this.zzc.zzq);
        r16.zzd(this.zzc.zzr);
        zzf(r16.zze());     // Catch: Throwable -> L104 zzg -> L106
        return;
    L104:
        e = move-exception;
        throw new zzg(e.getMessage(), e);
    L111:
        com.google.android.gms.ads.internal.zzu.zzz();     // Catch: Exception -> L65
        Activity r17 = this.zzb;     // Catch: Exception -> L65
        zzchd r18 = this.zzc.zzd;     // Catch: Exception -> L65
        if (r18 == null) goto L41;
        zzcix r19 = r18.zzO();     // Catch: Exception -> L65
    L42:
        zzchd r20 = this.zzc.zzd;     // Catch: Exception -> L65
        if (r20 == null) goto L45;
        String r21 = r20.zzU();     // Catch: Exception -> L65
    L46:
        AdOverlayInfoParcel r22 = this.zzc;     // Catch: Exception -> L65
        VersionInfoParcel r110 = r22.zzm;     // Catch: Exception -> L65
        zzchd r23 = r22.zzd;     // Catch: Exception -> L65
        if (r23 == null) goto L49;
        com.google.android.gms.ads.internal.zza r111 = r23.zzj();     // Catch: Exception -> L65
    L50:
        zzchd r24 = zzchq.zza(r17, r19, r21, true, r6, null, null, r110, null, null, r111, zzbdm.zza(), null, null, null, null);     // Catch: Exception -> L65
        this.zzd = r24;     // Catch: Exception -> L65
        zzciv r25 = r24.zzN();
        AdOverlayInfoParcel r26 = this.zzc;
        zzbkf r28 = r26.zzp;
        zzbkh r112 = r26.zze;
        zzaa r113 = r26.zzi;
        zzchd r29 = r26.zzd;
        if (r29 == null) goto L54;
        r4 = r29.zzN().zzd();
    L54:
        r25.zzR(null, r28, null, r112, r113, true, null, r4, null, null, null, null, null, null, null, null, null, null, null);
        this.zzd.zzN().zzB(new zze(this));
        AdOverlayInfoParcel r30 = this.zzc;
        String r31 = r30.zzl;
        if (r31 == null) goto L57;
        this.zzd.loadUrl(r31);
    L60:
        zzchd r32 = this.zzc.zzd;
        if (r32 == null) goto L70;
        r32.zzaw(this);
        goto L70
    L57:
        String r33 = r30.zzh;
        if (r33 == null) goto L64;
        this.zzd.loadDataWithBaseURL(r30.zzf, r33, "text/html", "UTF-8", null);
        goto L60
    L64:
        throw new zzg("No URL or HTML to display in ad overlay.");
    L49:
        r111 = null;
        goto L50
    L45:
        r21 = null;
        goto L46
    L41:
        r19 = null;
    L65:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Error obtaining webview.", e);
        throw new zzg("Could not obtain webview for the overlay.", e);
    L35:
        r1 = this.zzl;
        r9 = zza;
    L24:
        r8 = false;
        goto L25
    L27:
        if (r7 != 7) goto L31;
        if (this.zzb.getResources().getConfiguration().orientation != 2) goto L24;
    L31:
        r8 = false;
        goto L32
    L14:
        if (r5.zzP() == false) goto L16;
        r6 = true;
        goto L17
    L10:
        r5 = null;
        goto L12
    L110:
        throw new zzg("Invalid activity, no window available.");
    }

    public final void zzE() {
        Object r0 = this.zzo;
        monitor-enter(r0);
        this.zzr = true;     // Catch: Throwable -> L10
        Runnable r1 = this.zzq;     // Catch: Throwable -> L10
        if (r1 == null) goto L8;
        zzfuv r2 = com.google.android.gms.ads.internal.util.zzt.zza;     // Catch: Throwable -> L10
        r2.removeCallbacks(r1);     // Catch: Throwable -> L10
        r2.post(this.zzq);     // Catch: Throwable -> L10
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    protected final void zzF() {
        if (this.zzb.isFinishing() == true) goto L5;
        return;
    L5:
        if (this.zzt == true) goto L36;
        this.zzt = true;
        zzchd r0 = this.zzd;
        if (r0 == null) goto L32;
        r0.zzZ(this.zzn - 1);
        Object r1 = this.zzo;
        monitor-enter(r1);
    L29:
        th = move-exception;
        throw th;
    L12:
        if (this.zzr == false) goto L14;
    L27:
        monitor-exit(r1);     // Catch: Throwable -> L29
        goto L32
    L14:
        if (this.zzd.zzaC() == false) goto L27;
        if (((Boolean) zzba.zzc().zza(zzbep.zzeN)).booleanValue() == true) goto L18;
    L24:
        Runnable r2 = new zzd(this);     // Catch: Throwable -> L29
        this.zzq = r2;     // Catch: Throwable -> L29
        com.google.android.gms.ads.internal.util.zzt.zza.postDelayed(r2, ((Long) zzba.zzc().zza(zzbep.zzaY)).longValue());     // Catch: Throwable -> L29
        monitor-exit(r1);     // Catch: Throwable -> L29
        return;
    L18:
        if (this.zzu == true) goto L24;
        AdOverlayInfoParcel r3 = this.zzc;     // Catch: Throwable -> L29
        if (r3 == null) goto L24;
        zzp r4 = r3.zzc;     // Catch: Throwable -> L29
        if (r4 == null) goto L24;
        r4.zzdq();     // Catch: Throwable -> L29
    L32:
        zzc();
        return;
    }

    public final void zzG(String r2) {
        Toolbar r0 = this.zzw;
        if (r0 == null) goto L6;
        r0.setSubtitle(r2);
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzbvg
    public final boolean zzH() {
        this.zzn = 1;
        if (this.zzd != null) goto L5;
        return true;
    L5:
        zzbeg r0 = zzbep.zziU;
        if (((Boolean) zzba.zzc().zza(r0)).booleanValue() == true) goto L8;
    L12:
        boolean r1 = this.zzd.zzaH();
        if (r1 == true) goto L15;
        this.zzd.zzd("onbackblocked", Collections.emptyMap());
    L15:
        return r1;
    L8:
        if (this.zzd.canGoBack() == false) goto L12;
        this.zzd.goBack();
        return false;
    }

    public final void zzb() {
        this.zzn = 3;
        this.zzb.finish();
        AdOverlayInfoParcel r0 = this.zzc;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.zzk != 5) goto L9;
        this.zzb.overridePendingTransition(0, 0);
        return;
    }

    @VisibleForTesting
    final void zzc() {
        if (this.zzu == true) goto L32;
        this.zzu = true;
        zzchd r0 = this.zzd;
        if (r0 == null) goto L19;
        this.zzl.removeView(r0.zzF());
        zzi r1 = this.zze;
        if (r1 == null) goto L16;
        this.zzd.zzan(r1.zzd);
        this.zzd.zzaq(false);
        zzbeg r2 = zzbep.zzmE;
        if (((Boolean) zzba.zzc().zza(r2)).booleanValue() == true) goto L12;
    L14:
        ViewGroup r3 = this.zze.zzc;
        View r4 = this.zzd.zzF();
        zzi r5 = this.zze;
        r3.addView(r4, r5.zza, r5.zzb);
        this.zze = null;
    L18:
        this.zzd = null;
        goto L19
    L12:
        if (this.zzd.getParent() == null) goto L14;
        ((ViewGroup) this.zzd.getParent()).removeView(this.zzd.zzF());
        goto L14
    L16:
        if (this.zzb.getApplicationContext() == null) goto L18;
        this.zzd.zzan(this.zzb.getApplicationContext());
    L19:
        AdOverlayInfoParcel r6 = this.zzc;
        if (r6 == null) goto L24;
        zzp r7 = r6.zzc;
        if (r7 == null) goto L24;
        r7.zzdu(this.zzn);
    L24:
        AdOverlayInfoParcel r8 = this.zzc;
        if (r8 == null) goto L30;
        zzchd r9 = r8.zzd;
        if (r9 == null) goto L31;
        zzL(r9.zzQ(), this.zzc.zzd.zzF());
        return;
    L31:
        return;
    L30:
        return;
    }

    public final void zzd() {
        this.zzl.zzb = true;
    }

    protected final void zze() {
        this.zzd.zzaa();
    }

    public final void zzf(zzegm r2) throws zzg, RemoteException {
        AdOverlayInfoParcel r0 = this.zzc;
        if (r0 == null) goto L9;
        zzbuz r1 = r0.zzv;
        if (r1 == null) goto L9;
        r1.zzg(ObjectWrapper.wrap(r2));
        return;
    L9:
        throw new zzg("noioou");
    }

    public final void zzg() {
        AdOverlayInfoParcel r0 = this.zzc;
        if (r0 == null) goto L8;
        if (this.zzg == false) goto L8;
        zzA(r0.zzj);
    L8:
        if (this.zzh == null) goto L10;
        this.zzb.setContentView(this.zzl);
        this.zzs = true;
        this.zzh.removeAllViews();
        this.zzh = null;
    L10:
        WebChromeClient.CustomViewCallback r1 = this.zzi;
        if (r1 == null) goto L13;
        r1.onCustomViewHidden();
        this.zzi = null;
    L13:
        this.zzg = false;
    }

    @Override // com.google.android.gms.internal.ads.zzbvg
    public final void zzh(int r1, int r2, Intent r3) {
    }

    @Override // com.google.android.gms.internal.ads.zzbvg
    public final void zzi() {
        this.zzn = 1;
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzae
    public final void zzj() {
        this.zzn = 2;
        this.zzb.finish();
    }

    @Override // com.google.android.gms.internal.ads.zzbvg
    public final void zzk(IObjectWrapper r1) {
        zzK((Configuration) ObjectWrapper.unwrap(r1));
    }

    @Override // com.google.android.gms.internal.ads.zzbvg
    public void zzl(Bundle r9) {
        if (this.zzs == true) goto L6;
        this.zzb.requestWindowFeature(1);
    L6:
        if (r9 != null) goto L8;
    L10:
        boolean r2 = false;
    L11:
        this.zzj = r2;
        AdOverlayInfoParcel r3 = AdOverlayInfoParcel.zza(this.zzb.getIntent());     // Catch: zzg -> L76
        this.zzc = r3;     // Catch: zzg -> L76
        if (r3 == null) goto L75;
        if (r3.zzw == false) goto L21;
        if (Build.VERSION.SDK_INT < 28) goto L19;
        b.a(this.zzb, true);     // Catch: zzg -> L76
        goto L21
    L19:
        this.zzb.getWindow().addFlags(524288);     // Catch: zzg -> L76
    L21:
        if (this.zzc.zzm.clientJarVersion <= 7500000) goto L24;
        this.zzn = 4;     // Catch: zzg -> L76
    L24:
        if (this.zzb.getIntent() == null) goto L26;
        this.zzv = this.zzb.getIntent().getBooleanExtra("shouldCallOnOverlayOpened", true);     // Catch: zzg -> L76
    L26:
        AdOverlayInfoParcel r4 = this.zzc;     // Catch: zzg -> L76
        com.google.android.gms.ads.internal.zzk r5 = r4.zzo;     // Catch: zzg -> L76
        if (r5 == null) goto L32;
        boolean r6 = r5.zza;     // Catch: zzg -> L76
        this.zzk = r6;     // Catch: zzg -> L76
        if (r6 == true) goto L35;
    L40:
        if (r9 == null) goto L42;
    L57:
        Activity r7 = this.zzb;     // Catch: zzg -> L76
        AdOverlayInfoParcel r8 = this.zzc;     // Catch: zzg -> L76
        zzh r10 = new zzh(r7, r8.zzn, r8.zzm.afmaVersion, r8.zzs);     // Catch: zzg -> L76
        this.zzl = r10;     // Catch: zzg -> L76
        r10.setId(1000);     // Catch: zzg -> L76
        com.google.android.gms.ads.internal.zzu.zzq().zzk(this.zzb);     // Catch: zzg -> L76
        AdOverlayInfoParcel r11 = this.zzc;     // Catch: zzg -> L76
        int r12 = r11.zzk;     // Catch: zzg -> L76
        if (r12 != 1) goto L60;
        zzD(false);     // Catch: zzg -> L76
        return;
    L60:
        if (r12 != 2) goto L62;
        this.zze = new zzi(r11.zzd);     // Catch: zzg -> L76
        zzD(false);     // Catch: zzg -> L76
        return;
    L62:
        if (r12 == 3) goto L68;
        if (r12 != 5) goto L67;
        zzD(false);     // Catch: zzg -> L76
        return;
    L67:
        throw new zzg("Could not determine ad overlay type.");     // Catch: zzg -> L76
    L68:
        zzD(true);     // Catch: zzg -> L76
        return;
    L42:
        if (this.zzv == false) goto L49;
        zzczy r13 = this.zzc.zzt;     // Catch: zzg -> L76
        if (r13 == null) goto L46;
        r13.zze();     // Catch: zzg -> L76
    L46:
        zzp r14 = this.zzc.zzc;     // Catch: zzg -> L76
        if (r14 == null) goto L49;
        r14.zzdr();     // Catch: zzg -> L76
    L49:
        AdOverlayInfoParcel r15 = this.zzc;     // Catch: zzg -> L76
        if (r15.zzk == 1) goto L57;
        com.google.android.gms.ads.internal.client.zza r16 = r15.zzb;     // Catch: zzg -> L76
        if (r16 == null) goto L54;
        r16.onAdClicked();     // Catch: zzg -> L76
    L54:
        zzdhi r17 = this.zzc.zzu;     // Catch: zzg -> L76
        if (r17 == null) goto L57;
        r17.zzdG();     // Catch: zzg -> L76
    L35:
        if (r4.zzk == 5) goto L40;
        if (r5.zzf == (-1)) goto L40;
        new zzl(this, null).zzb();     // Catch: zzg -> L76
        goto L40
    L32:
        if (r4.zzk != 5) goto L39;
        this.zzk = true;     // Catch: zzg -> L76
        goto L35
    L39:
        this.zzk = false;     // Catch: zzg -> L76
        goto L40
    L75:
        throw new zzg("Could not get info for ad overlay.");     // Catch: zzg -> L76
    L76:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzj(e.getMessage());
        this.zzn = 4;
        this.zzb.finish();
        return;
    L8:
        if (r9.getBoolean("com.google.android.gms.ads.internal.overlay.hasResumed", false) == false) goto L10;
        r2 = true;
        goto L11
    }

    @Override // com.google.android.gms.internal.ads.zzbvg
    public final void zzm() {
        zzchd r0 = this.zzd;
        if (r0 != null) goto L8;
    L5:
        zzF();
        return;
    L8:
        this.zzl.removeView(r0.zzF());     // Catch: NullPointerException -> L7
        goto L5
    }

    public final void zzn() {
        if (this.zzm == false) goto L6;
        this.zzm = false;
        zze();
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzbvg
    public final void zzo() {
        zzg();
        AdOverlayInfoParcel r0 = this.zzc;
        if (r0 == null) goto L7;
        zzp r1 = r0.zzc;
        if (r1 == null) goto L7;
        r1.zzdk();
    L7:
        zzbeg r2 = zzbep.zzeP;
        if (((Boolean) zzba.zzc().zza(r2)).booleanValue() == false) goto L10;
    L16:
        zzF();
        return;
    L10:
        if (this.zzd == null) goto L16;
        if (this.zzb.isFinishing() == true) goto L14;
    L15:
        this.zzd.onPause();
        goto L16
    L14:
        if (this.zze != null) goto L16;
        goto L15
    }

    @Override // com.google.android.gms.internal.ads.zzbvg
    public final void zzp(int r3, String[] r4, int[] r5) {
        if (r3 != 12345) goto L14;
        Activity r6 = this.zzb;
        zzegl r0 = zzegm.zze();
        r0.zza(r6);
        if (this.zzc.zzk != 5) goto L7;
        zzm r7 = this;
    L8:
        r0.zzb(r7);
        zzegm r8 = r0.zze();
        this.zzc.zzv.zzf(r4, r5, ObjectWrapper.wrap(r8));     // Catch: RemoteException -> L11
        return;
    L15:
        return;
    L7:
        r7 = null;
        goto L8
    }

    @Override // com.google.android.gms.internal.ads.zzbvg
    public final void zzq() {
    }

    @Override // com.google.android.gms.internal.ads.zzbvg
    public final void zzr() {
        AdOverlayInfoParcel r0 = this.zzc;
        if (r0 == null) goto L7;
        zzp r1 = r0.zzc;
        if (r1 == null) goto L7;
        r1.zzdH();
    L7:
        zzK(this.zzb.getResources().getConfiguration());
        zzbeg r2 = zzbep.zzeP;
        if (((Boolean) zzba.zzc().zza(r2)).booleanValue() == true) goto L17;
        zzchd r3 = this.zzd;
        if (r3 != null) goto L12;
    L15:
        com.google.android.gms.ads.internal.util.client.zzm.zzj("The webview does not exist. Ignoring action.");
        return;
    L12:
        if (r3.zzaE() == true) goto L15;
        this.zzd.onResume();
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzbvg
    public final void zzs(Bundle r3) {
        r3.putBoolean("com.google.android.gms.ads.internal.overlay.hasResumed", this.zzj);
    }

    @Override // com.google.android.gms.internal.ads.zzbvg
    public final void zzt() {
        zzbeg r0 = zzbep.zzeP;
        if (((Boolean) zzba.zzc().zza(r0)).booleanValue() == false) goto L12;
        zzchd r1 = this.zzd;
        if (r1 != null) goto L7;
    L10:
        com.google.android.gms.ads.internal.util.client.zzm.zzj("The webview does not exist. Ignoring action.");
        return;
    L7:
        if (r1.zzaE() == true) goto L10;
        this.zzd.onResume();
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzbvg
    public final void zzu() {
        zzbeg r0 = zzbep.zzeP;
        if (((Boolean) zzba.zzc().zza(r0)).booleanValue() == true) goto L5;
    L11:
        zzF();
        return;
    L5:
        if (this.zzd == null) goto L11;
        if (this.zzb.isFinishing() == true) goto L9;
    L10:
        this.zzd.onPause();
        goto L11
    L9:
        if (this.zze != null) goto L11;
        goto L10
    }

    @Override // com.google.android.gms.internal.ads.zzbvg
    public final void zzv() {
        AdOverlayInfoParcel r0 = this.zzc;
        if (r0 == null) goto L8;
        zzp r1 = r0.zzc;
        if (r1 == null) goto L9;
        r1.zzdt();
        return;
    L9:
        return;
    }

    public final void zzw(boolean r7) {
        if (this.zzc.zzw == false) goto L5;
        return;
    L5:
        zzbeg r0 = zzbep.zzeS;
        int r1 = ((Integer) zzba.zzc().zza(r0)).intValue();
        zzbeg r2 = zzbep.zzbb;
        int r3 = 0;
        if (((Boolean) zzba.zzc().zza(r2)).booleanValue() == true) goto L10;
        if (r7 == true) goto L10;
        boolean r4 = false;
    L11:
        zzr r5 = new zzr();
        r5.zzd = 50;
        if (true == r4) goto L14;
        int r6 = 0;
    L15:
        r5.zza = r6;
        if (true == r4) goto L18;
        r3 = r1;
    L18:
        r5.zzb = r3;
        r5.zzc = r1;
        this.zzf = new zzs(this.zzb, r5, this);
        RelativeLayout.LayoutParams r8 = new RelativeLayout.LayoutParams(-2, -2);
        r8.addRule(10);
        if (true == r4) goto L21;
        int r9 = 9;
    L22:
        r8.addRule(r9);
        zzy(r7, this.zzc.zzg);
        this.zzl.addView(this.zzf, r8);
        zzJ(this.zzf);
        return;
    L21:
        r9 = 11;
        goto L22
    L14:
        r6 = r1;
    L10:
        r4 = true;
        goto L11
    }

    @Override // com.google.android.gms.internal.ads.zzbvg
    public final void zzx() {
        this.zzs = true;
    }

    public final void zzy(boolean r7, boolean r8) {
        zzbeg r0 = zzbep.zzaZ;
        boolean r1 = true;
        if (((Boolean) zzba.zzc().zza(r0)).booleanValue() == false) goto L11;
        AdOverlayInfoParcel r2 = this.zzc;
        if (r2 == null) goto L11;
        com.google.android.gms.ads.internal.zzk r3 = r2.zzo;
        if (r3 == null) goto L11;
        if (r3.zzh == false) goto L11;
        boolean r4 = true;
    L12:
        zzbeg r5 = zzbep.zzba;
        if (((Boolean) zzba.zzc().zza(r5)).booleanValue() == false) goto L21;
        AdOverlayInfoParcel r6 = this.zzc;
        if (r6 == null) goto L21;
        com.google.android.gms.ads.internal.zzk r9 = r6.zzo;
        if (r9 == null) goto L21;
        if (r9.zzi == false) goto L21;
        boolean r10 = true;
    L22:
        if (r7 == false) goto L27;
        if (r8 == false) goto L27;
        if (r4 == false) goto L27;
        if (r10 == true) goto L27;
        new zzbuj(this.zzd, "useCustomClose").zzh("Custom close has been disabled for interstitial ads in this ad slot.");
    L27:
        zzs r11 = this.zzf;
        if (r11 == null) goto L36;
        if (r10 == true) goto L34;
        if (r8 == false) goto L33;
        if (r4 == false) goto L34;
    L33:
        r1 = false;
    L34:
        r11.zzb(r1);
        return;
    L36:
        return;
    L21:
        r10 = false;
    L11:
        r4 = false;
        goto L12
    }

    public final void zzz() {
        this.zzl.removeView(this.zzf);
        zzw(true);
    }
}
