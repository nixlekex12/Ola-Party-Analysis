package com.google.android.gms.internal.ads;

import android.content.DialogInterface;

/* JADX INFO: loaded from: classes3.dex */
final class zzbuf implements DialogInterface.OnClickListener {
    final /* synthetic */ zzbug zza;

    zzbuf(zzbug r1) {
        this.zza = r1;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface r1, int r2) {
        this.zza.zzh("User canceled the download.");
    }
}
