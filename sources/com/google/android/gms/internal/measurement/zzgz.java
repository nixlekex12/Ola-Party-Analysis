package com.google.android.gms.internal.measurement;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgz {
    public static final Uri zza = null;
    public static final Uri zzb = null;
    public static final Pattern zzc = null;
    public static final Pattern zzd = null;
    static HashMap zze;
    static final HashMap zzf = null;
    static final HashMap zzg = null;
    static final HashMap zzh = null;
    static final HashMap zzi = null;
    static final String[] zzj = null;
    private static final AtomicBoolean zzk = null;
    private static Object zzl;
    private static boolean zzm;

    static {
        zza = Uri.parse("content://com.google.android.gsf.gservices");
        zzb = Uri.parse("content://com.google.android.gsf.gservices/prefix");
        zzc = Pattern.compile("^(1|true|t|on|yes|y)$", 2);
        zzd = Pattern.compile("^(0|false|f|off|no|n)$", 2);
        zzk = new AtomicBoolean();
        zzf = new HashMap();
        zzg = new HashMap();
        zzh = new HashMap();
        zzi = new HashMap();
        zzj = new String[0];
    }

    public zzgz() {
    }

    public static String zza(ContentResolver r11, String r12, String r13) {
        monitor-enter(zzgz.class);
        String r3 = null;
        if (zze != null) goto L8;
        zzk.set(false);     // Catch: Throwable -> L42
        zze = new HashMap();     // Catch: Throwable -> L42
        zzl = new Object();     // Catch: Throwable -> L42
        zzm = false;     // Catch: Throwable -> L42
        r11.registerContentObserver(zza, true, new zzgy(null));     // Catch: Throwable -> L42
    L10:
        Object r0 = zzl;     // Catch: Throwable -> L42
        if (zze.containsKey(r12) == false) goto L18;
        String r14 = (String) zze.get(r12);     // Catch: Throwable -> L42
        if (r14 == null) goto L16;
        r3 = r14;
    L16:
        monitor-exit(zzgz.class);     // Catch: Throwable -> L42
        return r3;
    L18:
        int r4 = zzj.length;     // Catch: Throwable -> L42
        monitor-exit(zzgz.class);     // Catch: Throwable -> L42
        Cursor r15 = r11.query(zza, null, null, new String[]{r12}, null);
        if (r15 != null) goto L45;
        return null;
    L45:
    L39:
        th = move-exception;
        r15.close();
        throw th;
    L24:
        if (r15.moveToFirst() == true) goto L28;
        zzc(r0, r12, null);     // Catch: Throwable -> L39
        r15.close();
        return null;
    L28:
        String r16 = r15.getString(1);     // Catch: Throwable -> L39
        if (r16 != null) goto L31;
    L33:
        zzc(r0, r12, r16);     // Catch: Throwable -> L39
        if (r16 == null) goto L37;
        r3 = r16;
    L37:
        r15.close();
        return r3;
    L31:
        if (r16.equals(null) == false) goto L33;
        r16 = null;
        goto L33
    L8:
        if (zzk.getAndSet(false) == false) goto L10;
        zze.clear();     // Catch: Throwable -> L42
        zzf.clear();     // Catch: Throwable -> L42
        zzg.clear();     // Catch: Throwable -> L42
        zzh.clear();     // Catch: Throwable -> L42
        zzi.clear();     // Catch: Throwable -> L42
        zzl = new Object();     // Catch: Throwable -> L42
        zzm = false;     // Catch: Throwable -> L42
    L42:
        th = move-exception;
        throw th;
    }

    static /* synthetic */ AtomicBoolean zzb() {
        return zzk;
    }

    private static void zzc(Object r2, String r3, String r4) {
        monitor-enter(zzgz.class);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (r2 != zzl) goto L7;
        zze.put(r3, r4);     // Catch: Throwable -> L9
    L7:
        monitor-exit(zzgz.class);     // Catch: Throwable -> L9
    }
}
