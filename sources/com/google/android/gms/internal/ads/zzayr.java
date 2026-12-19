package com.google.android.gms.internal.ads;

import android.content.Context;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class zzayr extends zzazs {
    private static final zzazt zzi = null;
    private final Context zzj;

    static {
        zzi = new zzazt();
    }

    public zzayr(zzaye r8, String r9, String r10, zzatp r11, int r12, int r13, Context r14) {
        super(r8, "LYoHKR17UvbUNibqKPKJklawQJNaw1zk7CnhZAC68YBTzC7x4MYQVXp9Sihs98Ok", "ngqbGKXcQCvq0ft27xRzOzNoEVN+ei+Vq2+CNx9QQMc=", r11, r12, 29);
        this.zzj = r14;
    }

    @Override // com.google.android.gms.internal.ads.zzazs
    protected final void zza() throws IllegalAccessException, InvocationTargetException {
        this.zze.zzo("E");
        AtomicReference r0 = zzi.zza(this.zzj.getPackageName());
        if (r0.get() != null) goto L13;
        monitor-enter(r0);
    L10:
        th = move-exception;
        throw th;
    L6:
        if (r0.get() != null) goto L8;
        r0.set((String) this.zzf.invoke(null, new Object[]{this.zzj}));     // Catch: Throwable -> L10
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L10
    L13:
        String r1 = (String) r0.get();
        zzatp r2 = this.zze;
        monitor-enter(r2);
        this.zze.zzo(zzavo.zza(r1.getBytes(), true));     // Catch: Throwable -> L18
        monitor-exit(r2);     // Catch: Throwable -> L18
        return;
    L18:
        th = move-exception;
        throw th;
    }
}
