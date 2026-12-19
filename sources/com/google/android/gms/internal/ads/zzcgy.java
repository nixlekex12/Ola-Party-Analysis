package com.google.android.gms.internal.ads;

import android.content.DialogInterface;
import android.webkit.JsPromptResult;

/* JADX INFO: loaded from: classes3.dex */
final class zzcgy implements DialogInterface.OnCancelListener {
    final /* synthetic */ JsPromptResult zza;

    zzcgy(JsPromptResult r1) {
        this.zza = r1;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface r1) {
        this.zza.cancel();
    }
}
