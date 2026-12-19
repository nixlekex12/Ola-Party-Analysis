package com.google.android.play.core.splitinstall.internal;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
final class zzat implements zzan {
    zzat() {
    }

    static Object zzc(ClassLoader r2) {
        return zzbk.zzb(r2, "pathList", Object.class).zzc();
    }

    static void zzd(ClassLoader r3, Set r4) {
        if (r4.isEmpty() == false) goto L5;
        return;
    L5:
        HashSet r0 = new HashSet();
        Iterator r5 = r4.iterator();
    L7:
        if (r5.hasNext() == false) goto L9;
        File r1 = (File) r5.next();
        r1.getParentFile().getAbsolutePath();
        r0.add(r1.getParentFile());
        goto L7
    L9:
        zzbi r6 = zzbk.zza(zzc(r3), "nativeLibraryDirectories", File.class);
        r0.removeAll(Arrays.asList((File[]) r6.zzc()));
        monitor-enter(com.google.android.play.core.splitinstall.zzn.class);
        r6.zzb(r0);     // Catch: Throwable -> L14
        monitor-exit(com.google.android.play.core.splitinstall.zzn.class);     // Catch: Throwable -> L14
        return;
    L14:
        th = move-exception;
        throw th;
    }

    static boolean zze(ClassLoader r7, File r8, File r9, boolean r10, zzas r11, String r12, zzar r13) {
        ArrayList r0 = new ArrayList();
        Object r14 = zzc(r7);
        zzbi r1 = zzbk.zza(r14, "dexElements", Object.class);
        List r2 = Arrays.asList((Object[]) r1.zzc());
        ArrayList r3 = new ArrayList();
        Iterator r4 = r2.iterator();
    L4:
        if (r4.hasNext() == false) goto L7;
        r3.add((File) zzbk.zzb(r4.next(), r12, File.class).zzc());
        goto L4
    L7:
        if (r3.contains(r9) == false) goto L10;
        return true;
    L10:
        if (r10 == false) goto L12;
    L16:
        r1.zza(Arrays.asList(r11.zza(r14, new ArrayList(Collections.singleton(r9)), r8, r0)));
        if (r0.isEmpty() == true) goto L25;
        zzbh r15 = new zzbh("DexPathList.makeDexElement failed");
        int r16 = r0.size();
        int r17 = 0;
    L19:
        if (r17 >= r16) goto L23;
        IOException r18 = (IOException) r0.get(r17);
        Log.e("SplitCompat", "DexPathList.makeDexElement failed", r18);
        Throwable.class.getDeclaredMethod("addSuppressed", new Class[]{Throwable.class}).invoke(r15, new Object[]{r18});     // Catch: Exception -> L26
    L22:
        r17 = r17 + 1;
        goto L19
    L23:
        zzbk.zza(r14, "dexElementsSuppressedExceptions", IOException.class).zza(r0);
        throw r15;
    L25:
        return true;
    L12:
        if (r13.zza(r14, r9, r8) == true) goto L16;
        Log.w("SplitCompat", "Should be optimized ".concat(String.valueOf(r9.getPath())));
        return false;
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzan
    public final void zza(ClassLoader r1, Set r2) {
        zzd(r1, r2);
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzan
    public final boolean zzb(ClassLoader r8, File r9, File r10, boolean r11) {
        return zze(r8, r9, r10, r11, new zzap(), "zip", new zzaq());
    }
}
