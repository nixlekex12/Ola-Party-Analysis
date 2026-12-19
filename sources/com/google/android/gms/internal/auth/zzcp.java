package com.google.android.gms.internal.auth;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.StrictMode;
import android.util.Log;
import androidx.collection.h;
import androidx.core.content.d;
import androidx.core.content.e;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcp {

    @GuardedBy
    private static volatile zzdh zza;

    static {
    }

    private zzcp() {
    }

    public static zzdh zza(Context r14) {
        monitor-enter(zzcp.class);
        zzdh r1 = zza;     // Catch: Throwable -> L74
        if (r1 != null) goto L72;
        String r2 = Build.TYPE;     // Catch: Throwable -> L74
        String r3 = Build.TAGS;     // Catch: Throwable -> L74
        if (r2.equals("eng") == true) goto L11;
        if (r2.equals("userdebug") == true) goto L11;
    L15:
        zzdh r15 = zzdh.zzc();     // Catch: Throwable -> L74
    L16:
        r1 = r15;
        zza = r1;     // Catch: Throwable -> L74
    L11:
        if (r3.contains("dev-keys") == true) goto L18;
        if (r3.contains("test-keys") == false) goto L15;
    L18:
        if (zzcc.zzb() == true) goto L20;
    L22:
        StrictMode.ThreadPolicy r4 = StrictMode.allowThreadDiskReads();     // Catch: Throwable -> L74
        StrictMode.allowThreadDiskWrites();     // Catch: Throwable -> L69
        File r5 = new File(r14.getDir("phenotype_hermetic", 0), "overrides.txt");     // Catch: RuntimeException -> L30 Throwable -> L69
    L27:
        if (r5.exists() == false) goto L29;
        zzdh r6 = zzdh.zzd(r5);     // Catch: Throwable -> L69
    L33:
        if (r6.zzb() == false) goto L66;
        File r7 = (File) r6.zza();     // Catch: Throwable -> L69
        BufferedReader r8 = new BufferedReader(new InputStreamReader(new FileInputStream(r7)));     // Catch: IOException -> L63 Throwable -> L69
        h r9 = new h();     // Catch: Throwable -> L57
        HashMap r10 = new HashMap();     // Catch: Throwable -> L57
    L38:
        String r11 = r8.readLine();     // Catch: Throwable -> L57
        if (r11 == null) goto L53;
        String[] r12 = r11.split(" ", 3);     // Catch: Throwable -> L57
        if (r12.length != 3) goto L42;
        String r13 = new String(r12[0]);     // Catch: Throwable -> L57
        String r16 = Uri.decode(new String(r12[1]));     // Catch: Throwable -> L57
        String r17 = (String) r10.get(r12[2]);     // Catch: Throwable -> L57
        if (r17 != null) goto L50;
        String r18 = new String(r12[2]);     // Catch: Throwable -> L57
        r17 = Uri.decode(r18);     // Catch: Throwable -> L57
        if (r17.length() < 1024) goto L48;
        if (r17 != r18) goto L50;
    L48:
        r10.put(r18, r17);     // Catch: Throwable -> L57
    L50:
        if (r9.containsKey(r13) == true) goto L52;
        r9.put(r13, new h());     // Catch: Throwable -> L57
    L52:
        ((h) r9.get(r13)).put(r16, r17);     // Catch: Throwable -> L57
        goto L38
    L42:
        Log.e("HermeticFileOverrides", "Invalid: " + r11);     // Catch: Throwable -> L57
        goto L38
    L53:
        Log.w("HermeticFileOverrides", "Parsed " + r7.toString() + " for Android package " + r14.getPackageName());     // Catch: Throwable -> L57
        zzci r19 = new zzci(r9);     // Catch: Throwable -> L57
        r8.close();     // Catch: IOException -> L63 Throwable -> L69
        r15 = zzdh.zzd(r19);     // Catch: Throwable -> L69
    L67:
        StrictMode.setThreadPolicy(r4);     // Catch: Throwable -> L74
    L57:
        th = move-exception;
        r8.close();     // Catch: Throwable -> L60
    L62:
        throw th;     // Catch: IOException -> L63 Throwable -> L69
    L60:
        th = move-exception;
        Throwable.class.getDeclaredMethod("addSuppressed", new Class[]{Throwable.class}).invoke(th, new Object[]{th});     // Catch: Exception -> L77 Throwable -> L69
    L63:
        e = move-exception;
        throw new RuntimeException(e);     // Catch: Throwable -> L69
    L66:
        r15 = zzdh.zzc();     // Catch: Throwable -> L69
    L29:
        r6 = zzdh.zzc();     // Catch: Throwable -> L69
    L30:
        e = move-exception;
        Log.e("HermeticFileOverrides", "no data dir", e);     // Catch: Throwable -> L69
    L69:
        th = move-exception;
        StrictMode.setThreadPolicy(r4);     // Catch: Throwable -> L74
        throw th;     // Catch: Throwable -> L74
    L20:
        if (d.a(r14) == true) goto L22;
        r14 = e.a(r14);     // Catch: Throwable -> L74
    L72:
        monitor-exit(zzcp.class);     // Catch: Throwable -> L74
        return r1;
    L74:
        th = move-exception;
        throw th;
    }
}
