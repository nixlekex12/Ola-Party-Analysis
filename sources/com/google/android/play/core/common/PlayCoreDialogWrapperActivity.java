package com.google.android.play.core.common;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.ResultReceiver;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class PlayCoreDialogWrapperActivity extends Activity {

    @Nullable
    private ResultReceiver zza;

    public PlayCoreDialogWrapperActivity() {
    }

    private final void zza() {
        ResultReceiver r0 = this.zza;
        if (r0 == null) goto L6;
        r0.send(3, new Bundle());
        return;
    }

    @Override // android.app.Activity
    protected final void onActivityResult(int r1, int r2, Intent r3) {
        super.onActivityResult(r1, r2, r3);
        if (r1 != 0) goto L12;
        ResultReceiver r4 = this.zza;
        if (r4 == null) goto L12;
        if (r2 != (-1)) goto L10;
        int r5 = 1;
        Bundle r6 = new Bundle();
    L9:
        r4.send(r5, r6);
        goto L12
    L10:
        if (r2 != 0) goto L12;
        r5 = 2;
        r6 = new Bundle();
    L12:
        finish();
    }

    @Override // android.app.Activity
    protected final void onCreate(Bundle r11) {
        int r0 = getIntent().getIntExtra("window_flags", 0);
        if (r0 == 0) goto L5;
        getWindow().getDecorView().setSystemUiVisibility(r0);
        Intent r2 = new Intent();
        r2.putExtra("window_flags", r0);
    L6:
        Intent r6 = r2;
        super.onCreate(r11);
        if (r11 != null) goto L17;
        this.zza = (ResultReceiver) getIntent().getParcelableExtra("result_receiver");
        Bundle r12 = getIntent().getExtras();
        if (r12 != null) goto L19;
        zza();
        finish();
        return;
    L19:
        startIntentSenderForResult(((PendingIntent) r12.get("confirmation_intent")).getIntentSender(), 0, r6, 0, 0, 0);     // Catch: IntentSender.SendIntentException -> L15
        return;
    L15:
        zza();
        finish();
        return;
    L17:
        this.zza = (ResultReceiver) r11.getParcelable("result_receiver");
        return;
    L5:
        r2 = null;
        goto L6
    }

    @Override // android.app.Activity
    protected final void onSaveInstanceState(Bundle r3) {
        r3.putParcelable("result_receiver", this.zza);
    }
}
