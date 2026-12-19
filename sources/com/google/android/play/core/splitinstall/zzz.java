package com.google.android.play.core.splitinstall;

import android.app.Activity;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import com.google.android.play.core.common.IntentSenderForResultStarter;

/* JADX INFO: loaded from: classes3.dex */
final class zzz implements IntentSenderForResultStarter {
    final /* synthetic */ Activity zza;

    zzz(zzaa r1, Activity r2) {
        this.zza = r2;
    }

    @Override // com.google.android.play.core.common.IntentSenderForResultStarter
    public final void startIntentSenderForResult(IntentSender r8, int r9, Intent r10, int r11, int r12, int r13, Bundle r14) throws IntentSender.SendIntentException {
        this.zza.startIntentSenderForResult(r8, r9, r10, r11, r12, r13);
    }
}
