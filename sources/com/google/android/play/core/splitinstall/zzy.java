package com.google.android.play.core.splitinstall;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzy implements Runnable {
    final /* synthetic */ SplitInstallRequest zza;
    final /* synthetic */ zzaa zzb;

    zzy(zzaa r1, SplitInstallRequest r2) {
        this.zzb = r1;
        this.zza = r2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzx r0 = zzaa.zzc(this.zzb);
        List<String> r1 = this.zza.getModuleNames();
        List r2 = zzaa.zzd(this.zza.getLanguages());
        Bundle r3 = new Bundle();
        r3.putInt("session_id", 0);
        r3.putInt("status", 5);
        r3.putInt("error_code", 0);
        if (r1.isEmpty() == true) goto L6;
        r3.putStringArrayList("module_names", new ArrayList(r1));
    L6:
        if (r2.isEmpty() == true) goto L8;
        r3.putStringArrayList("languages", new ArrayList(r2));
    L8:
        r3.putLong("total_bytes_to_download", 0);
        r3.putLong("bytes_downloaded", 0);
        r0.zzk(SplitInstallSessionState.zzd(r3));
    }
}
