package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.IBinder;
import android.os.RemoteException;
import androidx.annotation.GuardedBy;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfik {

    @GuardedBy
    private static zzfik zza;
    private final Context zzb;
    private final com.google.android.gms.ads.internal.client.zzcl zzc;
    private final AtomicReference zzd;

    @VisibleForTesting
    zzfik(Context r2, com.google.android.gms.ads.internal.client.zzcl r3) {
        this.zzd = new AtomicReference();
        this.zzb = r2;
        this.zzc = r3;
    }

    @VisibleForTesting
    static com.google.android.gms.ads.internal.client.zzcl zza(Context r5) {
        return com.google.android.gms.ads.internal.client.zzck.asInterface((IBinder) r5.getClassLoader().loadClass("com.google.android.gms.ads.internal.client.LiteSdkInfo").getConstructor(new Class[]{Context.class}).newInstance(new Object[]{r5}));
    L12:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Failed to retrieve lite SDK info.", e);
        return null;
    }

    public static zzfik zzd(Context r7) {
        monitor-enter(zzfik.class);
        zzfik r1 = zza;     // Catch: Throwable -> L16
        if (r1 == null) goto L8;
        monitor-exit(zzfik.class);     // Catch: Throwable -> L16
        return r1;
    L8:
        Context r8 = r7.getApplicationContext();     // Catch: Throwable -> L16
        long r2 = ((Long) zzbgl.zzb.zze()).longValue();     // Catch: Throwable -> L16
        com.google.android.gms.ads.internal.client.zzcl r5 = null;
        if (r2 > 0) goto L11;
    L13:
        zzfik r3 = new zzfik(r8, r5);     // Catch: Throwable -> L16
        zza = r3;     // Catch: Throwable -> L16
        monitor-exit(zzfik.class);     // Catch: Throwable -> L16
        return r3;
    L11:
        if (r2 > 241806202) goto L13;
        r5 = zza(r8);     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        throw th;
    }

    private final com.google.android.gms.ads.internal.client.zzen zzg() {
        com.google.android.gms.ads.internal.client.zzcl r0 = this.zzc;
        if (r0 != null) goto L8;
    L6:
        return null;
    L8:
        return r0.getLiteSdkVersion();
    }

    public final zzbrf zzb() {
        return (zzbrf) this.zzd.get();
    }

    public final VersionInfoParcel zzc(int r3, boolean r4, int r5) {
        com.google.android.gms.ads.internal.zzu.zzp();
        boolean r6 = com.google.android.gms.ads.internal.util.zzt.zzE(this.zzb);
        VersionInfoParcel r7 = new VersionInfoParcel(241806000, r5, true, r6);
        if (((Boolean) zzbgl.zzc.zze()).booleanValue() == false) goto L10;
        com.google.android.gms.ads.internal.client.zzen r8 = zzg();
        if (r8 != null) goto L8;
        return r7;
    L8:
        return new VersionInfoParcel(241806000, r8.zza(), true, r6);
    L10:
        return r7;
    }

    public final String zze() {
        com.google.android.gms.ads.internal.client.zzen r0 = zzg();
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.zzb();
    }

    public final void zzf(zzbrf r4) {
        if (((Boolean) zzbgl.zza.zze()).booleanValue() == false) goto L15;
        com.google.android.gms.ads.internal.client.zzcl r0 = this.zzc;
        if (r0 != null) goto L17;
    L6:
        zzbrf r1 = null;
    L10:
        AtomicReference r2 = this.zzd;
        if (r1 == null) goto L13;
        r4 = r1;
    L13:
        zzfij.zza(r2, null, r4);
        return;
    L17:
        r1 = r0.getAdapterCreator();     // Catch: RemoteException -> L9
    L15:
        zzfij.zza(this.zzd, null, r4);
    }
}
