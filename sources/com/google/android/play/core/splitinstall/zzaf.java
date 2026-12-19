package com.google.android.play.core.splitinstall;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.play.core.splitinstall.internal.zzcb;
import java.io.File;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaf implements zzcb {
    private final zzcb zza;

    public zzaf(zzcb r1) {
        this.zza = r1;
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzcb, com.google.android.play.core.splitinstall.internal.zzby
    @Nullable
    public final /* bridge */ /* synthetic */ Object zza() {
        Context r0 = ((zzad) this.zza).zzb();
        Bundle r2 = r0.getPackageManager().getApplicationInfo(r0.getPackageName(), TJ.FLAG_FORCESSE3).metaData;     // Catch: PackageManager.NameNotFoundException -> L11
        if (r2 == null) goto L10;
        String r3 = r2.getString("local_testing_dir");
        if (r3 == null) goto L10;
        return new File(r0.getExternalFilesDir(null), r3);
    L10:
        return null;
    }
}
