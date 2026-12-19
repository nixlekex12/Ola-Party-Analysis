package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbui extends zzbuj implements zzblp {
    DisplayMetrics zza;
    int zzb;
    int zzc;
    int zzd;
    int zze;
    int zzf;
    int zzg;
    private final zzchd zzh;
    private final Context zzi;
    private final WindowManager zzj;
    private final zzbdx zzk;
    private float zzl;
    private int zzm;

    public zzbui(zzchd r2, Context r3, zzbdx r4) {
        super(r2, "");
        this.zzb = -1;
        this.zzc = -1;
        this.zzd = -1;
        this.zze = -1;
        this.zzf = -1;
        this.zzg = -1;
        this.zzh = r2;
        this.zzi = r3;
        this.zzk = r4;
        this.zzj = (WindowManager) r3.getSystemService("window");
    }

    @Override // com.google.android.gms.internal.ads.zzblp
    public final /* synthetic */ void zza(Object r9, Map r10) {
        zzchd r11 = (zzchd) r9;
        this.zza = new DisplayMetrics();
        Display r12 = this.zzj.getDefaultDisplay();
        r12.getMetrics(this.zza);
        this.zzl = this.zza.density;
        this.zzm = r12.getRotation();
        com.google.android.gms.ads.internal.client.zzay.zzb();
        DisplayMetrics r13 = this.zza;
        this.zzb = com.google.android.gms.ads.internal.util.client.zzf.zzw(r13, r13.widthPixels);
        com.google.android.gms.ads.internal.client.zzay.zzb();
        DisplayMetrics r14 = this.zza;
        this.zzc = com.google.android.gms.ads.internal.util.client.zzf.zzw(r14, r14.heightPixels);
        Activity r15 = this.zzh.zzi();
        if (r15 != null) goto L5;
    L8:
        this.zzd = this.zzb;
        int r16 = this.zzc;
    L9:
        this.zze = r16;
        if (this.zzh.zzO().zzi() == false) goto L12;
        this.zzf = this.zzb;
        this.zzg = this.zzc;
    L13:
        zzj(this.zzb, this.zzc, this.zzd, this.zze, this.zzl, this.zzm);
        zzbuh r17 = new zzbuh();
        zzbdx r1 = this.zzk;
        Intent r2 = new Intent("android.intent.action.DIAL");
        r2.setData(Uri.parse("tel:"));
        r17.zze(r1.zza(r2));
        zzbdx r3 = this.zzk;
        Intent r4 = new Intent("android.intent.action.VIEW");
        r4.setData(Uri.parse("sms:"));
        r17.zzc(r3.zza(r4));
        r17.zza(this.zzk.zzb());
        r17.zzd(this.zzk.zzc());
        r17.zzb(true);
        boolean r5 = zzbuh.zzh(r17);
        boolean r6 = zzbuh.zzj(r17);
        boolean r7 = zzbuh.zzf(r17);
        boolean r8 = zzbuh.zzi(r17);
        boolean r18 = zzbuh.zzg(r17);
        zzchd r19 = this.zzh;
        JSONObject r20 = new JSONObject().put("sms", r5).put("tel", r6).put("calendar", r7).put("storePicture", r8).put("inlineVideo", r18);     // Catch: JSONException -> L16
    L18:
        r19.zze("onDeviceFeaturesReceived", r20);
        int[] r21 = new int[2];
        this.zzh.getLocationOnScreen(r21);
        Context r22 = this.zzi;
        int r23 = com.google.android.gms.ads.internal.client.zzay.zzb().zzb(r22, r21[0]);
        Context r0 = this.zzi;
        zzb(r23, com.google.android.gms.ads.internal.client.zzay.zzb().zzb(r0, r21[1]));
        if (com.google.android.gms.ads.internal.util.client.zzm.zzm(2) == false) goto L21;
        com.google.android.gms.ads.internal.util.client.zzm.zzi("Dispatching Ready Event.");
    L21:
        zzi(this.zzh.zzn().afmaVersion);
        return;
    L16:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Error occurred while obtaining the MRAID capabilities.", e);
        r20 = null;
        goto L18
    L12:
        this.zzh.measure(0, 0);
        goto L13
    L5:
        if (r15.getWindow() == null) goto L8;
        com.google.android.gms.ads.internal.zzu.zzp();
        int[] r24 = com.google.android.gms.ads.internal.util.zzt.zzQ(r15);
        com.google.android.gms.ads.internal.client.zzay.zzb();
        this.zzd = com.google.android.gms.ads.internal.util.client.zzf.zzw(this.zza, r24[0]);
        com.google.android.gms.ads.internal.client.zzay.zzb();
        r16 = com.google.android.gms.ads.internal.util.client.zzf.zzw(this.zza, r24[1]);
        goto L9
    }

    public final void zzb(int r7, int r8) {
        Context r0 = this.zzi;
        int r2 = 0;
        if ((r0 instanceof Activity) == false) goto L5;
        com.google.android.gms.ads.internal.zzu.zzp();
        int r1 = com.google.android.gms.ads.internal.util.zzt.zzR((Activity) r0)[0];
    L7:
        if (this.zzh.zzO() != null) goto L9;
    L10:
        zzchd r3 = this.zzh;
        int r4 = r3.getWidth();
        int r5 = r3.getHeight();
        zzbeg r6 = zzbep.zzQ;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r6)).booleanValue() == false) goto L21;
        if (r4 == 0) goto L14;
    L17:
        if (r5 != 0) goto L21;
        if (this.zzh.zzO() == null) goto L22;
        r2 = this.zzh.zzO().zza;
    L22:
        Context r9 = this.zzi;
        this.zzf = com.google.android.gms.ads.internal.client.zzay.zzb().zzb(r9, r4);
        Context r10 = this.zzi;
        this.zzg = com.google.android.gms.ads.internal.client.zzay.zzb().zzb(r10, r2);
    L23:
        zzg(r7, r8 - r1, this.zzf, this.zzg);
        this.zzh.zzN().zzC(r7, r8);
        return;
    L14:
        if (this.zzh.zzO() == null) goto L16;
        r4 = this.zzh.zzO().zzb;
        goto L17
    L16:
        r4 = 0;
    L21:
        r2 = r5;
        goto L22
    L9:
        if (this.zzh.zzO().zzi() == true) goto L23;
    L5:
        r1 = 0;
        goto L7
    }
}
