package com.google.android.play.core.splitcompat;

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.facebook.internal.u;
import com.google.android.play.core.splitinstall.internal.zzah;
import com.google.android.play.core.splitinstall.internal.zzak;
import com.google.android.play.core.splitinstall.internal.zzam;
import com.google.android.play.core.splitinstall.internal.zzan;
import com.google.android.play.core.splitinstall.internal.zzao;
import com.google.android.play.core.splitinstall.internal.zzbh;
import com.google.android.play.core.splitinstall.zzbe;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes3.dex */
public class SplitCompat {
    public static final /* synthetic */ int zza = 0;
    private static final AtomicReference zzb = null;
    private final zze zzc;
    private final zzbe zzd;

    @GuardedBy
    private final Set zze;
    private final zza zzf;

    static {
        zzb = new AtomicReference(null);
    }

    private SplitCompat(Context r3) {
        this.zze = new HashSet();
        zze r0 = new zze(r3);     // Catch: PackageManager.NameNotFoundException -> L6
        this.zzc = r0;     // Catch: PackageManager.NameNotFoundException -> L6
        this.zzf = new zza(r0);
        this.zzd = new zzbe(r3);
        return;
    L6:
        e = move-exception;
        throw new zzbh("Failed to initialize FileStorage", e);
    }

    public static boolean install(@NonNull Context r1) {
        return zzi(r1, false);
    }

    public static boolean installActivity(@NonNull Context r2) {
        if (zzj() == false) goto L6;
        return false;
    L6:
        SplitCompat r0 = (SplitCompat) zzb.get();
        if (r0 != null) goto L14;
        if (r2.getApplicationContext() == null) goto L12;
        install(r2.getApplicationContext());
    L12:
        return install(r2);
    L14:
        return r0.zzf.zzb(r2, r0.zzf());
    }

    static /* bridge */ /* synthetic */ zze zza(SplitCompat r0) {
        return r0.zzc;
    }

    static /* bridge */ /* synthetic */ Set zzb(SplitCompat r0) {
        return r0.zzf();
    }

    static /* bridge */ /* synthetic */ void zzc(SplitCompat r0, Set r1) {
        r0.zzg(r1);
    }

    public static boolean zzd(Context r1) {
        return zzi(r1, true);
    }

    public static boolean zze() {
        if (zzb.get() == null) goto L6;
        return true;
    L6:
        return false;
    }

    private final Set zzf() {
        Set r0 = this.zze;
        monitor-enter(r0);
        HashSet r1 = new HashSet(this.zze);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    private final void zzg(Set r3) throws IOException {
        Iterator r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        String r0 = (String) r4.next();
        zze.zzl(this.zzc.zzg(r0));
        goto L4
    L6:
        this.zzd.zzb();
    }

    @RequiresApi
    private final synchronized void zzh(Context r11, boolean r12) throws IOException {
        monitor-enter(this);
        if (r12 == false) goto L5;
        this.zzc.zzk();     // Catch: Throwable -> L97
    L6:
        String r0 = r11.getPackageName();     // Catch: Throwable -> L97
        String[] r3 = r11.getPackageManager().getPackageInfo(r0, 0).splitNames;     // Catch: PackageManager.NameNotFoundException -> L94 Throwable -> L97
        if (r3 != null) goto L11;
        List r4 = new ArrayList();     // Catch: PackageManager.NameNotFoundException -> L94 Throwable -> L97
    L12:
        Set r1 = this.zzc.zzj();     // Catch: Throwable -> L97
        Set r5 = this.zzd.zza();     // Catch: Throwable -> L97
        HashSet r6 = new HashSet();     // Catch: Throwable -> L97
        Iterator r7 = r1.iterator();     // Catch: Throwable -> L97
    L14:
        if (r7.hasNext() == false) goto L20;
        String r8 = ((zzt) r7.next()).zzb();     // Catch: Throwable -> L97
        if (r4.contains(r8) == true) goto L19;
        if (r5.contains(com.google.android.play.core.splitinstall.zzs.zzb(r8)) == false) goto L14;
    L19:
        r6.add(r8);     // Catch: Throwable -> L97
        r7.remove();     // Catch: Throwable -> L97
        goto L14
    L20:
        if (r12 == false) goto L23;
        zzg(r6);     // Catch: Throwable -> L97
    L25:
        HashSet r9 = new HashSet();     // Catch: Throwable -> L97
        Iterator r10 = r1.iterator();     // Catch: Throwable -> L97
    L27:
        if (r10.hasNext() == false) goto L31;
        String r13 = ((zzt) r10.next()).zzb();     // Catch: Throwable -> L97
        if (com.google.android.play.core.splitinstall.zzs.zze(r13) == true) goto L27;
        r9.add(r13);     // Catch: Throwable -> L97
        goto L27
    L31:
        Iterator r14 = r4.iterator();     // Catch: Throwable -> L97
    L33:
        if (r14.hasNext() == false) goto L37;
        String r15 = (String) r14.next();     // Catch: Throwable -> L97
        if (com.google.android.play.core.splitinstall.zzs.zze(r15) == true) goto L33;
        r9.add(r15);     // Catch: Throwable -> L97
        goto L33
    L37:
        HashSet r16 = new HashSet(r1.size());     // Catch: Throwable -> L97
        Iterator r2 = r1.iterator();     // Catch: Throwable -> L97
    L39:
        if (r2.hasNext() == false) goto L45;
        zzt r17 = (zzt) r2.next();     // Catch: Throwable -> L97
        String r18 = r17.zzb();     // Catch: Throwable -> L97
        int r19 = com.google.android.play.core.splitinstall.zzs.zza;     // Catch: Throwable -> L97
        if (r18.startsWith("config.") == true) goto L44;
        if (r9.contains(com.google.android.play.core.splitinstall.zzs.zzb(r17.zzb())) == false) goto L39;
    L44:
        r16.add(r17);     // Catch: Throwable -> L97
        goto L39
    L45:
        zzn r20 = new zzn(this.zzc);     // Catch: Throwable -> L97
        zzan r21 = zzao.zza();     // Catch: Throwable -> L97
        ClassLoader r22 = r11.getClassLoader();     // Catch: Throwable -> L97
        if (r12 == false) goto L48;
        r21.zza(r22, r20.zzc());     // Catch: Throwable -> L97
    L55:
        HashSet r23 = new HashSet();     // Catch: Throwable -> L97
        Iterator r24 = r16.iterator();     // Catch: Throwable -> L97
    L57:
        if (r24.hasNext() == false) goto L78;
        zzt r25 = (zzt) r24.next();     // Catch: Throwable -> L97
        ZipFile r26 = new ZipFile(r25.zza());     // Catch: IOException -> L70 Throwable -> L97
        ZipEntry r27 = r26.getEntry("classes.dex");     // Catch: IOException -> L68 Throwable -> L97
        r26.close();     // Catch: IOException -> L68 Throwable -> L97
        if (r27 == null) goto L66;
        if (r21.zzb(r22, this.zzc.zza(r25.zzb()), r25.zza(), r12) == true) goto L66;
        Log.w("SplitCompat", "split was not installed ".concat(r25.zza().toString()));     // Catch: Throwable -> L97
    L66:
        r23.add(r25.zza());     // Catch: Throwable -> L97
    L68:
        e = e;
    L72:
        if (r26 != null) goto L103;
    L77:
        throw e;     // Catch: Throwable -> L97
    L103:
        r26.close();     // Catch: IOException -> L75 Throwable -> L97
    L75:
        e = move-exception;
        Throwable.class.getDeclaredMethod("addSuppressed", new Class[]{Throwable.class}).invoke(e, new Object[]{e});     // Catch: Exception -> L100 Throwable -> L97
    L70:
        e = e;
        r26 = null;
        goto L72
    L78:
        this.zzf.zza(r11, r23);     // Catch: Throwable -> L97
        HashSet r110 = new HashSet();     // Catch: Throwable -> L97
        Iterator r111 = r16.iterator();     // Catch: Throwable -> L97
    L80:
        if (r111.hasNext() == false) goto L85;
        zzt r28 = (zzt) r111.next();     // Catch: Throwable -> L97
        if (r23.contains(r28.zza()) == true) goto L83;
        r28.zzb();     // Catch: Throwable -> L97
        goto L80
    L83:
        r28.zzb();     // Catch: Throwable -> L97
        r110.add(r28.zzb());     // Catch: Throwable -> L97
        goto L80
    L85:
        Set r112 = this.zze;     // Catch: Throwable -> L97
        monitor-enter(r112);     // Catch: Throwable -> L97
        this.zze.addAll(r110);     // Catch: Throwable -> L91
        monitor-exit(r112);     // Catch: Throwable -> L91
        monitor-exit(this);
        return;
    L91:
        th = move-exception;
        throw th;     // Catch: Throwable -> L97
    L48:
        Iterator r29 = r16.iterator();     // Catch: Throwable -> L97
    L50:
        if (r29.hasNext() == false) goto L55;
        Set r30 = r20.zzb((zzt) r29.next());     // Catch: Throwable -> L97
        if (r30 == null) goto L53;
        r21.zza(r22, r30);     // Catch: Throwable -> L97
        goto L50
    L53:
        r29.remove();     // Catch: Throwable -> L97
        goto L50
    L23:
        if (r6.isEmpty() == true) goto L25;
        zzd.zza().execute(new zzr(this, r6));     // Catch: Throwable -> L97
        goto L25
    L11:
        r4 = Arrays.asList(r3);     // Catch: PackageManager.NameNotFoundException -> L94 Throwable -> L97
    L94:
        e = move-exception;
        throw new IOException(String.format("Cannot load data for application '%s'", new Object[]{r0}), e);     // Catch: Throwable -> L97
    L5:
        zzd.zza().execute(new zzq(this));     // Catch: Throwable -> L97
    L97:
        th = move-exception;
        throw th;
    }

    private static boolean zzi(final Context r11, boolean r12) {
        if (zzj() == false) goto L5;
        return false;
    L5:
        AtomicReference r0 = zzb;
        SplitCompat r2 = new SplitCompat(r11);
    L7:
        if (u.a(r0, null, r2) == true) goto L8;
        if (r0.get() == null) goto L7;
        boolean r1 = false;
    L12:
        SplitCompat r3 = (SplitCompat) zzb.get();
        if (r1 == false) goto L20;
        com.google.android.play.core.splitinstall.zzo.zza.zzb(new zzak(r11, zzd.zza(), new zzam(r11, r3.zzc, new zzah()), r3.zzc, new zzs()));
        com.google.android.play.core.splitinstall.zzr.zzb(new zzp(r3));
        zzd.zza().execute(new zzo(r11));
    L20:
        r3.zzh(r11, r12);     // Catch: Exception -> L17
        return true;
    L17:
        e = move-exception;
        Log.e("SplitCompat", "Error installing additional splits", e);
        return false;
    L8:
        r1 = true;
        goto L12
    }

    private static boolean zzj() {
        return false;
    }
}
