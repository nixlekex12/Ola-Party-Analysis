package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.util.Predicate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzchv extends FrameLayout implements zzchd {
    private final zzchd zza;
    private final zzcdt zzb;
    private final AtomicBoolean zzc;

    /* JADX WARN: Multi-variable type inference failed */
    public zzchv(zzchd r3) {
        super(r3.getContext());
        this.zzc = new AtomicBoolean();
        this.zza = r3;
        this.zzb = new zzcdt(r3.zzE(), this, this);
        addView((View) r3);
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final boolean canGoBack() {
        return this.zza.canGoBack();
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final void destroy() {
        final zzehg r0 = zzQ();
        if (r0 == null) goto L7;
        zzfuv r1 = com.google.android.gms.ads.internal.util.zzt.zza;
        r1.post(new zzcht(r0));
        zzchd r2 = this.zza;
        Objects.requireNonNull(r2);
        r1.postDelayed(new zzchr(r2), ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzfa)).intValue());
        return;
    L7:
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzfc)).booleanValue() == false) goto L12;
        final zzehe r3 = zzP();
        if (r3 == null) goto L12;
        com.google.android.gms.ads.internal.util.zzt.zza.post(new zzchu(this, r3));
        return;
    L12:
        this.zza.destroy();
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final void goBack() {
        this.zza.goBack();
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final void loadData(String r2, String r3, String r4) {
        this.zza.loadData(r2, "text/html", r4);
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final void loadDataWithBaseURL(String r7, String r8, String r9, String r10, String r11) {
        this.zza.loadDataWithBaseURL(r7, r8, "text/html", "UTF-8", null);
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final void loadUrl(String r2) {
        this.zza.loadUrl(r2);
    }

    @Override // com.google.android.gms.ads.internal.client.zza
    public final void onAdClicked() {
        zzchd r0 = this.zza;
        if (r0 == null) goto L6;
        r0.onAdClicked();
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final void onPause() {
        this.zzb.zzf();
        this.zza.onPause();
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final void onResume() {
        this.zza.onResume();
    }

    @Override // android.view.View, com.google.android.gms.internal.ads.zzchd
    public final void setOnClickListener(View.OnClickListener r2) {
        this.zza.setOnClickListener(r2);
    }

    @Override // android.view.View, com.google.android.gms.internal.ads.zzchd
    public final void setOnTouchListener(View.OnTouchListener r2) {
        this.zza.setOnTouchListener(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final void setWebChromeClient(WebChromeClient r2) {
        this.zza.setWebChromeClient(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final void setWebViewClient(WebViewClient r2) {
        this.zza.setWebViewClient(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzcee
    public final void zzA(int r2) {
        this.zza.zzA(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzcee
    public final void zzB(int r2) {
        this.zzb.zzg(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzchd, com.google.android.gms.internal.ads.zzcee
    public final void zzC(zzcif r2) {
        this.zza.zzC(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzchd, com.google.android.gms.internal.ads.zzcgu
    public final zzfgt zzD() {
        return this.zza.zzD();
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final Context zzE() {
        return this.zza.zzE();
    }

    @Override // com.google.android.gms.internal.ads.zzchd, com.google.android.gms.internal.ads.zzcis
    public final View zzF() {
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final WebView zzG() {
        return (WebView) this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final WebViewClient zzH() {
        return this.zza.zzH();
    }

    @Override // com.google.android.gms.internal.ads.zzchd, com.google.android.gms.internal.ads.zzciq
    public final zzaxd zzI() {
        return this.zza.zzI();
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final zzbca zzJ() {
        return this.zza.zzJ();
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    @Nullable
    public final zzbhj zzK() {
        return this.zza.zzK();
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final com.google.android.gms.ads.internal.overlay.zzm zzL() {
        return this.zza.zzL();
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final com.google.android.gms.ads.internal.overlay.zzm zzM() {
        return this.zza.zzM();
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final zzciv zzN() {
        return ((zzcic) this.zza).zzaO();
    }

    @Override // com.google.android.gms.internal.ads.zzchd, com.google.android.gms.internal.ads.zzcip
    public final zzcix zzO() {
        return this.zza.zzO();
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final zzehe zzP() {
        return this.zza.zzP();
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final zzehg zzQ() {
        return this.zza.zzQ();
    }

    @Override // com.google.android.gms.internal.ads.zzchd, com.google.android.gms.internal.ads.zzcig
    public final zzfgw zzR() {
        return this.zza.zzR();
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final zzfhs zzS() {
        return this.zza.zzS();
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final com.google.common.util.concurrent.m zzT() {
        return this.zza.zzT();
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final String zzU() {
        return this.zza.zzU();
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final List zzV() {
        ArrayList r0 = new ArrayList();
        int r1 = 0;
    L4:
        if (r1 >= getChildCount()) goto L9;
        View r2 = getChildAt(r1);
        if (r2 == this.zza) goto L8;
        r0.add(r2);
    L8:
        r1 = r1 + 1;
        goto L4
    L9:
        return r0;
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final void zzW(zzfgt r2, zzfgw r3) {
        this.zza.zzW(r2, r3);
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final void zzX() {
        this.zzb.zze();
        this.zza.zzX();
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final void zzY() {
        this.zza.zzY();
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final void zzZ(int r2) {
        this.zza.zzZ(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzbox
    public final void zza(String r2) {
        ((zzcic) this.zza).zzaT(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final void zzaA(String r2, Predicate r3) {
        this.zza.zzaA(r2, r3);
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final boolean zzaB() {
        return this.zza.zzaB();
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final boolean zzaC() {
        return this.zza.zzaC();
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final boolean zzaD(boolean r5, int r6) {
        if (this.zzc.compareAndSet(false, true) == true) goto L5;
        return true;
    L5:
        zzbeg r0 = zzbep.zzaM;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L9;
        return false;
    L9:
        if ((this.zza.getParent() instanceof ViewGroup) == false) goto L11;
        ((ViewGroup) this.zza.getParent()).removeView((View) this.zza);
    L11:
        this.zza.zzaD(r5, r6);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final boolean zzaE() {
        return this.zza.zzaE();
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final boolean zzaF() {
        return this.zza.zzaF();
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final boolean zzaG() {
        return this.zzc.get();
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final boolean zzaH() {
        return this.zza.zzaH();
    }

    final /* synthetic */ void zzaI(boolean r3) {
        zzchd r4 = this.zza;
        zzfuv r0 = com.google.android.gms.ads.internal.util.zzt.zza;
        Objects.requireNonNull(r4);
        r0.post(new zzchr(r4));
    }

    @Override // com.google.android.gms.internal.ads.zzcin
    public final void zzaJ(com.google.android.gms.ads.internal.overlay.zzc r2, boolean r3, boolean r4) {
        this.zza.zzaJ(r2, r3, r4);
    }

    @Override // com.google.android.gms.internal.ads.zzcin
    public final void zzaK(String r2, String r3, int r4) {
        this.zza.zzaK(r2, r3, 14);
    }

    @Override // com.google.android.gms.internal.ads.zzcin
    public final void zzaL(boolean r2, int r3, boolean r4) {
        this.zza.zzaL(r2, r3, r4);
    }

    @Override // com.google.android.gms.internal.ads.zzcin
    public final void zzaM(boolean r7, int r8, String r9, String r10, boolean r11) {
        this.zza.zzaM(r7, r8, r9, r10, r11);
    }

    @Override // com.google.android.gms.internal.ads.zzcin
    public final void zzaN(boolean r7, int r8, String r9, boolean r10, boolean r11) {
        this.zza.zzaN(r7, r8, r9, r10, r11);
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final void zzaa() {
        this.zza.zzaa();
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final void zzab() {
        HashMap r0 = new HashMap(3);
        r0.put("app_muted", String.valueOf(com.google.android.gms.ads.internal.zzu.zzr().zze()));
        r0.put("app_volume", String.valueOf(com.google.android.gms.ads.internal.zzu.zzr().zza()));
        zzcic r1 = (zzcic) this.zza;
        r0.put("device_volume", String.valueOf(com.google.android.gms.ads.internal.util.zzac.zzb(r1.getContext())));
        r1.zzd("volume", r0);
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final void zzac(boolean r2) {
        this.zza.zzac(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final void zzad() {
        this.zza.zzad();
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final void zzae(String r2, String r3, @Nullable String r4) {
        this.zza.zzae(r2, r3, null);
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final void zzaf() {
        this.zza.zzaf();
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final void zzag(String r2, zzblp r3) {
        this.zza.zzag(r2, r3);
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final void zzah() {
        TextView r0 = new TextView(getContext());
        com.google.android.gms.ads.internal.zzu.zzp();
        r0.setText(com.google.android.gms.ads.internal.util.zzt.zzy());
        r0.setTextSize(15.0f);
        r0.setTextColor(-1);
        r0.setPadding(5, 0, 5, 0);
        GradientDrawable r1 = new GradientDrawable();
        r1.setShape(0);
        r1.setColor(-12303292);
        r1.setCornerRadius(8.0f);
        r0.setBackground(r1);
        addView(r0, new FrameLayout.LayoutParams(-2, -2, 49));
        bringChildToFront(r0);
        zzbeg r2 = zzbep.zzfc;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r2)).booleanValue() == false) goto L9;
        zzehe r3 = zzP();
        if (r3 == null) goto L9;
        r3.zza(r0);
        return;
    L9:
        zzbeg r4 = zzbep.zzfb;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r4)).booleanValue() == false) goto L17;
        zzehg r5 = zzQ();
        if (r5 != null) goto L14;
        return;
    L14:
        if (r5.zzb() == false) goto L19;
        com.google.android.gms.ads.internal.zzu.zzA().zzg(r5.zza(), r0);
        return;
    L19:
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final void zzai(com.google.android.gms.ads.internal.overlay.zzm r2) {
        this.zza.zzai(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final void zzaj(zzcix r2) {
        this.zza.zzaj(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final void zzak(zzbca r2) {
        this.zza.zzak(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final void zzal(boolean r2) {
        this.zza.zzal(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final void zzam() {
        setBackgroundColor(0);
        this.zza.setBackgroundColor(0);
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final void zzan(Context r2) {
        this.zza.zzan(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final void zzao(boolean r2) {
        this.zza.zzao(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final void zzap(zzbhh r2) {
        this.zza.zzap(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final void zzaq(boolean r2) {
        this.zza.zzaq(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final void zzar(@Nullable zzbhj r2) {
        this.zza.zzar(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final void zzas(@Nullable zzehe r2) {
        this.zza.zzas(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final void zzat(zzehg r2) {
        this.zza.zzat(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final void zzau(int r2) {
        this.zza.zzau(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final void zzav(boolean r2) {
        this.zza.zzav(true);
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final void zzaw(com.google.android.gms.ads.internal.overlay.zzm r2) {
        this.zza.zzaw(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final void zzax(boolean r2) {
        this.zza.zzax(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final void zzay(boolean r2) {
        this.zza.zzay(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    public final void zzaz(String r2, zzblp r3) {
        this.zza.zzaz(r2, r3);
    }

    @Override // com.google.android.gms.internal.ads.zzbox
    public final void zzb(String r2, String r3) {
        this.zza.zzb("window.inspectorInfo", r3);
    }

    @Override // com.google.android.gms.internal.ads.zzbok
    public final void zzd(String r2, Map r3) {
        this.zza.zzd(r2, r3);
    }

    @Override // com.google.android.gms.internal.ads.zzdhi
    public final void zzdG() {
        zzchd r0 = this.zza;
        if (r0 == null) goto L6;
        r0.zzdG();
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzdhi
    public final void zzdf() {
        zzchd r0 = this.zza;
        if (r0 == null) goto L6;
        r0.zzdf();
        return;
    }

    @Override // com.google.android.gms.ads.internal.zzm
    public final void zzdg() {
        this.zza.zzdg();
    }

    @Override // com.google.android.gms.ads.internal.zzm
    public final void zzdh() {
        this.zza.zzdh();
    }

    @Override // com.google.android.gms.internal.ads.zzcee
    public final String zzdi() {
        return this.zza.zzdi();
    }

    @Override // com.google.android.gms.internal.ads.zzban
    public final void zzdp(zzbam r2) {
        this.zza.zzdp(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzbok
    public final void zze(String r2, JSONObject r3) {
        this.zza.zze(r2, r3);
    }

    @Override // com.google.android.gms.internal.ads.zzcee
    public final int zzf() {
        return this.zza.zzf();
    }

    @Override // com.google.android.gms.internal.ads.zzcee
    public final int zzg() {
        zzbeg r0 = zzbep.zzdR;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L7;
        return this.zza.getMeasuredHeight();
    L7:
        return getMeasuredHeight();
    }

    @Override // com.google.android.gms.internal.ads.zzcee
    public final int zzh() {
        zzbeg r0 = zzbep.zzdR;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L7;
        return this.zza.getMeasuredWidth();
    L7:
        return getMeasuredWidth();
    }

    @Override // com.google.android.gms.internal.ads.zzchd, com.google.android.gms.internal.ads.zzcik, com.google.android.gms.internal.ads.zzcee
    @Nullable
    public final Activity zzi() {
        return this.zza.zzi();
    }

    @Override // com.google.android.gms.internal.ads.zzchd, com.google.android.gms.internal.ads.zzcee
    public final com.google.android.gms.ads.internal.zza zzj() {
        return this.zza.zzj();
    }

    @Override // com.google.android.gms.internal.ads.zzcee
    public final zzbfb zzk() {
        return this.zza.zzk();
    }

    @Override // com.google.android.gms.internal.ads.zzbox
    public final void zzl(String r2, JSONObject r3) {
        String r4 = r3.toString();
        ((zzcic) this.zza).zzb(r2, r4);
    }

    @Override // com.google.android.gms.internal.ads.zzchd, com.google.android.gms.internal.ads.zzcee
    public final zzbfc zzm() {
        return this.zza.zzm();
    }

    @Override // com.google.android.gms.internal.ads.zzchd, com.google.android.gms.internal.ads.zzcir, com.google.android.gms.internal.ads.zzcee
    public final VersionInfoParcel zzn() {
        return this.zza.zzn();
    }

    @Override // com.google.android.gms.internal.ads.zzcee
    public final zzcdt zzo() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzcee
    public final zzcfp zzp(String r2) {
        return this.zza.zzp(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzchd, com.google.android.gms.internal.ads.zzcee
    public final zzcif zzq() {
        return this.zza.zzq();
    }

    @Override // com.google.android.gms.internal.ads.zzcee
    public final String zzr() {
        return this.zza.zzr();
    }

    @Override // com.google.android.gms.internal.ads.zzchd, com.google.android.gms.internal.ads.zzcee
    public final void zzt(String r2, zzcfp r3) {
        this.zza.zzt(r2, r3);
    }

    @Override // com.google.android.gms.internal.ads.zzcee
    public final void zzu() {
        this.zza.zzu();
    }

    @Override // com.google.android.gms.internal.ads.zzcee
    public final void zzv(boolean r2, long r3) {
        this.zza.zzv(r2, r3);
    }

    @Override // com.google.android.gms.internal.ads.zzcee
    public final void zzw() {
        this.zza.zzw();
    }

    @Override // com.google.android.gms.internal.ads.zzcee
    public final void zzx(int r1) {
    }

    @Override // com.google.android.gms.internal.ads.zzcee
    public final void zzy(int r1) {
    }

    @Override // com.google.android.gms.internal.ads.zzcee
    public final void zzz(boolean r2) {
        this.zza.zzz(false);
    }
}
