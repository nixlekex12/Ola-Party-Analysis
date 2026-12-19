package com.google.android.gms.internal.ads;

import android.content.Context;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfvh extends zzfve {
    private static zzfvh zzc;

    static {
    }

    private zzfvh(Context r4) {
        super(r4, "paidv2_id", "paidv2_creation_time", "PaidV2LifecycleImpl");
    }

    public static final zzfvh zzi(Context r2) {
        monitor-enter(zzfvh.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (zzc != null) goto L7;
        zzc = new zzfvh(r2);     // Catch: Throwable -> L10
    L7:
        zzfvh r3 = zzc;     // Catch: Throwable -> L10
        monitor-exit(zzfvh.class);     // Catch: Throwable -> L10
        return r3;
    }

    public final zzfvd zzh(long r8, boolean r10) throws IOException {
        monitor-enter(zzfvh.class);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (zzo() == true) goto L9;
        zzfvd r9 = new zzfvd();     // Catch: Throwable -> L12
        monitor-exit(zzfvh.class);     // Catch: Throwable -> L12
        return r9;
    L9:
        zzfvd r11 = zzb(null, null, r8, r10);     // Catch: Throwable -> L12
        monitor-exit(zzfvh.class);     // Catch: Throwable -> L12
        return r11;
    }

    public final void zzj() throws IOException {
        monitor-enter(zzfvh.class);
    L10:
        th = move-exception;
        throw th;
    L6:
        if (zzg(false) == false) goto L8;
        zzf(false);     // Catch: Throwable -> L10
    L8:
        monitor-exit(zzfvh.class);     // Catch: Throwable -> L10
    }

    public final void zzk() throws IOException {
        this.zzb.zze("paidv2_publisher_option");
    }

    public final void zzl() throws IOException {
        this.zzb.zze("paidv2_user_option");
    }

    public final void zzm(boolean r3) throws IOException {
        this.zzb.zzd("paidv2_user_option", Boolean.valueOf(r3));
    }

    public final void zzn(boolean r4) throws IOException {
        this.zzb.zzd("paidv2_publisher_option", Boolean.valueOf(r4));
        if (r4 == true) goto L6;
        zzj();
        return;
    }

    public final boolean zzo() {
        return this.zzb.zzf("paidv2_publisher_option", true);
    }

    public final boolean zzp() {
        return this.zzb.zzf("paidv2_user_option", true);
    }
}
