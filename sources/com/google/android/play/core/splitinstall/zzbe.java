package com.google.android.play.core.splitinstall;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbe {
    private final Context zza;

    public zzbe(@NonNull Context r1) {
        this.zza = r1;
    }

    private final SharedPreferences zze() {
        return this.zza.getSharedPreferences("playcore_split_install_internal", 0);
    }

    public final Set zza() {
        monitor-enter(zzbe.class);
        Set<String> r1 = zze().getStringSet("modules_to_uninstall_if_emulated", new HashSet());     // Catch: Throwable -> L8 Exception -> L10
        if (r1 != null) goto L11;
        r1 = new HashSet();     // Catch: Throwable -> L8 Exception -> L10
    L11:
        monitor-exit(zzbe.class);     // Catch: Throwable -> L8
        return r1;
    L10:
        r1 = new HashSet();     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        throw th;
    }

    public final void zzb() {
        monitor-enter(zzbe.class);
        zze().edit().putStringSet("modules_to_uninstall_if_emulated", new HashSet()).apply();     // Catch: Throwable -> L7
        monitor-exit(zzbe.class);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    final void zzc(Collection r5) {
        monitor-enter(zzbe.class);
        HashSet r2 = new HashSet(zza());     // Catch: Throwable -> L13
        Iterator r6 = r5.iterator();     // Catch: Throwable -> L13
        boolean r1 = false;
    L6:
        if (r6.hasNext() == false) goto L9;
        r1 = r1 | r2.add((String) r6.next());
        goto L6
    L9:
        if (r1 == true) goto L19;
    L11:
        monitor-exit(zzbe.class);     // Catch: Throwable -> L13
        return;
    L19:
        zze().edit().putStringSet("modules_to_uninstall_if_emulated", r2).apply();     // Catch: Exception -> L16 Throwable -> L13
    L13:
        th = move-exception;
        throw th;
    }

    final void zzd(Collection r7) {
        monitor-enter(zzbe.class);
        Set r1 = zza();     // Catch: Throwable -> L16
        HashSet r2 = new HashSet();     // Catch: Throwable -> L16
        Iterator r3 = r1.iterator();     // Catch: Throwable -> L16
        boolean r4 = false;
    L6:
        if (r3.hasNext() == false) goto L12;
        String r5 = (String) r3.next();     // Catch: Throwable -> L16
        if (r7.contains(r5) == true) goto L9;
        r2.add(r5);     // Catch: Throwable -> L16
        goto L6
    L9:
        r4 = true;
        goto L6
    L12:
        if (r4 == true) goto L20;
    L14:
        monitor-exit(zzbe.class);     // Catch: Throwable -> L16
        return;
    L20:
        zze().edit().putStringSet("modules_to_uninstall_if_emulated", r2).apply();     // Catch: Exception -> L19 Throwable -> L16
    L16:
        th = move-exception;
        throw th;
    }
}
