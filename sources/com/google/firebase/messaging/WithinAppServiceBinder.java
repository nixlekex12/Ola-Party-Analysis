package com.google.firebase.messaging;

import android.content.Intent;
import android.os.Binder;
import android.os.Process;
import android.util.Log;
import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: classes2.dex */
class WithinAppServiceBinder extends Binder {
    private final IntentHandler intentHandler;

    interface IntentHandler {
        Task<Void> handle(Intent r1);
    }

    WithinAppServiceBinder(IntentHandler r1) {
        this.intentHandler = r1;
    }

    public static /* synthetic */ void a(WithinAppServiceConnection.BindRequest r0, Task r1) {
        lambda$send$0(r0, r1);
    }

    private static /* synthetic */ void lambda$send$0(WithinAppServiceConnection.BindRequest r0, Task r1) {
        r0.finish();
    }

    void send(final WithinAppServiceConnection.BindRequest r4) {
        if (Binder.getCallingUid() != Process.myUid()) goto L7;
        Log.isLoggable("FirebaseMessaging", 3);
        this.intentHandler.handle(r4.intent).addOnCompleteListener(new androidx.privacysandbox.ads.adservices.adid.c(), new d0(r4));
        return;
    L7:
        throw new SecurityException("Binding only allowed within app");
    }
}
