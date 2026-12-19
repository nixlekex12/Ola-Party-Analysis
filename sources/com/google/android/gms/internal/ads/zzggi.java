package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzggi extends zzgeh.zzi implements Runnable {
    private final Runnable zza;

    public zzggi(Runnable r1) {
        r1.getClass();
        this.zza = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.run();     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        zzd(th);
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzgeh
    protected final String zza() {
        return "task=[" + this.zza.toString() + "]";
    }
}
