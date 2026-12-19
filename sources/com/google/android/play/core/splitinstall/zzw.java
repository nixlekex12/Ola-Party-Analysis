package com.google.android.play.core.splitinstall;

/* JADX INFO: loaded from: classes3.dex */
final class zzw implements Runnable {
    final /* synthetic */ SplitInstallSessionState zza;
    final /* synthetic */ int zzb;
    final /* synthetic */ int zzc;
    final /* synthetic */ zzx zzd;

    zzw(zzx r1, SplitInstallSessionState r2, int r3, int r4) {
        this.zzd = r1;
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzx r0 = this.zzd;
        SplitInstallSessionState r1 = this.zza;
        int r4 = this.zzb;
        int r5 = this.zzc;
        r0.zzk(new zza(r1.sessionId(), r4, r5, r1.bytesDownloaded(), r1.totalBytesToDownload(), r1.zzb(), r1.zza(), r1.resolutionIntent(), r1.zzc()));
    }
}
