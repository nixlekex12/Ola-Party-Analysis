package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaza extends zzazs {
    private static volatile Long zzi;
    private static final Object zzj = null;

    static {
        zzj = new Object();
    }

    public zzaza(zzaye r8, String r9, String r10, zzatp r11, int r12, int r13) {
        super(r8, "tnRfJM39LV6MDlXml8e8fAfi5JhKcsRyFSmagsP97rbE/0XgA5fRVLlLbAYUcu57", "TvLSh+Eka5RyCXMK4IvAvP4vfksx/KqJwxjzSKu7qQs=", r11, r12, 22);
    }

    @Override // com.google.android.gms.internal.ads.zzazs
    protected final void zza() throws IllegalAccessException, InvocationTargetException {
        if (zzi != null) goto L14;
        Object r0 = zzj;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (zzi != null) goto L9;
        zzi = (Long) this.zzf.invoke(null, new Object[0]);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L14:
        zzatp r1 = this.zze;
        monitor-enter(r1);
        this.zze.zzB(zzi.longValue());     // Catch: Throwable -> L19
        monitor-exit(r1);     // Catch: Throwable -> L19
        return;
    L19:
        th = move-exception;
        throw th;
    }
}
