package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.util.Predicate;
import java.util.Map;
import java.util.Objects;
import javax.annotation.ParametersAreNonnullByDefault;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@ParametersAreNonnullByDefault
public final class zzbow implements zzboo, zzbom {
    private final zzchd zza;

    /* JADX WARN: Multi-variable type inference failed */
    public zzbow(Context r17, VersionInfoParcel r18, @Nullable zzaxd r19, com.google.android.gms.ads.internal.zza r20) throws zzchp {
        com.google.android.gms.ads.internal.zzu.zzz();
        zzchd r0 = zzchq.zza(r17, zzcix.zza(), "", false, false, null, null, r18, null, null, null, zzbdm.zza(), null, null, null, null);
        this.zza = r0;
        ((View) r0).setWillNotDraw(true);
    }

    private static final void zzs(Runnable r1) {
        com.google.android.gms.ads.internal.client.zzay.zzb();
        if (com.google.android.gms.ads.internal.util.client.zzf.zzv() == false) goto L6;
        com.google.android.gms.ads.internal.util.zze.zza("runOnUiThread > the UI thread is the main thread, the runnable will be run now");
        r1.run();
        return;
    L6:
        com.google.android.gms.ads.internal.util.zze.zza("runOnUiThread > the UI thread is not the main thread, the runnable will be added to the message queue");
        if (com.google.android.gms.ads.internal.util.zzt.zza.post(r1) == true) goto L10;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("runOnUiThread > the runnable could not be placed to the message queue");
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzbox
    public final void zza(final String r2) {
        com.google.android.gms.ads.internal.util.zze.zza("invokeJavascript on adWebView from js");
        zzs(new zzbos(this, r2));
    }

    @Override // com.google.android.gms.internal.ads.zzbox
    public final /* synthetic */ void zzb(String r1, String r2) {
        zzbol.zzc(this, r1, r2);
    }

    @Override // com.google.android.gms.internal.ads.zzboo
    public final void zzc() {
        this.zza.destroy();
    }

    @Override // com.google.android.gms.internal.ads.zzbok
    public final /* synthetic */ void zzd(String r1, Map r2) {
        zzbol.zza(this, r1, r2);
    }

    @Override // com.google.android.gms.internal.ads.zzbok
    public final /* synthetic */ void zze(String r1, JSONObject r2) {
        zzbol.zzb(this, r1, r2);
    }

    @Override // com.google.android.gms.internal.ads.zzboo
    public final void zzf(final String r2) {
        com.google.android.gms.ads.internal.util.zze.zza("loadHtml on adWebView from html");
        zzs(new zzbot(this, r2));
    }

    @Override // com.google.android.gms.internal.ads.zzboo
    public final void zzg(final String r3) {
        com.google.android.gms.ads.internal.util.zze.zza("loadHtmlWrapper on adWebView from path: ".concat(String.valueOf(r3)));
        zzs(new zzboq(this, r3));
    }

    @Override // com.google.android.gms.internal.ads.zzboo
    public final void zzh(String r3) {
        com.google.android.gms.ads.internal.util.zze.zza("loadJavascript on adWebView from path: ".concat(String.valueOf(r3)));
        final String r4 = String.format("<!DOCTYPE html><html><head><script src=\"%s\"></script></head><body></body></html>", new Object[]{r3});
        zzs(new zzbou(this, r4));
    }

    @Override // com.google.android.gms.internal.ads.zzboo
    public final boolean zzi() {
        return this.zza.zzaE();
    }

    @Override // com.google.android.gms.internal.ads.zzboo
    public final zzbpv zzj() {
        return new zzbpv(this);
    }

    @Override // com.google.android.gms.internal.ads.zzboo
    public final void zzk(final zzbpc r3) {
        zzciv r0 = this.zza.zzN();
        Objects.requireNonNull(r3);
        r0.zzH(new zzbor(r3));
    }

    @Override // com.google.android.gms.internal.ads.zzbox
    public final /* synthetic */ void zzl(String r1, JSONObject r2) {
        zzbol.zzd(this, r1, r2);
    }

    final /* synthetic */ void zzm(String r2) {
        this.zza.zza(r2);
    }

    final /* synthetic */ void zzn(String r4) {
        this.zza.loadData(r4, "text/html", "UTF-8");
    }

    final /* synthetic */ void zzo(String r2) {
        this.zza.loadUrl(r2);
    }

    final /* synthetic */ void zzp(String r4) {
        this.zza.loadData(r4, "text/html", "UTF-8");
    }

    @Override // com.google.android.gms.internal.ads.zzbpu
    public final void zzq(String r2, zzblp r3) {
        zzbov r0 = new zzbov(this, r3);
        this.zza.zzag(r2, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbpu
    public final void zzr(String r2, final zzblp r3) {
        Predicate r0 = new zzbop(r3);
        this.zza.zzaA(r2, r0);
    }
}
