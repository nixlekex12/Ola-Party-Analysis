package com.google.android.gms.internal.ads;

import android.content.DialogInterface;
import android.webkit.JsPromptResult;

/* JADX INFO: loaded from: classes3.dex */
final class zzcgz implements DialogInterface.OnClickListener {
    final /* synthetic */ JsPromptResult zza;

    zzcgz(JsPromptResult r1) {
        this.zza = r1;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface r1, int r2) {
        this.zza.cancel();
    }
}
