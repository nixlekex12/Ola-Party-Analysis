package com.google.android.gms.ads.internal.util;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.android.gms.common.util.ClientLibraryUtils;
import com.google.android.gms.internal.ads.zzaqm;
import com.google.android.gms.internal.ads.zzarh;
import com.google.android.gms.internal.ads.zzasl;
import com.google.android.gms.internal.ads.zzbeg;
import com.google.android.gms.internal.ads.zzbep;
import com.google.android.gms.internal.ads.zzccn;
import com.google.common.util.concurrent.m;
import java.util.Map;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes2.dex */
@ParametersAreNonnullByDefault
public final class zzbq {

    @Deprecated
    public static final zzbl zza = null;
    private static zzarh zzb;
    private static final Object zzc = null;

    static {
        zzc = new Object();
        zza = new zzbi();
    }

    public zzbq(Context r4) {
        if (r4.getApplicationContext() == null) goto L5;
        r4 = r4.getApplicationContext();
    L5:
        Object r0 = zzc;
        monitor-enter(r0);
    L18:
        th = move-exception;
        throw th;
    L8:
        if (zzb != null) goto L16;
        zzbep.zza(r4);     // Catch: Throwable -> L18
        if (ClientLibraryUtils.isPackageSide() == true) goto L14;
        zzbeg r1 = zzbep.zzew;     // Catch: Throwable -> L18
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue() == false) goto L14;
        zzarh r5 = zzaz.zzb(r4);     // Catch: Throwable -> L18
    L15:
        zzb = r5;     // Catch: Throwable -> L18
    L14:
        r5 = zzasl.zza(r4, null);     // Catch: Throwable -> L18
    L16:
        monitor-exit(r0);     // Catch: Throwable -> L18
    }

    public final m zza(String r5) {
        zzccn r0 = new zzccn();
        zzb.zza(new zzbp(r5, null, r0));
        return r0;
    }

    public final m zzb(int r15, String r16, @Nullable Map r17, @Nullable byte[] r18) {
        zzbn r10 = new zzbn(null);
        zzbj r6 = new zzbj(this, r16, r10);
        com.google.android.gms.ads.internal.util.client.zzl r12 = new com.google.android.gms.ads.internal.util.client.zzl(null);
        zzbk r13 = new zzbk(this, r15, r16, r10, r6, r18, r17, r12);
        if (com.google.android.gms.ads.internal.util.client.zzl.zzk() == true) goto L10;
    L8:
        zzb.zza(r13);
        return r10;
    L10:
        r12.zzd(r16, "GET", r13.zzl(), r13.zzx());     // Catch: zzaqm -> L6
    L6:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzj(e.getMessage());
        goto L8
    }
}
