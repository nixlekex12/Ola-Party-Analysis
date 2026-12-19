package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzayt extends zzazs {
    public zzayt(zzaye r8, String r9, String r10, zzatp r11, int r12, int r13) {
        super(r8, "2/TrxXzdli4Us4FPDPyGZmc5MrxtH8QgmFF/OAjS44SLVVLbzYRftaNDX3sVzVmu", "9ObkV+9nuY0gPBNLH25GoxM7YATuF1pi7IORvVFb3+Q=", r11, r12, 5);
    }

    @Override // com.google.android.gms.internal.ads.zzazs
    protected final void zza() throws IllegalAccessException, InvocationTargetException {
        this.zze.zzn(-1);
        this.zze.zzm(-1);
        int[] r0 = (int[]) this.zzf.invoke(null, new Object[]{this.zzb.zzb()});
        zzatp r2 = this.zze;
        monitor-enter(r2);
        this.zze.zzn(r0[0]);     // Catch: Throwable -> L9
        this.zze.zzm(r0[1]);     // Catch: Throwable -> L9
        int r1 = r0[2];     // Catch: Throwable -> L9
        if (r1 == Integer.MIN_VALUE) goto L7;
        this.zze.zzl(r1);     // Catch: Throwable -> L9
    L7:
        monitor-exit(r2);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }
}
