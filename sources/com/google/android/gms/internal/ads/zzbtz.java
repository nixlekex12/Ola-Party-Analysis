package com.google.android.gms.internal.ads;

import android.content.DialogInterface;

/* JADX INFO: loaded from: classes3.dex */
final class zzbtz implements DialogInterface.OnClickListener {
    final /* synthetic */ zzbua zza;

    zzbtz(zzbua r1) {
        this.zza = r1;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface r1, int r2) {
        this.zza.zzh("Operation denied by user.");
    }
}
