package com.google.firebase.messaging;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes2.dex */
public class FirebaseMessagingService extends EnhancedIntentService {
    private static final Queue<String> recentlyReceivedMessageIds = null;

    static {
        recentlyReceivedMessageIds = new ArrayDeque(10);
    }

    public FirebaseMessagingService() {
    }

    private boolean alreadyReceivedMessage(String r5) {
        if (TextUtils.isEmpty(r5) == false) goto L5;
        return false;
    L5:
        Queue<String> r0 = recentlyReceivedMessageIds;
        if (r0.contains(r5) == false) goto L10;
        Log.isLoggable("FirebaseMessaging", 3);
        return true;
    L10:
        if (r0.size() < 10) goto L12;
        r0.remove();
    L12:
        r0.add(r5);
        return false;
    }

    private void dispatchMessage(Intent r5) {
        Bundle r0 = r5.getExtras();
        if (r0 != null) goto L5;
        r0 = new Bundle();
    L5:
        r0.remove("androidx.content.wakelockid");
        if (NotificationParams.isNotification(r0) == false) goto L18;
        NotificationParams r1 = new NotificationParams(r0);
        ExecutorService r2 = FcmExecutors.newNetworkIOExecutor();
        boolean r3 = new DisplayNotification(this, r1, r2).handleNotification();     // Catch: Throwable -> L15
        r2.shutdown();
        if (r3 == false) goto L13;
        return;
    L13:
        if (MessagingAnalytics.shouldUploadScionMetrics(r5) == false) goto L18;
        MessagingAnalytics.logNotificationForeground(r5);
    L15:
        th = move-exception;
        r2.shutdown();
        throw th;
    L18:
        onMessageReceived(new RemoteMessage(r0));
    }

    private String getMessageId(Intent r2) {
        String r0 = r2.getStringExtra("google.message_id");
        if (r0 == null) goto L5;
        return r0;
    L5:
        return r2.getStringExtra("message_id");
    }

    private void handleMessageIntent(Intent r2) {
        if (alreadyReceivedMessage(r2.getStringExtra("google.message_id")) == true) goto L6;
        passMessageIntentToSdk(r2);
        return;
    }

    private void passMessageIntentToSdk(Intent r5) {
        String r0 = r5.getStringExtra(RemoteMessageConst.MSGTYPE);
        if (r0 != null) goto L5;
        r0 = "gcm";
    L5:
        byte r2 = -1;
        switch(r0.hashCode()) {
            case -2062414158: goto L21;
            case 102161: goto L17;
            case 814694033: goto L13;
            case 814800675: goto L9;
            default: goto L24;
        };
    L24:
        switch(r2) {
            case 0: goto L29;
            case 1: goto L28;
            case 2: goto L27;
            case 3: goto L26;
            default: goto L25;
        };
    L25:
        Log.w("FirebaseMessaging", "Received message with unknown type: " + r0);
        return;
    L26:
        onMessageSent(r5.getStringExtra("google.message_id"));
        return;
    L27:
        onSendError(getMessageId(r5), new SendException(r5.getStringExtra("error")));
        return;
    L28:
        MessagingAnalytics.logNotificationReceived(r5);
        dispatchMessage(r5);
        return;
    L29:
        onDeletedMessages();
        return;
    L9:
        if (r0.equals("send_event") == false) goto L24;
        r2 = 3;
        goto L24
    L13:
        if (r0.equals("send_error") == false) goto L24;
        r2 = 2;
        goto L24
    L17:
        if (r0.equals("gcm") == false) goto L24;
        r2 = 1;
        goto L24
    L21:
        if (r0.equals("deleted_messages") == false) goto L24;
        r2 = 0;
        goto L24
    }

    @VisibleForTesting
    static void resetForTesting() {
        recentlyReceivedMessageIds.clear();
    }

    @Override // com.google.firebase.messaging.EnhancedIntentService
    protected Intent getStartCommandIntent(Intent r1) {
        return ServiceStarter.getInstance().getMessagingEvent();
    }

    @Override // com.google.firebase.messaging.EnhancedIntentService
    public void handleIntent(Intent r3) {
        String r0 = r3.getAction();
        if ("com.google.android.c2dm.intent.RECEIVE".equals(r0) == false) goto L5;
    L10:
        handleMessageIntent(r3);
        return;
    L5:
        if ("com.google.firebase.messaging.RECEIVE_DIRECT_BOOT".equals(r0) == true) goto L10;
        if ("com.google.firebase.messaging.NEW_TOKEN".equals(r0) == false) goto L12;
        onNewToken(r3.getStringExtra("token"));
        return;
    }

    @WorkerThread
    public void onDeletedMessages() {
    }

    @WorkerThread
    public void onMessageReceived(@NonNull RemoteMessage r1) {
    }

    @WorkerThread
    public void onMessageSent(@NonNull String r1) {
    }

    @WorkerThread
    public void onNewToken(@NonNull String r1) {
    }

    @WorkerThread
    public void onSendError(@NonNull String r1, @NonNull Exception r2) {
    }
}
