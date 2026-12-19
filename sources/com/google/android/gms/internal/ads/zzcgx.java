package com.google.android.gms.internal.ads;

import android.content.DialogInterface;
import android.webkit.JsResult;

/* JADX INFO: loaded from: classes3.dex */
final class zzcgx implements DialogInterface.OnClickListener {
    final /* synthetic */ JsResult zza;

    zzcgx(JsResult r1) {
        this.zza = r1;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface r1, int r2) {
        this.zza.confirm();
    }
}
