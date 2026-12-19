package com.google.android.gms.ads.internal.util;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.util.IOUtils;
import com.google.android.gms.internal.ads.zzbeg;
import com.google.android.gms.internal.ads.zzbep;
import com.google.android.gms.internal.ads.zzdxz;
import com.google.android.gms.internal.ads.zzdya;
import com.google.common.util.concurrent.m;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzay {

    @VisibleForTesting
    protected String zza;
    private final Object zzb;
    private String zzc;
    private String zzd;
    private boolean zze;
    private boolean zzf;
    private zzdya zzg;

    public zzay() {
        this.zzb = new Object();
        this.zzc = "";
        this.zzd = "";
        this.zze = false;
        this.zzf = false;
        this.zza = "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    @VisibleForTesting
    protected static final String zzo(Context r4, String r5, String r6) {
        HashMap r0 = new HashMap();
        r0.put("User-Agent", com.google.android.gms.ads.internal.zzu.zzp().zzc(r4, r6));
        m r7 = new zzbq(r4).zzb(0, r5, r0, null);
        return (String) r7.get(((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzeL)).intValue(), TimeUnit.MILLISECONDS);
    L7:
        e = e;
        String r8 = String.valueOf(r5);
        String r2 = "Interrupted while retrieving a response from: ";
    L11:
        com.google.android.gms.ads.internal.util.client.zzm.zzh(r2.concat(r8), e);
        r7.cancel(true);
    L12:
        return null;
    L9:
        e = e;
        r8 = String.valueOf(r5);
        r2 = "Timeout while retrieving a response from: ";
    L5:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Error retrieving a response from: ".concat(String.valueOf(r5)), e);
        goto L12
    }

    private final Uri zzp(Context r5, String r6, String r7, String r8) {
        Uri.Builder r9 = Uri.parse(r6).buildUpon();
        Object r0 = this.zzb;
        monitor-enter(r0);
    L22:
        th = move-exception;
        throw th;
    L5:
        if (TextUtils.isEmpty(this.zzc) == false) goto L18;
        com.google.android.gms.ads.internal.zzu.zzp();     // Catch: Throwable -> L22
        String r2 = new String(IOUtils.readInputStreamFully(r5.openFileInput("debug_signals_id.txt"), true), "UTF-8");     // Catch: IOException -> L9 Throwable -> L22
    L10:
        this.zzc = r2;     // Catch: Throwable -> L22
        if (TextUtils.isEmpty(r2) == false) goto L18;
        com.google.android.gms.ads.internal.zzu.zzp();     // Catch: Throwable -> L22
        this.zzc = UUID.randomUUID().toString();     // Catch: Throwable -> L22
        com.google.android.gms.ads.internal.zzu.zzp();     // Catch: Throwable -> L22
        String r1 = this.zzc;     // Catch: Throwable -> L22
        FileOutputStream r10 = r5.openFileOutput("debug_signals_id.txt", 0);     // Catch: Exception -> L16 Throwable -> L22
        r10.write(r1.getBytes("UTF-8"));     // Catch: Exception -> L16 Throwable -> L22
        r10.close();     // Catch: Exception -> L16 Throwable -> L22
    L16:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Error writing to file in internal storage.", e);     // Catch: Throwable -> L22
        goto L18
    L9:
        com.google.android.gms.ads.internal.util.client.zzm.zze("Error reading from internal storage.");     // Catch: Throwable -> L22
        r2 = "";
    L18:
        String r11 = this.zzc;     // Catch: Throwable -> L22
        monitor-exit(r0);     // Catch: Throwable -> L22
        r9.appendQueryParameter("linkedDeviceId", r11);
        r9.appendQueryParameter("adSlotPath", r7);
        r9.appendQueryParameter("afmaVersion", r8);
        return r9.build();
    }

    public final zzdya zza() {
        return this.zzg;
    }

    public final String zzb() {
        Object r0 = this.zzb;
        monitor-enter(r0);
        String r1 = this.zzd;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    public final void zzc(Context r3) {
        zzbeg r0 = zzbep.zzjj;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L9;
        zzdya r1 = this.zzg;
        if (r1 == null) goto L10;
        r1.zzh(new zzav(this, r3), zzdxz.zzd);
        return;
    L10:
        return;
    }

    public final void zzd(Context r3, String r4, String r5) {
        com.google.android.gms.ads.internal.zzu.zzp();
        zzbeg r0 = zzbep.zzeH;
        zzt.zzU(r3, zzp(r3, (String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0), r4, r5));
    }

    public final void zze(Context r3, String r4, String r5, String r6) {
        zzbeg r0 = zzbep.zzeK;
        Uri.Builder r7 = zzp(r3, (String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0), r6, r4).buildUpon();
        r7.appendQueryParameter("debugData", r5);
        com.google.android.gms.ads.internal.zzu.zzp();
        zzt.zzL(r3, r4, r7.build().toString());
    }

    public final void zzf(boolean r4) {
        Object r0 = this.zzb;
        monitor-enter(r0);
        this.zzf = r4;     // Catch: Throwable -> L11
        zzbeg r1 = zzbep.zzjj;     // Catch: Throwable -> L11
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue() == false) goto L9;
        com.google.android.gms.ads.internal.zzu.zzo().zzi().zzC(r4);     // Catch: Throwable -> L11
        zzdya r2 = this.zzg;     // Catch: Throwable -> L11
        if (r2 == null) goto L9;
        r2.zzl(r4);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        throw th;
    }

    public final void zzg(zzdya r1) {
        this.zzg = r1;
    }

    public final void zzh(boolean r2) {
        Object r0 = this.zzb;
        monitor-enter(r0);
        this.zze = r2;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @VisibleForTesting
    protected final void zzi(Context r9, String r10, boolean r11, boolean r12) {
        if ((r9 instanceof Activity) == true) goto L6;
        com.google.android.gms.ads.internal.util.client.zzm.zzi("Can not create dialog without Activity Context");
        return;
    L6:
        zzt.zza.post(new zzax(this, r9, r10, r11, r12));
    }

    public final boolean zzj(Context r3, String r4, String r5) {
        zzbeg r0 = zzbep.zzeJ;
        String r6 = zzo(r3, zzp(r3, (String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0), r4, r5).toString(), r5);
        if (TextUtils.isEmpty(r6) == false) goto L18;
        com.google.android.gms.ads.internal.util.client.zzm.zze("Not linked for debug signals.");
        return false;
    L18:
        boolean r7 = "1".equals(new JSONObject(r6.trim()).optString("debug_mode"));
        zzf(r7);
        zzbeg r8 = zzbep.zzjj;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r8)).booleanValue() == false) goto L14;
        zzg r9 = com.google.android.gms.ads.internal.zzu.zzo().zzi();
        if (true == r7) goto L13;
        r4 = "";
    L13:
        r9.zzB(r4);
    L14:
        return r7;
    L15:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("Fail to get debug mode response json.", e);
        return false;
    }

    @VisibleForTesting
    final boolean zzk(Context r4, String r5, String r6) {
        zzbeg r0 = zzbep.zzeI;
        String r7 = zzo(r4, zzp(r4, (String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0), r5, r6).toString(), r6);
        if (TextUtils.isEmpty(r7) == false) goto L33;
        com.google.android.gms.ads.internal.util.client.zzm.zze("Not linked for in app preview.");
        return false;
    L33:
        JSONObject r8 = new JSONObject(r7.trim());     // Catch: JSONException -> L28
        String r9 = r8.optString("gct");     // Catch: JSONException -> L28
        this.zza = r8.optString("status");     // Catch: JSONException -> L28
        zzbeg r10 = zzbep.zzjj;     // Catch: JSONException -> L28
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r10)).booleanValue() == true) goto L10;
    L20:
        Object r11 = this.zzb;
        monitor-enter(r11);
        this.zzd = r9;     // Catch: Throwable -> L25
        monitor-exit(r11);     // Catch: Throwable -> L25
        return true;
    L25:
        th = move-exception;
        throw th;
    L10:
        if ("0".equals(this.zza) == false) goto L12;
    L15:
        boolean r12 = true;
    L16:
        zzf(r12);     // Catch: JSONException -> L28
        zzg r2 = com.google.android.gms.ads.internal.zzu.zzo().zzi();     // Catch: JSONException -> L28
        if (r12 == true) goto L19;
        r5 = "";
    L19:
        r2.zzB(r5);     // Catch: JSONException -> L28
        goto L20
    L12:
        if ("2".equals(this.zza) == true) goto L15;
        r12 = false;
    L28:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("Fail to get in app preview response json.", e);
        return false;
    }

    public final boolean zzl() {
        Object r0 = this.zzb;
        monitor-enter(r0);
        boolean r1 = this.zzf;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    public final boolean zzm() {
        Object r0 = this.zzb;
        monitor-enter(r0);
        boolean r1 = this.zze;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    public final boolean zzn(Context r2, String r3, String r4, String r5) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return false;
    L5:
        if (zzm() == false) goto L11;
        com.google.android.gms.ads.internal.util.client.zzm.zze("Sending troubleshooting signals to the server.");
        zze(r2, r3, r4, r5);
        return true;
    L11:
        return false;
    }
}
