package com.google.android.gms.internal.ads;

import android.content.DialogInterface;
import android.webkit.JsResult;

/* JADX INFO: loaded from: classes3.dex */
final class zzcgv implements DialogInterface.OnCancelListener {
    final /* synthetic */ JsResult zza;

    zzcgv(JsResult r1) {
        this.zza = r1;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface r1) {
        this.zza.cancel();
    }
}
