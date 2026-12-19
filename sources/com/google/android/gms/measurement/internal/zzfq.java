package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.common.wrappers.PackageManagerWrapper;
import com.google.android.gms.common.wrappers.Wrappers;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfq {
    final zzgi zza;

    zzfq(zzli r1) {
        this.zza = r1.zzq();
    }

    @VisibleForTesting
    final boolean zza() {
        PackageManagerWrapper r1 = Wrappers.packageManager(this.zza.zzav());     // Catch: Exception -> L12
        if (r1 != null) goto L9;
        this.zza.zzaz().zzj().zza("Failed to get PackageManager for Install Referrer Play Store compatibility check");     // Catch: Exception -> L12
        return false;
    L9:
        if (r1.getPackageInfo("com.android.vending", TJ.FLAG_FORCESSE3).versionCode < 80837300) goto L16;
        return true;
    L16:
        return false;
    L12:
        e = move-exception;
        this.zza.zzaz().zzj().zzb("Failed to retrieve Play Store version for Install Referrer", e);
        return false;
    }
}
