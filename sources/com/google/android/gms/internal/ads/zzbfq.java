package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.VisibleForTesting;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.query.QueryInfo;
import java.util.Date;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbfq {
    private final ScheduledExecutorService zza;
    private final com.google.android.gms.ads.nonagon.signalgeneration.zze zzb;
    private Runnable zzc;
    private zzbfn zzd;
    private androidx.browser.customtabs.m zze;
    private String zzf;
    private long zzg;
    private long zzh;
    private JSONArray zzi;
    private Context zzj;

    @VisibleForTesting
    public zzbfq(ScheduledExecutorService r1, com.google.android.gms.ads.nonagon.signalgeneration.zze r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    static /* bridge */ /* synthetic */ androidx.browser.customtabs.m zza(zzbfq r0) {
        return r0.zze;
    }

    public static /* synthetic */ void zze(zzbfq r0) {
        r0.zzj();
    }

    private final void zzj() {
        zzbfn r0 = this.zzd;
        if (r0 != null) goto L7;
        com.google.android.gms.ads.internal.util.client.zzm.zzg("PACT callback is not present, please initialize the PawCustomTabsImpl.");
        return;
    L7:
        if (r0.zza().booleanValue() == false) goto L10;
        return;
    L10:
        if (this.zzf != null) goto L12;
    L25:
        com.google.android.gms.ads.internal.util.zze.zza("PACT max retry connection duration timed out");
        return;
    L12:
        if (this.zze == null) goto L25;
        if (this.zza == null) goto L25;
        if (this.zzg != 0) goto L19;
    L21:
        zzbeg r1 = zzbep.zzjN;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue() == false) goto L25;
    L23:
        this.zze.k(Uri.parse(this.zzf));
        ScheduledExecutorService r2 = this.zza;
        Runnable r3 = this.zzc;
        zzbeg r4 = zzbep.zzjO;
        r2.schedule(r3, ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r4)).longValue(), TimeUnit.MILLISECONDS);
        return;
    L19:
        if (com.google.android.gms.ads.internal.zzu.zzB().elapsedRealtime() > this.zzg) goto L21;
        goto L21
    }

    private final void zzk(JSONObject r4) {
    L7:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Error fetching the PACT active eids JSON: ", e);
        return;
    L3:
        if (this.zzi != null) goto L5;
        zzbeg r1 = zzbep.zzjQ;     // Catch: JSONException -> L7
        this.zzi = new JSONArray((String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1));     // Catch: JSONException -> L7
    L5:
        r4.put("eids", this.zzi);     // Catch: JSONException -> L7
    }

    @Nullable
    public final androidx.browser.customtabs.m zzb() {
        return this.zze;
    }

    @VisibleForTesting
    final JSONObject zzc(String r3, String r4) throws JSONException {
        JSONObject r0 = new JSONObject();
        r0.put("paw_id", r3);
        r0.put("error", r4);
        if (((Boolean) zzbgp.zza.zze()).booleanValue() == false) goto L5;
        zzbeg r5 = zzbep.zzjR;
        long r6 = ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r5)).longValue();
    L6:
        r0.put("sdk_ttl_ms", r6);
        zzk(r0);
        return r0;
    L5:
        r6 = 0;
        goto L6
    }

    @VisibleForTesting
    final JSONObject zzd(String r3, String r4) throws JSONException {
        JSONObject r0 = new JSONObject();
        r0.put("paw_id", r3);
        r0.put("signal", r4);
        if (((Boolean) zzbgp.zza.zze()).booleanValue() == false) goto L5;
        zzbeg r5 = zzbep.zzjR;
        long r6 = ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r5)).longValue();
    L6:
        r0.put("sdk_ttl_ms", r6);
        zzk(r0);
        return r0;
    L5:
        r6 = 0;
        goto L6
    }

    final void zzf() {
        long r0 = com.google.android.gms.ads.internal.zzu.zzB().elapsedRealtime();
        zzbeg r2 = zzbep.zzjM;
        this.zzg = r0 + ((long) ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r2)).intValue());
        if (this.zzc != null) goto L5;
        this.zzc = new zzbfo(this);
    L5:
        zzj();
    }

    public final void zzg(@Nonnull Context r2, @Nonnull androidx.browser.customtabs.d r3, @Nonnull String r4, @Nullable androidx.browser.customtabs.c r5) {
        if (r2 == null) goto L15;
        if (TextUtils.isEmpty(r4) == true) goto L13;
        if (r3 == null) goto L11;
        this.zzj = r2;
        this.zzf = r4;
        zzbfn r6 = new zzbfn(this, r5);
        this.zzd = r6;
        androidx.browser.customtabs.m r7 = r3.f(r6);
        this.zze = r7;
        if (r7 != null) goto L16;
        com.google.android.gms.ads.internal.util.client.zzm.zzg("CustomTabsClient failed to create new session.");
        return;
    L16:
        return;
    L11:
        throw new IllegalArgumentException("CustomTabsClient parameter is null");
    L13:
        throw new IllegalArgumentException("Origin parameter is empty or null");
    L15:
        throw new IllegalArgumentException("App Context parameter is null");
    }

    final void zzh(String r7) {
        androidx.browser.customtabs.m r0 = this.zze;     // Catch: JSONException -> L8
        JSONObject r1 = new JSONObject();     // Catch: JSONException -> L8
        r1.put("gsppack", true);     // Catch: JSONException -> L8
        r1.put("fpt", new Date(this.zzh).toString());     // Catch: JSONException -> L8
        zzk(r1);     // Catch: JSONException -> L8
        r0.j(r1.toString(), null);     // Catch: JSONException -> L8
        zzbfp r2 = new zzbfp(this, r7);     // Catch: JSONException -> L8
        if (((Boolean) zzbgp.zza.zze()).booleanValue() == false) goto L6;
        this.zzb.zzg(this.zze, r2);     // Catch: JSONException -> L8
        return;
    L6:
        Bundle r8 = new Bundle();     // Catch: JSONException -> L8
        r8.putString("query_info_type", "requester_type_6");     // Catch: JSONException -> L8
        QueryInfo.generate(this.zzj, AdFormat.BANNER, new AdRequest.Builder().addNetworkExtrasBundle(AdMobAdapter.class, r8).build(), r2);     // Catch: JSONException -> L8
        return;
    L8:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Error creating JSON: ", e);
    }

    public final void zzi(long r1) {
        this.zzh = r1;
    }
}
