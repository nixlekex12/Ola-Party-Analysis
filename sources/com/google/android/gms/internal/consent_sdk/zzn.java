package com.google.android.gms.internal.consent_sdk;

import android.app.Activity;
import android.app.Application;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.DisplayCutout;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import androidx.core.content.pm.d;
import androidx.core.view.g1;
import androidx.core.view.k;
import androidx.core.view.l;
import androidx.core.view.p3;
import com.google.android.ump.ConsentDebugSettings;
import com.google.android.ump.ConsentRequestParameters;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
final class zzn {
    private final zzl zza;
    private final Activity zzb;
    private final ConsentDebugSettings zzc;
    private final ConsentRequestParameters zzd;

    /* synthetic */ zzn(zzl r1, Activity r2, ConsentDebugSettings r3, ConsentRequestParameters r4, zzm r5) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
    }

    static /* bridge */ /* synthetic */ zzci zza(zzn r9) {
        zzci r0 = new zzci();
        String r1 = r9.zzd.zza();
        String r3 = null;
        if (TextUtils.isEmpty(r1) == true) goto L68;
    L12:
        r0.zza = r1;
        if (r9.zzc.isTestDevice() == true) goto L15;
        List r2 = Collections.emptyList();
    L23:
        r0.zzi = r2;
        r0.zze = zzl.zzb(r9.zza).zzc();
        r0.zzd = Boolean.valueOf(r9.zzd.isTagForUnderAgeOfConsent());
        int r4 = Build.VERSION.SDK_INT;
        r0.zzc = Locale.getDefault().toLanguageTag();
        zzce r5 = new zzce();
        r5.zzb = Integer.valueOf(r4);
        r5.zza = Build.MODEL;
        r5.zzc = 2;
        r0.zzb = r5;
        Configuration r6 = zzl.zza(r9.zza).getResources().getConfiguration();
        zzl.zza(r9.zza).getResources().getConfiguration();
        zzcg r7 = new zzcg();
        r7.zza = Integer.valueOf(r6.screenWidthDp);
        r7.zzb = Integer.valueOf(r6.screenHeightDp);
        r7.zzc = Double.valueOf(zzl.zza(r9.zza).getResources().getDisplayMetrics().density);
        if (r4 >= 28) goto L26;
    L25:
        List r8 = Collections.emptyList();
    L48:
        r7.zzd = r8;
        r0.zzf = r7;
        zzl r10 = r9.zza;
        Application r11 = zzl.zza(r10);
        PackageInfo r12 = zzl.zza(r10).getPackageManager().getPackageInfo(r11.getPackageName(), 0);     // Catch: PackageManager.NameNotFoundException -> L51
    L52:
        zzcc r13 = new zzcc();
        r13.zza = r11.getPackageName();
        CharSequence r14 = zzl.zza(r9.zza).getPackageManager().getApplicationLabel(zzl.zza(r9.zza).getApplicationInfo());
        if (r14 == null) goto L55;
        r3 = r14.toString();
    L55:
        r13.zzb = r3;
        if (r12 != null) goto L58;
    L62:
        r0.zzg = r13;
        zzch r15 = new zzch();
        r15.zza = "2.2.0";
        r0.zzh = r15;
        return r0;
    L58:
        if (Build.VERSION.SDK_INT < 28) goto L60;
        long r16 = d.a(r12);
    L61:
        r13.zzc = Long.toString(r16);
        goto L62
    L60:
        r16 = r12.versionCode;
    L51:
        r12 = null;
        goto L52
    L26:
        Activity r17 = r9.zzb;
        if (r17 != null) goto L29;
        Window r18 = null;
    L30:
        if (r18 != null) goto L32;
        View r19 = null;
    L33:
        if (r19 != null) goto L35;
        WindowInsets r20 = null;
    L36:
        if (r20 != null) goto L38;
        DisplayCutout r21 = null;
    L39:
        if (r21 == null) goto L25;
        l.a(r21);
        ArrayList r22 = new ArrayList();
        Iterator r23 = k.a(r21).iterator();
    L43:
        if (r23.hasNext() == false) goto L47;
        Rect r24 = (Rect) r23.next();
        if (r24 == null) goto L43;
        zzcf r25 = new zzcf();
        r25.zzb = Integer.valueOf(r24.left);
        r25.zzc = Integer.valueOf(r24.right);
        r25.zza = Integer.valueOf(r24.top);
        r25.zzd = Integer.valueOf(r24.bottom);
        r22.add(r25);
        goto L43
    L47:
        r8 = r22;
        goto L48
    L38:
        r21 = p3.a(r20);
        goto L39
    L35:
        r20 = g1.a(r19);
        goto L36
    L32:
        r19 = r18.getDecorView();
        goto L33
    L29:
        r18 = r17.getWindow();
        goto L30
    L15:
        r2 = new ArrayList();
        int r26 = r9.zzc.getDebugGeography();
        if (r26 == 1) goto L20;
        if (r26 != 2) goto L22;
        zzcd r27 = zzcd.zzd;
    L21:
        r2.add(r27);
    L22:
        r2.add(zzcd.zze);
        goto L23
    L20:
        r27 = zzcd.zzc;
        goto L21
    L68:
        Bundle r28 = zzl.zza(r9.zza).getPackageManager().getApplicationInfo(zzl.zza(r9.zza).getPackageName(), TJ.FLAG_FORCESSE3).metaData;     // Catch: PackageManager.NameNotFoundException -> L7
    L8:
        if (r28 == null) goto L11;
        r1 = r28.getString("com.google.android.gms.ads.APPLICATION_ID");
    L11:
        if (TextUtils.isEmpty(r1) == false) goto L12;
        throw new zzg(3, "The UMP SDK requires a valid application ID in your AndroidManifest.xml through a com.google.android.gms.ads.APPLICATION_ID meta-data tag.\nExample AndroidManifest:\n    <meta-data\n        android:name=\"com.google.android.gms.ads.APPLICATION_ID\"\n        android:value=\"ca-app-pub-0000000000000000~0000000000\">");
    L7:
        r28 = null;
        goto L8
    }
}
