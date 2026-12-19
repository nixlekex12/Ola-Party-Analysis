package com.google.android.gms.common;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.DialogInterface;
import androidx.activity.result.IntentSenderRequest;

/* JADX INFO: loaded from: classes2.dex */
final class zac implements DialogInterface.OnClickListener {
    final /* synthetic */ Activity zaa;
    final /* synthetic */ int zab;
    final /* synthetic */ androidx.activity.result.b zac;
    final /* synthetic */ GoogleApiAvailability zad;

    zac(GoogleApiAvailability r1, Activity r2, int r3, androidx.activity.result.b r4) {
        this.zad = r1;
        this.zaa = r2;
        this.zab = r3;
        this.zac = r4;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface r3, int r4) {
        r3.dismiss();
        PendingIntent r5 = this.zad.getErrorResolutionPendingIntent(this.zaa, this.zab, 0);
        if (r5 != null) goto L5;
        return;
    L5:
        IntentSenderRequest r6 = new IntentSenderRequest.b(r5.getIntentSender()).a();
        this.zac.b(r6);
    }
}
