package com.google.android.play.core.splitinstall.internal;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
final class zzay implements zzan {
    zzay() {
    }

    public static void zzc(ClassLoader r8, Set r9, zzax r10) {
        if (r9.isEmpty() == false) goto L5;
        return;
    L5:
        HashSet r1 = new HashSet();
        Iterator r11 = r9.iterator();
    L7:
        if (r11.hasNext() == false) goto L9;
        r1.add(((File) r11.next()).getParentFile());
        goto L7
    L9:
        Object r12 = zzat.zzc(r8);
        zzbj r13 = zzbk.zzb(r12, "nativeLibraryDirectories", List.class);
        monitor-enter(com.google.android.play.core.splitinstall.zzn.class);
        ArrayList r2 = new ArrayList((Collection) r13.zzc());     // Catch: Throwable -> L28
        r1.removeAll(r2);     // Catch: Throwable -> L28
        r2.addAll(r1);     // Catch: Throwable -> L28
        r13.zze(r2);     // Catch: Throwable -> L28
        monitor-exit(com.google.android.play.core.splitinstall.zzn.class);     // Catch: Throwable -> L28
        ArrayList r14 = new ArrayList();
        Object[] r15 = r10.zza(r12, new ArrayList(r1), null, r14);
        if (r14.isEmpty() == true) goto L21;
        zzbh r16 = new zzbh("Error in makePathElements");
        int r17 = r14.size();
        int r3 = 0;
    L16:
        if (r3 >= r17) goto L20;
        IOException r4 = (IOException) r14.get(r3);
        Throwable.class.getDeclaredMethod("addSuppressed", new Class[]{Throwable.class}).invoke(r16, new Object[]{r4});     // Catch: Exception -> L31
    L19:
        r3 = r3 + 1;
        goto L16
    L20:
        throw r16;
    L21:
        monitor-enter(com.google.android.play.core.splitinstall.zzn.class);
        zzbk.zza(r12, "nativeLibraryPathElements", Object.class).zzb(Arrays.asList(r15));     // Catch: Throwable -> L25
        monitor-exit(com.google.android.play.core.splitinstall.zzn.class);     // Catch: Throwable -> L25
        return;
    L25:
        th = move-exception;
        throw th;
    L28:
        th = move-exception;
        throw th;
    }

    public static boolean zzd(ClassLoader r7, File r8, File r9, boolean r10, String r11) {
        return zzat.zze(r7, r8, r9, r10, new zzav(), "zip", new zzaq());
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzan
    public final void zza(ClassLoader r2, Set r3) {
        zzc(r2, r3, new zzaw());
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzan
    public final boolean zzb(ClassLoader r2, File r3, File r4, boolean r5) {
        return zzd(r2, r3, r4, r5, "zip");
    }
}
