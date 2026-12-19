package com.google.android.play.core.common;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public interface IntentSenderForResultStarter {
    void startIntentSenderForResult(@NonNull IntentSender r1, int r2, @Nullable Intent r3, int r4, int r5, int r6, @Nullable Bundle r7) throws IntentSender.SendIntentException;
}
