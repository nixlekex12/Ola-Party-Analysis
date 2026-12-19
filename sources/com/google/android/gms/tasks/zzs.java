package com.google.android.gms.tasks;

/* JADX INFO: loaded from: classes3.dex */
final class zzs implements OnTokenCanceledListener {
    final /* synthetic */ TaskCompletionSource zza;

    zzs(TaskCompletionSource r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.tasks.OnTokenCanceledListener
    public final void onCanceled() {
        TaskCompletionSource.zza(this.zza).zzc();
    }
}
