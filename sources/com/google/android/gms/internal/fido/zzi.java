package com.google.android.gms.internal.fido;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.IntentSender;
import androidx.annotation.Nullable;
import com.google.android.gms.fido.fido2.Fido2PendingIntent;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class zzi implements Fido2PendingIntent {

    @Nullable
    private final PendingIntent zza;

    public zzi(@Nullable PendingIntent r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.fido.fido2.Fido2PendingIntent
    public final boolean hasPendingIntent() {
        if (this.zza == null) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.google.android.gms.fido.fido2.Fido2PendingIntent
    public final void launchPendingIntent(Activity r9, int r10) throws IntentSender.SendIntentException {
        PendingIntent r0 = this.zza;
        if (r0 == null) goto L7;
        r9.startIntentSenderForResult(r0.getIntentSender(), r10, null, 0, 0, 0);
        return;
    L7:
        throw new IllegalStateException("No PendingIntent available");
    }
}
