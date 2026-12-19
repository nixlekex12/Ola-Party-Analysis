package com.google.android.gms.internal.ads;

import android.content.DialogInterface;
import android.webkit.JsPromptResult;
import android.widget.EditText;

/* JADX INFO: loaded from: classes3.dex */
final class zzcha implements DialogInterface.OnClickListener {
    final /* synthetic */ JsPromptResult zza;
    final /* synthetic */ EditText zzb;

    zzcha(JsPromptResult r1, EditText r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface r1, int r2) {
        String r3 = this.zzb.getText().toString();
        this.zza.confirm(r3);
    }
}
