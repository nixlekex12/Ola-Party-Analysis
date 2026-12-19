package com.google.android.gms.tasks;

/* JADX INFO: loaded from: classes3.dex */
final class zza implements OnSuccessListener {
    final /* synthetic */ OnTokenCanceledListener zza;

    zza(zzb r1, OnTokenCanceledListener r2) {
        this.zza = r2;
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final /* bridge */ /* synthetic */ void onSuccess(Object r1) {
        Void r2 = (Void) r1;
        this.zza.onCanceled();
    }
}
