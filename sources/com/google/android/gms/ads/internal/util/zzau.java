package com.google.android.gms.ads.internal.util;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.PointF;
import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.WindowManager;
import androidx.annotation.Nullable;
import com.google.android.gms.internal.ads.zzbeg;
import com.google.android.gms.internal.ads.zzbep;
import com.google.android.gms.internal.ads.zzcci;
import com.google.android.gms.internal.ads.zzdxw;
import com.google.android.gms.internal.ads.zzdya;
import com.google.android.gms.internal.ads.zzgge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class zzau {
    private final Context zza;
    private final zzdya zzb;
    private String zzc;
    private String zzd;
    private String zze;

    @Nullable
    private String zzf;
    private int zzg;
    private int zzh;
    private PointF zzi;
    private PointF zzj;
    private Handler zzk;
    private Runnable zzl;

    public zzau(Context r2) {
        this.zzl = new zzah(this);
        this.zza = r2;
        this.zzh = ViewConfiguration.get(r2).getScaledTouchSlop();
        com.google.android.gms.ads.internal.zzu.zzt().zzb();
        this.zzk = com.google.android.gms.ads.internal.zzu.zzt().zza();
        this.zzb = com.google.android.gms.ads.internal.zzu.zzs().zza();
    }

    public zzau(Context r1, String r2) {
        this(r1);
        this.zzc = r2;
    }

    private final void zzs(Context r11) {
        ArrayList r0 = new ArrayList();
        int r1 = zzu(r0, "None", true);
        final int r8 = zzu(r0, "Shake", true);
        final int r9 = zzu(r0, "Flick", true);
        zzdxw r3 = zzdxw.zza;
        int r4 = this.zzb.zza().ordinal();
        if (r4 != 1) goto L5;
        final int r7 = r8;
    L9:
        com.google.android.gms.ads.internal.zzu.zzp();
        AlertDialog.Builder r12 = zzt.zzK(r11);
        final AtomicInteger r6 = new AtomicInteger(r7);
        r12.setTitle("Setup gesture");
        r12.setSingleChoiceItems((CharSequence[]) r0.toArray(new String[0]), r7, new zzap(r6));
        r12.setNegativeButton("Dismiss", new zzaq(this));
        r12.setPositiveButton("Save", new zzar(this, r6, r7, r8, r9));
        r12.setOnCancelListener(new zzas(this));
        r12.create().show();
        return;
    L5:
        if (r4 == 2) goto L7;
        r7 = r1;
        goto L9
    L7:
        r7 = r9;
        goto L9
    }

    private final boolean zzt(float r2, float r3, float r4, float r5) {
        if (Math.abs(this.zzi.x - r2) < this.zzh) goto L5;
        return false;
    L5:
        if (Math.abs(this.zzi.y - r3) < this.zzh) goto L7;
        return false;
    L7:
        if (Math.abs(this.zzj.x - r4) < this.zzh) goto L9;
        return false;
    L9:
        if (Math.abs(this.zzj.y - r5) >= this.zzh) goto L16;
        return true;
    L16:
        return false;
    }

    private static final int zzu(List r1, String r2, boolean r3) {
        if (r3 == true) goto L5;
        return -1;
    L5:
        r1.add(r2);
        return r1.size() - 1;
    }

    public final String toString() {
        StringBuilder r0 = new StringBuilder(100);
        r0.append("{Dialog: ");
        r0.append(this.zzc);
        r0.append(",DebugSignal: ");
        r0.append(this.zzf);
        r0.append(",AFMA Version: ");
        r0.append(this.zze);
        r0.append(",Ad Unit ID: ");
        r0.append(this.zzd);
        r0.append("}");
        return r0.toString();
    }

    final /* synthetic */ void zza() {
        zzs(this.zza);
    }

    final /* synthetic */ void zzb() {
        zzs(this.zza);
    }

    final /* synthetic */ void zzc(zzgge r5) {
        if (com.google.android.gms.ads.internal.zzu.zzs().zzj(this.zza, this.zzd, this.zze) == true) goto L6;
        Context r6 = this.zza;
        com.google.android.gms.ads.internal.zzu.zzs().zzd(r6, this.zzd, this.zze);
        return;
    L6:
        r5.execute(new zzan(this));
    }

    final /* synthetic */ void zzd(zzgge r5) {
        if (com.google.android.gms.ads.internal.zzu.zzs().zzj(this.zza, this.zzd, this.zze) == true) goto L6;
        Context r6 = this.zza;
        com.google.android.gms.ads.internal.zzu.zzs().zzd(r6, this.zzd, this.zze);
        return;
    L6:
        r5.execute(new zzam(this));
    }

    final /* synthetic */ void zze() {
        com.google.android.gms.ads.internal.zzu.zzs().zzc(this.zza);
    }

    final /* synthetic */ void zzf() {
        com.google.android.gms.ads.internal.zzu.zzs().zzc(this.zza);
    }

    final /* synthetic */ void zzg() {
        this.zzg = 4;
        zzr();
    }

    final /* synthetic */ void zzh(AtomicInteger r1, int r2, int r3, int r4, DialogInterface r5, int r6) {
        if (r1.get() != r2) goto L5;
    L12:
        zzr();
        return;
    L5:
        if (r1.get() != r3) goto L9;
        zzdya r7 = this.zzb;
        zzdxw r8 = zzdxw.zzb;
    L7:
        r7.zzm(r8);
        goto L12
    L9:
        if (r1.get() != r4) goto L11;
        r7 = this.zzb;
        r8 = zzdxw.zzc;
        goto L7
    L11:
        r7 = this.zzb;
        r8 = zzdxw.zza;
        goto L7
    }

    final /* synthetic */ void zzi(String r1, DialogInterface r2, int r3) {
        com.google.android.gms.ads.internal.zzu.zzp();
        Intent r4 = Intent.createChooser(new Intent("android.intent.action.SEND").setType("text/plain").putExtra("android.intent.extra.TEXT", r1), "Share via");
        zzt.zzT(this.zza, r4);
    }

    final /* synthetic */ void zzj(int r1, int r2, int r3, int r4, int r5, DialogInterface r6, int r7) {
        if (r7 == r1) goto L4;
        if (r7 != r2) goto L23;
        com.google.android.gms.ads.internal.util.client.zzm.zze("Debug mode [Creative Preview] selected.");
        zzcci.zza.execute(new zzai(this));
        return;
    L23:
        if (r7 != r3) goto L26;
        com.google.android.gms.ads.internal.util.client.zzm.zze("Debug mode [Troubleshooting] selected.");
        zzcci.zza.execute(new zzag(this));
        return;
    L26:
        if (r7 != r4) goto L33;
        zzdya r8 = this.zzb;
        final zzgge r9 = zzcci.zze;
        zzgge r10 = zzcci.zza;
        if (r8.zzq() == false) goto L31;
        r9.execute(new zzat(this));
        return;
    L31:
        r10.execute(new zzaf(this, r9));
        return;
    L33:
        if (r7 != r5) goto L41;
        zzdya r11 = this.zzb;
        final zzgge r12 = zzcci.zze;
        zzgge r13 = zzcci.zza;
        if (r11.zzq() == false) goto L38;
        r12.execute(new zzae(this));
        return;
    L38:
        r13.execute(new zzal(this, r12));
        return;
    L41:
        return;
    L4:
        if ((this.zza instanceof Activity) == true) goto L7;
        com.google.android.gms.ads.internal.util.client.zzm.zzi("Can not create dialog without Activity Context");
        return;
    L7:
        String r14 = this.zzc;
        final String r15 = "No debug information";
        if (TextUtils.isEmpty(r14) == true) goto L18;
        String r16 = r14.replaceAll("\\+", "%20");
        Uri r17 = new Uri.Builder().encodedQuery(r16).build();
        StringBuilder r18 = new StringBuilder();
        com.google.android.gms.ads.internal.zzu.zzp();
        Map r19 = zzt.zzP(r17);
        Iterator r20 = r19.keySet().iterator();
    L12:
        if (r20.hasNext() == false) goto L14;
        String r21 = (String) r20.next();
        r18.append(r21);
        r18.append(" = ");
        r18.append((String) r19.get(r21));
        r18.append("\n\n");
        goto L12
    L14:
        String r22 = r18.toString().trim();
        if (TextUtils.isEmpty(r22) == true) goto L18;
        r15 = r22;
    L18:
        com.google.android.gms.ads.internal.zzu.zzp();
        AlertDialog.Builder r23 = zzt.zzK(this.zza);
        r23.setMessage(r15);
        r23.setTitle("Ad Information");
        r23.setPositiveButton("Share", new zzaj(this, r15));
        r23.setNegativeButton("Close", new zzak());
        r23.create().show();
    }

    final /* synthetic */ void zzk() {
        zzay r0 = com.google.android.gms.ads.internal.zzu.zzs();
        String r1 = this.zzd;
        String r2 = this.zze;
        String r3 = this.zzf;
        boolean r4 = r0.zzm();
        Context r5 = this.zza;
        r0.zzh(r0.zzj(r5, r1, r2));
        if (r0.zzm() == false) goto L10;
        if (r4 == false) goto L6;
    L8:
        com.google.android.gms.ads.internal.util.client.zzm.zze("Device is linked for debug signals.");
        r0.zzi(r5, "The device is successfully linked for troubleshooting.", false, true);
        return;
    L6:
        if (TextUtils.isEmpty(r3) == true) goto L8;
        r0.zze(r5, r2, r3, r1);
        goto L8
    L10:
        r0.zzd(r5, r1, r2);
    }

    final /* synthetic */ void zzl() {
        zzay r0 = com.google.android.gms.ads.internal.zzu.zzs();
        Context r1 = this.zza;
        String r2 = this.zzd;
        String r3 = this.zze;
        if (r0.zzk(r1, r2, r3) == true) goto L7;
        r0.zzi(r1, "In-app preview failed to load because of a system error. Please try again later.", true, true);
        return;
    L7:
        if ("2".equals(r0.zza) == false) goto L11;
        com.google.android.gms.ads.internal.util.client.zzm.zze("Creative is not pushed for this device.");
        r0.zzi(r1, "There was no creative pushed from DFP to the device.", false, false);
        return;
    L11:
        if ("1".equals(r0.zza) == false) goto L15;
        com.google.android.gms.ads.internal.util.client.zzm.zze("The app is not linked for creative preview.");
        r0.zzd(r1, r2, r3);
        return;
    L15:
        if ("0".equals(r0.zza) == false) goto L18;
        com.google.android.gms.ads.internal.util.client.zzm.zze("Device is linked for in app preview.");
        r0.zzi(r1, "The device is successfully linked for creative preview.", false, true);
        return;
    }

    public final void zzm(MotionEvent r11) {
        int r0 = r11.getActionMasked();
        int r1 = r11.getHistorySize();
        int r2 = r11.getPointerCount();
        if (r0 != 0) goto L6;
        this.zzg = 0;
        this.zzi = new PointF(r11.getX(0), r11.getY(0));
        return;
    L6:
        int r4 = this.zzg;
        if (r4 != (-1)) goto L10;
        return;
    L10:
        if (r4 != 0) goto L14;
        if (r0 != 5) goto L28;
        this.zzg = 5;
        this.zzj = new PointF(r11.getX(1), r11.getY(1));
        this.zzk.postDelayed(this.zzl, ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzeG)).longValue());
        return;
    L28:
        return;
    L14:
        if (r4 == 5) goto L16;
        return;
    L16:
        if (r2 != 2) goto L25;
        if (r0 != 2) goto L30;
        int r3 = 0;
        boolean r5 = false;
    L20:
        if (r3 >= r1) goto L23;
        r5 = r5 | (!zzt(r11.getHistoricalX(0, r3), r11.getHistoricalY(0, r3), r11.getHistoricalX(1, r3), r11.getHistoricalY(1, r3)));
        r3 = r3 + 1;
        goto L20
    L23:
        if (zzt(r11.getX(), r11.getY(), r11.getX(1), r11.getY(1)) == false) goto L25;
        if (r5 == true) goto L25;
        return;
    L30:
        return;
    L25:
        this.zzg = -1;
        this.zzk.removeCallbacks(this.zzl);
    }

    public final void zzn(String r1) {
        this.zzd = r1;
    }

    public final void zzo(String r1) {
        this.zze = r1;
    }

    public final void zzp(String r1) {
        this.zzc = r1;
    }

    public final void zzq(String r1) {
        this.zzf = r1;
    }

    public final void zzr() {
    L15:
        e = move-exception;
        zze.zzb("", e);
        return;
    L3:
        if ((this.zza instanceof Activity) == true) goto L6;
        com.google.android.gms.ads.internal.util.client.zzm.zzi("Can not create dialog without Activity Context");     // Catch: WindowManager.BadTokenException -> L15
        return;
    L6:
        String r1 = "Creative preview (enabled)";
        if (true != TextUtils.isEmpty(com.google.android.gms.ads.internal.zzu.zzs().zzb())) goto L10;
        r1 = "Creative preview";
    L10:
        String r2 = "Troubleshooting (enabled)";
        if (true == com.google.android.gms.ads.internal.zzu.zzs().zzm()) goto L13;
        r2 = "Troubleshooting";
    L13:
        ArrayList r0 = new ArrayList();     // Catch: WindowManager.BadTokenException -> L15
        final int r7 = zzu(r0, "Ad information", true);     // Catch: WindowManager.BadTokenException -> L15
        final int r8 = zzu(r0, r1, true);     // Catch: WindowManager.BadTokenException -> L15
        final int r9 = zzu(r0, r2, true);     // Catch: WindowManager.BadTokenException -> L15
        zzbeg r3 = zzbep.zzjj;     // Catch: WindowManager.BadTokenException -> L15
        boolean r4 = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r3)).booleanValue();     // Catch: WindowManager.BadTokenException -> L15
        final int r10 = zzu(r0, "Open ad inspector", r4);     // Catch: WindowManager.BadTokenException -> L15
        final int r11 = zzu(r0, "Ad inspector settings", r4);     // Catch: WindowManager.BadTokenException -> L15
        com.google.android.gms.ads.internal.zzu.zzp();     // Catch: WindowManager.BadTokenException -> L15
        AlertDialog.Builder r5 = zzt.zzK(this.zza);     // Catch: WindowManager.BadTokenException -> L15
        r5.setTitle("Select a debug mode").setItems((CharSequence[]) r0.toArray(new String[0]), new zzao(this, r7, r8, r9, r10, r11));     // Catch: WindowManager.BadTokenException -> L15
        r5.create().show();     // Catch: WindowManager.BadTokenException -> L15
    }
}
