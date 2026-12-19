package com.google.android.play.core.splitinstall.testing;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzq implements com.google.android.play.core.splitinstall.zzf {
    final /* synthetic */ List zza;
    final /* synthetic */ List zzb;
    final /* synthetic */ long zzc;
    final /* synthetic */ boolean zzd;
    final /* synthetic */ List zze;
    final /* synthetic */ FakeSplitInstallManager zzf;

    zzq(FakeSplitInstallManager r1, List r2, List r3, long r4, boolean r6, List r7) {
        this.zzf = r1;
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r4;
        this.zzd = r6;
        this.zze = r7;
    }

    @Override // com.google.android.play.core.splitinstall.zzf
    public final void zza() {
        FakeSplitInstallManager.zze(this.zzf, this.zza, this.zzb, this.zzc);
    }

    @Override // com.google.android.play.core.splitinstall.zzf
    public final void zzb(int r3) {
        FakeSplitInstallManager.zzj(this.zzf, 6, r3);
    }

    @Override // com.google.android.play.core.splitinstall.zzf
    public final void zzc() {
        if (this.zzd == true) goto L6;
        FakeSplitInstallManager.zzd(this.zzf, this.zze, this.zza, this.zzb, this.zzc, true);
        return;
    }
}
