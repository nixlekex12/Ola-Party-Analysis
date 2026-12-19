package com.google.firebase.iid;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.google.android.gms.cloudmessaging.CloudMessage;
import com.google.android.gms.cloudmessaging.CloudMessagingReceiver;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.FcmBroadcastProcessor;
import com.google.firebase.messaging.MessagingAnalytics;

/* JADX INFO: loaded from: classes2.dex */
public final class FirebaseInstanceIdReceiver extends CloudMessagingReceiver {
    public FirebaseInstanceIdReceiver() {
    }

    private static Intent createServiceIntent(@NonNull Context r0, @NonNull String r1, @NonNull Bundle r2) {
        return new Intent(r1).putExtras(r2);
    }

    @Override // com.google.android.gms.cloudmessaging.CloudMessagingReceiver
    @WorkerThread
    protected int onMessageReceive(@NonNull Context r2, @NonNull CloudMessage r3) {
        return ((Integer) Tasks.await(new FcmBroadcastProcessor(r2).process(r3.getIntent()))).intValue();
    L6:
        e = move-exception;
        Log.e("FirebaseMessaging", "Failed to send message to service.", e);
        return 500;
    }

    @Override // com.google.android.gms.cloudmessaging.CloudMessagingReceiver
    @WorkerThread
    protected void onNotificationDismissed(@NonNull Context r2, @NonNull Bundle r3) {
        Intent r4 = createServiceIntent(r2, "com.google.firebase.messaging.NOTIFICATION_DISMISS", r3);
        if (MessagingAnalytics.shouldUploadScionMetrics(r4) == false) goto L6;
        MessagingAnalytics.logNotificationDismiss(r4);
        return;
    }
}
