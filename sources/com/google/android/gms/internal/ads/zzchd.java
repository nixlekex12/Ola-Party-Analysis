package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.util.Predicate;
import java.util.List;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes3.dex */
@ParametersAreNonnullByDefault
public interface zzchd extends com.google.android.gms.ads.internal.client.zza, zzdhi, zzcgu, zzbok, zzcig, zzcik, zzbox, zzban, zzcin, com.google.android.gms.ads.internal.zzm, zzciq, zzcir, zzcee, zzcis {
    boolean canGoBack();

    void destroy();

    @Override // com.google.android.gms.internal.ads.zzcik, com.google.android.gms.internal.ads.zzcee
    Context getContext();

    int getHeight();

    ViewGroup.LayoutParams getLayoutParams();

    void getLocationOnScreen(int[] r1);

    int getMeasuredHeight();

    int getMeasuredWidth();

    ViewParent getParent();

    int getWidth();

    void goBack();

    boolean isAttachedToWindow();

    void loadData(String r1, String r2, String r3);

    void loadDataWithBaseURL(String r1, String r2, String r3, String r4, String r5);

    void loadUrl(String r1);

    void measure(int r1, int r2);

    void onPause();

    void onResume();

    @Override // com.google.android.gms.internal.ads.zzcee
    void setBackgroundColor(int r1);

    void setOnClickListener(View.OnClickListener r1);

    void setOnTouchListener(View.OnTouchListener r1);

    void setWebChromeClient(WebChromeClient r1);

    void setWebViewClient(WebViewClient r1);

    @Override // com.google.android.gms.internal.ads.zzcee
    void zzC(zzcif r1);

    @Override // com.google.android.gms.internal.ads.zzcgu
    zzfgt zzD();

    Context zzE();

    @Override // com.google.android.gms.internal.ads.zzcis
    View zzF();

    WebView zzG();

    WebViewClient zzH();

    @Override // com.google.android.gms.internal.ads.zzciq
    zzaxd zzI();

    zzbca zzJ();

    zzbhj zzK();

    com.google.android.gms.ads.internal.overlay.zzm zzL();

    com.google.android.gms.ads.internal.overlay.zzm zzM();

    zzciv zzN();

    @Override // com.google.android.gms.internal.ads.zzcip
    zzcix zzO();

    zzehe zzP();

    zzehg zzQ();

    @Override // com.google.android.gms.internal.ads.zzcig
    zzfgw zzR();

    zzfhs zzS();

    com.google.common.util.concurrent.m zzT();

    String zzU();

    List zzV();

    void zzW(zzfgt r1, zzfgw r2);

    void zzX();

    void zzY();

    void zzZ(int r1);

    void zzaA(String r1, Predicate r2);

    boolean zzaB();

    boolean zzaC();

    boolean zzaD(boolean r1, int r2);

    boolean zzaE();

    boolean zzaF();

    boolean zzaG();

    boolean zzaH();

    void zzaa();

    void zzab();

    void zzac(boolean r1);

    void zzad();

    void zzae(String r1, String r2, String r3);

    void zzaf();

    void zzag(String r1, zzblp r2);

    void zzah();

    void zzai(com.google.android.gms.ads.internal.overlay.zzm r1);

    void zzaj(zzcix r1);

    void zzak(zzbca r1);

    void zzal(boolean r1);

    void zzam();

    void zzan(Context r1);

    void zzao(boolean r1);

    void zzap(zzbhh r1);

    void zzaq(boolean r1);

    void zzar(zzbhj r1);

    void zzas(zzehe r1);

    void zzat(zzehg r1);

    void zzau(int r1);

    void zzav(boolean r1);

    void zzaw(com.google.android.gms.ads.internal.overlay.zzm r1);

    void zzax(boolean r1);

    void zzay(boolean r1);

    void zzaz(String r1, zzblp r2);

    @Override // com.google.android.gms.internal.ads.zzcik, com.google.android.gms.internal.ads.zzcee
    Activity zzi();

    @Override // com.google.android.gms.internal.ads.zzcee
    com.google.android.gms.ads.internal.zza zzj();

    @Override // com.google.android.gms.internal.ads.zzcee
    zzbfc zzm();

    @Override // com.google.android.gms.internal.ads.zzcir, com.google.android.gms.internal.ads.zzcee
    VersionInfoParcel zzn();

    @Override // com.google.android.gms.internal.ads.zzcee
    zzcif zzq();

    @Override // com.google.android.gms.internal.ads.zzcee
    void zzt(String r1, zzcfp r2);
}
